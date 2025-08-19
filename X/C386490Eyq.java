package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Eyq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386490Eyq extends AbstractC386260EyT {
    public float LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public final int LJ = 4;

    @Override // X.AbstractC386260EyT
    public final int LIZIZ() {
        return this.LJ;
    }

    @Override // X.AbstractC386260EyT
    public final AbstractC386260EyT LIZJ() {
        return new C386490Eyq(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // X.AbstractC386260EyT
    public final void LIZLLL() {
        this.LIZ = 0.0f;
        this.LIZIZ = 0.0f;
        this.LIZJ = 0.0f;
        this.LIZLLL = 0.0f;
    }

    public final int hashCode() {
        return (((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimationVector4D: v1 = ");
        sb.append(this.LIZ);
        sb.append(", v2 = ");
        sb.append(this.LIZIZ);
        sb.append(", v3 = ");
        sb.append(this.LIZJ);
        sb.append(", v4 = ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC386260EyT
    public final float LIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return 0.0f;
                    }
                    return this.LIZLLL;
                }
                return this.LIZJ;
            }
            return this.LIZIZ;
        }
        return this.LIZ;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C386490Eyq)) {
            return false;
        }
        C386490Eyq c386490Eyq = (C386490Eyq) obj;
        if (c386490Eyq.LIZ != this.LIZ || c386490Eyq.LIZIZ != this.LIZIZ || c386490Eyq.LIZJ != this.LIZJ || c386490Eyq.LIZLLL != this.LIZLLL) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC386260EyT
    public final void LJ(float f, int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.LIZLLL = f;
                        return;
                    }
                    return;
                }
                this.LIZJ = f;
                return;
            }
            this.LIZIZ = f;
            return;
        }
        this.LIZ = f;
    }

    public C386490Eyq(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
    }
}
