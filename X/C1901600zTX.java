package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.ThinMemoryOptType;
import kotlin.jvm.JvmStatic;

@ABKey("thin_memory_opt")
/* renamed from: X.0zTX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901600zTX {
    public static final int LIZ;

    @JvmStatic
    public static final boolean LIZ() {
        return C1901610zTY.LIZ(LIZ, ThinMemoryOptType.AsyncInflater.getValue());
    }

    @JvmStatic
    public static final boolean LIZJ() {
        return C1901610zTY.LIZ(LIZ, ThinMemoryOptType.Data.getValue());
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        return C1901610zTY.LIZ(LIZ, ThinMemoryOptType.Fragment.getValue());
    }

    @JvmStatic
    public static final boolean LJ() {
        return C1901610zTY.LIZ(LIZ, ThinMemoryOptType.Enable.getValue());
    }

    @JvmStatic
    public static final boolean LJFF() {
        return C1901610zTY.LIZ(LIZ, ThinMemoryOptType.Lifecycle.getValue());
    }

    @JvmStatic
    public static final boolean LJI() {
        return C1901610zTY.LIZ(LIZ, ThinMemoryOptType.ScrollState.getValue());
    }

    @JvmStatic
    public static final boolean LJII() {
        return C1901610zTY.LIZ(LIZ, ThinMemoryOptType.View.getValue());
    }

    @JvmStatic
    public static final boolean LJIIIIZZ() {
        return C1901610zTY.LIZ(LIZ, ThinMemoryOptType.ViewModel.getValue());
    }

    @JvmStatic
    public static final boolean LJIIIZ() {
        return C1901610zTY.LIZ(LIZ, ThinMemoryOptType.ViewTree.getValue());
    }

    static {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "thin_memory_opt", 31744, 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ThinMemoryOptAB", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = intValue;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        return LJ() & C1901610zTY.LIZ(LIZ, ThinMemoryOptType.CustomLifecycle.getValue());
    }
}
