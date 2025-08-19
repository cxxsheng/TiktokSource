package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nlT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451440nlT {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TraceEvent(step='");
        sb.append(this.LIZ);
        sb.append("', code=");
        sb.append(this.LIZIZ);
        sb.append(", msg='");
        sb.append(this.LIZJ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C1451440nlT(String step, int i, String msg) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = step;
        this.LIZIZ = i;
        this.LIZJ = msg;
    }
}
