package Y;

import X.C15RA;
import X.C15RB;
import X.C15RP;
import X.C1910320zhb;
import X.C20740715z8;
import X.C207613165w;
import X.C20816316Ra;
import X.C20816416Rb;
import X.InterfaceC20645715jo;
import X.InterfaceC20655715lQ;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIGroupTopView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIGroupView;
import com.bytedance.android.livesdk.linkvideo.ui.LinkVideoDialog;
import com.bytedance.android.shopping.anchorv3.commentv2.taglist.list.CommentListUI;
import com.bytedance.android.shopping.commentv3.uitree.list.rvkit.CommentAdapter;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.locallife.pdp.rv.NestedParentRecyclerView;
import com.bytedance.locallife.poi.newdetail.widget.trip.TripPoiHeadTagsWidget;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.banner.DoubleFeedViewPagerWrapper;
import com.ss.android.ugc.aweme.commerce.sdk.widget.BannerRecyclerView;
import com.ss.android.ugc.aweme.poi.bean.PoiDcdProductItem;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ui.detail.component.PoiDcdProductWidget;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView;
import com.ss.android.ugc.aweme.trade.goods.view.OldGoodsHeaderView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class ASListenerS14S0200000_42 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 3:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 10:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 11:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 12:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 13:
                onScrollStateChanged$9(this, recyclerView, i);
                break;
            case 14:
                onScrollStateChanged$10(this, recyclerView, i);
                break;
            case 15:
                onScrollStateChanged$11(this, recyclerView, i);
                break;
            case 16:
                onScrollStateChanged$12(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 3:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 4:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 5:
            case 9:
            case 11:
            case 12:
            case 13:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 6:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 7:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 8:
                onScrolled$7(this, recyclerView, i, i2);
                break;
            case 10:
                onScrolled$8(this, recyclerView, i, i2);
                break;
            case 14:
                onScrolled$9(this, recyclerView, i, i2);
                break;
            case 15:
                onScrolled$10(this, recyclerView, i, i2);
                break;
            case 16:
                onScrolled$11(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS14S0200000_42(DoubleFeedViewPagerWrapper doubleFeedViewPagerWrapper, int i) {
        this.$t = i;
        this.l1 = doubleFeedViewPagerWrapper;
    }

    public ASListenerS14S0200000_42(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onScrollStateChanged$10(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0 && i != 1) {
            return;
        }
        ((MenuGoodsHeaderView) aSListenerS14S0200000_42.l0).S = false;
    }

    public static final void onScrollStateChanged$11(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0 && i != 1) {
            return;
        }
        ((OldGoodsHeaderView) aSListenerS14S0200000_42.l0).S = false;
    }

    public static final void onScrollStateChanged$12(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0 && i != 1) {
            return;
        }
        ((C20816316Ra) aSListenerS14S0200000_42.l0).H1 = false;
    }

    public static final void onScrollStateChanged$2(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((StaggeredGridLayoutManager) aSListenerS14S0200000_42.l0).invalidateSpanAssignments();
        ((NestedParentRecyclerView) aSListenerS14S0200000_42.l1).getClass();
    }

    public static final void onScrollStateChanged$3(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0 && i != 1) {
            return;
        }
        ((com.bytedance.locallife.pdp.view.MenuGoodsHeaderView) aSListenerS14S0200000_42.l0).b1 = false;
    }

    public static final void onScrollStateChanged$4(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0 && i != 1) {
            return;
        }
        ((com.bytedance.locallife.pdp.view.OldGoodsHeaderView) aSListenerS14S0200000_42.l0).V0 = false;
    }

    public static final void onScrollStateChanged$5(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0 && i != 1) {
            return;
        }
        ((C20816416Rb) aSListenerS14S0200000_42.l0).P3 = false;
    }

    public static final void onScrollStateChanged$6(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            TripPoiHeadTagsWidget tripPoiHeadTagsWidget = (TripPoiHeadTagsWidget) aSListenerS14S0200000_42.l0;
            if (!tripPoiHeadTagsWidget.A) {
                tripPoiHeadTagsWidget.A = true;
                ((InterfaceC20645715jo) aSListenerS14S0200000_42.l1).LIZJ();
            }
        }
    }

    public static final void onScrollStateChanged$9(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((StaggeredGridLayoutManager) aSListenerS14S0200000_42.l0).invalidateSpanAssignments();
        ((com.ss.android.ugc.aweme.trade.goods.rv.NestedParentRecyclerView) aSListenerS14S0200000_42.l1).getClass();
    }

    public static final void onScrollStateChanged$0(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        Iterator it = ((List) ((CommentListUI) aSListenerS14S0200000_42.l1).q.getValue()).iterator();
        while (it.hasNext()) {
            ((C15RA) it.next()).LIZIZ(i);
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        Iterator it = ((List) ((com.bytedance.android.shopping.commentv3.uitree.list.CommentListUI) aSListenerS14S0200000_42.l1).f7098m.getValue()).iterator();
        while (it.hasNext()) {
            ((C15RB) it.next()).LIZIZ(i);
        }
        if (i == 0) {
            C15RP c15rp = ((com.bytedance.android.shopping.commentv3.uitree.list.CommentListUI) aSListenerS14S0200000_42.l1).e;
            if (c15rp != null && c15rp.LIZJ()) {
                return;
            }
            CommentAdapter commentAdapter = ((com.bytedance.android.shopping.commentv3.uitree.list.CommentListUI) aSListenerS14S0200000_42.l1).k;
            if (commentAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                commentAdapter = null;
            }
            commentAdapter.LLLLLJIL();
        }
    }

    public static final void onScrollStateChanged$7(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i) {
        String str;
        String str2;
        String spSource;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (((PoiDcdProductWidget) aSListenerS14S0200000_42.l0).g != i && i == 0) {
            PoiBundle poiBundle = (PoiBundle) aSListenerS14S0200000_42.l1;
            if (poiBundle != null && poiBundle.isFromLive) {
                str = "live";
            } else {
                str = "poi_page";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            PoiDcdProductItem poiDcdProductItem = ((PoiDcdProductWidget) aSListenerS14S0200000_42.l0).h;
            String str3 = null;
            if (poiDcdProductItem != null) {
                str2 = poiDcdProductItem.poiId;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_id", str2);
            PoiDcdProductItem poiDcdProductItem2 = ((PoiDcdProductWidget) aSListenerS14S0200000_42.l0).h;
            if (poiDcdProductItem2 != null) {
                spSource = poiDcdProductItem2.getSpSource();
            } else {
                spSource = null;
            }
            eventMapBuilderNewBuilder.appendParam("content_type", spSource);
            PoiBundle poiBundle2 = (PoiBundle) aSListenerS14S0200000_42.l1;
            if (poiBundle2 != null) {
                str3 = poiBundle2.awemeid;
            }
            eventMapBuilderNewBuilder.appendParam("video_id", str3);
            C207613165w.LIZLLL(poiBundle, "project_card_slide", eventMapBuilderNewBuilder);
        }
        ((PoiDcdProductWidget) aSListenerS14S0200000_42.l0).g = i;
    }

    public static final void onScrollStateChanged$8(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i) {
        String str;
        String str2;
        String spSource;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (((C20740715z8) aSListenerS14S0200000_42.l0).f != i && i == 0) {
            PoiBundle poiBundle = (PoiBundle) aSListenerS14S0200000_42.l1;
            if (poiBundle != null && poiBundle.isFromLive) {
                str = "live";
            } else {
                str = "poi_page";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            PoiDcdProductItem poiDcdProductItem = ((C20740715z8) aSListenerS14S0200000_42.l0).g;
            String str3 = null;
            if (poiDcdProductItem != null) {
                str2 = poiDcdProductItem.poiId;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_id", str2);
            PoiDcdProductItem poiDcdProductItem2 = ((C20740715z8) aSListenerS14S0200000_42.l0).g;
            if (poiDcdProductItem2 != null) {
                spSource = poiDcdProductItem2.getSpSource();
            } else {
                spSource = null;
            }
            eventMapBuilderNewBuilder.appendParam("content_type", spSource);
            PoiBundle poiBundle2 = (PoiBundle) aSListenerS14S0200000_42.l1;
            if (poiBundle2 != null) {
                str3 = poiBundle2.awemeid;
            }
            eventMapBuilderNewBuilder.appendParam("video_id", str3);
            C207613165w.LIZLLL(poiBundle, "project_card_slide", eventMapBuilderNewBuilder);
        }
        ((C20740715z8) aSListenerS14S0200000_42.l0).f = i;
    }

    public static final void onScrolled$10(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((OldGoodsHeaderView) aSListenerS14S0200000_42.l0).LJJLIIJ(recyclerView, (Map) aSListenerS14S0200000_42.l1);
    }

    public static final void onScrolled$2(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((LinkVideoDialog) aSListenerS14S0200000_42.l0).setLastVisiblePosition(((GridLayoutManager) aSListenerS14S0200000_42.l1).findLastCompletelyVisibleItemPosition());
    }

    public static final void onScrolled$5(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((com.bytedance.locallife.pdp.view.MenuGoodsHeaderView) aSListenerS14S0200000_42.l0).LJJLIIIIJ(recyclerView, (Map) aSListenerS14S0200000_42.l1);
    }

    public static final void onScrolled$6(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((com.bytedance.locallife.pdp.view.OldGoodsHeaderView) aSListenerS14S0200000_42.l0).LJJLI(recyclerView, (Map) aSListenerS14S0200000_42.l1);
    }

    public static final void onScrolled$9(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((MenuGoodsHeaderView) aSListenerS14S0200000_42.l0).LJJLIL(recyclerView, (Map) aSListenerS14S0200000_42.l1);
    }

    public static final void onScrolled$3(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i, int i2) {
        int iComputeVerticalScrollOffset;
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) aSListenerS14S0200000_42.l0).getLayoutManager();
        if (layoutManager != null) {
            iComputeVerticalScrollOffset = layoutManager.computeVerticalScrollOffset(new RecyclerView.State());
        } else {
            iComputeVerticalScrollOffset = 0;
        }
        List<C15RA> list = (List) ((CommentListUI) aSListenerS14S0200000_42.l1).q.getValue();
        CommentListUI commentListUI = (CommentListUI) aSListenerS14S0200000_42.l1;
        for (C15RA c15ra : list) {
            c15ra.LIZ(iComputeVerticalScrollOffset);
            if (Math.abs(i2) > commentListUI.r) {
                if (i2 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                c15ra.LIZJ(z);
            }
        }
    }

    public static final void onScrolled$4(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i, int i2) {
        int iComputeVerticalScrollOffset;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) aSListenerS14S0200000_42.l0).getLayoutManager();
        if (layoutManager != null) {
            iComputeVerticalScrollOffset = layoutManager.computeVerticalScrollOffset(new RecyclerView.State());
        } else {
            iComputeVerticalScrollOffset = 0;
        }
        List<C15RB> list = (List) ((com.bytedance.android.shopping.commentv3.uitree.list.CommentListUI) aSListenerS14S0200000_42.l1).f7098m.getValue();
        com.bytedance.android.shopping.commentv3.uitree.list.CommentListUI commentListUI = (com.bytedance.android.shopping.commentv3.uitree.list.CommentListUI) aSListenerS14S0200000_42.l1;
        for (C15RB c15rb : list) {
            c15rb.LIZ(iComputeVerticalScrollOffset);
            if (Math.abs(i2) > commentListUI.n) {
                c15rb.LIZJ();
            }
        }
    }

    public static final void onScrolled$0(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i, int i2) {
        RecyclerView.Adapter adapter;
        View view;
        Integer numValueOf;
        int i3;
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (!(!((GiftMVIGroupTopView) aSListenerS14S0200000_42.l0).LJIJJLI()) && (((RecyclerView) aSListenerS14S0200000_42.l1).getLayoutManager() instanceof LinearLayoutManager)) {
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) aSListenerS14S0200000_42.l1).getLayoutManager();
            Integer numValueOf2 = null;
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                numValueOf = Integer.valueOf(linearLayoutManager.findFirstCompletelyVisibleItemPosition());
                numValueOf2 = Integer.valueOf(linearLayoutManager.findLastCompletelyVisibleItemPosition());
            } else {
                numValueOf = null;
            }
            View view2 = ((GiftMVIGroupTopView) aSListenerS14S0200000_42.l0).LJIILJJIL;
            int i4 = 8;
            if (view2 != null) {
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                view2.setVisibility(i3);
            }
            RecyclerView.Adapter adapter2 = ((RecyclerView) aSListenerS14S0200000_42.l1).getAdapter();
            if (adapter2 != null) {
                int itemCount = adapter2.getItemCount();
                View view3 = ((GiftMVIGroupTopView) aSListenerS14S0200000_42.l0).LJIILL;
                if (view3 != null) {
                    int i5 = itemCount - 1;
                    if (numValueOf2 == null || i5 != numValueOf2.intValue()) {
                        i4 = 0;
                    }
                    view3.setVisibility(i4);
                }
            }
        }
        if (!((GiftMVIGroupTopView) aSListenerS14S0200000_42.l0).LJIIZILJ && (adapter = ((RecyclerView) aSListenerS14S0200000_42.l1).getAdapter()) != null) {
            int itemCount2 = adapter.getItemCount();
            RecyclerView recyclerView2 = (RecyclerView) aSListenerS14S0200000_42.l1;
            for (int i6 = 0; i6 < itemCount2; i6++) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(i6);
                if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                    view.setAlpha(1.0f);
                }
            }
        }
    }

    public static final void onScrolled$1(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i, int i2) {
        RecyclerView.Adapter adapter;
        View view;
        Integer numValueOf;
        int i3;
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (!(!((GiftMVIGroupView) aSListenerS14S0200000_42.l0).LJIJJLI()) && (((RecyclerView) aSListenerS14S0200000_42.l1).getLayoutManager() instanceof LinearLayoutManager)) {
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) aSListenerS14S0200000_42.l1).getLayoutManager();
            Integer numValueOf2 = null;
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                numValueOf = Integer.valueOf(linearLayoutManager.findFirstCompletelyVisibleItemPosition());
                numValueOf2 = Integer.valueOf(linearLayoutManager.findLastCompletelyVisibleItemPosition());
            } else {
                numValueOf = null;
            }
            View view2 = ((GiftMVIGroupView) aSListenerS14S0200000_42.l0).LJIILJJIL;
            int i4 = 8;
            if (view2 != null) {
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                view2.setVisibility(i3);
            }
            RecyclerView.Adapter adapter2 = ((RecyclerView) aSListenerS14S0200000_42.l1).getAdapter();
            if (adapter2 != null) {
                int itemCount = adapter2.getItemCount();
                View view3 = ((GiftMVIGroupView) aSListenerS14S0200000_42.l0).LJIILL;
                if (view3 != null) {
                    int i5 = itemCount - 1;
                    if (numValueOf2 == null || i5 != numValueOf2.intValue()) {
                        i4 = 0;
                    }
                    view3.setVisibility(i4);
                }
            }
        }
        if (!((GiftMVIGroupView) aSListenerS14S0200000_42.l0).LJIIZILJ && (adapter = ((RecyclerView) aSListenerS14S0200000_42.l1).getAdapter()) != null) {
            int itemCount2 = adapter.getItemCount();
            RecyclerView recyclerView2 = (RecyclerView) aSListenerS14S0200000_42.l1;
            for (int i6 = 0; i6 < itemCount2; i6++) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(i6);
                if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                    view.setAlpha(1.0f);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    public static final void onScrolled$11(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i, int i2) {
        int itemCount;
        String str;
        Object next;
        int i3;
        int height;
        Rect bound;
        C1910320zhb c1910320zhb;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((C20816316Ra) aSListenerS14S0200000_42.l0).LJLJI(recyclerView, (Map) aSListenerS14S0200000_42.l1);
        C20816316Ra c20816316Ra = (C20816316Ra) aSListenerS14S0200000_42.l0;
        if (c20816316Ra.R && !c20816316Ra.V) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (Intrinsics.areEqual(c20816316Ra.w.X2().e.getValue(), Boolean.TRUE)) {
                    for (int i4 = 0; i4 < itemCount; i4++) {
                        View viewFindViewByPosition = layoutManager.findViewByPosition(i4);
                        if (viewFindViewByPosition != null) {
                            Iterator<T> it = ViewKt.getChildren(viewFindViewByPosition).iterator();
                            while (true) {
                                str = null;
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (next instanceof AbsDitoBaseLynxView) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            View view = (View) next;
                            if (view instanceof AbsDitoBaseLynxView) {
                                AbsDitoBaseLynxView absDitoBaseLynxView = (AbsDitoBaseLynxView) view;
                                ?? model = absDitoBaseLynxView.getModel();
                                if (model != 0 && (c1910320zhb = model.LIZIZ) != null) {
                                    str = c1910320zhb.LIZIZ;
                                }
                                if (TextUtils.equals(str, "multi_sku")) {
                                    c20816316Ra.W = i4;
                                    LynxBaseUI lynxBaseUILJJJLIIL = absDitoBaseLynxView.LJJJLIIL("multi_sku_scroll_view");
                                    if (lynxBaseUILJJJLIIL != null && (bound = lynxBaseUILJJJLIIL.getBound()) != null) {
                                        i3 = bound.bottom;
                                    } else {
                                        i3 = 0;
                                    }
                                    int[] iArr = new int[2];
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewByPosition, iArr);
                                    int i5 = iArr[1] + i3;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c20816316Ra, R.id.j7h);
                                    int[] iArr2 = new int[2];
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr2);
                                    }
                                    int i6 = iArr2[1];
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                        height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
                                    } else {
                                        height = 0;
                                    }
                                    if (i5 - (i6 + height) <= DimensUtilKt.LIZIZ(90)) {
                                        c20816316Ra.U = true;
                                        return;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    int iLJJLIIIIJ = c20816316Ra.LJJLIIIIJ(recyclerView);
                    int i7 = c20816316Ra.W;
                    if (i7 >= 0 && i7 < iLJJLIIIIJ) {
                        c20816316Ra.U = true;
                        return;
                    }
                }
                if (c20816316Ra.W == -1) {
                    c20816316Ra.V = true;
                    return;
                } else {
                    c20816316Ra.U = false;
                    return;
                }
            }
            return;
        }
        c20816316Ra.U = false;
    }

    public static final void onScrolled$8(ASListenerS14S0200000_42 aSListenerS14S0200000_42, RecyclerView recyclerView, int i, int i2) {
        int childCount;
        int end;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        BannerRecyclerView viewPager = ((DoubleFeedViewPagerWrapper) aSListenerS14S0200000_42.l1).getViewPager();
        OrientationHelper helper = ((DoubleFeedViewPagerWrapper) aSListenerS14S0200000_42.l1).getOrientationHelper();
        Intrinsics.checkNotNullParameter(viewPager, "<this>");
        Intrinsics.checkNotNullParameter(helper, "helper");
        RecyclerView.LayoutManager layoutManager = viewPager.getLayoutManager();
        View view = null;
        if (layoutManager != null && (childCount = layoutManager.getChildCount()) != 0) {
            if (layoutManager.getClipToPadding()) {
                end = helper.getStartAfterPadding() + (helper.getTotalSpace() / 2);
            } else {
                end = helper.getEnd() / 2;
            }
            int i3 = UserPublishActiveness.INVALID_VALUE;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = layoutManager.getChildAt(i4);
                if (childAt != null) {
                    layoutManager.getPosition(childAt);
                }
                int iAbs = Math.abs((helper.getDecoratedStart(childAt) + (helper.getDecoratedMeasurement(childAt) / 2)) - end);
                if (iAbs < i3) {
                    view = childAt;
                    i3 = iAbs;
                }
            }
            if (view != null && !Intrinsics.areEqual((View) aSListenerS14S0200000_42.l0, view)) {
                aSListenerS14S0200000_42.l0 = view;
                DoubleFeedViewPagerWrapper doubleFeedViewPagerWrapper = (DoubleFeedViewPagerWrapper) aSListenerS14S0200000_42.l1;
                Iterator<InterfaceC20655715lQ> it = doubleFeedViewPagerWrapper.f.iterator();
                while (it.hasNext()) {
                    InterfaceC20655715lQ next = it.next();
                    RecyclerView.LayoutManager layoutManager2 = doubleFeedViewPagerWrapper.getViewPager().getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    next.onPageSelected(layoutManager2.getPosition(view));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x010c  */
    /* JADX WARN: Type inference failed for: r0v21, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onScrolled$7(Y.ASListenerS14S0200000_42 r11, androidx.recyclerview.widget.RecyclerView r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ASListenerS14S0200000_42.onScrolled$7(Y.ASListenerS14S0200000_42, androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
