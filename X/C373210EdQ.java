package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0EdQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373210EdQ extends AbstractC386260EyT {
    public float LIZ;
    public final int LIZIZ = 1;

    @Override // X.AbstractC386260EyT
    public final void LIZLLL() {
        this.LIZ = 0.0f;
    }

    @Override // X.AbstractC386260EyT
    public final int LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC386260EyT
    public final AbstractC386260EyT LIZJ() {
        return new C373210EdQ(0.0f);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.LIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimationVector1D: value = ");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC386260EyT
    public final float LIZ(int i) {
        if (i == 0) {
            return this.LIZ;
        }
        return 0.0f;
    }

    public C373210EdQ(float f) {
        this.LIZ = f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C373210EdQ) || ((C373210EdQ) obj).LIZ != this.LIZ) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC386260EyT
    public final void LJ(float f, int i) {
        if (i == 0) {
            this.LIZ = f;
        }
    }
}
