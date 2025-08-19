package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Eyr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386500Eyr extends AbstractC386260EyT {
    public float LIZ;
    public float LIZIZ;
    public final int LIZJ = 2;

    @Override // X.AbstractC386260EyT
    public final int LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC386260EyT
    public final AbstractC386260EyT LIZJ() {
        return new C386500Eyr(0.0f, 0.0f);
    }

    @Override // X.AbstractC386260EyT
    public final void LIZLLL() {
        this.LIZ = 0.0f;
        this.LIZIZ = 0.0f;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimationVector2D: v1 = ");
        sb.append(this.LIZ);
        sb.append(", v2 = ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC386260EyT
    public final float LIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                return 0.0f;
            }
            return this.LIZIZ;
        }
        return this.LIZ;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C386500Eyr)) {
            return false;
        }
        C386500Eyr c386500Eyr = (C386500Eyr) obj;
        if (c386500Eyr.LIZ != this.LIZ || c386500Eyr.LIZIZ != this.LIZIZ) {
            return false;
        }
        return true;
    }

    public C386500Eyr(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }

    @Override // X.AbstractC386260EyT
    public final void LJ(float f, int i) {
        if (i != 0) {
            if (i == 1) {
                this.LIZIZ = f;
                return;
            }
            return;
        }
        this.LIZ = f;
    }
}
