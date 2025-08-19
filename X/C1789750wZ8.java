package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wZ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1789750wZ8 {
    public String LIZ;
    public String LIZIZ;
    public long LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePhoto{imagePath='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", videoPath='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", photoTimeStamp=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
