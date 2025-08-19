package X;

import com.ss.android.ugc.aweme.services.camera.MomentCameraRatio;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w4S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770730w4S {
    public static final MomentCameraRatio LIZ = MomentCameraRatio.One2One;

    public static final void LIZJ(MomentCameraRatio momentCameraRatio) {
        Intrinsics.checkNotNullParameter(momentCameraRatio, "<this>");
        int i = C1770740w4T.LIZ[momentCameraRatio.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public static final int LIZ(MomentCameraRatio momentCameraRatio) {
        Intrinsics.checkNotNullParameter(momentCameraRatio, "<this>");
        int i = C1770740w4T.LIZ[momentCameraRatio.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return 640;
                }
                throw new NoWhenBranchMatchedException();
            }
            return 480;
        }
        return 360;
    }

    public static final int LIZIZ(MomentCameraRatio momentCameraRatio) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(momentCameraRatio, "<this>");
        int i = C1770740w4T.LIZ[momentCameraRatio.ordinal()];
        if (i == 1) {
            return 1080;
        }
        if (i != 2) {
            if (i == 3) {
                f = 1080 * 16.0f;
                f2 = 9;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            f = 1080 * 4.0f;
            f2 = 3;
        }
        return (int) (f / f2);
    }
}
