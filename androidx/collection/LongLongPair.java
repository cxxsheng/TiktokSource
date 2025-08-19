package androidx.collection;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public final class LongLongPair {
    public final long first;
    public final long second;

    public final long getFirst() {
        return this.first;
    }

    public final long getSecond() {
        return this.second;
    }

    public final long component1() {
        return getFirst();
    }

    public final long component2() {
        return getSecond();
    }

    public int hashCode() {
        long j = this.first;
        int i = (int) (j ^ (j >>> 32));
        long j2 = this.second;
        return i ^ ((int) ((j2 >>> 32) ^ j2));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(this.first);
        sb.append(", ");
        sb.append(this.second);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LongLongPair)) {
            return false;
        }
        LongLongPair longLongPair = (LongLongPair) obj;
        if (longLongPair.first != this.first || longLongPair.second != this.second) {
            return false;
        }
        return true;
    }

    public LongLongPair(long j, long j2) {
        this.first = j;
        this.second = j2;
    }
}
