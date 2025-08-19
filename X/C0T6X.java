package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T6X, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T6X extends AbstractC745490T6a {
    public final C0T42 LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" Msg-BeforeStart info:");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0T6X(Object sourceTag, C0T42 args, C0T5O happenTime) {
        super(sourceTag, null, happenTime);
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        this.LIZLLL = args;
    }
}
