package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.IBridgeIndex;
import com.bytedance.sdk.bridge.Logger;
import com.bytedance.sdk.bridge.SubscriberInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pLS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1512190pLS {
    public static final List<IBridgeIndex> LIZ;

    static {
        List<IBridgeIndex> list = C1512200pLT.LIZ;
        ((CopyOnWriteArrayList) list).clear();
        Intrinsics.checkExpressionValueIsNotNull(list, "BridgeIndexManager.getIBridgeIndices()");
        LIZ = list;
    }

    public static void LIZ(String str) {
        HashMap map = new HashMap();
        Logger.INSTANCE.d("inittask", " getSubscriberInfoFromModule bridgeName - " + str);
        Iterator it = ((CopyOnWriteArrayList) LIZ).iterator();
        while (it.hasNext()) {
            IBridgeIndex iBridgeIndex = (IBridgeIndex) it.next();
            if (iBridgeIndex != null) {
                iBridgeIndex.getSubscriberInfoMap(map, str);
                if (!map.isEmpty()) {
                    break;
                }
            }
        }
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            try {
                Intrinsics.checkExpressionValueIsNotNull(((Map.Entry) it2.next()).getValue(), "entry1.value");
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.br.BridgeSDKInitHelper", "getSubscriberInfoFromModule", "java/lang/ClassCastException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (!Intrinsics.areEqual((SubscriberInfo) r2, (SubscriberInfo) ((ConcurrentHashMap) C1512260pLZ.LIZ).get(r3.getKey()))) {
                if (!map.isEmpty()) {
                    Logger logger = Logger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setSubscriberInfoIndex ");
                    sb.append(map.size());
                    logger.d("BridgeAnnotationHelper", StringBuilderCache.release(sb));
                    ((ConcurrentHashMap) C1512260pLZ.LIZ).putAll(map);
                    return;
                }
                return;
            }
        }
    }
}
