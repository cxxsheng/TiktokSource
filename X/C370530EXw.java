package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0EXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370530EXw {
    public static final C370530EXw LJ = new C370530EXw(0.0f, 0.0f, 0.0f, 0.0f);
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C370530EXw)) {
            return false;
        }
        C370530EXw c370530EXw = (C370530EXw) obj;
        return Float.compare(this.LIZ, c370530EXw.LIZ) == 0 && Float.compare(this.LIZIZ, c370530EXw.LIZIZ) == 0 && Float.compare(this.LIZJ, c370530EXw.LIZJ) == 0 && Float.compare(this.LIZLLL, c370530EXw.LIZLLL) == 0;
    }

    public final int hashCode() {
        return (((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL);
    }

    public final long LIZ() {
        float f = this.LIZ;
        float f2 = f + ((this.LIZJ - f) / 2.0f);
        float f3 = this.LIZIZ;
        return C0EX3.LIZ(f2, f3 + ((this.LIZLLL - f3) / 2.0f));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rect.fromLTRB(");
        sb.append(C372580EcP.LIZ(this.LIZ));
        sb.append(", ");
        sb.append(C372580EcP.LIZ(this.LIZIZ));
        sb.append(", ");
        sb.append(C372580EcP.LIZ(this.LIZJ));
        sb.append(", ");
        sb.append(C372580EcP.LIZ(this.LIZLLL));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C370530EXw LIZIZ(C370530EXw c370530EXw) {
        return new C370530EXw(Math.max(this.LIZ, c370530EXw.LIZ), Math.max(this.LIZIZ, c370530EXw.LIZIZ), Math.min(this.LIZJ, c370530EXw.LIZJ), Math.min(this.LIZLLL, c370530EXw.LIZLLL));
    }

    public final C370530EXw LIZLLL(long j) {
        return new C370530EXw(this.LIZ + C0EYM.LIZLLL(j), this.LIZIZ + C0EYM.LJ(j), this.LIZJ + C0EYM.LIZLLL(j), this.LIZLLL + C0EYM.LJ(j));
    }

    public final C370530EXw LIZJ(float f, float f2) {
        return new C370530EXw(this.LIZ + f, this.LIZIZ + f2, this.LIZJ + f, this.LIZLLL + f2);
    }

    public C370530EXw(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
    }
}
