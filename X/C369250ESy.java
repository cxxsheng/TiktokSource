package X;

import io.github.alexzhirkevich.compottie.internal.animation.BezierInterpolation;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0ESy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C369250ESy<T> implements InterfaceC370470EXq<T> {
    public final T LIZ;
    public final T LIZIZ;
    public final float LIZJ;
    public final boolean LIZLLL;
    public final C0ESX LJ;
    public final C0ESX LJFF;

    @Override // X.InterfaceC370470EXq
    public final T getEnd() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC370470EXq
    public final T getStart() {
        return this.LIZ;
    }

    @Override // X.InterfaceC370470EXq
    public final float getTime() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC370470EXq
    public final T LIZ() {
        if (this.LIZLLL) {
            return this.LIZ;
        }
        return this.LIZIZ;
    }

    public C369250ESy(T t2, T t3, float f, boolean z, BezierInterpolation bezierInterpolation, BezierInterpolation bezierInterpolation2) {
        C0ESX c0esx;
        this.LIZ = t2;
        this.LIZIZ = t3;
        this.LIZJ = f;
        this.LIZLLL = z;
        if (!z && bezierInterpolation != null && bezierInterpolation2 != null && (!bezierInterpolation.LIZ.isEmpty()) && (!bezierInterpolation.LIZIZ.isEmpty()) && (!bezierInterpolation2.LIZ.isEmpty()) && (!bezierInterpolation2.LIZIZ.isEmpty())) {
            final float fCoerceIn = RangesKt___RangesKt.coerceIn(bezierInterpolation2.LIZ.get(0).floatValue(), -1.0f, 1.0f);
            final float fCoerceIn2 = RangesKt___RangesKt.coerceIn(bezierInterpolation2.LIZIZ.get(0).floatValue(), -100.0f, 100.0f);
            final float fCoerceIn3 = RangesKt___RangesKt.coerceIn(bezierInterpolation.LIZ.get(0).floatValue(), -1.0f, 1.0f);
            final float fCoerceIn4 = RangesKt___RangesKt.coerceIn(bezierInterpolation.LIZIZ.get(0).floatValue(), -100.0f, 100.0f);
            c0esx = new C0ESX(fCoerceIn, fCoerceIn2, fCoerceIn3, fCoerceIn4) { // from class: X.0ET2
                public final float LIZ;
                public final float LIZIZ;
                public final float LIZJ;
                public final float LIZLLL;
                public final boolean LJ;

                @Override // X.C0ESX
                public final float LIZ(float f2) {
                    if (this.LJ) {
                        return f2;
                    }
                    float f3 = 0.0f;
                    if (f2 > 0.0f) {
                        float f4 = 1.0f;
                        if (f2 < 1.0f) {
                            while (true) {
                                float f5 = (f3 + f4) / 2;
                                float f6 = 3;
                                float f7 = 1 - f5;
                                float f8 = f5 * f5 * f5;
                                float f9 = (this.LIZ * f6 * f7 * f7 * f5) + (this.LIZJ * f6 * f7 * f5 * f5) + f8;
                                if (Math.abs(f2 - f9) < 1.0E-4f) {
                                    return (this.LIZIZ * f6 * f7 * f7 * f5) + (f6 * this.LIZLLL * f7 * f5 * f5) + f8;
                                }
                                if (f9 < f2) {
                                    f3 = f5;
                                } else {
                                    f4 = f5;
                                }
                            }
                        }
                    }
                    return f2;
                }

                {
                    boolean z2;
                    this.LIZ = fCoerceIn;
                    this.LIZIZ = fCoerceIn2;
                    this.LIZJ = fCoerceIn3;
                    this.LIZLLL = fCoerceIn4;
                    if (Math.abs(fCoerceIn - fCoerceIn2) < 1.0E-4f && Math.abs(fCoerceIn3 - fCoerceIn4) < 1.0E-4f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.LJ = z2;
                }
            };
        } else {
            c0esx = C370850EZc.LIZIZ;
        }
        this.LJ = c0esx;
        if (!z && bezierInterpolation != null && bezierInterpolation2 != null) {
            if (bezierInterpolation.LIZ.size() >= 2 && bezierInterpolation.LIZIZ.size() >= 2 && bezierInterpolation2.LIZ.size() >= 2 && bezierInterpolation2.LIZIZ.size() != 2) {
                final float fCoerceIn5 = RangesKt___RangesKt.coerceIn(bezierInterpolation2.LIZ.get(1).floatValue(), -1.0f, 1.0f);
                final float fCoerceIn6 = RangesKt___RangesKt.coerceIn(bezierInterpolation2.LIZIZ.get(1).floatValue(), -100.0f, 100.0f);
                final float fCoerceIn7 = RangesKt___RangesKt.coerceIn(bezierInterpolation.LIZ.get(1).floatValue(), -1.0f, 1.0f);
                final float fCoerceIn8 = RangesKt___RangesKt.coerceIn(bezierInterpolation.LIZIZ.get(1).floatValue(), -100.0f, 100.0f);
                c0esx = new C0ESX(fCoerceIn5, fCoerceIn6, fCoerceIn7, fCoerceIn8) { // from class: X.0ET2
                    public final float LIZ;
                    public final float LIZIZ;
                    public final float LIZJ;
                    public final float LIZLLL;
                    public final boolean LJ;

                    @Override // X.C0ESX
                    public final float LIZ(float f2) {
                        if (this.LJ) {
                            return f2;
                        }
                        float f3 = 0.0f;
                        if (f2 > 0.0f) {
                            float f4 = 1.0f;
                            if (f2 < 1.0f) {
                                while (true) {
                                    float f5 = (f3 + f4) / 2;
                                    float f6 = 3;
                                    float f7 = 1 - f5;
                                    float f8 = f5 * f5 * f5;
                                    float f9 = (this.LIZ * f6 * f7 * f7 * f5) + (this.LIZJ * f6 * f7 * f5 * f5) + f8;
                                    if (Math.abs(f2 - f9) < 1.0E-4f) {
                                        return (this.LIZIZ * f6 * f7 * f7 * f5) + (f6 * this.LIZLLL * f7 * f5 * f5) + f8;
                                    }
                                    if (f9 < f2) {
                                        f3 = f5;
                                    } else {
                                        f4 = f5;
                                    }
                                }
                            }
                        }
                        return f2;
                    }

                    {
                        boolean z2;
                        this.LIZ = fCoerceIn5;
                        this.LIZIZ = fCoerceIn6;
                        this.LIZJ = fCoerceIn7;
                        this.LIZLLL = fCoerceIn8;
                        if (Math.abs(fCoerceIn5 - fCoerceIn6) < 1.0E-4f && Math.abs(fCoerceIn7 - fCoerceIn8) < 1.0E-4f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.LJ = z2;
                    }
                };
            }
        } else {
            c0esx = C370850EZc.LIZIZ;
        }
        this.LJFF = c0esx;
    }
}
