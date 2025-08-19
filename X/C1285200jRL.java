package X;

import com.bytedance.apm.block.evil.EvilMethodSwitcher;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.perf.monitor.EvilMethodTracer;

/* renamed from: X.0jRL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1285200jRL {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static EvilMethodTracer LIZJ;

    public static synchronized void LIZ() {
        if (LIZJ != null && EvilMethodSwitcher.isOpenLaunchEvilMethod()) {
            LIZJ.registerConfig();
        }
    }

    public static synchronized void LIZIZ() {
        if (!LIZ) {
            return;
        }
        LIZ = false;
        LIZJ.setLimitDepth(EvilMethodSwitcher.isLimitEvilMethodDepth());
        EvilMethodTracer.setEvilThresholdMs(EvilMethodSwitcher.getEvilThresholdMs());
        FpsTracer.removeScene("app_launch_evil_method_scene_apm_2");
    }
}
