package X;

/* renamed from: X.1CN8, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CN8 {
    public static final C1CN7 LIZ;
    public static final C1CN7 LIZIZ;
    public static final C1CN7 LIZJ;
    public static final C1CN7 LIZLLL;
    public static final C1CN7 LJ;
    public static final C1CN5 LJFF;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1CN7] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1CN7] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1CN7] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1CN7] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.1CN7] */
    static {
        final C1CNE c1cne = null;
        final boolean z = false;
        LIZ = new C1CN6(c1cne, z) { // from class: X.1CN7
            public final boolean LIZIZ;

            @Override // X.C1CN6
            public final boolean LIZ() {
                return this.LIZIZ;
            }

            {
                this.LIZIZ = z;
            }
        };
        final boolean z2 = true;
        LIZIZ = new C1CN6(c1cne, z2) { // from class: X.1CN7
            public final boolean LIZIZ;

            @Override // X.C1CN6
            public final boolean LIZ() {
                return this.LIZIZ;
            }

            {
                this.LIZIZ = z2;
            }
        };
        final C1CNC c1cnc = new C1CNE() { // from class: X.1CNC
            /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
            @Override // X.C1CNE
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final int LIZ(int r5, java.lang.CharSequence r6) {
                /*
                    r4 = this;
                    r3 = 2
                    r2 = 0
                    r0 = 2
                L3:
                    if (r2 >= r5) goto L21
                    if (r0 != r3) goto L21
                    char r0 = r6.charAt(r2)
                    byte r1 = java.lang.Character.getDirectionality(r0)
                    r0 = 1
                    if (r1 == 0) goto L1f
                    if (r1 == r0) goto L1d
                    if (r1 == r3) goto L1d
                    switch(r1) {
                        case 14: goto L1f;
                        case 15: goto L1f;
                        case 16: goto L1d;
                        case 17: goto L1d;
                        default: goto L19;
                    }
                L19:
                    r0 = 2
                L1a:
                    int r2 = r2 + 1
                    goto L3
                L1d:
                    r0 = 0
                    goto L1a
                L1f:
                    r0 = 1
                    goto L1a
                L21:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1CNC.LIZ(int, java.lang.CharSequence):int");
            }
        };
        LIZJ = new C1CN6(c1cnc, z) { // from class: X.1CN7
            public final boolean LIZIZ;

            @Override // X.C1CN6
            public final boolean LIZ() {
                return this.LIZIZ;
            }

            {
                this.LIZIZ = z;
            }
        };
        LIZLLL = new C1CN6(c1cnc, z2) { // from class: X.1CN7
            public final boolean LIZIZ;

            @Override // X.C1CN6
            public final boolean LIZ() {
                return this.LIZIZ;
            }

            {
                this.LIZIZ = z2;
            }
        };
        final C1CNB c1cnb = new C1CNE() { // from class: X.1CNB
            @Override // X.C1CNE
            public final int LIZ(int i, CharSequence charSequence) {
                boolean z3 = false;
                for (int i2 = 0; i2 < i; i2++) {
                    byte directionality = Character.getDirectionality(charSequence.charAt(i2));
                    if (directionality != 0) {
                        if (directionality == 1 || directionality == 2) {
                            return 0;
                        }
                    } else {
                        z3 = true;
                    }
                }
                if (z3) {
                    return 1;
                }
                return 2;
            }
        };
        LJ = new C1CN6(c1cnb, z) { // from class: X.1CN7
            public final boolean LIZIZ;

            @Override // X.C1CN6
            public final boolean LIZ() {
                return this.LIZIZ;
            }

            {
                this.LIZIZ = z;
            }
        };
        LJFF = C1CN5.LIZIZ;
    }
}
