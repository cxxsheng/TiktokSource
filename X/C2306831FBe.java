package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FBe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2306831FBe extends AbstractC2306811FBc {
    /* JADX WARN: Illegal instructions before constructor call */
    public C2306831FBe(String detailReason) {
        Intrinsics.checkNotNullParameter(detailReason, "detailReason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unspecific_reason_");
        sb.append(detailReason);
        super(StringBuilderCache.release(sb));
    }
}
