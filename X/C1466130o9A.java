package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o9A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466130o9A extends C1466180o9F {
    public final String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{roomId:");
        sb.append(this.LIZIZ);
        sb.append(", appId:");
        sb.append(this.LIZ);
        sb.append(", connId:");
        sb.append(this.LIZJ);
        sb.append(", data:");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1466130o9A(long j, String appId, long j2, String data) {
        super(appId, j, j2);
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZLLL = data;
    }
}
