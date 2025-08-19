package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17OH, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17OH extends C17OM {
    public final C17OO LIZ;
    public final AbstractC1633080sUR<Long> LIZIZ;

    @Override // X.C17OM
    public final C17OO LIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Normal(");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C17OH(C17OO vote, AbstractC1633080sUR<Long> timer) {
        Intrinsics.checkNotNullParameter(vote, "vote");
        Intrinsics.checkNotNullParameter(timer, "timer");
        this.LIZ = vote;
        this.LIZIZ = timer;
    }
}
