package X;

import androidx.compose.ui.graphics.colorspace.Rgb;

/* renamed from: X.0FBD, reason: invalid class name */
/* loaded from: classes54.dex */
public class C0FBD {
    public static final C0FBC LJ;
    public static final C0FBD LJFF;
    public static final C0FBD LJI;
    public final C0FBE LIZ;
    public final C0FBE LIZIZ;
    public final C0FBE LIZJ;
    public final float[] LIZLLL;

    static {
        new Object() { // from class: X.0FBH
        };
        Rgb rgb = C1I2V.LIZJ;
        LJ = new C0FBC(rgb);
        C1I2T c1i2t = C1I2V.LJIJI;
        LJFF = new C0FBD(rgb, c1i2t, 0);
        LJI = new C0FBD(c1i2t, rgb, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0FBD(X.C0FBE r12, X.C0FBE r13, int r14) {
        /*
            r11 = this;
            long r2 = r12.LIZIZ
            long r0 = X.C0FBF.LIZ
            boolean r2 = X.C0FBF.LIZ(r2, r0)
            if (r2 == 0) goto L6f
            X.0FBE r4 = X.C1I2R.LIZ(r12)
        Le:
            long r2 = r13.LIZIZ
            boolean r2 = X.C0FBF.LIZ(r2, r0)
            if (r2 == 0) goto L6d
            X.0FBE r5 = X.C1I2R.LIZ(r13)
        L1a:
            r8 = 3
            r10 = 1
            r9 = 0
            if (r14 != r8) goto L2f
            long r2 = r12.LIZIZ
            boolean r6 = X.C0FBF.LIZ(r2, r0)
            long r2 = r13.LIZIZ
            boolean r1 = X.C0FBF.LIZ(r2, r0)
            if (r6 == 0) goto L34
            if (r1 == 0) goto L37
        L2f:
            r3 = 0
        L30:
            r11.<init>(r13, r4, r5, r3)
            return
        L34:
            if (r1 == 0) goto L2f
            r12 = r13
        L37:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12, r0)
            androidx.compose.ui.graphics.colorspace.Rgb r12 = (androidx.compose.ui.graphics.colorspace.Rgb) r12
            if (r6 == 0) goto L6a
            X.1GTJ r0 = r12.LIZLLL
            float[] r7 = r0.LIZIZ()
        L46:
            if (r1 == 0) goto L67
            X.1GTJ r0 = r12.LIZLLL
            float[] r6 = r0.LIZIZ()
        L4e:
            float[] r3 = new float[r8]
            r1 = r7[r9]
            r0 = r6[r9]
            float r1 = r1 / r0
            r3[r9] = r1
            r1 = r7[r10]
            r0 = r6[r10]
            float r1 = r1 / r0
            r3[r10] = r1
            r2 = 2
            r1 = r7[r2]
            r0 = r6[r2]
            float r1 = r1 / r0
            r3[r2] = r1
            goto L30
        L67:
            float[] r6 = X.C1I2Y.LJ
            goto L4e
        L6a:
            float[] r7 = X.C1I2Y.LJ
            goto L46
        L6d:
            r5 = r13
            goto L1a
        L6f:
            r4 = r12
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FBD.<init>(X.0FBE, X.0FBE, int):void");
    }

    public C0FBD(C0FBE c0fbe, C0FBE c0fbe2, C0FBE c0fbe3, float[] fArr) {
        this.LIZ = c0fbe;
        this.LIZIZ = c0fbe2;
        this.LIZJ = c0fbe3;
        this.LIZLLL = fArr;
    }

    public long LIZ(float f, float f2, float f3, float f4) {
        long jLJ = this.LIZIZ.LJ(f, f2, f3);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jLJ >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jLJ & 4294967295L));
        float fLJI = this.LIZIZ.LJI(f, f2, f3);
        float[] fArr = this.LIZLLL;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fLJI *= fArr[2];
        }
        return this.LIZJ.LJII(fIntBitsToFloat, fIntBitsToFloat2, fLJI, f4, this.LIZ);
    }
}
