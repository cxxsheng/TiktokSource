package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Bqd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221681Bqd {
    public final Class<?> LIZ;
    public long LIZIZ;
    public long LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClassHistogramElement[class=");
        sb.append(this.LIZ.getCanonicalName());
        sb.append(", instances=");
        sb.append(this.LIZIZ);
        sb.append(", bytes=");
        sb.append(this.LIZJ);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public C2221681Bqd(Class<?> cls) {
        this.LIZ = cls;
    }
}
