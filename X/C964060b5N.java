package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("locallife_shelf_screen_experiment")
/* renamed from: X.0b5N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964060b5N {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZIZ() {
        try {
            if (ABManager.getInstance().getIntValue(true, "locallife_shelf_screen_experiment", 31744, 0) == 1) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.LiveLifeShelfHeightExperiment", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZIZ()) {
            return true;
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.LiveLifeShelfHeightExperiment", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (ABManager.getInstance().getIntValue(true, "locallife_shelf_screen_experiment", 31744, 0) == 2) {
            return true;
        }
        return false;
    }
}
