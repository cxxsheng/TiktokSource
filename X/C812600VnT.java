package X;

/* renamed from: X.0VnT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C812600VnT {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(float f, float f2, float f3, float f4) {
        float fAbs = Math.abs(f - f2);
        float fAbs2 = Math.abs(f3 - f4);
        if (fAbs < 40.0f && fAbs2 < 40.0f && ((float) Math.sqrt((fAbs * fAbs) + (fAbs2 * fAbs2))) < 40.0f) {
            return false;
        }
        return true;
    }
}
