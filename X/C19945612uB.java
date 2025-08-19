package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12uB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19945612uB {
    public final String LIZ;
    public final long LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19945612uB(String page, long j) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.LIZ = page;
        this.LIZIZ = j;
    }
}
