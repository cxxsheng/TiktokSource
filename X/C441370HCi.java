package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0HCi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441370HCi {
    public long LIZ;
    public String LIZIZ;
    public long LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProcessStartDbInfo{id=");
        sb.append(this.LIZ);
        sb.append(", dataJson='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", endTime=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
