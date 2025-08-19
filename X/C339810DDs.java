package X;

import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339810DDs {
    public final transient ProductFeedViewModel LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C339810DDs) && Intrinsics.areEqual(this.LIZ, ((C339810DDs) obj).LIZ);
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
        sb.append("InflowPhotoSearch(viewModel=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C339810DDs() {
        this(null);
    }

    public C339810DDs(ProductFeedViewModel productFeedViewModel) {
        this.LIZ = productFeedViewModel;
    }
}
