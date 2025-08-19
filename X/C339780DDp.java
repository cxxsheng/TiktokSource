package X;

import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339780DDp {
    public final transient ProductFeedViewModel LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C339780DDp) && Intrinsics.areEqual(this.LIZ, ((C339780DDp) obj).LIZ);
    }

    public final int hashCode() {
        ProductFeedViewModel productFeedViewModel = this.LIZ;
        if (productFeedViewModel == null) {
            return 0;
        }
        return productFeedViewModel.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FindMoreSimilarProductVO(viewModel=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C339780DDp() {
        this(null);
    }

    public C339780DDp(ProductFeedViewModel productFeedViewModel) {
        this.LIZ = productFeedViewModel;
    }
}
