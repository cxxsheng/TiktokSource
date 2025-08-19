package Y;

import X.AbstractC620810OGm;
import X.C0N79;
import X.C0NE6;
import X.C0NGJ;
import X.C0NK1;
import X.C0NK3;
import X.C0NK9;
import X.C0NMQ;
import X.C0NT8;
import X.C0OGK;
import X.C0OGR;
import X.C0OGW;
import X.C0OHQ;
import X.C2330211G3c;
import X.C585300Mqj;
import X.C587600MuR;
import X.C592660N6f;
import X.C592670N6g;
import X.C596120NJn;
import X.C596830NMg;
import X.C597070NNe;
import X.C598380NSf;
import X.C598700NTl;
import X.C598750NTq;
import X.C600270NZm;
import X.C602430NdG;
import X.C605410Ni4;
import X.C608120NmR;
import X.C612460NtR;
import X.C615660Nyb;
import X.C615670Nyc;
import X.C620800OGl;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.PkItemExposeRecyclerView;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.ui.MediaLinkAnchorItemExposeRecyclerView;
import com.bytedance.android.livesdk.livecommerce.livereplay.viewmodel.AbsECScrollProductCardBaseVideModel;
import com.bytedance.android.livesdk.livecommerce.playback.list.card.PlaybackPromotionListContainerPresenter;
import com.bytedance.android.livesdk.livecommerce.playback.list.repository.PlaybackPromotionListDataSource;
import com.bytedance.android.shopping.anchorv4.perf.preload.PdpPreloadHandle;
import com.bytedance.android.shopping.api.mall.model.BffBizInfo;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.api.mall.multitab.ability.IMultiTabScrollAbility;
import com.bytedance.android.shopping.mall.homepage.card.headercard.widget.RVIndicator;
import com.bytedance.android.shopping.store.aggregate.presenter.ShopAggregatePageProductListPresenter;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
import com.bytedance.android.shopping.store.home.view.TopSheetLayout;
import com.bytedance.android.shopping.store.hybridproduct.extension.ShopHybridTabExtKt;
import com.bytedance.android.shopping.store.mall.follows.presenter.FollowStorePresenter;
import com.bytedance.android.shopping.store.shopfeed.presenter.ECShopFlowShopListPresenter;
import com.bytedance.android.shopping.store.shopfeed.presenter.ECShopMomentFlowListPresenter;
import com.bytedance.android.window.shop.holder.footer.FooterStatus;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.innerflow.ECWindowInnerFlowViewModel;
import com.bytedance.android.window.shop.innerflow.presenter.ECWindowInnerFlowListPresenter;
import com.bytedance.android.window.shop.product.pinrecyclerview.ECRecyclerViewPinnableLayout;
import com.bytedance.android.window.shop.widget.ECShopRecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallEntranceFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallIndustryMultiTabConfigModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.MallFollowContext;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowBackTopComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowDataComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowMixListComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.FollowImpressionAPI;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MHFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.event.EventActionImpl;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.StickyRecyclerView;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.component.MPFMallComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.channel.hybrid.component.ECMTHybridPageAnnieComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view.ECMallSubChannelFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public class ASListenerS7S0100000_14 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 4:
            case 7:
            case 11:
            case 12:
            case 13:
            case 14:
            case 16:
            case 19:
            case 20:
            case 24:
            case MotionEventCompat.AXIS_TILT /* 25 */:
            case 29:
            case 30:
            case 31:
            case 32:
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 15:
                onScrollStateChanged$9(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onScrollStateChanged$10(this, recyclerView, i);
                break;
            case 18:
                onScrollStateChanged$11(this, recyclerView, i);
                break;
            case 21:
                onScrollStateChanged$12(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onScrollStateChanged$13(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onScrollStateChanged$14(this, recyclerView, i);
                break;
            case 26:
                onScrollStateChanged$15(this, recyclerView, i);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onScrollStateChanged$16(this, recyclerView, i);
                break;
            case 28:
                onScrollStateChanged$17(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onScrollStateChanged$18(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onScrollStateChanged$19(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onScrollStateChanged$20(this, recyclerView, i);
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
            case 2:
            case 3:
            case 5:
            case 8:
            case 9:
            case 10:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case 18:
            case 21:
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 4:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 6:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 7:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 11:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 12:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 13:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 14:
                onScrolled$7(this, recyclerView, i, i2);
                break;
            case 15:
                onScrolled$8(this, recyclerView, i, i2);
                break;
            case 16:
                onScrolled$9(this, recyclerView, i, i2);
                break;
            case 19:
                onScrolled$10(this, recyclerView, i, i2);
                break;
            case 20:
                onScrolled$11(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onScrolled$12(this, recyclerView, i, i2);
                break;
            case 24:
                onScrolled$13(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onScrolled$14(this, recyclerView, i, i2);
                break;
            case 26:
                onScrolled$15(this, recyclerView, i, i2);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onScrolled$16(this, recyclerView, i, i2);
                break;
            case 28:
                onScrolled$17(this, recyclerView, i, i2);
                break;
            case 29:
                onScrolled$18(this, recyclerView, i, i2);
                break;
            case 30:
                onScrolled$19(this, recyclerView, i, i2);
                break;
            case 31:
                onScrolled$20(this, recyclerView, i, i2);
                break;
            case 32:
                onScrolled$21(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onScrolled$22(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onScrolled$23(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onScrolled$24(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS7S0100000_14(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$1(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            ((C608120NmR) aSListenerS7S0100000_14.l0).LIZ();
        }
    }

    public static final void onScrollStateChanged$15(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$4(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            ((PdpPreloadHandle) aSListenerS7S0100000_14.l0).LIZJ();
        }
    }

    public static final void onScrollStateChanged$7(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            ((C596830NMg) aSListenerS7S0100000_14.l0).LIZ();
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            ((ECHybridRecyclerView) aSListenerS7S0100000_14.l0).V0 = System.currentTimeMillis();
        }
    }

    public static final void onScrollStateChanged$19(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((ECRecyclerViewPinnableLayout) aSListenerS7S0100000_14.l0).h.clear();
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0 && i != 1 && i != 2) {
            return;
        }
        ((PkItemExposeRecyclerView) aSListenerS7S0100000_14.l0).LJIJJLI();
    }

    public static final void onScrollStateChanged$20(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0 && i != 1 && i != 2) {
            return;
        }
        ((MediaLinkAnchorItemExposeRecyclerView) aSListenerS7S0100000_14.l0).LJIJJLI();
    }

    public static final void onScrollStateChanged$3(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C2330211G3c.LIZLLL((AbsECScrollProductCardBaseVideModel) aSListenerS7S0100000_14.l0, new C0OHQ(i));
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$8(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        TopSheetLayout topSheetLayout = (TopSheetLayout) aSListenerS7S0100000_14.l0;
        if (topSheetLayout.s != 2) {
            topSheetLayout.LIZJ(i);
        }
    }

    public static final void onScrollStateChanged$10(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        Object systemService = ((C612460NtR) aSListenerS7S0100000_14.l0).getQContext().activity().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(((C612460NtR) aSListenerS7S0100000_14.l0).getView().getWindowToken(), 2);
    }

    public static final void onScrollStateChanged$11(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((C598700NTl) aSListenerS7S0100000_14.l0).LLJJL();
            return;
        }
        C598380NSf c598380NSf = ((C598700NTl) aSListenerS7S0100000_14.l0).a;
        if (c598380NSf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c598380NSf = null;
        }
        c598380NSf.i = true;
    }

    public static final void onScrollStateChanged$14(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((C598750NTq) aSListenerS7S0100000_14.l0).LLJJL();
            return;
        }
        C0NT8 c0nt8 = ((C598750NTq) aSListenerS7S0100000_14.l0).a;
        if (c0nt8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nt8 = null;
        }
        c0nt8.i = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrollStateChanged$17(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        Iterator<RecyclerView.OnScrollListener> it = ((MallFollowContext) ((MallFollowMixListComponent) aSListenerS7S0100000_14.l0).LIZLLL()).LJIIIZ.iterator();
        while (it.hasNext()) {
            it.next().onScrollStateChanged(recyclerView, i);
        }
    }

    public static final void onScrollStateChanged$18(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i != 1 && i != 2) {
                return;
            }
            C0N79 c0n79 = (C0N79) aSListenerS7S0100000_14.l0;
            if (c0n79.LIZLLL) {
                return;
            }
            c0n79.LIZJ.start();
            ((C0N79) aSListenerS7S0100000_14.l0).LIZLLL = true;
            return;
        }
        ((C0N79) aSListenerS7S0100000_14.l0).LIZJ.stop();
        ((C0N79) aSListenerS7S0100000_14.l0).LIZLLL = false;
    }

    public static final void onScrollStateChanged$9(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && ((C596120NJn) aSListenerS7S0100000_14.l0).LLJLIL().dl1()) {
            C596120NJn c596120NJn = (C596120NJn) aSListenerS7S0100000_14.l0;
            if (c596120NJn.g < 0) {
                z = true;
            } else {
                z = false;
            }
            c596120NJn.LLJLLL(z, false, false);
        }
    }

    public static final void onScrollStateChanged$12(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 1) {
            return;
        }
        BaseWindowTabViewModel baseWindowTabViewModel = ((C600270NZm) aSListenerS7S0100000_14.l0).c;
        C605410Ni4<String> dataKey = C600270NZm.f;
        baseWindowTabViewModel.getClass();
        Intrinsics.checkNotNullParameter(dataKey, "dataKey");
        String str = (String) baseWindowTabViewModel.l.LIZ(dataKey);
        if (str != null && !StringsKt__StringsKt.isBlank(str) && ((C600270NZm) aSListenerS7S0100000_14.l0).c.cl1(C600270NZm.e, str)) {
            ((C600270NZm) aSListenerS7S0100000_14.l0).c.doAnyEventAction("store_product_tab_scrolled", MapsKt__MapsKt.mapOf(TuplesKt.to("request_id", str), TuplesKt.to("sec_author_id", ((C600270NZm) aSListenerS7S0100000_14.l0).b), TuplesKt.to("store_type", "window")), new Pair[0]);
        }
    }

    public static final void onScrollStateChanged$13(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            return;
        }
        Boolean value = ((ECWindowInnerFlowViewModel) ((ECWindowInnerFlowListPresenter) aSListenerS7S0100000_14.l0).f.getValue()).d.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            return;
        }
        ((ECWindowInnerFlowListPresenter) aSListenerS7S0100000_14.l0).getClass();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null && (layoutManager instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() > 0) {
            ((ECWindowInnerFlowViewModel) ((ECWindowInnerFlowListPresenter) aSListenerS7S0100000_14.l0).f.getValue()).d.setValue(bool);
        }
    }

    public static final void onScrollStateChanged$5(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        View view;
        View view2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 1 && i != 2) {
            if (!((C585300Mqj) aSListenerS7S0100000_14.l0).LJIILIIL().LJIJJ() && (view2 = ((C585300Mqj) aSListenerS7S0100000_14.l0).b) != null) {
                view2.setAlpha(1.0f);
            }
        } else if (!((C585300Mqj) aSListenerS7S0100000_14.l0).LJIILIIL().LJIJJ() && (view = ((C585300Mqj) aSListenerS7S0100000_14.l0).b) != null) {
            view.setAlpha(0.3f);
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C587600MuR c587600MuR = C587600MuR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollStateChanged: ");
        sb.append(i);
        ECMallLogUtil.LIZLLL(c587600MuR, StringBuilderCache.release(sb));
    }

    public static final void onScrollStateChanged$6(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        float f;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ShopAggregatePageProductListPresenter shopAggregatePageProductListPresenter = (ShopAggregatePageProductListPresenter) aSListenerS7S0100000_14.l0;
        if (shopAggregatePageProductListPresenter.c == null) {
            return;
        }
        Animator animator = shopAggregatePageProductListPresenter.d;
        if (animator != null) {
            animator.cancel();
        }
        ShopAggregatePageProductListPresenter shopAggregatePageProductListPresenter2 = (ShopAggregatePageProductListPresenter) aSListenerS7S0100000_14.l0;
        float[] fArr = new float[2];
        View view = shopAggregatePageProductListPresenter2.c;
        Intrinsics.checkNotNull(view);
        fArr[0] = view.getAlpha();
        if (i == 0) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        fArr[1] = f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        ShopAggregatePageProductListPresenter shopAggregatePageProductListPresenter3 = (ShopAggregatePageProductListPresenter) aSListenerS7S0100000_14.l0;
        valueAnimatorOfFloat.setDuration(240L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS199S0100000_14(shopAggregatePageProductListPresenter3, 11));
        valueAnimatorOfFloat.start();
        shopAggregatePageProductListPresenter2.d = valueAnimatorOfFloat;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrollStateChanged$16(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i) {
        Map<String, Object> bizIdentity;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            if (!((MallIndustryMultiTabConfigModel) ((MallFollowContext) ((MallFollowDataComponent) aSListenerS7S0100000_14.l0).LIZLLL()).LJIILJJIL.getValue()).getDisableIndustryFollowCommonImpression()) {
                ArrayDeque<String> arrayDeque = ((MallFollowContext) ((MallFollowDataComponent) aSListenerS7S0100000_14.l0).LIZLLL()).LJIILIIL;
                MallFollowContext mallFollowContext = (MallFollowContext) ((MallFollowDataComponent) aSListenerS7S0100000_14.l0).LIZLLL();
                ArrayDeque<String> arrayDeque2 = new ArrayDeque<>();
                mallFollowContext.getClass();
                mallFollowContext.LJIILIIL = arrayDeque2;
                C592670N6g c592670N6g = FollowImpressionAPI.LIZ;
                String str = ((MallFollowContext) ((MallFollowDataComponent) aSListenerS7S0100000_14.l0).LIZLLL()).LJFF;
                BffBizInfo bffBizInfo = ((MallFollowDataComponent) aSListenerS7S0100000_14.l0).e;
                if (bffBizInfo != null) {
                    bizIdentity = bffBizInfo.getBizIdentity();
                } else {
                    bizIdentity = null;
                }
                C592660N6f c592660N6f = new C592660N6f((MallFollowDataComponent) aSListenerS7S0100000_14.l0, arrayDeque);
                c592670N6g.getClass();
                C592670N6g.LIZ(arrayDeque, str, bizIdentity, c592660N6f);
                return;
            }
            MallFollowContext mallFollowContext2 = (MallFollowContext) ((MallFollowDataComponent) aSListenerS7S0100000_14.l0).LIZLLL();
            ArrayDeque<String> arrayDeque3 = new ArrayDeque<>();
            mallFollowContext2.getClass();
            mallFollowContext2.LJIILIIL = arrayDeque3;
        }
    }

    public static final void onScrolled$0(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$16(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$13(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        MallBackViewComponent mallBackViewComponent = ((ShoppingMallBottomEntranceFragment) aSListenerS7S0100000_14.l0).F;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.LJIIL(i2);
        }
    }

    public static final void onScrolled$14(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        MallBackViewComponent mallBackViewComponent = ((ShoppingMallEntranceFragment) aSListenerS7S0100000_14.l0).F;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.LJIIL(i2);
        }
    }

    public static final void onScrolled$18(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        MallBackViewComponent mallBackViewComponent = ((MHFMiddleware) aSListenerS7S0100000_14.l0).LIZLLL;
        if (mallBackViewComponent != null) {
            mallBackViewComponent.LJIIL(i2);
        }
    }

    public static final void onScrolled$21(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        IMultiTabScrollAbility iMultiTabScrollAbility = IMultiTabScrollAbility.Companion.get(((ECMTHybridPageAnnieComponent) aSListenerS7S0100000_14.l0).LIZJ().getActivity());
        if (iMultiTabScrollAbility != null) {
            iMultiTabScrollAbility.onScrolled(i2);
        }
    }

    public static final void onScrolled$22(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        IMultiTabScrollAbility iMultiTabScrollAbility = IMultiTabScrollAbility.Companion.get(((ECMallSubChannelFragment) aSListenerS7S0100000_14.l0).getActivity());
        if (iMultiTabScrollAbility != null) {
            iMultiTabScrollAbility.onScrolled(i2);
        }
    }

    public static final void onScrolled$9(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        IMultiTabScrollAbility iMultiTabScrollAbility = IMultiTabScrollAbility.Companion.get(((FollowStorePresenter) aSListenerS7S0100000_14.l0).getFragment().getActivity());
        if (iMultiTabScrollAbility != null) {
            iMultiTabScrollAbility.onScrolled(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrolled$15(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (((MallFollowContext) ((MallFollowBackTopComponent) aSListenerS7S0100000_14.l0).LIZLLL()).LJIIJJI > 3000) {
            View view = ((MallFollowBackTopComponent) aSListenerS7S0100000_14.l0).d;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = ((MallFollowBackTopComponent) aSListenerS7S0100000_14.l0).d;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public static final void onScrolled$19(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        StickyRecyclerView stickyRecyclerView = (StickyRecyclerView) aSListenerS7S0100000_14.l0;
        if (stickyRecyclerView.a && stickyRecyclerView.getLayoutManager() != null && ((StickyRecyclerView) aSListenerS7S0100000_14.l0).getAdapter() != null) {
            ((StickyRecyclerView) aSListenerS7S0100000_14.l0).setStickyView(false);
        }
    }

    public static final void onScrolled$20(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        MPFMallComponent mPFMallComponent = (MPFMallComponent) aSListenerS7S0100000_14.l0;
        mPFMallComponent.a = Math.max(0, mPFMallComponent.a + i2);
        if (recyclerView.computeVerticalScrollOffset() <= 0) {
            ((MPFMallComponent) aSListenerS7S0100000_14.l0).a = 0;
        }
        C0NE6.d4.getClass();
        C0NE6 c0ne6LIZ = C0NGJ.LIZ();
        if (c0ne6LIZ != null) {
            c0ne6LIZ.vK0(UnitUtils.px2dp(((MPFMallComponent) aSListenerS7S0100000_14.l0).a));
        }
    }

    public static final void onScrolled$23(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        long jCurrentTimeMillis = System.currentTimeMillis();
        RVIndicator rVIndicator = (RVIndicator) aSListenerS7S0100000_14.l0;
        if (jCurrentTimeMillis - rVIndicator.h < rVIndicator.g) {
            return;
        }
        rVIndicator.h = System.currentTimeMillis();
        ((RVIndicator) aSListenerS7S0100000_14.l0).setProgress((recyclerView.computeHorizontalScrollOffset() * 1.0f) / (recyclerView.computeHorizontalScrollRange() - recyclerView.computeHorizontalScrollExtent()));
    }

    public static final void onScrolled$3(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel = ((ShopAggregatePageProductListPresenter) aSListenerS7S0100000_14.l0).a;
        Integer numValueOf = null;
        if (shopAggregatePageProductViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopAggregatePageProductViewModel = null;
        }
        C602430NdG<Integer> c602430NdG = shopAggregatePageProductViewModel.u;
        Integer value = c602430NdG.getValue();
        if (value != null) {
            numValueOf = Integer.valueOf(value.intValue() + i2);
        }
        c602430NdG.setValue(numValueOf);
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$5(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        int iLIZIZ = C597070NNe.LIZIZ(((C0NMQ) aSListenerS7S0100000_14.l0).j);
        int iLIZ = C597070NNe.LIZ(((C0NMQ) aSListenerS7S0100000_14.l0).j);
        C0NMQ c0nmq = (C0NMQ) aSListenerS7S0100000_14.l0;
        if (c0nmq.l <= 0) {
            int i3 = (iLIZIZ - iLIZ) + 1;
            if (i3 > 1) {
                c0nmq.l = i3;
                return;
            }
            return;
        }
        ShopHybridTabExtKt.LJFF(c0nmq, iLIZ);
    }

    public static final void onScrolled$1(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        MutableLiveData<PlaybackPromotionListDataSource> mutableLiveData;
        PlaybackPromotionListDataSource value;
        Pair<? extends C620800OGl<Integer>, ? extends AbstractC620810OGm<Integer, C0OGW>> pair;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i2 > 0 && recyclerView.computeVerticalScrollExtent() + recyclerView.computeVerticalScrollOffset() >= recyclerView.computeVerticalScrollRange()) {
            C0OGK c0ogk = (C0OGK) ((PlaybackPromotionListContainerPresenter) aSListenerS7S0100000_14.l0).a.getValue();
            if (c0ogk.f != PlaybackPromotionListDataSource.LoadState.LOADING && (mutableLiveData = ((C0OGR) c0ogk.h.getValue()).LIZLLL) != null && (value = mutableLiveData.getValue()) != null && (pair = value.LJIIIZ) != null) {
                value.LJIILJJIL(pair.getSecond(), pair.getFirst());
            }
        }
    }

    public static final void onScrolled$12(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        int iFindLastVisibleItemPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((ECWindowInnerFlowListPresenter) aSListenerS7S0100000_14.l0).getClass();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null && (layoutManager instanceof LinearLayoutManager)) {
            iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        } else {
            iFindLastVisibleItemPosition = -1;
        }
        ECWindowInnerFlowListPresenter eCWindowInnerFlowListPresenter = (ECWindowInnerFlowListPresenter) aSListenerS7S0100000_14.l0;
        if (!eCWindowInnerFlowListPresenter.c && !eCWindowInnerFlowListPresenter.b) {
            Intrinsics.checkNotNull(recyclerView.getLayoutManager(), "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (iFindLastVisibleItemPosition >= r1.getItemCount() - 5) {
                ((ECWindowInnerFlowListPresenter) aSListenerS7S0100000_14.l0).V();
                if (!((ECWindowInnerFlowListPresenter) aSListenerS7S0100000_14.l0).b) {
                    if (i == 0 && i2 == 0 && recyclerView.getScrollState() == 0) {
                        return;
                    }
                    ((ECWindowInnerFlowListPresenter) aSListenerS7S0100000_14.l0).T().LLLLJI(FooterStatus.LOADING);
                }
            }
        }
    }

    public static final void onScrolled$2(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (((C585300Mqj) aSListenerS7S0100000_14.l0).LJIILIIL().LIZ.C2 > 3000) {
            View view = ((C585300Mqj) aSListenerS7S0100000_14.l0).b;
            if (view != null) {
                view.setVisibility(0);
            }
            C585300Mqj c585300Mqj = (C585300Mqj) aSListenerS7S0100000_14.l0;
            if (!c585300Mqj.e) {
                c585300Mqj.e = true;
                c585300Mqj.LJIILIIL().LIZ.wW(MapsKt__MapsKt.mapOf(TuplesKt.to("eventName", "show_ecom_button"), TuplesKt.to("params", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("module_name", "回到顶部"))), TuplesKt.to("btm", "c0.d0")));
                return;
            }
            return;
        }
        View view2 = ((C585300Mqj) aSListenerS7S0100000_14.l0).b;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public static final void onScrolled$7(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        Integer itemType;
        int iIntValue;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C602430NdG<Integer> c602430NdG = ((C0NMQ) aSListenerS7S0100000_14.l0).LLJL().E;
        ECHybridListEngine eCHybridListEngine = ((C0NMQ) aSListenerS7S0100000_14.l0).j;
        int iLIZIZ = C597070NNe.LIZIZ(eCHybridListEngine);
        int i3 = 0;
        if (iLIZIZ >= 0) {
            int i4 = 0;
            while (true) {
                if (eCHybridListEngine != null) {
                    ECHybridListItemVO dataByPosition = eCHybridListEngine.getDataByPosition(i3);
                    if (dataByPosition != null && (itemType = dataByPosition.getItemType()) != null && ((iIntValue = itemType.intValue()) == ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD.getType() || iIntValue == ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_SINGLE.getType() || iIntValue == ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD.getType() || iIntValue == ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE.getType() || iIntValue == ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_NEW.getType() || iIntValue == ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE_NEW.getType())) {
                        i4++;
                    }
                }
                if (i3 == iLIZIZ) {
                    break;
                } else {
                    i3++;
                }
            }
            i3 = i4;
        }
        c602430NdG.setValue(Integer.valueOf(i3));
    }

    public static final void onScrolled$8(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C596120NJn c596120NJn = (C596120NJn) aSListenerS7S0100000_14.l0;
        c596120NJn.g += i2;
        if (!c596120NJn.LLJLIL().dl1()) {
            C596120NJn c596120NJn2 = (C596120NJn) aSListenerS7S0100000_14.l0;
            boolean z = true;
            if (c596120NJn2.LLJLIL().bl1() != null) {
                if (SystemClock.elapsedRealtime() - c596120NJn2.c < r0.LIZ()) {
                    return;
                }
            }
            ((C596120NJn) aSListenerS7S0100000_14.l0).c = SystemClock.elapsedRealtime();
            C596120NJn c596120NJn3 = (C596120NJn) aSListenerS7S0100000_14.l0;
            if (i2 <= 0) {
                z = false;
            }
            c596120NJn3.LLJLLL(z, false, false);
        }
    }

    public static final void onScrolled$10(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        String str;
        C0NK3 c0nk3;
        C0NK3 c0nk32;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        try {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                ECShopFlowShopListPresenter eCShopFlowShopListPresenter = (ECShopFlowShopListPresenter) aSListenerS7S0100000_14.l0;
                if (i2 > 0) {
                    str = "up";
                } else {
                    str = "down";
                }
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                ((C615660Nyb) eCShopFlowShopListPresenter.d.getValue()).e = iFindFirstVisibleItemPosition;
                ECLogService.INSTANCE.tag("ECShopFeedShopListPresenter").d("onScrollListener onScrolled currentCardIndex: " + iFindFirstVisibleItemPosition + ", dy: " + i2);
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                if ((viewFindViewByPosition instanceof C0NK3) && (c0nk32 = (C0NK3) viewFindViewByPosition) != null) {
                    ECShopFlowShopListPresenter.T(c0nk32, recyclerView, str);
                }
                View viewFindViewByPosition2 = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition + 1);
                if ((viewFindViewByPosition2 instanceof C0NK3) && (c0nk3 = (C0NK3) viewFindViewByPosition2) != null) {
                    ECShopFlowShopListPresenter.T(c0nk3, recyclerView, str);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.shopfeed.pre.ECShopFlowShopListPresenter$onScrollListener$1", "oscr3", "java/lang/Exception", ProfileManager.VERSION);
            ECLogService.INSTANCE.tag("ECShopFeedShopListPresenter").e("onScrolled onScrollStateChanged error", e);
        }
    }

    public static final void onScrolled$11(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        C0NK1 c0nk1;
        C0NK1 c0nk12;
        C0NK1 c0nk13;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        try {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            C0NK1 c0nk14 = null;
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                ECShopMomentFlowListPresenter eCShopMomentFlowListPresenter = (ECShopMomentFlowListPresenter) aSListenerS7S0100000_14.l0;
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                if (eCShopMomentFlowListPresenter.e == null) {
                    View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                    if (viewFindViewByPosition instanceof C0NK1) {
                        c0nk13 = (C0NK1) viewFindViewByPosition;
                    } else {
                        c0nk13 = null;
                    }
                    eCShopMomentFlowListPresenter.e = c0nk13;
                }
                if (iFindFirstVisibleItemPosition != ((C615670Nyc) eCShopMomentFlowListPresenter.d.getValue()).e) {
                    ((C615670Nyc) eCShopMomentFlowListPresenter.d.getValue()).e = iFindFirstVisibleItemPosition;
                    ECLogService.INSTANCE.tag("ECShopMomentFlowListPresenter").d("onScrollListener onScrolled currentCardIndex: " + iFindFirstVisibleItemPosition + ", dy: " + i2);
                    if (i2 <= 0) {
                        eCShopMomentFlowListPresenter.g = eCShopMomentFlowListPresenter.e;
                        View viewFindViewByPosition2 = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                        if (viewFindViewByPosition2 instanceof C0NK1) {
                            c0nk1 = (C0NK1) viewFindViewByPosition2;
                        } else {
                            c0nk1 = null;
                        }
                        eCShopMomentFlowListPresenter.e = c0nk1;
                        if (iFindFirstVisibleItemPosition > 0) {
                            View viewFindViewByPosition3 = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition - 1);
                            if (viewFindViewByPosition3 instanceof C0NK1) {
                                c0nk14 = (C0NK1) viewFindViewByPosition3;
                            }
                        }
                        eCShopMomentFlowListPresenter.f = c0nk14;
                    } else {
                        eCShopMomentFlowListPresenter.f = eCShopMomentFlowListPresenter.e;
                        View viewFindViewByPosition4 = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                        if (viewFindViewByPosition4 instanceof C0NK1) {
                            c0nk12 = (C0NK1) viewFindViewByPosition4;
                        } else {
                            c0nk12 = null;
                        }
                        eCShopMomentFlowListPresenter.e = c0nk12;
                        View viewFindViewByPosition5 = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition + 1);
                        if (viewFindViewByPosition5 instanceof C0NK1) {
                            c0nk14 = (C0NK1) viewFindViewByPosition5;
                        }
                        eCShopMomentFlowListPresenter.g = c0nk14;
                    }
                    C0NK9.LIZ(eCShopMomentFlowListPresenter.e, true);
                    C0NK9.LIZ(eCShopMomentFlowListPresenter.f, false);
                    C0NK9.LIZ(eCShopMomentFlowListPresenter.g, false);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.shopfeed.pre.ECShopMomentFlowListPresenter$onScrollListener$1", "oscr3", "java/lang/Exception", ProfileManager.VERSION);
            ECLogService.INSTANCE.tag("ECShopMomentFlowListPresenter").e("onScrolled onScrollStateChanged error", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrolled$17(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        EventActionImpl eventActionImpl;
        String tabId;
        String str;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((MallFollowContext) ((MallFollowMixListComponent) aSListenerS7S0100000_14.l0).LIZLLL()).LJIIJJI += i2;
        Iterator it = ((ArrayList) ((MallFollowContext) ((MallFollowMixListComponent) aSListenerS7S0100000_14.l0).LIZLLL()).LJIIIZ).iterator();
        while (it.hasNext()) {
            ((RecyclerView.OnScrollListener) it.next()).onScrolled(recyclerView, i, i2);
        }
        MallFollowMixListComponent mallFollowMixListComponent = (MallFollowMixListComponent) aSListenerS7S0100000_14.l0;
        int i3 = mallFollowMixListComponent.g + i2;
        mallFollowMixListComponent.g = i3;
        int iAbs = Math.abs(i3);
        if (iAbs > 130) {
            MallFollowMixListComponent mallFollowMixListComponent2 = (MallFollowMixListComponent) aSListenerS7S0100000_14.l0;
            if (!mallFollowMixListComponent2.h) {
                mallFollowMixListComponent2.h = true;
                MCTFMiddleware mCTFMiddleware = ((MallFollowContext) mallFollowMixListComponent2.LIZLLL()).LIZJ;
                if (mCTFMiddleware != null && (eventActionImpl = mCTFMiddleware.LJIILJJIL) != null) {
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("btm", "c0.d0");
                    MallCategoryTab value = ((MallFollowContext) ((MallFollowMixListComponent) aSListenerS7S0100000_14.l0).LIZLLL()).LJII.getValue();
                    if (value != null) {
                        tabId = value.getTabId();
                    } else {
                        tabId = null;
                    }
                    pairArr[1] = TuplesKt.to("tab_id", String.valueOf(tabId));
                    pairArr[2] = TuplesKt.to("sliding_distance", Integer.valueOf(iAbs));
                    if (i2 > 0) {
                        str = "down";
                    } else {
                        str = "up";
                    }
                    pairArr[3] = TuplesKt.to("slide_direction", str);
                    eventActionImpl.LIZ("ecom_page_slide", MapsKt__MapsKt.mapOf(pairArr), true);
                }
            }
        }
    }

    public static final void onScrolled$24(ASListenerS7S0100000_14 aSListenerS7S0100000_14, RecyclerView recyclerView, int i, int i2) {
        ECShopRecyclerView eCShopRecyclerView;
        int i3;
        int[] iArrFindFirstVisibleItemPositions;
        View viewFindViewByPosition;
        View viewFindViewByPosition2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ECRecyclerViewPinnableLayout eCRecyclerViewPinnableLayout = (ECRecyclerViewPinnableLayout) aSListenerS7S0100000_14.l0;
        Iterator<Integer> it = eCRecyclerViewPinnableLayout.d.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (eCRecyclerViewPinnableLayout.e.indexOfKey(iIntValue) < 0) {
                RecyclerView recyclerView2 = eCRecyclerViewPinnableLayout.b;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("realRv");
                } else {
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    if (layoutManager != null && (viewFindViewByPosition2 = layoutManager.findViewByPosition(iIntValue)) != null) {
                        eCRecyclerViewPinnableLayout.e.put(iIntValue, viewFindViewByPosition2.getHeight());
                    }
                }
            }
        }
        if (i2 > 0) {
            ECRecyclerViewPinnableLayout eCRecyclerViewPinnableLayout2 = (ECRecyclerViewPinnableLayout) aSListenerS7S0100000_14.l0;
            if (eCRecyclerViewPinnableLayout2.f < ((ArrayList) eCRecyclerViewPinnableLayout2.d).size()) {
                ECRecyclerViewPinnableLayout eCRecyclerViewPinnableLayout3 = (ECRecyclerViewPinnableLayout) aSListenerS7S0100000_14.l0;
                int iIntValue2 = ((Number) ((ArrayList) eCRecyclerViewPinnableLayout3.d).get(eCRecyclerViewPinnableLayout3.f)).intValue();
                RecyclerView recyclerView3 = ((ECRecyclerViewPinnableLayout) aSListenerS7S0100000_14.l0).b;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("realRv");
                    recyclerView3 = null;
                }
                RecyclerView.LayoutManager layoutManager2 = recyclerView3.getLayoutManager();
                if (layoutManager2 != null && (viewFindViewByPosition = layoutManager2.findViewByPosition(iIntValue2)) != null) {
                    int top = viewFindViewByPosition.getTop();
                    ECRecyclerViewPinnableLayout eCRecyclerViewPinnableLayout4 = (ECRecyclerViewPinnableLayout) aSListenerS7S0100000_14.l0;
                    if (top <= eCRecyclerViewPinnableLayout4.a) {
                        eCRecyclerViewPinnableLayout4.LIZIZ(eCRecyclerViewPinnableLayout4.f, eCRecyclerViewPinnableLayout4.e.get(iIntValue2));
                        return;
                    }
                    return;
                }
                RecyclerView recyclerView4 = ((ECRecyclerViewPinnableLayout) aSListenerS7S0100000_14.l0).b;
                if (recyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("realRv");
                    recyclerView4 = null;
                }
                if (!(recyclerView4 instanceof ECShopRecyclerView) || (eCShopRecyclerView = (ECShopRecyclerView) recyclerView4) == null) {
                    return;
                }
                synchronized (eCShopRecyclerView) {
                    StaggeredGridLayoutManager layoutManager3 = eCShopRecyclerView.getLayoutManager();
                    i3 = 0;
                    if (layoutManager3 != null && (iArrFindFirstVisibleItemPositions = layoutManager3.findFirstVisibleItemPositions(eCShopRecyclerView.b)) != null) {
                        i3 = iArrFindFirstVisibleItemPositions[0];
                    }
                }
                Integer numValueOf = Integer.valueOf(i3);
                if (numValueOf == null || numValueOf.intValue() <= iIntValue2) {
                    return;
                }
                ECRecyclerViewPinnableLayout eCRecyclerViewPinnableLayout5 = (ECRecyclerViewPinnableLayout) aSListenerS7S0100000_14.l0;
                eCRecyclerViewPinnableLayout5.LIZIZ(eCRecyclerViewPinnableLayout5.f, eCRecyclerViewPinnableLayout5.e.get(iIntValue2));
                return;
            }
            return;
        }
        if (i2 >= 0) {
            return;
        }
        ((ECRecyclerViewPinnableLayout) aSListenerS7S0100000_14.l0).LJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0064 A[PHI: r3
      0x0064: PHI (r3v3 java.lang.Object) = (r3v2 java.lang.Object), (r3v6 java.lang.Object) binds: [B:21:0x0050, B:28:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onScrolled$4(Y.ASListenerS7S0100000_14 r7, androidx.recyclerview.widget.RecyclerView r8, int r9, int r10) {
        /*
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r0 = r7.l0
            X.0NMQ r0 = (X.C0NMQ) r0
            com.bytedance.android.ec.hybrid.list.ECHybridListEngine r2 = r0.j
            int r1 = X.C597070NNe.LIZ(r2)
            int r0 = r1 + 1
            r5 = 0
            if (r2 == 0) goto Lac
            com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO r6 = r2.getDataByPosition(r1)
            if (r6 == 0) goto Lad
            java.lang.Integer r3 = r6.getItemType()
        L1e:
            if (r2 == 0) goto La9
            com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO r0 = r2.getDataByPosition(r0)
            if (r0 == 0) goto La9
            java.lang.String r2 = r0.p
        L28:
            com.bytedance.android.ec.hybrid.list.ECHybridListItemType r0 = com.bytedance.android.ec.hybrid.list.ECHybridListItemType.SHOP_PRODUCT_LIST_RECOMMEND_FEED_DIVIDER
            int r1 = r0.getType()
            java.lang.String r4 = "__GUESS_LIKE_PRODUCTS_CROSS_SHOP_SECTION__"
            if (r3 == 0) goto L6b
            int r0 = r3.intValue()
            if (r0 != r1) goto L6b
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r0 == 0) goto L6b
            if (r6 == 0) goto L6b
            java.lang.Object r3 = r6.getItemData()
            if (r3 == 0) goto L6b
            java.lang.Object r2 = r7.l0
            X.0NMQ r2 = (X.C0NMQ) r2
            X.0Mxy r0 = com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO.U
            X.0NQp r1 = X.C597950NQo.c
            boolean r0 = r3 instanceof X.C597950NQo
            if (r0 != 0) goto L64
            boolean r0 = r3 instanceof com.bytedance.android.shopping.store.repository.dto.DividingLineDTO
            if (r0 != 0) goto L57
            r3 = r5
        L57:
            com.bytedance.android.shopping.store.repository.dto.DividingLineDTO r3 = (com.bytedance.android.shopping.store.repository.dto.DividingLineDTO) r3
            if (r3 == 0) goto L6b
            r1.getClass()
            X.0NQo r3 = X.C597960NQp.LIZ(r3)
            if (r3 == 0) goto L6b
        L64:
            com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel r0 = r2.a
            X.0NdG<X.0NQo> r0 = r0.M
            r0.setValue(r3)
        L6b:
            java.lang.Object r0 = r7.l0
            X.0NMQ r0 = (X.C0NMQ) r0
            com.bytedance.android.ec.hybrid.list.ECHybridListEngine r1 = r0.j
            int r0 = X.C597070NNe.LIZ(r1)
            if (r1 == 0) goto L7f
            com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO r0 = r1.getDataByPosition(r0)
            if (r0 == 0) goto L7f
            java.lang.String r5 = r0.p
        L7f:
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            java.lang.Object r0 = r7.l0
            X.0NMQ r0 = (X.C0NMQ) r0
            com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel r0 = r0.a
            X.0NdG<java.lang.Boolean> r0 = r0.N
            java.lang.Object r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto La8
            java.lang.Object r0 = r7.l0
            X.0NMQ r0 = (X.C0NMQ) r0
            com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel r0 = r0.a
            X.0NdG<java.lang.Boolean> r1 = r0.N
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r1.setValue(r0)
        La8:
            return
        La9:
            r2 = r5
            goto L28
        Lac:
            r6 = r5
        Lad:
            r3 = r5
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ASListenerS7S0100000_14.onScrolled$4(Y.ASListenerS7S0100000_14, androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onScrolled$6(Y.ASListenerS7S0100000_14 r7, androidx.recyclerview.widget.RecyclerView r8, int r9, int r10) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ASListenerS7S0100000_14.onScrolled$6(Y.ASListenerS7S0100000_14, androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
