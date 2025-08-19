package X;

import androidx.core.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1CFF, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CFF<T> {
    public T LIZ;
    public T LIZIZ;

    public final int hashCode() {
        int iHashCode;
        T t2 = this.LIZ;
        int iHashCode2 = 0;
        if (t2 == null) {
            iHashCode = 0;
        } else {
            iHashCode = t2.hashCode();
        }
        T t3 = this.LIZIZ;
        if (t3 != null) {
            iHashCode2 = t3.hashCode();
        }
        return iHashCode ^ iHashCode2;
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
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        F f = pair.first;
        Object obj2 = this.LIZ;
        if (f != obj2 && (f == 0 || !f.equals(obj2))) {
            return false;
        }
        S s = pair.second;
        Object obj3 = this.LIZIZ;
        if (s != obj3 && (s == 0 || !s.equals(obj3))) {
            return false;
        }
        return true;
    }
}
