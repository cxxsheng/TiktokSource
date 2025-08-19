package X;

import Y.AObjectS289S0000000_37;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.performance.ALSFirstFrameMonitorSwitch;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yzN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882900yzN {
    public static final HashMap<ALSComponentFirstFrameMonitor$MonitorScene, HashMap<String, C1882880yzL>> LIZ = new HashMap<>();
    public static boolean LIZIZ;

    public static void LIZJ() {
        if (!ALSFirstFrameMonitorSwitch.LIZ() || LIZIZ) {
            return;
        }
        LIZIZ = true;
        C1882920yzP.LIZ = new AObjectS289S0000000_37(1);
    }

    public static void LIZ(ALSComponentFirstFrameMonitor$MonitorScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!ALSFirstFrameMonitorSwitch.LIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startMonitor ");
        sb.append(scene.getSceneName());
        C1G59.LJIILJJIL(C0RK8.LIZIZ, "ALSComponentFirstFrameMonitor", StringBuilderCache.release(sb));
        LIZJ();
        LIZ.put(scene, new HashMap<>());
    }

    public static void LIZIZ(ALSComponentFirstFrameMonitor$MonitorScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!ALSFirstFrameMonitorSwitch.LIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopMonitor ");
        sb.append(scene.getSceneName());
        C1G59.LJIILJJIL(C0RK8.LIZIZ, "ALSComponentFirstFrameMonitor", StringBuilderCache.release(sb));
        LIZ.remove(scene);
    }
}
