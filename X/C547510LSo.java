package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LSo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547510LSo extends AbstractC547520LSp {
    public final String LIZIZ;
    public final int LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Clear { reason=");
        sb.append(this.LIZIZ);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C547510LSo(String reason, int i) {
        super(null);
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZIZ = reason;
        this.LIZJ = i;
    }
}
