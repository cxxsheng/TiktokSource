package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdkapi.ws.LiveWsConnectState;
import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.1CaY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237191CaY implements C1DG2 {
    public static final C2237191CaY a = new C2237191CaY();

    @Override // X.C1DG2
    public void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject) {
    }

    public static void LIZIZ(List keys) {
        boolean z;
        Intrinsics.checkNotNullParameter(keys, "keys");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addFilterRules: key=");
        sb.append(keys);
        ALogger.i("TraceFuseMessageReceiver", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(LiveInfraSettingKeys.LIVE_TRACE_MONITOR_CONFIG.getValue().getDefaultExpire());
        ArrayList arrayList = new ArrayList();
        Iterator it = keys.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.length() > 0) {
                C2236981CaD c2236981CaD = new C2236981CaD(str, 0);
                c2236981CaD.LIZJ = jCurrentTimeMillis;
                arrayList.add(c2236981CaD);
            }
        }
        TraceMonitor traceMonitor = TraceMonitor.INSTANCE;
        C2237161CaV c2237161CaV = TraceMonitor.LIZJ;
        if (c2237161CaV != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C2236981CaD c2236981CaD2 = (C2236981CaD) it2.next();
                String strLIZ = c2236981CaD2.LIZ();
                if (strLIZ != null && strLIZ.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("failed to add rule ");
                    sb2.append(c2236981CaD2);
                    sb2.append(" with empty key");
                    ALogger.w("FuseEventFilter", StringBuilderCache.release(sb2));
                } else if (c2236981CaD2.LIZJ - System.currentTimeMillis() > 0) {
                    ((ConcurrentHashMap) c2237161CaV.LIZ).put(strLIZ, c2236981CaD2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("add rule ");
                    sb3.append(c2236981CaD2);
                    ALogger.i("FuseEventFilter", StringBuilderCache.release(sb3));
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("failed to add an expired rule ");
                    sb4.append(c2236981CaD2);
                    ALogger.w("FuseEventFilter", StringBuilderCache.release(sb4));
                }
            }
        }
    }

    @Override // X.C1DG2
    public final void LIZ(LiveWsMessage liveWsMessage) {
        Object next;
        if (Intrinsics.areEqual(liveWsMessage.g, "im_uplink_rate_limit")) {
            List<LiveWsMessage.MsgHeader> list = liveWsMessage.e;
            if (list == null) {
                ALogger.i("TraceFuseMessageReceiver", "msgHeaders is null");
                return;
            }
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((LiveWsMessage.MsgHeader) next).a, "IM-Uplink-Rate-Limit-Keys")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LiveWsMessage.MsgHeader msgHeader = (LiveWsMessage.MsgHeader) next;
            if (msgHeader == null) {
                ALogger.i("TraceFuseMessageReceiver", "no key in msgHeaders is IM-Uplink-Rate-Limit-Keys");
                return;
            }
            String str = msgHeader.b;
            if (str == null) {
                ALogger.i("TraceFuseMessageReceiver", "fuse config is null");
                return;
            }
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add(StringsKt__StringsKt.trim((CharSequence) it2.next()).toString());
            }
            LIZIZ(arrayList);
        }
    }
}
