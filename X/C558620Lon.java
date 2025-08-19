package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Lon, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C558620Lon {
    public Integer LIZ;
    public Long LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorStage=");
        sb.append(this.LIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZIZ);
        sb.append(", source=");
        sb.append(this.LIZLLL);
        sb.append(", errorMsg=");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }
}
