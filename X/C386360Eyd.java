package X;

/* renamed from: X.0Eyd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386360Eyd implements InterfaceC386320EyZ {
    public final float LIZ;
    public final C386370Eye LIZIZ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C386360Eyd() {
        float f = 0.0f;
        this(f, f, 7);
    }

    @Override // X.InterfaceC386320EyZ
    public final float LIZJ(float f, float f2, float f3) {
        return 0.0f;
    }

    @Override // X.InterfaceC386000Ey3
    public final InterfaceC386100EyD LIZ(InterfaceC386270EyU interfaceC386270EyU) {
        return new C386290EyW(this);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C386360Eyd(float f, float f2, int i) {
        float f3;
        f = (i & 1) != 0 ? 1.0f : f;
        f2 = (i & 2) != 0 ? 1500.0f : f2;
        if ((i & 4) != 0) {
            f3 = 0.01f;
        } else {
            f3 = 0.0f;
        }
        this(f, f2, f3);
    }

    public C386360Eyd(float f, float f2, float f3) {
        this.LIZ = f3;
        C386370Eye c386370Eye = new C386370Eye();
        if (f >= 0.0f) {
            c386370Eye.LJI = f;
            c386370Eye.LIZJ = false;
            double d = c386370Eye.LIZIZ;
            if (((float) (d * d)) > 0.0f) {
                c386370Eye.LIZIZ = Math.sqrt(f2);
                c386370Eye.LIZJ = false;
                this.LIZIZ = c386370Eye;
                return;
            }
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        throw new IllegalArgumentException("Damping ratio must be non-negative");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0184 A[EDGE_INSN: B:90:0x0184->B:49:0x0184 BREAK  A[LOOP:2: B:77:0x0211->B:91:?], SYNTHETIC] */
    @Override // X.InterfaceC386320EyZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LIZLLL(float r30, float r31, float r32) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C386360Eyd.LIZLLL(float, float, float):long");
    }

    @Override // X.InterfaceC386320EyZ
    public final float LIZIZ(float f, float f2, float f3, long j) {
        C386370Eye c386370Eye = this.LIZIZ;
        c386370Eye.LIZ = f2;
        return Float.intBitsToFloat((int) (c386370Eye.LIZ(f, f3, j / 1000000) & 4294967295L));
    }

    @Override // X.InterfaceC386320EyZ
    public final float LJ(float f, float f2, float f3, long j) {
        C386370Eye c386370Eye = this.LIZIZ;
        c386370Eye.LIZ = f2;
        return Float.intBitsToFloat((int) (c386370Eye.LIZ(f, f3, j / 1000000) >> 32));
    }
}
