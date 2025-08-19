package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.FileInputStream;

/* renamed from: X.1A2x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177281A2x {
    public FileInputStream LIZ;
    public long LIZIZ;
    public long LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPlayerInfo{inputStream=");
        sb.append(this.LIZ);
        sb.append(", offset=");
        sb.append(this.LIZIZ);
        sb.append(", size=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
