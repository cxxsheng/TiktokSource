package X;

import kotlin.jvm.JvmStatic;

/* renamed from: X.0XqV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865440XqV {
    public static final /* synthetic */ int LIZ = 0;

    public static final String LIZIZ(float f) {
        if (LIZ(f, 0.75f)) {
            return "3d4";
        }
        if (f < 0.75f) {
            return "··3d4";
        }
        if (LIZ(f, 1.0f)) {
            return "1d1";
        }
        if (f < 1.0f) {
            return "3d4··1d1";
        }
        if (LIZ(f, 1.3333334f)) {
            return "4d3";
        }
        if (f < 1.3333334f) {
            return "1d1··4d3";
        }
        if (LIZ(f, 1.7777778f)) {
            return "16d9";
        }
        if (f < 1.7777778f) {
            return "4d3··16d9";
        }
        return "16d9··";
    }

    @JvmStatic
    public static final boolean LIZ(float f, float f2) {
        if (Math.abs(f - f2) < 0.01d) {
            return true;
        }
        return false;
    }
}
