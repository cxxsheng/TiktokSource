package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Qjv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683000Qjv {
    public String LIZ;
    public String LIZIZ;
    public long LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("image path: ");
        sb.append(this.LIZ);
        sb.append("video path: ");
        sb.append(this.LIZIZ);
        sb.append("VideoPresentTimestampUS");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }
}
