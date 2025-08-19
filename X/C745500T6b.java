package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T6b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745500T6b extends AbstractC745520T6d {
    public final Object LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" Custom info:");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C745500T6b(Object sourceTag, C0T5O happenTime, Object info) {
        super(sourceTag, happenTime);
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        this.LIZJ = info;
    }
}
