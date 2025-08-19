package X;

import com.bytedance.android.live.middlelayer.alog.ILiveALogService;
import com.bytedance.crash.Ensure;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aNh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936980aNh {
    public static C936120aMJ LIZ;
    public static volatile boolean LIZIZ;
    public static C936990aNi LIZJ;
    public static volatile boolean LIZLLL;

    public static boolean LIZ() {
        if (!LIZLLL) {
            Ensure.ensureNotReachHere(new RuntimeException("LiveMiddleLayerSDK host failed"), "LiveMiddleLayerSDK  host failed");
        }
        return LIZLLL;
    }

    public static boolean LIZIZ() {
        if (!LIZIZ) {
            Ensure.ensureNotReachHere(new RuntimeException("LiveMiddleLayerSDK live failed"), "LiveMiddleLayerSDK live failed");
        }
        return LIZIZ;
    }

    @JvmStatic
    public static final InterfaceC925620a5N LIZJ() {
        C936990aNi c936990aNi = null;
        if (!LIZ()) {
            return null;
        }
        C936990aNi c936990aNi2 = LIZJ;
        if (c936990aNi2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHostMiddleLayer");
        } else {
            c936990aNi = c936990aNi2;
        }
        return c936990aNi.LIZ;
    }

    @JvmStatic
    public static final C04O2 LIZLLL() {
        C936990aNi c936990aNi = null;
        if (!LIZ()) {
            return null;
        }
        C936990aNi c936990aNi2 = LIZJ;
        if (c936990aNi2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHostMiddleLayer");
        } else {
            c936990aNi = c936990aNi2;
        }
        return c936990aNi.LIZIZ;
    }

    @JvmStatic
    public static final InterfaceC289920BHv LJ() {
        C936990aNi c936990aNi = null;
        if (!LIZ()) {
            return null;
        }
        C936990aNi c936990aNi2 = LIZJ;
        if (c936990aNi2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHostMiddleLayer");
        } else {
            c936990aNi = c936990aNi2;
        }
        return c936990aNi.LJFF;
    }

    @JvmStatic
    public static final ILiveALogService LJFF() {
        C936120aMJ c936120aMJ = null;
        if (!LIZIZ()) {
            return null;
        }
        C936120aMJ c936120aMJ2 = LIZ;
        if (c936120aMJ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMiddleLayer");
        } else {
            c936120aMJ = c936120aMJ2;
        }
        return c936120aMJ.LIZ;
    }

    @JvmStatic
    public static final C04QF LJI() {
        C936120aMJ c936120aMJ = null;
        if (!LIZIZ()) {
            return null;
        }
        C936120aMJ c936120aMJ2 = LIZ;
        if (c936120aMJ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMiddleLayer");
        } else {
            c936120aMJ = c936120aMJ2;
        }
        return c936120aMJ.LIZIZ;
    }

    @JvmStatic
    public static final InterfaceC919900Zw9 LJII() {
        C936120aMJ c936120aMJ = null;
        if (!LIZIZ()) {
            return null;
        }
        C936120aMJ c936120aMJ2 = LIZ;
        if (c936120aMJ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMiddleLayer");
        } else {
            c936120aMJ = c936120aMJ2;
        }
        return c936120aMJ.LIZJ;
    }

    @JvmStatic
    public static final InterfaceC1927907a6 LJIIIIZZ() {
        C936120aMJ c936120aMJ = null;
        if (!LIZIZ()) {
            return null;
        }
        C936120aMJ c936120aMJ2 = LIZ;
        if (c936120aMJ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMiddleLayer");
        } else {
            c936120aMJ = c936120aMJ2;
        }
        return c936120aMJ.LIZLLL;
    }

    @JvmStatic
    public static final InterfaceC936920aNb LJIIIZ() {
        C936990aNi c936990aNi = null;
        if (!LIZ()) {
            return null;
        }
        C936990aNi c936990aNi2 = LIZJ;
        if (c936990aNi2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHostMiddleLayer");
        } else {
            c936990aNi = c936990aNi2;
        }
        return c936990aNi.LIZJ;
    }

    @JvmStatic
    public static final C0ZVU LJIIJ() {
        C936990aNi c936990aNi = null;
        if (!LIZ()) {
            return null;
        }
        C936990aNi c936990aNi2 = LIZJ;
        if (c936990aNi2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHostMiddleLayer");
        } else {
            c936990aNi = c936990aNi2;
        }
        return c936990aNi.LIZLLL;
    }
}
