package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T6W, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T6W extends AbstractC745490T6a {
    public final AbstractC745160T4t LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" Msg-BeforeCancel cause:");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0T6W(Object sourceTag, C0T5O happenTime, AbstractC745160T4t cause) {
        super(sourceTag, null, happenTime);
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.LIZLLL = cause;
    }
}
