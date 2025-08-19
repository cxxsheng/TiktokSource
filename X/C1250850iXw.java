package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250850iXw {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("method:");
        sb.append(this.LIZ);
        sb.append(" cost:");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C1250850iXw(String method, String stackTraceStr, long j) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(stackTraceStr, "stackTraceStr");
        this.LIZ = method;
        this.LIZIZ = stackTraceStr;
        this.LIZJ = j;
    }
}
