package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17OI, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17OI extends C17OM {
    public final C17OO LIZ;

    @Override // X.C17OM
    public final C17OO LIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CountDown(");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C17OI(C17OO vote) {
        Intrinsics.checkNotNullParameter(vote, "vote");
        this.LIZ = vote;
    }
}
