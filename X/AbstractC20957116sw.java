package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.16sw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC20957116sw {
    public final int LIZ;
    public final String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append("(eventType=");
        sb.append(this.LIZ);
        sb.append(", name='");
        sb.append(this.LIZIZ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public AbstractC20957116sw(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
