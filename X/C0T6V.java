package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T6V, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T6V extends AbstractC745490T6a {
    public final Object LIZLLL;
    public final boolean LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" Success result:");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0T6V(Object sourceTag, Object obj, boolean z, C0T5O happenTime) {
        super(sourceTag, obj, happenTime);
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        this.LIZLLL = obj;
        this.LJ = z;
    }
}
