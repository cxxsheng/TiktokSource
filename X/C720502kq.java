package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.02kq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C720502kq {
    public final boolean LIZ;
    public final Object LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExpressionResult(success=");
        sb.append(this.LIZ);
        sb.append(", result=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C720502kq(boolean z, Object obj) {
        this.LIZ = z;
        this.LIZIZ = obj;
    }
}
