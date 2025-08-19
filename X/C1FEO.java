package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FEO, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FEO extends C1FKK {
    /* JADX WARN: Illegal instructions before constructor call */
    public C1FEO(String detailReason) {
        Intrinsics.checkNotNullParameter(detailReason, "detailReason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unspecific_reason_");
        sb.append(detailReason);
        super(StringBuilderCache.release(sb), null);
    }
}
