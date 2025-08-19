package X;

import com.bytedance.android.livesdk.chatroom.detail.LiveRoomDurationRetrieveLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921000Zxv implements InterfaceC2359281HGx {
    public static final C921000Zxv a = new C921000Zxv();

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        long jLongValue = 0;
        if (Intrinsics.areEqual(eventName, "livesdk_live_play")) {
            String str = params.get("room_id");
            Lazy lazy = LiveRoomDurationRetrieveLogger.LIZ;
            if (str != null) {
                try {
                    Long lValueOf = Long.valueOf(Long.parseLong(str));
                    if (lValueOf != null) {
                        jLongValue = lValueOf.longValue();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.de.liv118", "tlonornu", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            C920980Zxt c920980Zxt = (C920980Zxt) LiveRoomDurationRetrieveLogger.LIZJ().get(Long.valueOf(jLongValue));
            if (c920980Zxt != null) {
                ((LinkedHashMap) c920980Zxt.LJIIJ).clear();
                List<String> listLIZLLL = LiveRoomDurationRetrieveLogger.LIZ().LIZLLL();
                if (listLIZLLL == null) {
                    listLIZLLL = new ArrayList<>();
                }
                for (Object obj : listLIZLLL) {
                    String str2 = params.get(obj);
                    if (str2 != null && str2.length() > 0) {
                        c920980Zxt.LJIIJ.put(obj, str2);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recordLivePlay ");
                sb.append(str);
                sb.append(", roomRetrieveMap.size:");
                sb.append(LiveRoomDurationRetrieveLogger.LIZJ().size());
                LiveRoomDurationRetrieveLogger.LJI(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(eventName, "livesdk_rec_live_play")) {
            String str3 = params.get("room_id");
            Lazy lazy2 = LiveRoomDurationRetrieveLogger.LIZ;
            if (str3 != null) {
                try {
                    Long lValueOf2 = Long.valueOf(Long.parseLong(str3));
                    if (lValueOf2 != null) {
                        jLongValue = lValueOf2.longValue();
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.de.liv118", "tlonornu", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            C920980Zxt c920980Zxt2 = (C920980Zxt) LiveRoomDurationRetrieveLogger.LIZJ().get(Long.valueOf(jLongValue));
            if (c920980Zxt2 != null) {
                ((LinkedHashMap) c920980Zxt2.LJIIJ).clear();
                List<String> listLIZLLL2 = LiveRoomDurationRetrieveLogger.LIZ().LIZLLL();
                if (listLIZLLL2 == null) {
                    listLIZLLL2 = new ArrayList<>();
                }
                for (Object obj2 : listLIZLLL2) {
                    String str4 = params.get(obj2);
                    if (str4 != null && str4.length() > 0) {
                        c920980Zxt2.LJIIJ.put(obj2, str4);
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("recordRecLivePlay ");
                sb2.append(str3);
                sb2.append(", roomRetrieveMap.size:");
                sb2.append(LiveRoomDurationRetrieveLogger.LIZJ().size());
                LiveRoomDurationRetrieveLogger.LJI(StringBuilderCache.release(sb2));
            }
        }
    }
}
