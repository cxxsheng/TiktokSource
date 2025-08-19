package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Eyp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386480Eyp extends AbstractC386260EyT {
    public float LIZ;
    public float LIZIZ;
    public float LIZJ;
    public final int LIZLLL = 3;

    @Override // X.AbstractC386260EyT
    public final int LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC386260EyT
    public final AbstractC386260EyT LIZJ() {
        return new C386480Eyp(0.0f, 0.0f, 0.0f);
    }

    @Override // X.AbstractC386260EyT
    public final void LIZLLL() {
        this.LIZ = 0.0f;
        this.LIZIZ = 0.0f;
        this.LIZJ = 0.0f;
    }

    public final int hashCode() {
        return (((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimationVector3D: v1 = ");
        sb.append(this.LIZ);
        sb.append(", v2 = ");
        sb.append(this.LIZIZ);
        sb.append(", v3 = ");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC386260EyT
    public final float LIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return 0.0f;
                }
                return this.LIZJ;
            }
            return this.LIZIZ;
        }
        return this.LIZ;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C386480Eyp)) {
            return false;
        }
        C386480Eyp c386480Eyp = (C386480Eyp) obj;
        if (c386480Eyp.LIZ != this.LIZ || c386480Eyp.LIZIZ != this.LIZIZ || c386480Eyp.LIZJ != this.LIZJ) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC386260EyT
    public final void LJ(float f, int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.LIZJ = f;
                    return;
                }
                return;
            }
            this.LIZIZ = f;
            return;
        }
        this.LIZ = f;
    }

    public C386480Eyp(float f, float f2, float f3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
    }
}
