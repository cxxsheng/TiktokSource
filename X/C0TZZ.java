package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0TZZ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TZZ {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TZZ)) {
            return false;
        }
        C0TZZ c0tzz = (C0TZZ) obj;
        return this.LIZ == c0tzz.LIZ && this.LIZIZ == c0tzz.LIZIZ;
    }

    public final int hashCode() {
        return (this.LIZ * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("range=[");
        sb.append(this.LIZ);
        sb.append(',');
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0TZZ(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i2 - i;
        if (i >= 0 && i <= i2) {
            return;
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }
}
