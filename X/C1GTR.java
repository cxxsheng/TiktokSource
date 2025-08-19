package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1GTR, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GTR {
    public short LIZ = -1;
    public String LIZIZ = "";
    public String LIZJ = "";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiWatermarkBackgroundInfo(backgroundType=");
        sb.append((int) this.LIZ);
        sb.append(", bgColor=");
        sb.append(this.LIZIZ);
        sb.append(", backgroundPath=");
        sb.append(this.LIZJ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }
}
