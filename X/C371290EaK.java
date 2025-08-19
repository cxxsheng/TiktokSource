package X;

/* renamed from: X.0EaK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C371290EaK {
    public static final /* synthetic */ C371290EaK LIZ = new C371290EaK();
    public static final C386310EyY LIZIZ = C386030Ey6.LIZIZ(0.0f, 0.0f, null, 7);
    public static final C371280EaJ LIZJ = new InterfaceC371300EaL() { // from class: X.0EaJ
        public final InterfaceC386000Ey3<Float> LIZIZ = C371290EaK.LIZIZ;

        @Override // X.InterfaceC371300EaL
        public final InterfaceC386000Ey3<Float> LIZ() {
            return this.LIZIZ;
        }

        @Override // X.InterfaceC371300EaL
        public final float LIZIZ(float f, float f2, float f3) {
            float f4 = f2 + f;
            if ((f >= 0.0f && f4 <= f3) || (f < 0.0f && f4 > f3)) {
                return 0.0f;
            }
            float f5 = f4 - f3;
            if (Math.abs(f) < Math.abs(f5)) {
                return f;
            }
            return f5;
        }
    };
}
