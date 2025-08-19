package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0yun, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880060yun {
    public Long LIZ;
    public String LIZIZ;
    public C731170SfQ LIZJ;
    public String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtractFrameResult(timeStamp=");
        sb.append(this.LIZ);
        sb.append(", frameFile=");
        sb.append(this.LIZIZ);
        sb.append(", recommendFrameItem=");
        sb.append(this.LIZJ);
        sb.append(", originalFile=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
