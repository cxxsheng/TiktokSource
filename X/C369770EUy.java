package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0EUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C369770EUy implements C0ESX {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;

    public final int hashCode() {
        return (((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C369770EUy)) {
            return false;
        }
        C369770EUy c369770EUy = (C369770EUy) obj;
        if (this.LIZ != c369770EUy.LIZ || this.LIZIZ != c369770EUy.LIZIZ || this.LIZJ != c369770EUy.LIZJ || this.LIZLLL != c369770EUy.LIZLLL) {
            return false;
        }
        return true;
    }

    @Override // X.C0ESX
    public final float LIZ(float f) {
        float f2 = 0.0f;
        if (f > 0.0f) {
            float f3 = 1.0f;
            if (f < 1.0f) {
                while (true) {
                    float f4 = (f2 + f3) / 2;
                    float f5 = 3;
                    float f6 = 1 - f4;
                    float f7 = f4 * f4 * f4;
                    float f8 = (this.LIZ * f5 * f6 * f6 * f4) + (this.LIZJ * f5 * f6 * f4 * f4) + f7;
                    if (Math.abs(f - f8) < 0.001f) {
                        return (this.LIZIZ * f5 * f6 * f6 * f4) + (f5 * this.LIZLLL * f6 * f4 * f4) + f7;
                    }
                    if (f8 < f) {
                        f2 = f4;
                    } else {
                        f3 = f4;
                    }
                }
            }
        }
        return f;
    }

    public C369770EUy(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        if (!Float.isNaN(f) && !Float.isNaN(f2) && !Float.isNaN(f3) && !Float.isNaN(f4)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: ");
        sb.append(f);
        sb.append(", ");
        sb.append(f2);
        sb.append(", ");
        sb.append(f3);
        sb.append(", ");
        sb.append(f4);
        sb.append('.');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
