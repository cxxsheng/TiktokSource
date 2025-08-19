package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1GOJ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GOJ {
    public int LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append("{ location = ");
        sb.append(this.LIZ);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public C1GOJ(int i) {
        this.LIZ = i;
    }
}
