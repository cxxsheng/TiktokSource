package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Ast, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280880Ast extends AbstractC280870Ass {
    public final int LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Loading(progress=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C280880Ast(int i) {
        this.LIZ = i;
    }
}
