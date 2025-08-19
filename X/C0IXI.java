package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IXI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IXI {
    public final int LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C0IXI(int i, String msg, long j) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = i;
        this.LIZIZ = msg;
        this.LIZJ = j;
    }
}
