package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Rkk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708990Rkk {
    public int LIZ = -1;
    public int LIZIZ = -1;
    public float LIZJ = -1.0f;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[最大下载任务数:");
        sb.append(this.LIZ);
        sb.append("][最大预加载任务数:");
        sb.append(this.LIZIZ);
        sb.append("][预加载限制因子: ");
        sb.append(this.LIZJ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }
}
