package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Zlx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913580Zlx {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimingStats(native image dur=");
        sb.append(this.LIZ);
        sb.append(", task wait dur=");
        sb.append(this.LIZIZ);
        sb.append(", inference dur=");
        sb.append(this.LIZJ);
        sb.append(", overall dur=");
        sb.append(this.LIZ + this.LIZIZ + this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
