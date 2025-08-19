package androidx.core.util;

import X.C0HKO;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes46.dex */
public class Pair<F, S> {
    public final F first;
    public final S second;

    public int hashCode() {
        int iHashCode;
        F f = this.first;
        int iHashCode2 = 0;
        if (f == null) {
            iHashCode = 0;
        } else {
            iHashCode = f.hashCode();
        }
        S s = this.second;
        if (s != null) {
            iHashCode2 = s.hashCode();
        }
        return iHashCode ^ iHashCode2;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Pair{");
        sb.append(this.first);
        sb.append(" ");
        sb.append(this.second);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        if (!C0HKO.LIZ(pair.first, this.first) || !C0HKO.LIZ(pair.second, this.second)) {
            return false;
        }
        return true;
    }

    public Pair(F f, S s) {
        this.first = f;
        this.second = s;
    }

    public static <A, B> Pair<A, B> create(A a, B b) {
        return new Pair<>(a, b);
    }
}
