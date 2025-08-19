package X;

/* renamed from: X.0Ht0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459310Ht0 {
    public static String LIZ(C459330Ht2 c459330Ht2, int i) {
        int i2 = c459330Ht2.LJII[c459330Ht2.LIZLLL(i) + 3];
        int i3 = c459330Ht2.LJII[c459330Ht2.LIZLLL(i) + 4];
        String str = "";
        if (i2 == 3) {
            int iLIZLLL = c459330Ht2.LIZLLL(i);
            int[] iArr = c459330Ht2.LJII;
            if (iArr[iLIZLLL + 3] != 3) {
                return "";
            }
            return c459330Ht2.LIZJ.LIZ(iArr[iLIZLLL + 2]);
        }
        if (i2 == 2) {
            Object[] objArr = new Object[2];
            if ((i3 >>> 24) == 1) {
                str = "android:";
            }
            objArr[0] = str;
            objArr[1] = Integer.valueOf(i3);
            return String.format("?%s%08X", objArr);
        }
        if (i2 >= 16 && i2 <= 31) {
            return String.valueOf(i3);
        }
        return String.format("<0x%X, type 0x%02X>", Integer.valueOf(i3), Integer.valueOf(i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x016f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.pm.PackageInfo LIZIZ(int r14, java.io.File r15) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C459310Ht0.LIZIZ(int, java.io.File):android.content.pm.PackageInfo");
    }
}
