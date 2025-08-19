package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LT4, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LT4 extends C0LT6 {
    public final Throwable LIZ;
    public final boolean LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaLoadError(throwable: ");
        sb.append(this.LIZ);
        sb.append(", isLoadMore: ");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0LT4(Throwable throwable, boolean z) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.LIZ = throwable;
        this.LIZIZ = z;
    }
}
