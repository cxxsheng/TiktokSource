package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Bgv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215661Bgv {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2215661Bgv)) {
            return false;
        }
        C2215661Bgv c2215661Bgv = (C2215661Bgv) obj;
        return this.LIZIZ == c2215661Bgv.LIZIZ && this.LIZJ == c2215661Bgv.LIZJ && this.LIZLLL == c2215661Bgv.LIZLLL && this.LJ == c2215661Bgv.LJ;
    }

    public final int hashCode() {
        return (((((this.LIZIZ * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(this.LIZIZ);
        sb.append(',');
        sb.append(this.LIZJ);
        sb.append(',');
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2215661Bgv(int i, int i2, int i3, int i4) {
        boolean z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        if (i >= 0 && i2 >= 0 && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        this.LIZ = z;
    }
}
