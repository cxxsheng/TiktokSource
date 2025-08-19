package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.17dD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21114417dD {
    public final int LIZ;
    public final int LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{ type: ");
        sb.append(getClass());
        sb.append(", index: ");
        sb.append(this.LIZ);
        sb.append(", count: ");
        sb.append(this.LIZIZ);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public AbstractC21114417dD(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
