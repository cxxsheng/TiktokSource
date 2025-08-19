package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0HKV, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HKV implements Comparable<C0HKV> {
    public final String a;
    public final long b;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnrEntry{stack='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(" stackCost=");
        sb.append(this.b);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C0HKV c0hkv) {
        long j = this.b;
        long j2 = c0hkv.b;
        if (j > j2) {
            return -1;
        }
        if (j < j2) {
            return 1;
        }
        return 0;
    }

    public C0HKV(String str, long j) {
        this.a = str;
        this.b = j;
    }
}
