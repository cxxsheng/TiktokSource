package X;

import android.graphics.Matrix;

/* renamed from: X.0wB5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774840wB5 {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String[] LIZIZ(java.lang.String r10) {
        /*
            r9 = 0
            if (r10 == 0) goto L7e
            java.lang.String r0 = ""
            boolean r0 = r10.equalsIgnoreCase(r0)
            if (r0 != 0) goto L7e
            java.lang.String r0 = " "
            java.lang.String[] r7 = r10.split(r0)
            int r0 = r7.length
            r6 = 4
            if (r0 > r6) goto L7e
            r5 = 1
            r4 = 0
            r8 = 1
            r3 = 0
        L19:
            int r0 = r7.length
            int r0 = java.lang.Math.min(r0, r6)
            if (r3 >= r0) goto L7b
            r0 = r7[r3]
            java.lang.String r2 = "px"
            boolean r0 = r0.endsWith(r2)
            java.lang.String r1 = "%"
            if (r0 != 0) goto L38
            r0 = r7[r3]
            boolean r0 = r0.endsWith(r1)
            if (r0 != 0) goto L38
        L34:
            r8 = 0
        L35:
            int r3 = r3 + 1
            goto L19
        L38:
            r0 = r7[r3]
            boolean r0 = r0.endsWith(r2)
            java.lang.String r2 = "[+]?[0-9]*\\.?[0-9]+"
            if (r0 == 0) goto L5b
            r0 = r7[r3]
            int r0 = r0.length()
            r8 = 2
            if (r0 <= r8) goto L34
            r1 = r7[r3]
            int r0 = r1.length()
            int r0 = r0 - r8
            java.lang.String r0 = r1.substring(r4, r0)
            boolean r8 = r0.matches(r2)
            goto L35
        L5b:
            r0 = r7[r3]
            boolean r0 = r0.endsWith(r1)
            if (r0 == 0) goto L35
            r0 = r7[r3]
            int r0 = r0.length()
            if (r0 <= r5) goto L34
            r1 = r7[r3]
            int r0 = r1.length()
            int r0 = r0 - r5
            java.lang.String r0 = r1.substring(r4, r0)
            boolean r8 = r0.matches(r2)
            goto L35
        L7b:
            if (r8 == 0) goto L7e
            return r7
        L7e:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1774840wB5.LIZIZ(java.lang.String):java.lang.String[]");
    }

    public static float[] LIZJ(String[] strArr, int i, int i2) {
        if (strArr != null && strArr.length <= 4) {
            float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
            for (int i3 = 0; i3 < strArr.length; i3++) {
                if (strArr[i3].endsWith("px")) {
                    String str = strArr[i3];
                    fArr[i3] = Float.parseFloat(str.substring(0, str.length() - 2));
                } else if (strArr[i3].endsWith("%")) {
                    if (i3 != 0 && i3 != 2) {
                        String str2 = strArr[i3];
                        fArr[i3] = Float.parseFloat(str2.substring(0, str2.length() - 2)) * i;
                    } else {
                        String str3 = strArr[i3];
                        fArr[i3] = Float.parseFloat(str3.substring(0, str3.length() - 2)) * i2;
                    }
                }
            }
            return fArr;
        }
        return null;
    }

    public static Matrix LIZLLL(int i, int i2, int i3, int i4, int i5) {
        Matrix matrix = new Matrix();
        float f = i;
        float f2 = i3;
        float f3 = (f * 1.0f) / f2;
        float f4 = i2;
        float f5 = i4;
        float f6 = (f4 * 1.0f) / f5;
        if (i5 == 0) {
            matrix.preScale(f3, f6);
            return matrix;
        }
        if (i5 == 1) {
            if (f3 > f6) {
                matrix.setScale(f6, f6);
                matrix.postTranslate((f - (f2 * f6)) / 2.0f, 0.0f);
                return matrix;
            }
            matrix.setScale(f3, f3);
            matrix.postTranslate(0.0f, (f4 - (f5 * f3)) / 2.0f);
            return matrix;
        }
        if (i5 == 2) {
            if (f3 > f6) {
                matrix.setScale(f3, f3);
                matrix.postTranslate(0.0f, (f4 - (f5 * f3)) / 2.0f);
                return matrix;
            }
            matrix.setScale(f6, f6);
            matrix.postTranslate((f - (f2 * f6)) / 2.0f, 0.0f);
            return matrix;
        }
        float fLIZ = C1774850wB6.LIZ(1.0f);
        float fRound = Math.round((f - (f2 * fLIZ)) * 0.5f);
        float fRound2 = Math.round((f4 - (f5 * fLIZ)) * 0.5f);
        matrix.setScale(fLIZ, fLIZ);
        matrix.postTranslate(fRound, fRound2);
        return matrix;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(int r28, int r29, int r30, int r31, int r32, float[] r33, float r34, android.graphics.Canvas r35, android.graphics.Bitmap r36) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1774840wB5.LIZ(int, int, int, int, int, float[], float, android.graphics.Canvas, android.graphics.Bitmap):void");
    }
}
