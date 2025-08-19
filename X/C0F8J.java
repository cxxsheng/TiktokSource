package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0F8J, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F8J {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F8J)) {
            return false;
        }
        C0F8J c0f8j = (C0F8J) obj;
        return Float.compare(this.LIZ, c0f8j.LIZ) == 0 && Float.compare(this.LIZIZ, c0f8j.LIZIZ) == 0 && Float.compare(this.LIZJ, c0f8j.LIZJ) == 0 && Float.compare(this.LIZLLL, c0f8j.LIZLLL) == 0 && C0F8G.LIZ(this.LJ, c0f8j.LJ) && C0F8G.LIZ(this.LJFF, c0f8j.LJFF) && C0F8G.LIZ(this.LJI, c0f8j.LJI) && C0F8G.LIZ(this.LJII, c0f8j.LJII);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31;
        long j = this.LJ;
        int i = (iFloatToIntBits + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJFF;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJI;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJII;
        return i3 + ((int) (j4 ^ (j4 >>> 32)));
    }

    static {
        int i = C0F8G.LIZIZ;
        C0F8S.LIZ(0.0f, 0.0f, 0.0f, 0.0f, C0F8G.LIZ);
    }

    public final String toString() {
        long j = this.LJ;
        long j2 = this.LJFF;
        long j3 = this.LJI;
        long j4 = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C372580EcP.LIZ(this.LIZ));
        sb.append(", ");
        sb.append(C372580EcP.LIZ(this.LIZIZ));
        sb.append(", ");
        sb.append(C372580EcP.LIZ(this.LIZJ));
        sb.append(", ");
        sb.append(C372580EcP.LIZ(this.LIZLLL));
        String strRelease = StringBuilderCache.release(sb);
        if (C0F8G.LIZ(j, j2) && C0F8G.LIZ(j2, j3) && C0F8G.LIZ(j3, j4)) {
            if (C0F8G.LIZIZ(j) == C0F8G.LIZJ(j)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("RoundRect(rect=");
                sb2.append(strRelease);
                sb2.append(", radius=");
                sb2.append(C372580EcP.LIZ(C0F8G.LIZIZ(j)));
                sb2.append(')');
                return StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("RoundRect(rect=");
            sb3.append(strRelease);
            sb3.append(", x=");
            sb3.append(C372580EcP.LIZ(C0F8G.LIZIZ(j)));
            sb3.append(", y=");
            sb3.append(C372580EcP.LIZ(C0F8G.LIZJ(j)));
            sb3.append(')');
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("RoundRect(rect=");
        sb4.append(strRelease);
        sb4.append(", topLeft=");
        sb4.append((Object) C0F8G.LIZLLL(j));
        sb4.append(", topRight=");
        sb4.append((Object) C0F8G.LIZLLL(j2));
        sb4.append(", bottomRight=");
        sb4.append((Object) C0F8G.LIZLLL(j3));
        sb4.append(", bottomLeft=");
        sb4.append((Object) C0F8G.LIZLLL(j4));
        sb4.append(')');
        return StringBuilderCache.release(sb4);
    }

    public C0F8J(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = j3;
        this.LJII = j4;
    }
}
