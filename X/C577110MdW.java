package X;

import androidx.core.view.MotionEventCompat;

/* renamed from: X.0MdW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C577110MdW {
    public static final boolean LIZ(int i) {
        switch (i) {
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return true;
            default:
                return false;
        }
    }

    public static final boolean LIZIZ(int i) {
        return i == 23 || i == 43;
    }
}
