package Y;

import X.AbstractC342710DOw;
import X.C0DBN;
import X.C0DE8;
import X.C0DF7;
import X.C0DFI;
import X.C0DJI;
import X.C0DN1;
import X.C0DP7;
import X.C0E54;
import X.C321940Ccv;
import X.C322170CdI;
import X.C330580Cqr;
import X.C331970Ct6;
import X.C332080CtH;
import X.C332600Cu7;
import X.C334320Cwt;
import X.C334840Cxj;
import X.C334910Cxq;
import X.C337140D3l;
import X.C341290DJk;
import X.C343730DSu;
import X.C344650DWi;
import X.C352840Dlf;
import X.C353740Dn7;
import X.C355360Dpj;
import X.C356580Drh;
import X.C357550DtG;
import X.C357610DtM;
import X.C357840Dtj;
import X.C357920Dtr;
import X.C358350DuY;
import X.C358900DvR;
import X.C359550DwU;
import X.C362580E3h;
import X.InterfaceC321340Cbx;
import X.InterfaceC342360DNn;
import X.RunnableC342340DNl;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.IPageStateListenerHelper;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.live.broadcastgame.opengame.view.DiamondRankDialog;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.anchorv3.dualstream.AnchorV3DualStreamFragment;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle;
import com.bytedance.android.shopping.anchorv4.components.ConfigPageAdapterComponent;
import com.bytedance.android.shopping.anchorv4.components.GulComponent;
import com.bytedance.android.shopping.anchorv4.components.TabBindAndScrollReactComponent;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment;
import com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage;
import com.bytedance.android.shopping.anchorv4.dto.Control;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.productlist.widget.ProductListRecyclerView;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.widgets.ECCoordinatorRecyclerView;
import com.bytedance.android.shopping.buynow.container.BuyNowFragment;
import com.bytedance.android.shopping.collect.custom_view.MaxHeightRecyclerView;
import com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment;
import com.bytedance.android.shopping.feed.utils.RecyclerViewExtensionKt;
import com.bytedance.android.shopping.feed.view.InnerFeedPageRightWidget;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.bytedance.android.shopping.inflow.cardui.product.header.ProductCardHeader;
import com.bytedance.android.shopping.inflow.cardui.product.header.animation.BannerIndicatorAnimator;
import com.bytedance.android.shopping.inflow.common.data.repo.MixedProductFeedRepository;
import com.bytedance.android.shopping.inflow.product.MixedProductFeedFragment;
import com.bytedance.android.shopping.inflow.product.ProductFeedFragment;
import com.bytedance.android.shopping.inflow.product.ui.MixedProductFeedAdapter;
import com.bytedance.android.shopping.inflow.promo.PromoListStyleProductFeedFragment;
import com.bytedance.android.shopping.inflow.theme.ThemeFeedFragment;
import com.bytedance.android.shopping.inflow.theme.ThemeListStyleFeedFragment;
import com.bytedance.android.shopping.inflow.theme.ui.ThemeFeedCardAdapter;
import com.bytedance.android.shopping.new_cart.components.CartPageCallBackComponent;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartTwoRevNestedScrollView;
import com.bytedance.android.shopping.sameproduct.SameProductListFragment;
import com.bytedance.android.shopping.searchsimilar.view.SimilarProductFeedbackView;
import com.bytedance.android.shopping.searchsimilar.viewholder.SimilarProductCardVH;
import com.bytedance.android.shopping.service.ECAnchorV3Service;
import com.bytedance.android.shopping.utils.gallery.HybridViewerDialog;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductCardView;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductFeedbackView;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.viewholder.DoubleFeedProductCardVH;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public class ASListenerS3S0100000_7 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    public static final void onScrolled$2(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) throws JSONException {
        switch (this.$t) {
            case 2:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 3:
            case 8:
            case 9:
            case 11:
            case 12:
            case 13:
            case 16:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case 31:
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
            case 40:
            default:
                super.onScrollStateChanged(recyclerView, i);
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
            case 10:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 14:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 15:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 18:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 19:
                onScrollStateChanged$9(this, recyclerView, i);
                break;
            case 20:
                onScrollStateChanged$10(this, recyclerView, i);
                break;
            case 21:
                onScrollStateChanged$11(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onScrollStateChanged$12(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onScrollStateChanged$13(this, recyclerView, i);
                break;
            case 24:
                onScrollStateChanged$14(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onScrollStateChanged$15(this, recyclerView, i);
                break;
            case 26:
                onScrollStateChanged$16(this, recyclerView, i);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onScrollStateChanged$17(this, recyclerView, i);
                break;
            case 28:
                onScrollStateChanged$18(this, recyclerView, i);
                break;
            case 29:
                onScrollStateChanged$19(this, recyclerView, i);
                break;
            case 30:
                onScrollStateChanged$20(this, recyclerView, i);
                break;
            case 32:
                onScrollStateChanged$21(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onScrollStateChanged$22(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onScrollStateChanged$23(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onScrollStateChanged$24(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onScrollStateChanged$25(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onScrollStateChanged$26(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onScrollStateChanged$27(this, recyclerView, i);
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
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 6:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 7:
                onScrolled$7(this, recyclerView, i, i2);
                break;
            case 8:
                onScrolled$8(this, recyclerView, i, i2);
                break;
            case 9:
                onScrolled$9(this, recyclerView, i, i2);
                break;
            case 10:
                onScrolled$10(this, recyclerView, i, i2);
                break;
            case 11:
                onScrolled$11(this, recyclerView, i, i2);
                break;
            case 12:
                onScrolled$12(this, recyclerView, i, i2);
                break;
            case 13:
                onScrolled$13(this, recyclerView, i, i2);
                break;
            case 14:
            case 18:
            case 20:
            case 21:
            case 24:
            case 26:
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
            case 32:
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 15:
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                break;
            case 16:
                onScrolled$15(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onScrolled$16(this, recyclerView, i, i2);
                break;
            case 19:
                onScrolled$17(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onScrolled$18(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onScrolled$19(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onScrolled$20(this, recyclerView, i, i2);
                break;
            case 28:
                onScrolled$21(this, recyclerView, i, i2);
                break;
            case 29:
                onScrolled$22(this, recyclerView, i, i2);
                break;
            case 30:
                onScrolled$23(this, recyclerView, i, i2);
                break;
            case 31:
                onScrolled$24(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onScrolled$25(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onScrolled$26(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onScrolled$27(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onScrolled$28(this, recyclerView, i, i2);
                break;
            case 40:
                onScrolled$29(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onScrolled$30(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS3S0100000_7(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ASListenerS3S0100000_7(ProductFeedContentFragment productFeedContentFragment, int i) {
        RecyclerView.LayoutManager layoutManager;
        this.$t = i;
        if (23 - i != 0) {
            this.l0 = productFeedContentFragment;
            return;
        }
        this.l0 = productFeedContentFragment;
        RecyclerView recyclerView = productFeedContentFragment.h;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        OrientationHelper.createVerticalHelper(layoutManager);
    }

    public static final void onScrollStateChanged$0(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        if (i == 0) {
            ((C359550DwU) aSListenerS3S0100000_7.l0).getView().invalidateItemDecorations();
        }
    }

    public static final void onScrollStateChanged$25(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$9(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$1(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((AnchorV3DualStreamFragment) aSListenerS3S0100000_7.l0).r = true;
        }
    }

    public static final void onScrollStateChanged$14(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C0DJI c0dji = ((ProductFeedContentFragment) aSListenerS3S0100000_7.l0).y;
        if (c0dji != null) {
            c0dji.onScrollStateChanged(i);
        }
    }

    public static final void onScrollStateChanged$21(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            ((FpsTracer) aSListenerS3S0100000_7.l0).stop();
        } else {
            ((FpsTracer) aSListenerS3S0100000_7.l0).start();
        }
    }

    public static final void onScrollStateChanged$23(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            ((SameProductListFragment) aSListenerS3S0100000_7.l0).checkLoadSameProduct();
        }
    }

    public static final void onScrollStateChanged$24(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            Function0 function0 = (Function0) aSListenerS3S0100000_7.l0;
            if (function0 != null) {
                function0.invoke();
            }
            recyclerView.removeOnScrollListener(aSListenerS3S0100000_7);
        }
    }

    public static final void onScrollStateChanged$5(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((BaseProductDetailPage) aSListenerS3S0100000_7.l0).h.LIZIZ(recyclerView);
    }

    public static final void onScrollStateChanged$8(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            Function0 function0 = (Function0) aSListenerS3S0100000_7.l0;
            if (function0 != null) {
                function0.invoke();
            }
            recyclerView.removeOnScrollListener(aSListenerS3S0100000_7);
        }
    }

    public static final void onScrollStateChanged$12(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        Iterator<C0DP7> it = ((AbstractC342710DOw) aSListenerS3S0100000_7.l0).a.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(i);
        }
    }

    public static final void onScrollStateChanged$16(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView rv, int i) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(rv, "rv");
        super.onScrollStateChanged(rv, i);
        RecyclerView recyclerView = ((ProductFeedFragment) aSListenerS3S0100000_7.l0).e;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            ProductFeedFragment productFeedFragment = (ProductFeedFragment) aSListenerS3S0100000_7.l0;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int itemCount = linearLayoutManager.getItemCount();
            if (i == 0 && itemCount > 0 && (itemCount - 1) - iFindLastVisibleItemPosition <= 2) {
                productFeedFragment.uV().bl1();
            }
        }
    }

    public static final void onScrollStateChanged$17(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && (layoutManager = recyclerView.getLayoutManager()) != null) {
            ProductFeedFragment productFeedFragment = (ProductFeedFragment) aSListenerS3S0100000_7.l0;
            View viewFindSnapView = productFeedFragment.h.findSnapView(layoutManager);
            if (viewFindSnapView != null) {
                int position = layoutManager.getPosition(viewFindSnapView);
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(position);
                C0DN1 c0dn1 = productFeedFragment.f;
                if (c0dn1 != null) {
                    c0dn1.LLLLLLL(position, viewHolderFindViewHolderForAdapterPosition);
                }
            }
        }
    }

    public static final void onScrollStateChanged$18(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                PromoListStyleProductFeedFragment promoListStyleProductFeedFragment = (PromoListStyleProductFeedFragment) aSListenerS3S0100000_7.l0;
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                int itemCount = linearLayoutManager.getItemCount();
                if (itemCount > 0 && iFindLastVisibleItemPosition >= itemCount - 4) {
                    promoListStyleProductFeedFragment.uV().Zk1();
                }
            }
            ((PromoListStyleProductFeedFragment) aSListenerS3S0100000_7.l0).wV();
        }
    }

    public static final void onScrollStateChanged$20(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                ThemeListStyleFeedFragment themeListStyleFeedFragment = (ThemeListStyleFeedFragment) aSListenerS3S0100000_7.l0;
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                int itemCount = linearLayoutManager.getItemCount();
                if (itemCount > 0 && iFindLastVisibleItemPosition >= itemCount - 4) {
                    themeListStyleFeedFragment.uV().Zk1();
                }
            }
            ((ThemeListStyleFeedFragment) aSListenerS3S0100000_7.l0).vV();
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (((GulComponent) aSListenerS3S0100000_7.l0).h > 0 && i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
                GulComponent gulComponent = (GulComponent) aSListenerS3S0100000_7.l0;
                int[] iArr = C332600Cu7.LIZ;
                staggeredGridLayoutManager.findLastVisibleItemPositions(iArr);
                if (staggeredGridLayoutManager.getItemCount() - iArr[0] <= gulComponent.h) {
                    gulComponent.LJJLI();
                }
            }
        }
    }

    public static final void onScrollStateChanged$11(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView rv, int i) {
        PageStyle pageStyle;
        Integer slideStyle;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO;
        Intrinsics.checkNotNullParameter(rv, "rv");
        super.onScrollStateChanged(rv, i);
        if (i == 1) {
            C0DFI c0dfi = (C0DFI) aSListenerS3S0100000_7.l0;
            if ((c0dfi.LIZJ || c0dfi.LJFF) && c0dfi.LJI) {
                ProductFeedViewModel productFeedViewModel = c0dfi.LIZIZ;
                if (productFeedViewModel != null && (innerFlowPageStyleDTO = productFeedViewModel.z) != null) {
                    pageStyle = innerFlowPageStyleDTO.getPageStyle();
                } else {
                    pageStyle = null;
                }
                if (pageStyle != null && (slideStyle = pageStyle.getSlideStyle()) != null && slideStyle.intValue() == 1) {
                    c0dfi.LIZLLL.attachToRecyclerView(c0dfi.LIZ);
                    c0dfi.LJ = true;
                }
                ((C0DFI) aSListenerS3S0100000_7.l0).LIZJ = false;
            }
        }
    }

    public static final void onScrollStateChanged$15(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        MixedProductFeedRepository mixedProductFeedRepository;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            MixedProductFeedFragment mixedProductFeedFragment = (MixedProductFeedFragment) aSListenerS3S0100000_7.l0;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int itemCount = linearLayoutManager.getItemCount();
            if (i == 0) {
                if (itemCount > 0 && (itemCount - 1) - iFindLastVisibleItemPosition <= 2 && (mixedProductFeedRepository = mixedProductFeedFragment.uV().e) != null) {
                    mixedProductFeedRepository.LJJIFFI();
                }
            } else {
                return;
            }
        } else if (i != 0) {
            return;
        }
        RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
        if (layoutManager2 != null) {
            MixedProductFeedFragment mixedProductFeedFragment2 = (MixedProductFeedFragment) aSListenerS3S0100000_7.l0;
            View viewFindSnapView = mixedProductFeedFragment2.j.findSnapView(layoutManager2);
            if (viewFindSnapView != null) {
                int position = layoutManager2.getPosition(viewFindSnapView);
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(position);
                MixedProductFeedAdapter mixedProductFeedAdapter = mixedProductFeedFragment2.k;
                if (mixedProductFeedAdapter != null) {
                    mixedProductFeedAdapter.LLLLLLJ(position, viewHolderFindViewHolderForAdapterPosition);
                }
            }
        }
    }

    public static final void onScrollStateChanged$19(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                ThemeFeedFragment themeFeedFragment = (ThemeFeedFragment) aSListenerS3S0100000_7.l0;
                View viewFindSnapView = themeFeedFragment.o.findSnapView(linearLayoutManager);
                if (viewFindSnapView != null) {
                    int position = linearLayoutManager.getPosition(viewFindSnapView);
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(position);
                    ThemeFeedCardAdapter themeFeedCardAdapter = themeFeedFragment.n;
                    if (themeFeedCardAdapter != null) {
                        themeFeedCardAdapter.LLLLLLL(position, viewHolderFindViewHolderForAdapterPosition);
                    }
                }
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                int itemCount = linearLayoutManager.getItemCount();
                if (itemCount > 0 && iFindLastVisibleItemPosition >= itemCount - 3) {
                    themeFeedFragment.uV().bl1();
                }
            }
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        TabBindAndScrollReactComponent tabBindAndScrollReactComponent = (TabBindAndScrollReactComponent) aSListenerS3S0100000_7.l0;
        tabBindAndScrollReactComponent.getClass();
        if (i == 0 && !recyclerView.canScrollVertically(-1)) {
            tabBindAndScrollReactComponent.LJJLIIIJILLIZJL();
        }
        if (C334320Cwt.LJI && C337140D3l.LIZJ) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("identifier", tabBindAndScrollReactComponent.c.c);
            jSONObject.put("scroll_state", i);
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            jSONObject.put("is_idle", z);
            ECLiveHybridUtil.enqueueEvent("ecom.pdp.scroll_state_change", jSONObject);
        }
    }

    public static final void onScrollStateChanged$6(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ECCoordinatorRecyclerView eCCoordinatorRecyclerView = (ECCoordinatorRecyclerView) aSListenerS3S0100000_7.l0;
        if (eCCoordinatorRecyclerView.LJJIIJ(eCCoordinatorRecyclerView.getSecondaryScrollView())) {
            ECCoordinatorRecyclerView eCCoordinatorRecyclerView2 = (ECCoordinatorRecyclerView) aSListenerS3S0100000_7.l0;
            RecyclerView secondaryScrollView = eCCoordinatorRecyclerView2.getSecondaryScrollView();
            eCCoordinatorRecyclerView2.getClass();
            if (secondaryScrollView != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(secondaryScrollView, iArr);
                int[] iArr2 = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(eCCoordinatorRecyclerView2, iArr2);
                int i3 = iArr[1];
                ViewGroup.LayoutParams layoutParams = secondaryScrollView.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    i2 = marginLayoutParams.topMargin;
                } else {
                    i2 = 0;
                }
                if ((i3 - i2) - eCCoordinatorRecyclerView2.getPaddingTop() == iArr2[1]) {
                    return;
                }
            }
            ECCoordinatorRecyclerView eCCoordinatorRecyclerView3 = (ECCoordinatorRecyclerView) aSListenerS3S0100000_7.l0;
            eCCoordinatorRecyclerView3.LJJIIJZLJL(eCCoordinatorRecyclerView3.getSecondaryScrollView(), i);
        }
    }

    public static final void onScrollStateChanged$7(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        Object first;
        Integer second;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C331970Ct6 c331970Ct6 = (C331970Ct6) aSListenerS3S0100000_7.l0;
        Pair<? extends Object, Integer> pair = c331970Ct6.e;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        Pair<? extends Object, Integer> pair2 = c331970Ct6.e;
        if (pair2 != null) {
            second = pair2.getSecond();
        } else {
            second = null;
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    if (Intrinsics.areEqual(first, recyclerView) || c331970Ct6.e == null) {
                        c331970Ct6.e = new Pair<>(recyclerView, Integer.valueOf(i));
                        return;
                    }
                    return;
                }
                return;
            }
            if (second != null && second.intValue() == 1) {
                return;
            }
            c331970Ct6.e = new Pair<>(recyclerView, Integer.valueOf(i));
            return;
        }
        if (!Intrinsics.areEqual(first, recyclerView)) {
            return;
        }
        c331970Ct6.e = null;
    }

    public static final void onScrollStateChanged$10(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        Object first;
        Integer second;
        int iLIZ;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        int iLIZ2;
        RecyclerView recyclerView4;
        RecyclerView recyclerView5;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C357550DtG c357550DtG = (C357550DtG) aSListenerS3S0100000_7.l0;
        Pair<? extends Object, Integer> pair = c357550DtG.i;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        Pair<? extends Object, Integer> pair2 = c357550DtG.i;
        if (pair2 != null) {
            second = pair2.getSecond();
        } else {
            second = null;
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && (Intrinsics.areEqual(first, recyclerView) || c357550DtG.i == null)) {
                    c357550DtG.i = new Pair<>(recyclerView, Integer.valueOf(i));
                }
            } else if (second == null || second.intValue() != 1) {
                c357550DtG.i = new Pair<>(recyclerView, Integer.valueOf(i));
            }
        } else if (Intrinsics.areEqual(first, recyclerView)) {
            c357550DtG.i = null;
            if (second != null && second.intValue() == 2) {
                if (Intrinsics.areEqual(recyclerView, c357550DtG.d)) {
                    C357610DtM c357610DtM = c357550DtG.f;
                    if (c357610DtM != null) {
                        iLIZ2 = (int) c357610DtM.LIZ();
                    } else {
                        iLIZ2 = 0;
                    }
                    RecyclerView recyclerView6 = c357550DtG.d;
                    if (recyclerView6 != null && !recyclerView6.canScrollVertically(iLIZ2) && (recyclerView4 = c357550DtG.e) != null && recyclerView4.canScrollVertically(iLIZ2) && (recyclerView5 = c357550DtG.e) != null) {
                        recyclerView5.fling(0, iLIZ2);
                    }
                } else if (Intrinsics.areEqual(recyclerView, c357550DtG.e)) {
                    C357610DtM c357610DtM2 = c357550DtG.g;
                    if (c357610DtM2 != null) {
                        iLIZ = (int) c357610DtM2.LIZ();
                    } else {
                        iLIZ = 0;
                    }
                    RecyclerView recyclerView7 = c357550DtG.e;
                    if (recyclerView7 != null && !recyclerView7.canScrollVertically(iLIZ) && (recyclerView2 = c357550DtG.d) != null && recyclerView2.canScrollVertically(iLIZ) && (recyclerView3 = c357550DtG.d) != null) {
                        recyclerView3.fling(0, iLIZ);
                    }
                }
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onScrollStateChanged$13(Y.ASListenerS3S0100000_7 r5, androidx.recyclerview.widget.RecyclerView r6, int r7) {
        /*
            java.lang.String r0 = "rv"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            super.onScrollStateChanged(r6, r7)
            r4 = 0
            r3 = 1
            if (r7 != r3) goto L7c
            java.lang.Object r1 = r5.l0
            com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment r1 = (com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment) r1
            boolean r0 = r1.q
            if (r0 == 0) goto L27
            boolean r0 = r1.AV()
            if (r0 != 0) goto L27
            java.lang.Object r1 = r5.l0
            com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment r1 = (com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment) r1
            r1.q = r4
            boolean r0 = r1.F
            if (r0 != 0) goto L27
            r1.CV()
        L27:
            java.lang.Object r0 = r5.l0
            com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment r0 = (com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment) r0
            com.bytedance.android.shopping.feed.widget.BaseCardDetailView r0 = r0.l
            if (r0 == 0) goto L42
            X.0DEi r0 = r0.getCardHeaderView()
            if (r0 == 0) goto L42
            X.0DEj r0 = r0.b
            X.0DFA r1 = r0.z
            boolean r0 = r1.e
            if (r0 == 0) goto L42
            r1.f = r3
            r1.LIZ()
        L42:
            java.lang.Object r1 = r5.l0
            com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment r1 = (com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment) r1
            boolean r0 = r1.C
            if (r0 == 0) goto L60
            androidx.recyclerview.widget.RecyclerView r1 = r1.h
            if (r1 == 0) goto L70
            r0 = -1
            boolean r0 = r1.canScrollVertically(r0)
            if (r0 != 0) goto L70
            java.lang.Object r0 = r5.l0
            com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment r0 = (com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment) r0
            com.bytedance.android.shopping.feed.view.InnerFeedPageHeadWidget r0 = r0.e
            if (r0 == 0) goto L60
            r0.LJI(r4)
        L60:
            java.lang.Object r0 = r5.l0
            com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment r0 = (com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment) r0
            com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r0 = r0.xV()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.r
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
            return
        L70:
            java.lang.Object r0 = r5.l0
            com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment r0 = (com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment) r0
            com.bytedance.android.shopping.feed.view.InnerFeedPageHeadWidget r0 = r0.e
            if (r0 == 0) goto L60
            r0.LJI(r3)
            goto L60
        L7c:
            if (r7 != 0) goto L27
            java.lang.Object r0 = r5.l0
            com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment r0 = (com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment) r0
            r0.HV()
            java.lang.Object r0 = r5.l0
            com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment r0 = (com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment) r0
            com.bytedance.android.shopping.feed.widget.BaseCardDetailView r0 = r0.l
            r2 = 0
            if (r0 == 0) goto L92
            X.0DEi r2 = r0.getCardHeaderView()
        L92:
            boolean r0 = r2 instanceof X.C0DEZ
            if (r0 == 0) goto L42
            X.0DEZ r2 = (X.C0DEZ) r2
            if (r2 == 0) goto L42
            boolean r0 = r2.o
            if (r0 != 0) goto La7
            android.view.View r1 = r2.getTagInfoView()
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.setAlpha(r0)
        La7:
            r2.o = r3
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ASListenerS3S0100000_7.onScrollStateChanged$13(Y.ASListenerS3S0100000_7, androidx.recyclerview.widget.RecyclerView, int):void");
    }

    public static final void onScrollStateChanged$22(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        Object first;
        Integer second;
        int iLIZ;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        int iLIZ2;
        RecyclerView recyclerView4;
        RecyclerView recyclerView5;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        CartTwoRevNestedScrollView cartTwoRevNestedScrollView = (CartTwoRevNestedScrollView) aSListenerS3S0100000_7.l0;
        Pair<? extends Object, Integer> pair = cartTwoRevNestedScrollView.j;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        Pair<? extends Object, Integer> pair2 = cartTwoRevNestedScrollView.j;
        if (pair2 != null) {
            second = pair2.getSecond();
        } else {
            second = null;
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && (Intrinsics.areEqual(first, recyclerView) || cartTwoRevNestedScrollView.j == null)) {
                    cartTwoRevNestedScrollView.j = new Pair<>(recyclerView, Integer.valueOf(i));
                }
            } else if (second == null || second.intValue() != 1) {
                cartTwoRevNestedScrollView.j = new Pair<>(recyclerView, Integer.valueOf(i));
            }
        } else if (Intrinsics.areEqual(first, recyclerView)) {
            cartTwoRevNestedScrollView.j = null;
            if (second != null && second.intValue() == 2) {
                if (Intrinsics.areEqual(recyclerView, cartTwoRevNestedScrollView.e)) {
                    C358350DuY c358350DuY = cartTwoRevNestedScrollView.g;
                    if (c358350DuY != null) {
                        iLIZ2 = (int) c358350DuY.LIZ();
                    } else {
                        iLIZ2 = 0;
                    }
                    RecyclerView recyclerView6 = cartTwoRevNestedScrollView.e;
                    if (recyclerView6 != null && !recyclerView6.canScrollVertically(iLIZ2) && (recyclerView4 = cartTwoRevNestedScrollView.f) != null && recyclerView4.canScrollVertically(iLIZ2) && (recyclerView5 = cartTwoRevNestedScrollView.f) != null) {
                        recyclerView5.fling(0, iLIZ2);
                    }
                } else if (Intrinsics.areEqual(recyclerView, cartTwoRevNestedScrollView.f)) {
                    C358350DuY c358350DuY2 = cartTwoRevNestedScrollView.h;
                    if (c358350DuY2 != null) {
                        iLIZ = (int) c358350DuY2.LIZ();
                    } else {
                        iLIZ = 0;
                    }
                    RecyclerView recyclerView7 = cartTwoRevNestedScrollView.f;
                    if (recyclerView7 != null && !recyclerView7.canScrollVertically(iLIZ) && (recyclerView2 = cartTwoRevNestedScrollView.e) != null && recyclerView2.canScrollVertically(iLIZ) && (recyclerView3 = cartTwoRevNestedScrollView.e) != null) {
                        recyclerView3.fling(0, iLIZ);
                    }
                }
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$26(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        Object first;
        Integer second;
        int iLIZ;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        int iLIZ2;
        RecyclerView recyclerView4;
        RecyclerView recyclerView5;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C0E54 c0e54 = (C0E54) aSListenerS3S0100000_7.l0;
        Pair<? extends Object, Integer> pair = c0e54.i;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        Pair<? extends Object, Integer> pair2 = c0e54.i;
        if (pair2 != null) {
            second = pair2.getSecond();
        } else {
            second = null;
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && (Intrinsics.areEqual(first, recyclerView) || c0e54.i == null)) {
                    c0e54.i = new Pair<>(recyclerView, Integer.valueOf(i));
                }
            } else if (second == null || second.intValue() != 1) {
                c0e54.i = new Pair<>(recyclerView, Integer.valueOf(i));
            }
        } else if (Intrinsics.areEqual(first, recyclerView)) {
            c0e54.i = null;
            if (second != null && second.intValue() == 2) {
                if (Intrinsics.areEqual(recyclerView, c0e54.d)) {
                    C357920Dtr c357920Dtr = c0e54.f;
                    if (c357920Dtr != null) {
                        iLIZ2 = (int) c357920Dtr.LIZ();
                    } else {
                        iLIZ2 = 0;
                    }
                    RecyclerView recyclerView6 = c0e54.d;
                    if (recyclerView6 != null && !recyclerView6.canScrollVertically(iLIZ2) && (recyclerView4 = c0e54.e) != null && recyclerView4.canScrollVertically(iLIZ2) && (recyclerView5 = c0e54.e) != null) {
                        recyclerView5.fling(0, iLIZ2);
                    }
                } else if (Intrinsics.areEqual(recyclerView, c0e54.e)) {
                    C357920Dtr c357920Dtr2 = c0e54.g;
                    if (c357920Dtr2 != null) {
                        iLIZ = (int) c357920Dtr2.LIZ();
                    } else {
                        iLIZ = 0;
                    }
                    RecyclerView recyclerView7 = c0e54.e;
                    if (recyclerView7 != null && !recyclerView7.canScrollVertically(iLIZ) && (recyclerView2 = c0e54.d) != null && recyclerView2.canScrollVertically(iLIZ) && (recyclerView3 = c0e54.d) != null) {
                        recyclerView3.fling(0, iLIZ);
                    }
                }
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$27(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            int currentSelected = ((ProductCardHeader) aSListenerS3S0100000_7.l0).getCurrentSelected();
            ProductCardHeader productCardHeader = (ProductCardHeader) aSListenerS3S0100000_7.l0;
            if (currentSelected != productCardHeader.k) {
                productCardHeader.k = currentSelected;
                int itemCount = productCardHeader.getItemCount();
                boolean z = true;
                boolean z2 = false;
                if (productCardHeader.b.getVisibility() == 0) {
                    productCardHeader.b.LIZ(currentSelected, itemCount);
                    InterfaceC342360DNn interfaceC342360DNn = productCardHeader.l;
                    if (interfaceC342360DNn != null) {
                        int i2 = productCardHeader.k;
                        if (i2 != productCardHeader.getItemCount() - 1) {
                            z = false;
                        }
                        interfaceC342360DNn.LIZ(i2, z, false);
                        return;
                    }
                    return;
                }
                boolean zIsRunning = productCardHeader.e.LIZ().isRunning();
                if (productCardHeader.d.getVisibility() == 0) {
                    if (zIsRunning || productCardHeader.i) {
                        BannerIndicatorAnimator bannerIndicatorAnimator = productCardHeader.e;
                        bannerIndicatorAnimator.LIZ().removeAllUpdateListeners();
                        bannerIndicatorAnimator.LIZ().removeAllListeners();
                        bannerIndicatorAnimator.LIZ().cancel();
                        productCardHeader.d.setFillCurrent(true);
                        productCardHeader.h = null;
                    }
                    productCardHeader.d.LIZIZ(0.0f, currentSelected);
                    RunnableC342340DNl runnableC342340DNl = productCardHeader.h;
                    if (runnableC342340DNl != null) {
                        runnableC342340DNl.run();
                    }
                }
                InterfaceC342360DNn interfaceC342360DNn2 = productCardHeader.l;
                if (interfaceC342360DNn2 == null) {
                    return;
                }
                int i3 = productCardHeader.k;
                if (i3 == productCardHeader.getItemCount() - 1) {
                    z2 = true;
                }
                interfaceC342360DNn2.LIZ(i3, z2, !zIsRunning);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onScrollStateChanged$2(Y.ASListenerS3S0100000_7 r13, androidx.recyclerview.widget.RecyclerView r14, int r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ASListenerS3S0100000_7.onScrollStateChanged$2(Y.ASListenerS3S0100000_7, androidx.recyclerview.widget.RecyclerView, int):void");
    }

    public static final void onScrolled$11(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((ProductListRecyclerView) aSListenerS3S0100000_7.l0).LJIJJLI();
    }

    public static final void onScrolled$20(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$29(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((C356580Drh) aSListenerS3S0100000_7.l0).LJFF.LJIILJJIL(i, i2);
    }

    public static final void onScrolled$7(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((TabBindAndScrollReactComponent) aSListenerS3S0100000_7.l0).LJJLIIIJL(i2);
    }

    public static final void onScrolled$0(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((C353740Dn7) aSListenerS3S0100000_7.l0).LIZIZ("wallet_cashier_method_page_slide", MapsKt__MapsKt.emptyMap());
    }

    public static final void onScrolled$12(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((C321940Ccv) aSListenerS3S0100000_7.l0).j.LIZ(null, Integer.valueOf(i), true);
    }

    public static final void onScrolled$17(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) aSListenerS3S0100000_7.l0;
        maxHeightRecyclerView.setScrollDy(maxHeightRecyclerView.getScrollDy() + i2);
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$21(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i == 0 && i2 == 0) {
            ((PromoListStyleProductFeedFragment) aSListenerS3S0100000_7.l0).wV();
        }
    }

    public static final void onScrolled$23(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i == 0 && i2 == 0) {
            ((ThemeListStyleFeedFragment) aSListenerS3S0100000_7.l0).vV();
        }
    }

    public static final void onScrolled$24(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 != 0) {
            ((CartPageCallBackComponent) aSListenerS3S0100000_7.l0).LJIIL();
            RecyclerView recyclerView2 = ((CartPageCallBackComponent) aSListenerS3S0100000_7.l0).LJIILJJIL;
            if (recyclerView2 != null) {
                C358900DvR.LIZJ(recyclerView2);
            }
        }
    }

    public static final void onScrolled$25(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        C341290DJk c341290DJk;
        SimilarProductFeedbackView similarProductFeedbackView;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        View view = ((SimilarProductCardVH) aSListenerS3S0100000_7.l0).itemView;
        if ((view instanceof C341290DJk) && (c341290DJk = (C341290DJk) view) != null && (similarProductFeedbackView = c341290DJk.h) != null) {
            similarProductFeedbackView.setVisibility(8);
        }
    }

    public static final void onScrolled$27(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        com.ss.android.ugc.aweme.commerce.sdk.collection.view.MaxHeightRecyclerView maxHeightRecyclerView = (com.ss.android.ugc.aweme.commerce.sdk.collection.view.MaxHeightRecyclerView) aSListenerS3S0100000_7.l0;
        maxHeightRecyclerView.setScrollDy(maxHeightRecyclerView.getScrollDy() + i2);
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$28(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        DoubleFeedProductCardView doubleFeedProductCardView;
        DoubleFeedProductFeedbackView doubleFeedProductFeedbackView;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        View view = ((DoubleFeedProductCardVH) aSListenerS3S0100000_7.l0).itemView;
        if ((view instanceof DoubleFeedProductCardView) && (doubleFeedProductCardView = (DoubleFeedProductCardView) view) != null && (doubleFeedProductFeedbackView = doubleFeedProductCardView.n) != null) {
            doubleFeedProductFeedbackView.setVisibility(8);
        }
    }

    public static final void onScrolled$1(final ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        if (!recyclerView.isInLayout()) {
            C362580E3h c362580E3h = (C362580E3h) aSListenerS3S0100000_7.l0;
            c362580E3h.P4 = true;
            c362580E3h.getTemplateContext().blockLayoutLogOnce$slice_render_release();
            c362580E3h.bindData(c362580E3h.getDataCtx());
            c362580E3h.P4 = false;
            return;
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0E3k
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C362580E3h c362580E3h2 = (C362580E3h) this.a.l0;
                c362580E3h2.P4 = true;
                c362580E3h2.getTemplateContext().blockLayoutLogOnce$slice_render_release();
                c362580E3h2.bindData(c362580E3h2.getDataCtx());
                c362580E3h2.P4 = false;
            }
        });
    }

    public static final void onScrolled$13(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C322170CdI c322170CdI = (C322170CdI) aSListenerS3S0100000_7.l0;
        int i3 = c322170CdI.LIZLLL + i;
        c322170CdI.LIZLLL = i3;
        InterfaceC321340Cbx interfaceC321340Cbx = c322170CdI.LIZIZ;
        if (interfaceC321340Cbx != null) {
            interfaceC321340Cbx.LIZJ(RangesKt___RangesKt.coerceAtMost(1.0f, i3 / C357840Dtj.LIZIZ(70)));
        }
    }

    public static final void onScrolled$18(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        AbstractC342710DOw abstractC342710DOw = (AbstractC342710DOw) aSListenerS3S0100000_7.l0;
        abstractC342710DOw.b += i2;
        Iterator<C0DP7> it = abstractC342710DOw.a.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    public static final void onScrolled$22(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        int measuredHeight;
        ECDraweeView eCDraweeView;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        ECDraweeView eCDraweeView2 = ((ThemeFeedFragment) aSListenerS3S0100000_7.l0).h;
        if (eCDraweeView2 != null) {
            measuredHeight = eCDraweeView2.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        if (iComputeVerticalScrollOffset <= measuredHeight && (eCDraweeView = ((ThemeFeedFragment) aSListenerS3S0100000_7.l0).h) != null) {
            eCDraweeView.setTranslationY(-iComputeVerticalScrollOffset);
        }
    }

    public static final void onScrolled$26(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        C334910Cxq c334910Cxq;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C334840Cxj c334840Cxj = ((HybridViewerDialog) aSListenerS3S0100000_7.l0).bannerIndicator;
        int i3 = i * (c334840Cxj.LJII + c334840Cxj.LJI);
        int i4 = c334840Cxj.LJ + i3;
        int i5 = c334840Cxj.LJIIIIZZ;
        int i6 = i4 / i5;
        c334840Cxj.LJ = i3 % i5;
        c334840Cxj.LJFF += i6;
        RecyclerView recyclerView2 = c334840Cxj.LIZJ;
        if (recyclerView2 != null) {
            recyclerView2.scrollBy(i6, 0);
        }
        RecyclerView recyclerView3 = c334840Cxj.LIZJ;
        RecyclerView.Adapter adapter = null;
        if (recyclerView3 != null) {
            adapter = recyclerView3.getAdapter();
        }
        if ((adapter instanceof C334910Cxq) && (c334910Cxq = (C334910Cxq) adapter) != null) {
            c334910Cxq.LLLLIL(c334840Cxj.LJFF);
        }
    }

    public static final void onScrolled$4(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i2 == 0) {
            return;
        }
        AnchorV3DualStreamFragment anchorV3DualStreamFragment = (AnchorV3DualStreamFragment) aSListenerS3S0100000_7.l0;
        if (anchorV3DualStreamFragment.r) {
            Context context = anchorV3DualStreamFragment.getContext();
            int iVV = ((AnchorV3DualStreamFragment) aSListenerS3S0100000_7.l0).vV();
            C344650DWi c344650DWi = new C344650DWi();
            c344650DWi.a = "selected_comment_page";
            c344650DWi.b = Integer.valueOf(iVV);
            c344650DWi.c = "slide_vertically";
            C343730DSu.LIZ(c344650DWi, context);
            ((AnchorV3DualStreamFragment) aSListenerS3S0100000_7.l0).r = false;
        }
    }

    public static final void onScrolled$5(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        C332080CtH c332080CtH;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        Control control = ((ConfigPageAdapterComponent) aSListenerS3S0100000_7.l0).f.v;
        if (control != null && control.getGulControl() && !C334320Cwt.LJI && (c332080CtH = (C332080CtH) ((ConfigPageAdapterComponent) aSListenerS3S0100000_7.l0).r.getValue()) != null) {
            c332080CtH.LIZ(((ConfigPageAdapterComponent) aSListenerS3S0100000_7.l0).LJJLIIIIJ());
        }
    }

    public static final void onScrolled$10(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        String fractionListenerId;
        V4NativeParams nativeParams;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ECAnchorV3Service.LIZ.getClass();
        CopyOnWriteArrayList<Function2<String, Integer, Unit>> copyOnWriteArrayList = ECAnchorV3Service.LIZJ;
        BaseProductDetailPage baseProductDetailPage = (BaseProductDetailPage) aSListenerS3S0100000_7.l0;
        Iterator<Function2<String, Integer, Unit>> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Function2<String, Integer, Unit> next = it.next();
            AnchorV4Param anchorV4Param = baseProductDetailPage.f;
            if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
                fractionListenerId = nativeParams.getFractionListenerId();
            } else {
                fractionListenerId = null;
            }
            next.invoke(fractionListenerId, Integer.valueOf(i2));
        }
        ((BaseProductDetailPage) aSListenerS3S0100000_7.l0).h.LIZ(recyclerView, i2);
    }

    public static final void onScrolled$15(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        SlcRenderContext slcRenderContext;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (C355360Dpj.LIZIZ && i2 != 0) {
            Integer numLIZ = C355360Dpj.LIZ();
            if (numLIZ != null) {
                int iIntValue = numLIZ.intValue();
                Function1<? super Integer, Unit> function1 = C355360Dpj.LIZJ;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(iIntValue));
                }
            }
            C355360Dpj.LIZIZ = false;
        }
        if (Math.abs(i2) > 0 && (slcRenderContext = ((BuyNowFragment) aSListenerS3S0100000_7.l0).q) != null) {
            slcRenderContext.clearFocus(true);
        }
        C353740Dn7 c353740Dn7 = ((BuyNowFragment) aSListenerS3S0100000_7.l0).xV().c;
        c353740Dn7.getClass();
        if ((i > 0 || i2 > 0) && !c353740Dn7.LJI) {
            c353740Dn7.LJ.doEventAction("order_submit_slide", new Pair[0]);
            c353740Dn7.LJ.LIZIZ(TuplesKt.to("open_status", "slide"));
            c353740Dn7.LJI = true;
        }
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$16(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        final C352840Dlf c352840Dlf = (C352840Dlf) aSListenerS3S0100000_7.l0;
        c352840Dlf.getClass();
        RecyclerView.LayoutManager layoutManager = c352840Dlf.LJ.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int top = 0;
        if (linearLayoutManager.findFirstVisibleItemPosition() == 0) {
            z = true;
        } else {
            z = false;
        }
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(0);
        if (viewFindViewByPosition != null) {
            top = viewFindViewByPosition.getTop();
        }
        if (!c352840Dlf.LJFF && z && (-top) > C357840Dtj.LIZIZ(8)) {
            TimonTransmit.android_view_View_post(c352840Dlf.LJ, new Runnable() { // from class: X.0Dlg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C352840Dlf c352840Dlf2 = c352840Dlf;
                    c352840Dlf2.LJFF = true;
                    c352840Dlf2.LIZ(true);
                    C352840Dlf c352840Dlf3 = c352840Dlf;
                    if (c352840Dlf3.LJI) {
                        c352840Dlf3.LJ.setPadding(0, 0, 0, C357840Dtj.LIZIZ(Integer.valueOf(c352840Dlf3.LJII)));
                    }
                }
            });
        } else {
            if (!c352840Dlf.LJFF || !z || (-top) >= C357840Dtj.LIZIZ(8)) {
                return;
            }
            TimonTransmit.android_view_View_post(c352840Dlf.LJ, new Runnable() { // from class: X.0Dlh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C352840Dlf c352840Dlf2 = c352840Dlf;
                    c352840Dlf2.LJFF = false;
                    c352840Dlf2.LIZ(false);
                    C352840Dlf c352840Dlf3 = c352840Dlf;
                    if (c352840Dlf3.LJI) {
                        c352840Dlf3.LJ.setPadding(0, 0, 0, 0);
                    }
                }
            });
        }
    }

    public static final void onScrolled$3(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if (((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() != 0) {
            return;
        }
        RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        View viewFindViewByPosition = layoutManager2.findViewByPosition(0);
        if (viewFindViewByPosition == null) {
            return;
        }
        int height = viewFindViewByPosition.getHeight();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        if (iComputeVerticalScrollOffset >= height) {
            iComputeVerticalScrollOffset = height;
        }
        ((DiamondRankDialog) aSListenerS3S0100000_7.l0).findViewById(R.id.bxr).setAlpha(1.0f - (iComputeVerticalScrollOffset / height));
    }

    public static final void onScrolled$6(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        C332080CtH c332080CtH;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
            GulComponent gulComponent = (GulComponent) aSListenerS3S0100000_7.l0;
            if (!gulComponent.d && (c332080CtH = (C332080CtH) gulComponent.i.getValue()) != null) {
                c332080CtH.LIZ(staggeredGridLayoutManager);
            }
            if (!gulComponent.f) {
                int[] iArr = C332600Cu7.LIZ;
                staggeredGridLayoutManager.findLastVisibleItemPositions(iArr);
                int itemCount = staggeredGridLayoutManager.getItemCount();
                if (itemCount > 3 && (itemCount - 1) - iArr[0] <= 3) {
                    gulComponent.LJJLI();
                }
            }
        }
    }

    public static final void onScrolled$8(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        String fractionListenerId;
        V4NativeParams nativeParams;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ECAnchorV3Service.LIZ.getClass();
        CopyOnWriteArrayList<Function2<String, Integer, Unit>> copyOnWriteArrayList = ECAnchorV3Service.LIZJ;
        AnchorV4Fragment anchorV4Fragment = (AnchorV4Fragment) aSListenerS3S0100000_7.l0;
        Iterator<Function2<String, Integer, Unit>> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Function2<String, Integer, Unit> next = it.next();
            AnchorV4Param anchorV4Param = anchorV4Fragment.getAnchorV4Param();
            if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
                fractionListenerId = nativeParams.getFractionListenerId();
            } else {
                fractionListenerId = null;
            }
            next.invoke(fractionListenerId, Integer.valueOf(i2));
        }
        IPageStateListenerHelper iPageStateListenerHelper = ((AnchorV4Fragment) aSListenerS3S0100000_7.l0).getViewModel().G2;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onPageScroll(i2);
        }
    }

    public static final void onScrolled$9(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        String fractionListenerId;
        V4NativeParams nativeParams;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ECAnchorV3Service.LIZ.getClass();
        CopyOnWriteArrayList<Function2<String, Integer, Unit>> copyOnWriteArrayList = ECAnchorV3Service.LIZJ;
        AnchorV4Activity anchorV4Activity = (AnchorV4Activity) aSListenerS3S0100000_7.l0;
        Iterator<Function2<String, Integer, Unit>> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Function2<String, Integer, Unit> next = it.next();
            AnchorV4Param anchorV4ParamZ3 = anchorV4Activity.Z3();
            if (anchorV4ParamZ3 != null && (nativeParams = anchorV4ParamZ3.getNativeParams()) != null) {
                fractionListenerId = nativeParams.getFractionListenerId();
            } else {
                fractionListenerId = null;
            }
            next.invoke(fractionListenerId, Integer.valueOf(i2));
        }
        IPageStateListenerHelper iPageStateListenerHelper = ((AnchorV4Activity) aSListenerS3S0100000_7.l0).h4().G2;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onPageScroll(i2);
        }
    }

    public static final void onScrolled$19(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView rv, int i, int i2) {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView.LayoutManager layoutManager2;
        LinearLayoutManager linearLayoutManager;
        View viewFindCenterView;
        C0DE8 anchorInflowFeedItem;
        BaseCardDetailView baseCardDetailView;
        C0DE8 anchorInflowFeedItem2;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        String productId;
        Intrinsics.checkNotNullParameter(rv, "rv");
        RecyclerView recyclerView = ((ProductFeedContentFragment) aSListenerS3S0100000_7.l0).h;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        OrientationHelper orientationHelperCreateVerticalHelper = OrientationHelper.createVerticalHelper(layoutManager);
        RecyclerView recyclerView2 = ((ProductFeedContentFragment) aSListenerS3S0100000_7.l0).h;
        if (recyclerView2 != null) {
            layoutManager2 = recyclerView2.getLayoutManager();
        } else {
            layoutManager2 = null;
        }
        if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager2) != null) {
            ProductFeedContentFragment productFeedContentFragment = (ProductFeedContentFragment) aSListenerS3S0100000_7.l0;
            RecyclerView recyclerView3 = productFeedContentFragment.h;
            if (recyclerView3 != null) {
                Intrinsics.checkNotNull(orientationHelperCreateVerticalHelper);
                viewFindCenterView = RecyclerViewExtensionKt.findCenterView(recyclerView3, orientationHelperCreateVerticalHelper, 1);
            } else {
                viewFindCenterView = null;
            }
            if ((viewFindCenterView instanceof BaseCardDetailView) && !Intrinsics.areEqual(productFeedContentFragment.l, viewFindCenterView)) {
                productFeedContentFragment.l = (BaseCardDetailView) viewFindCenterView;
            }
            BaseCardDetailView baseCardDetailView2 = productFeedContentFragment.l;
            if (baseCardDetailView2 != null && (anchorInflowFeedItem = baseCardDetailView2.getAnchorInflowFeedItem()) != null && anchorInflowFeedItem.LJIJJLI && (baseCardDetailView = productFeedContentFragment.l) != null && (anchorInflowFeedItem2 = baseCardDetailView.getAnchorInflowFeedItem()) != null && (promotionLJFF = anchorInflowFeedItem2.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null && (productId = baseInfo.getProductId()) != null && AnchorV3ParamKt.isNotNullOrEmpty(productId)) {
                ((ArrayList) productFeedContentFragment.xV().f7123X).add(productId);
            }
            productFeedContentFragment.xV().B = null;
            int iMax = Math.max(linearLayoutManager.findLastVisibleItemPosition() - 2, -1);
            C0DF7 c0df7 = productFeedContentFragment.r;
            if (c0df7 != null) {
                int iMax2 = Math.max(c0df7.LJFF.size() - 1, 0);
                int iMin = Math.min(iMax, iMax2);
                if (c0df7.LIZLLL < iMin) {
                    c0df7.LIZLLL = iMin;
                }
                if (iMin == iMax2 - 2) {
                    c0df7.LIZIZ.ml1(C0DBN.LIZ(c0df7.LJI, c0df7.LJFF), false);
                }
            }
        }
        ProductFeedContentFragment productFeedContentFragment2 = (ProductFeedContentFragment) aSListenerS3S0100000_7.l0;
        int i3 = productFeedContentFragment2.n + i2;
        productFeedContentFragment2.n = i3;
        InnerFeedPageRightWidget innerFeedPageRightWidget = productFeedContentFragment2.f;
        if (innerFeedPageRightWidget != null) {
            innerFeedPageRightWidget.LIZIZ(i3);
        }
        IPageStateListenerHelper iPageStateListenerHelper = ((ProductFeedContentFragment) aSListenerS3S0100000_7.l0).G;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onPageScroll(i2);
        }
    }

    public static final void onScrolled$30(ASListenerS3S0100000_7 aSListenerS3S0100000_7, RecyclerView recyclerView, int i, int i2) {
        int lastScaleIndex;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        boolean zL9 = ((C330580Cqr) aSListenerS3S0100000_7.l0).a.L9(null, null);
        int childCount = recyclerView.getChildCount();
        Integer numValueOf2 = null;
        View view = null;
        int i3 = 0;
        while (true) {
            if (i3 >= childCount) {
                break;
            }
            View childAt = recyclerView.getChildAt(i3);
            if (i3 == 0) {
                AnchorV4VM anchorV4VM = ((C330580Cqr) aSListenerS3S0100000_7.l0).a.getAnchorV4VM();
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager != null) {
                    numValueOf = Integer.valueOf(layoutManager.getPosition(childAt));
                } else {
                    numValueOf = null;
                }
                anchorV4VM.Ll1(false, true, numValueOf, Integer.valueOf((int) childAt.getX()));
            }
            if (childAt.getX() >= 0.0f && childAt.getX() < recyclerView.getRight() && childAt.getWidth() > 0) {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
                if (numValueOf2 == null) {
                    numValueOf2 = Integer.valueOf(childAdapterPosition);
                    view = childAt;
                }
                if (!zL9) {
                    break;
                }
                AnchorV4HeadV2VO anchorV4HeadV2VORS = ((C330580Cqr) aSListenerS3S0100000_7.l0).a.rS();
                if (anchorV4HeadV2VORS != null) {
                    lastScaleIndex = anchorV4HeadV2VORS.getLastScaleIndex();
                } else {
                    lastScaleIndex = 0;
                }
                if (childAdapterPosition == lastScaleIndex + 1) {
                    numValueOf2 = Integer.valueOf(childAdapterPosition);
                    view = childAt;
                    break;
                }
            }
            i3++;
        }
        if (numValueOf2 != null && view != null) {
            C330580Cqr c330580Cqr = (C330580Cqr) aSListenerS3S0100000_7.l0;
            c330580Cqr.k = view;
            c330580Cqr.b.LJIIZILJ(numValueOf2.intValue(), view, Integer.valueOf(i));
        }
    }
}
