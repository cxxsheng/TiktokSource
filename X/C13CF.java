package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.13CF, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13CF implements Comparable<C13CF> {
    public double a;
    public double b;
    public long c;
    public long d;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpeedRecord{mSpeed=");
        sb.append(this.a);
        sb.append(", mWeight=");
        sb.append(this.b);
        sb.append(", mCostTime=");
        sb.append(this.c);
        sb.append(", currentTime=");
        sb.append(this.d);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C13CF c13cf) {
        double d = this.a;
        double d2 = c13cf.a;
        if (d == d2) {
            return 0;
        }
        if (d < d2) {
            return -1;
        }
        return 1;
    }

    public C13CF(double d, double d2, long j, long j2) {
        this.a = d;
        this.b = d2;
        this.c = j;
        this.d = j2;
        if (d >= 0.0d && d2 >= 0.0d) {
        } else {
            throw new IllegalArgumentException(toString());
        }
    }
}
