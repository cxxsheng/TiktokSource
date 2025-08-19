package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.SearchDataCenter;
import com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment;
import com.bytedance.android.shopping.feed.view.CouponView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DFd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340180DFd {
    public final AnchorV3Param LIZ;
    public final FrameLayout LIZIZ;
    public final Context LIZJ;
    public final SearchDataCenter LIZLLL;
    public final CouponView LJ;
    public final ProductFeedContentFragment LJFF;
    public final View LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C340180DFd)) {
            return false;
        }
        C340180DFd c340180DFd = (C340180DFd) obj;
        return Intrinsics.areEqual(this.LIZ, c340180DFd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c340180DFd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c340180DFd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c340180DFd.LIZLLL) && Intrinsics.areEqual(this.LJ, c340180DFd.LJ) && Intrinsics.areEqual(this.LJFF, c340180DFd.LJFF) && Intrinsics.areEqual(this.LJI, c340180DFd.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Context context = this.LIZJ;
        int iHashCode2 = (iHashCode + (context == null ? 0 : context.hashCode())) * 31;
        SearchDataCenter searchDataCenter = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (searchDataCenter == null ? 0 : searchDataCenter.hashCode())) * 31;
        CouponView couponView = this.LJ;
        int iHashCode4 = (iHashCode3 + (couponView == null ? 0 : couponView.hashCode())) * 31;
        ProductFeedContentFragment productFeedContentFragment = this.LJFF;
        int iHashCode5 = (iHashCode4 + (productFeedContentFragment == null ? 0 : productFeedContentFragment.hashCode())) * 31;
        View view = this.LJI;
        return iHashCode5 + (view != null ? view.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopBarData(anchorV3Param=");
        sb.append(this.LIZ);
        sb.append(", container=");
        sb.append(this.LIZIZ);
        sb.append(", context=");
        sb.append(this.LIZJ);
        sb.append(", searchDataCenter=");
        sb.append(this.LIZLLL);
        sb.append(", bottomCouponView=");
        sb.append(this.LJ);
        sb.append(", contentFragment=");
        sb.append(this.LJFF);
        sb.append(", touchOutFeedView=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C340180DFd(AnchorV3Param anchorV3Param, FrameLayout container, Context context, SearchDataCenter searchDataCenter, CouponView couponView, ProductFeedContentFragment productFeedContentFragment, View view) {
        Intrinsics.checkNotNullParameter(anchorV3Param, "anchorV3Param");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = anchorV3Param;
        this.LIZIZ = container;
        this.LIZJ = context;
        this.LIZLLL = searchDataCenter;
        this.LJ = couponView;
        this.LJFF = productFeedContentFragment;
        this.LJI = view;
    }
}
