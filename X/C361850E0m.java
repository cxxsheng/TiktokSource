package X;

import android.view.View;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonBallLoadingView;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonHeadBarView;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonMaskView;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonShopSkeletonLoadingView;
import com.bytedance.android.shopping.orderlist.common.widgets.state.ShowBarType;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.widget.headrefresh.OrderListHeadRefreshLayout;
import com.bytedance.android.shopping.orderlist.list.widget.horizontalpull.PageHorizontalPullLayout;
import com.bytedance.android.shopping.orderlist.list.widget.linkedlist.OrderListLinkedScrollView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361850E0m extends AbstractC361840E0l {
    public final OrderListFragment LJII;
    public final PageHorizontalPullLayout LJIIIIZZ;
    public final OrderListHeadRefreshLayout LJIIIZ;

    @Override // X.AbstractC361840E0l
    public final ShowBarType LIZ() {
        return ShowBarType.ONLY_BACK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C361850E0m(OrderListFragment fragment, PageHorizontalPullLayout pullLayout, OrderListHeadRefreshLayout headRefreshLayout, OrderListLinkedScrollView linkedScrollView, OrderCommonHeadBarView headBarView, View headMakeUpView, OrderCommonShopSkeletonLoadingView shopSkeletonLoadingView, OrderCommonBallLoadingView ballLoadingView, OrderCommonMaskView maskView) {
        super(linkedScrollView, headBarView, headMakeUpView, shopSkeletonLoadingView, ballLoadingView, maskView);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(pullLayout, "pullLayout");
        Intrinsics.checkNotNullParameter(headRefreshLayout, "headRefreshLayout");
        Intrinsics.checkNotNullParameter(linkedScrollView, "linkedScrollView");
        Intrinsics.checkNotNullParameter(headBarView, "headBarView");
        Intrinsics.checkNotNullParameter(headMakeUpView, "headMakeUpView");
        Intrinsics.checkNotNullParameter(shopSkeletonLoadingView, "shopSkeletonLoadingView");
        Intrinsics.checkNotNullParameter(ballLoadingView, "ballLoadingView");
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        this.LJII = fragment;
        this.LJIIIIZZ = pullLayout;
        this.LJIIIZ = headRefreshLayout;
    }
}
