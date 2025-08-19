package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Dkc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2268911Dkc<F, S> {
    public final F LIZ;
    public final S LIZIZ;

    public final int hashCode() {
        return this.LIZ.hashCode() ^ this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Pair{");
        sb.append(String.valueOf(this.LIZ));
        sb.append(" ");
        sb.append(String.valueOf(this.LIZIZ));
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2268911Dkc)) {
            return false;
        }
        C2268911Dkc c2268911Dkc = (C2268911Dkc) obj;
        F f = c2268911Dkc.LIZ;
        F f2 = this.LIZ;
        if (f != f2 && (f == null || !f.equals(f2))) {
            return false;
        }
        S s = c2268911Dkc.LIZIZ;
        S s2 = this.LIZIZ;
        if (s != s2 && (s == null || !s.equals(s2))) {
            return false;
        }
        return true;
    }

    public C2268911Dkc(F f, S s) {
        this.LIZ = f;
        this.LIZIZ = s;
    }
}
