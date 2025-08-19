package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T6Y, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T6Y extends AbstractC745490T6a {
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" Msg-AfterCancel info:");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0T6Y(Object sourceTag, C0T5O happenTime, Object obj) {
        super(sourceTag, obj, happenTime);
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
    }
}
