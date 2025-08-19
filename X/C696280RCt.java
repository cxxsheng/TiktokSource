package X;

/* renamed from: X.0RCt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696280RCt {
    public static boolean LIZ(float f, float f2, float f3) {
        if (!Float.isNaN(f) && !Float.isNaN(f2)) {
            if (Math.abs(f2 - f) < f3) {
                return true;
            }
            return false;
        }
        if (Float.isNaN(f) && Float.isNaN(f2)) {
            return true;
        }
        return false;
    }
}
