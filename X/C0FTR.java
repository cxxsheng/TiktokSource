package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0FTR, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FTR {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final int hashCode() {
        return (((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InsetsValues(left=");
        sb.append(this.LIZ);
        sb.append(", top=");
        sb.append(this.LIZIZ);
        sb.append(", right=");
        sb.append(this.LIZJ);
        sb.append(", bottom=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FTR)) {
            return false;
        }
        C0FTR c0ftr = (C0FTR) obj;
        if (this.LIZ == c0ftr.LIZ && this.LIZIZ == c0ftr.LIZIZ && this.LIZJ == c0ftr.LIZJ && this.LIZLLL == c0ftr.LIZLLL) {
            return true;
        }
        return false;
    }

    public C0FTR(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
