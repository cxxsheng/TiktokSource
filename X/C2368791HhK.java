package X;

/* renamed from: X.1HhK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2368791HhK {
    public final String LIZ;
    public int LIZIZ;
    public final int LIZJ;
    public final C2369021Hhh LIZLLL = new C2369021Hhh();

    public static boolean LJFF(int i) {
        return i == 32 || i == 10 || i == 13 || i == 9;
    }

    public final boolean LJ() {
        if (this.LIZIZ == this.LIZJ) {
            return true;
        }
        return false;
    }

    public final int LIZ() {
        int i = this.LIZIZ;
        int i2 = this.LIZJ;
        if (i == i2) {
            return -1;
        }
        int i3 = i + 1;
        this.LIZIZ = i3;
        if (i3 >= i2) {
            return -1;
        }
        return this.LIZ.charAt(i3);
    }

    public final float LJI() {
        float fLIZ = this.LIZLLL.LIZ(this.LIZIZ, this.LIZJ, this.LIZ);
        if (!Float.isNaN(fLIZ)) {
            this.LIZIZ = this.LIZLLL.LIZ;
        }
        return fLIZ;
    }

    public final float LJIIIZ() {
        LJIIJ();
        float fLIZ = this.LIZLLL.LIZ(this.LIZIZ, this.LIZJ, this.LIZ);
        if (!Float.isNaN(fLIZ)) {
            this.LIZIZ = this.LIZLLL.LIZ;
        }
        return fLIZ;
    }

    public final void LJIIJ() {
        LJIIJJI();
        int i = this.LIZIZ;
        if (i == this.LIZJ || this.LIZ.charAt(i) != ',') {
            return;
        }
        this.LIZIZ++;
        LJIIJJI();
    }

    public final void LJIIJJI() {
        while (true) {
            int i = this.LIZIZ;
            if (i < this.LIZJ && LJFF(this.LIZ.charAt(i))) {
                this.LIZIZ++;
            } else {
                return;
            }
        }
    }

    public final String LJIIIIZZ() {
        if (!LJ()) {
            char cCharAt = this.LIZ.charAt(this.LIZIZ);
            if (!LJFF(cCharAt) && cCharAt != ' ') {
                int i = this.LIZIZ;
                int iLIZ = LIZ();
                while (iLIZ != -1 && iLIZ != 32 && !LJFF(iLIZ)) {
                    iLIZ = LIZ();
                }
                return this.LIZ.substring(i, this.LIZIZ);
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0064 A[Catch: IllegalArgumentException -> 0x0026, TRY_LEAVE, TryCatch #0 {IllegalArgumentException -> 0x0026, blocks: (B:17:0x003a, B:19:0x004a, B:20:0x0053, B:22:0x005b, B:23:0x0064), top: B:28:0x003a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2368801HhL LJII() {
        /*
            r5 = this;
            float r4 = r5.LJI()
            boolean r0 = java.lang.Float.isNaN(r4)
            r3 = 0
            if (r0 == 0) goto Lc
            return r3
        Lc:
            boolean r0 = r5.LJ()
            if (r0 != 0) goto L80
            java.lang.String r1 = r5.LIZ
            int r0 = r5.LIZIZ
            char r1 = r1.charAt(r0)
            r0 = 37
            if (r1 != r0) goto L2e
            int r0 = r5.LIZIZ
            int r0 = r0 + 1
            r5.LIZIZ = r0
            com.lynx.component.svg.parser.SVG$Unit r3 = com.lynx.component.svg.parser.SVG.Unit.percent
        L26:
            if (r3 == 0) goto L80
            X.1HhL r0 = new X.1HhL
            r0.<init>(r4, r3)
            return r0
        L2e:
            int r2 = r5.LIZIZ
            int r1 = r5.LIZJ
            int r0 = r1 + (-2)
            if (r2 > r0) goto L80
            int r0 = r1 + (-3)
            if (r2 > r0) goto L64
            java.lang.String r1 = r5.LIZ     // Catch: java.lang.IllegalArgumentException -> L26
            int r0 = r2 + 3
            java.lang.String r1 = r1.substring(r2, r0)     // Catch: java.lang.IllegalArgumentException -> L26
            java.lang.String r0 = "rem"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.IllegalArgumentException -> L26
            if (r0 == 0) goto L53
            int r0 = r5.LIZIZ     // Catch: java.lang.IllegalArgumentException -> L26
            int r0 = r0 + 3
            r5.LIZIZ = r0     // Catch: java.lang.IllegalArgumentException -> L26
            com.lynx.component.svg.parser.SVG$Unit r3 = com.lynx.component.svg.parser.SVG.Unit.rem     // Catch: java.lang.IllegalArgumentException -> L26
            goto L26
        L53:
            java.lang.String r0 = "rpx"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.IllegalArgumentException -> L26
            if (r0 == 0) goto L64
            int r0 = r5.LIZIZ     // Catch: java.lang.IllegalArgumentException -> L26
            int r0 = r0 + 3
            r5.LIZIZ = r0     // Catch: java.lang.IllegalArgumentException -> L26
            com.lynx.component.svg.parser.SVG$Unit r3 = com.lynx.component.svg.parser.SVG.Unit.rpx     // Catch: java.lang.IllegalArgumentException -> L26
            goto L26
        L64:
            java.lang.String r2 = r5.LIZ     // Catch: java.lang.IllegalArgumentException -> L26
            int r1 = r5.LIZIZ     // Catch: java.lang.IllegalArgumentException -> L26
            int r0 = r1 + 2
            java.lang.String r1 = r2.substring(r1, r0)     // Catch: java.lang.IllegalArgumentException -> L26
            java.util.Locale r0 = java.util.Locale.US     // Catch: java.lang.IllegalArgumentException -> L26
            java.lang.String r0 = r1.toLowerCase(r0)     // Catch: java.lang.IllegalArgumentException -> L26
            com.lynx.component.svg.parser.SVG$Unit r1 = com.lynx.component.svg.parser.SVG.Unit.valueOf(r0)     // Catch: java.lang.IllegalArgumentException -> L26
            int r0 = r5.LIZIZ     // Catch: java.lang.IllegalArgumentException -> L26
            int r0 = r0 + 2
            r5.LIZIZ = r0     // Catch: java.lang.IllegalArgumentException -> L26
            r3 = r1
            goto L26
        L80:
            X.1HhL r1 = new X.1HhL
            com.lynx.component.svg.parser.SVG$Unit r0 = com.lynx.component.svg.parser.SVG.Unit.px
            r1.<init>(r4, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2368791HhK.LJII():X.1HhL");
    }

    public C2368791HhK(String str) {
        String strTrim = str.trim();
        this.LIZ = strTrim;
        this.LIZJ = strTrim.length();
    }

    public final float LIZJ(float f) {
        if (Float.isNaN(f)) {
            return Float.NaN;
        }
        LJIIJ();
        return LJI();
    }

    public final boolean LIZLLL(char c) {
        int i = this.LIZIZ;
        if (i < this.LIZJ && this.LIZ.charAt(i) == c) {
            this.LIZIZ++;
            return true;
        }
        return false;
    }

    public final Boolean LIZIZ(Object obj) {
        if (obj == null) {
            return null;
        }
        LJIIJ();
        int i = this.LIZIZ;
        if (i == this.LIZJ) {
            return null;
        }
        char cCharAt = this.LIZ.charAt(i);
        if (cCharAt != '0' && cCharAt != '1') {
            return null;
        }
        boolean z = true;
        this.LIZIZ++;
        if (cCharAt != '1') {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
