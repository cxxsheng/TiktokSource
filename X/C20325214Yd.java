package X;

import com.bytedance.ies.ugc.aweme.hunter.jsbmethod.HunterFpsMonitor;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Yd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20325214Yd {
    public static final Map<String, HunterFpsMonitor> LIZ = new HashMap();
    public static final Map<String, Long> LIZIZ = new HashMap();

    public static long LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        HashMap map = (HashMap) LIZ;
        Object hunterFpsMonitor = map.get(scene);
        if (hunterFpsMonitor == null) {
            hunterFpsMonitor = new HunterFpsMonitor();
            map.put(scene, hunterFpsMonitor);
        }
        HunterFpsMonitor hunterFpsMonitor2 = (HunterFpsMonitor) hunterFpsMonitor;
        if (!hunterFpsMonitor2.LIZJ) {
            hunterFpsMonitor2.LJII = new C20325414Yf(0);
            hunterFpsMonitor2.LIZJ = true;
            hunterFpsMonitor2.LIZ.postFrameCallback((ChoreographerFrameCallbackC20325314Ye) hunterFpsMonitor2.LJIIIIZZ.getValue());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) LIZIZ).put(scene, Long.valueOf(jCurrentTimeMillis));
        return jCurrentTimeMillis;
    }
}
