package X;

import com.ss.android.ugc.aweme.socialnotice.monitor.NoticePssMonitor;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.159V, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C159V {
    @JvmStatic
    public static InterfaceC2241121Cgt LIZIZ() {
        return C159W.LIZ.get("notice_pss_total_duration");
    }

    @JvmStatic
    public static InterfaceC2241121Cgt LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ConcurrentHashMap<String, InterfaceC2241121Cgt> concurrentHashMap = C159W.LIZ;
        InterfaceC2241121Cgt interfaceC2241121Cgt = concurrentHashMap.get(scene);
        if (interfaceC2241121Cgt != null) {
            return interfaceC2241121Cgt;
        }
        NoticePssMonitor noticePssMonitor = new NoticePssMonitor(scene);
        concurrentHashMap.put(scene, noticePssMonitor);
        return noticePssMonitor;
    }
}
