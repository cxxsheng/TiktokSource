package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cb5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022160cb5 extends AbstractC1022130cb2 {
    /* JADX WARN: Illegal instructions before constructor call */
    public C1022160cb5(String detailReason) {
        Intrinsics.checkNotNullParameter(detailReason, "detailReason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unspecific_reason_");
        sb.append(detailReason);
        super(StringBuilderCache.release(sb));
    }
}
