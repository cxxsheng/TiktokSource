package Y;

import X.C0YJ2;
import X.C0Z07;
import X.C1170810gSq;
import X.C1179070ggA;
import X.C1179820ghN;
import X.C1179890ghU;
import X.C1182040gkx;
import X.C1182120gl5;
import X.C1182760gm7;
import X.C1182770gm8;
import X.C1187580gtt;
import X.C1194150h4U;
import X.C1213400hZX;
import X.C1215220hcT;
import X.C1215230hcU;
import X.C1215270hcY;
import X.C1218570hhs;
import X.C1218760hiB;
import X.C1B63;
import X.C222300mg;
import X.InterfaceC1094970eUW;
import X.InterfaceC1182780gm9;
import X.InterfaceC1193250h32;
import X.InterfaceC1207880hQd;
import X.RunnableC1215260hcX;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.gfx.DoFrameController;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.status.UIInfoStatus;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.MultiColumnMobModule;
import com.ss.android.ugc.aweme.discover.utils.actionrecord.SearchActionRecordManager;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.c2feed.DPPC2FeedUIComponent;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.absettings.FluencyOptAB;
import com.ss.android.ugc.aweme.search.common.filter.FilterSelectStatusViewModel;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter$initLayoutManager$1;
import com.ss.android.ugc.aweme.search.common.result.optimize.ECSearchDoFrameOptStrategy;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTool;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTrigger;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.android.ugc.aweme.search.performance.JatoSearchTool;
import com.ss.android.ugc.aweme.search.performance.JatoTrigger;
import com.ss.android.ugc.aweme.search.performance.doframe.DoFrameBalancer;
import com.ss.android.ugc.aweme.search.vision.result.v1.ECSearchListHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class ASListenerS16S0100000_26 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$9(this, recyclerView, i);
                break;
            case 11:
                onScrollStateChanged$10(this, recyclerView, i);
                break;
            case 12:
                onScrollStateChanged$11(this, recyclerView, i);
                break;
            case 13:
                onScrollStateChanged$12(this, recyclerView, i);
                break;
            case 14:
                onScrollStateChanged$13(this, recyclerView, i);
                break;
            case 15:
                onScrollStateChanged$14(this, recyclerView, i);
                break;
            case 16:
                onScrollStateChanged$15(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onScrollStateChanged$16(this, recyclerView, i);
                break;
            case 18:
                onScrollStateChanged$17(this, recyclerView, i);
                break;
            case 19:
                onScrollStateChanged$18(this, recyclerView, i);
                break;
            case 20:
                onScrollStateChanged$19(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 1:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 2:
            case 3:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 15:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 4:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 5:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 6:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 9:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 13:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 14:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 16:
                onScrolled$7(this, recyclerView, i, i2);
                break;
            case 18:
                onScrolled$8(this, recyclerView, i, i2);
                break;
            case 19:
                onScrolled$9(this, recyclerView, i, i2);
                break;
        }
    }

    public final boolean LLJJIJIL$0() {
        QArchLiveData<Pair<Boolean, View>> qArchLiveData;
        Pair<Boolean, View> value;
        QArchLiveData<Boolean> qArchLiveData2;
        DppAIPanelExp.Config config = DppAIPanelExp.LIZ;
        if (DppAIPanelExp.LJFF(((DPPC2FeedUIComponent) this.l0).b.getEventType())) {
            DetailPagePanelViewModel detailPagePanelViewModelLLIIJI = ((DPPC2FeedUIComponent) this.l0).b.LLIIJI();
            if (detailPagePanelViewModelLLIIJI != null && (qArchLiveData2 = detailPagePanelViewModelLLIIJI.x) != null) {
                return Intrinsics.areEqual(qArchLiveData2.getValue(), Boolean.TRUE);
            }
            return false;
        }
        DetailPagePanelViewModel detailPagePanelViewModelLLIIJI2 = ((DPPC2FeedUIComponent) this.l0).b.LLIIJI();
        if (detailPagePanelViewModelLLIIJI2 != null && (qArchLiveData = detailPagePanelViewModelLLIIJI2.q) != null && (value = qArchLiveData.getValue()) != null && value.getFirst().booleanValue()) {
            return true;
        }
        return false;
    }

    public ASListenerS16S0100000_26(int i) {
        JatoSearchTool.OptimizeBoostOnScrollListener optimizeBoostOnScrollListener;
        this.$t = i;
        if (10 - i != 0) {
            List<String> list = C1170810gSq.LIZ;
            if (C1170810gSq.LIZIZ) {
                optimizeBoostOnScrollListener = new JatoSearchTool.OptimizeBoostOnScrollListener();
            } else {
                optimizeBoostOnScrollListener = null;
            }
            this.l0 = optimizeBoostOnScrollListener;
            return;
        }
        this.l0 = new ECSearchJatoTool.OptimizeBoostOnScrollListener();
    }

    public ASListenerS16S0100000_26(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$16(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((CachalotLayoutManager) aSListenerS16S0100000_26.l0).f = i;
    }

    public static final void onScrollStateChanged$18(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            C1215220hcT.LIZ(recyclerView, (InterfaceC1094970eUW) aSListenerS16S0100000_26.l0);
        }
    }

    public static final void onScrollStateChanged$6(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        InterfaceC1207880hQd interfaceC1207880hQd = (InterfaceC1207880hQd) aSListenerS16S0100000_26.l0;
        if (interfaceC1207880hQd != null) {
            interfaceC1207880hQd.LIZIZ(i);
        }
    }

    public static final void onScrollStateChanged$12(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((SearchFluencyMonitor) aSListenerS16S0100000_26.l0).Zk1(i, new C1213400hZX(recyclerView));
    }

    public static final void onScrollStateChanged$13(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((SearchFluencyMonitor) aSListenerS16S0100000_26.l0).Zk1(i, new C1213400hZX(recyclerView));
    }

    public static final void onScrollStateChanged$15(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        InterfaceC1193250h32 interfaceC1193250h32 = ((ECSearchListHelper) aSListenerS16S0100000_26.l0).LIZLLL;
        if (interfaceC1193250h32 != null) {
            interfaceC1193250h32.onScrollStateChanged(recyclerView, i);
        }
    }

    public static final void onScrollStateChanged$17(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C1218570hhs c1218570hhs = (C1218570hhs) aSListenerS16S0100000_26.l0;
        c1218570hhs.LJI = i;
        if (i == 0) {
            c1218570hhs.LIZLLL = 0;
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0 && i != 1 && i != 2) {
            return;
        }
        ((C1215230hcU) aSListenerS16S0100000_26.l0).LIZ();
    }

    public static final void onScrollStateChanged$14(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        JatoSearchTool.OptimizeBoostOnScrollListener optimizeBoostOnScrollListener = (JatoSearchTool.OptimizeBoostOnScrollListener) aSListenerS16S0100000_26.l0;
        if (optimizeBoostOnScrollListener != null) {
            optimizeBoostOnScrollListener.LIZIZ(i);
        } else {
            if (i != 1) {
                return;
            }
            TransmitHandler transmitHandler = JatoSearchTool.LIZ;
            JatoSearchTool.LIZ(new int[]{2, 8}, 500L, JatoTrigger.ON_SCROLL);
        }
    }

    public static final void onScrollStateChanged$19(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            int iComputeHorizontalScrollOffset = ((C1179820ghN) aSListenerS16S0100000_26.l0).getListView().computeHorizontalScrollOffset();
            Object objLIZLLL = ((C1179820ghN) aSListenerS16S0100000_26.l0).getCachalotContext().LIZLLL(Fragment.class);
            Intrinsics.checkNotNull(objLIZLLL);
            C1179890ghU.LIZ((Fragment) objLIZLLL).b = iComputeHorizontalScrollOffset;
        }
    }

    public static final void onScrollStateChanged$2(final ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        C1B63 c1b63;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        final boolean zLLJJIJIL$0 = aSListenerS16S0100000_26.LLJJIJIL$0();
        if (i == 1 && (c1b63 = ((DPPC2FeedUIComponent) aSListenerS16S0100000_26.l0).LJIILIIL().getViewContext().LIZ) != null && (recyclerView2 = c1b63.getRecyclerView()) != null) {
            final DPPC2FeedUIComponent dPPC2FeedUIComponent = (DPPC2FeedUIComponent) aSListenerS16S0100000_26.l0;
            TimonTransmit.android_view_View_postDelayed(recyclerView2, new Runnable() { // from class: X.0hza
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (zLLJJIJIL$0 || aSListenerS16S0100000_26.LLJJIJIL$0()) {
                        dPPC2FeedUIComponent.LJIILIIL().M70(new C1229610hzg("dual_scene_valid_slide", null, MapsKt__MapsKt.emptyMap()), IDispatcher.EventType.NONE);
                    }
                }
            }, 200L);
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        C1215270hcY c1215270hcY;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && recyclerView.getVisibility() == 0 && recyclerView.isShown() && recyclerView.getGlobalVisibleRect(new Rect()) && (recyclerView2 = (c1215270hcY = (C1215270hcY) aSListenerS16S0100000_26.l0).LIZ) != null) {
            TimonTransmit.android_view_View_postDelayed(recyclerView2, new RunnableC1215260hcX(c1215270hcY), 300L);
        }
    }

    public static final void onScrollStateChanged$5(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && recyclerView.getVisibility() == 0 && recyclerView.isShown() && recyclerView.getGlobalVisibleRect(new Rect())) {
            ((C1218760hiB) aSListenerS16S0100000_26.l0).LIZ();
        }
    }

    public static final void onScrollStateChanged$9(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ECSearchJatoTool.OptimizeBoostOnScrollListener optimizeBoostOnScrollListener = (ECSearchJatoTool.OptimizeBoostOnScrollListener) aSListenerS16S0100000_26.l0;
        if (optimizeBoostOnScrollListener != null) {
            optimizeBoostOnScrollListener.LIZIZ(i);
        } else {
            if (i != 1) {
                return;
            }
            TransmitHandler transmitHandler = ECSearchJatoTool.LIZ;
            ECSearchJatoTool.LIZ(new int[]{2, 8}, 500L, ECSearchJatoTrigger.ON_SCROLL);
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            UIInfoStatus uIInfoStatusLw = ((SelectStatusViewModel) aSListenerS16S0100000_26.l0).Lw();
            String format = null;
            if (uIInfoStatusLw != null) {
                format = uIInfoStatusLw.getFormat();
            }
            if (Intrinsics.areEqual(format, "double")) {
                ((SelectStatusViewModel) aSListenerS16S0100000_26.l0).getClass();
                if (recyclerView.getChildCount() < 1 || recyclerView.getChildAdapterPosition(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, 0)) < 4) {
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
                        staggeredGridLayoutManager.invalidateSpanAssignments();
                    }
                    recyclerView.invalidateItemDecorations();
                    recyclerView.removeOnScrollListener(aSListenerS16S0100000_26);
                }
            }
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            MultiColumnMobModule multiColumnMobModule = (MultiColumnMobModule) aSListenerS16S0100000_26.l0;
            if (multiColumnMobModule.f) {
                multiColumnMobModule.getClass();
                C1194150h4U c1194150h4U = new C1194150h4U();
                String enterFrom = multiColumnMobModule.I0();
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                c1194150h4U.LIZ.appendParam("enter_from", enterFrom);
                String searchParams = multiColumnMobModule.J0();
                Intrinsics.checkNotNullParameter(searchParams, "searchParams");
                c1194150h4U.LIZ.appendParam("search_params", searchParams);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("dual_scene_slide", c1194150h4U.LIZ.builder(), "com.ss.android.ugc.aweme.search.mob.DualSceneSlideMobEvent", "com.ss.android.ugc.aweme.search.mob.DualSceneSlideMobEvent", "post", "()V", "0");
            }
        }
    }

    public static final void onScrollStateChanged$10(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            SearchActionRecordManager searchActionRecordManager = ((ECSearchResultFragment) aSListenerS16S0100000_26.l0).H;
            if (searchActionRecordManager != null) {
                searchActionRecordManager.LIZIZ("scroll_end");
            }
            ECSearchDoFrameOptStrategy.LIZ.getClass();
            if (ECSearchDoFrameOptStrategy.LIZIZ() && ECSearchDoFrameOptStrategy.LJ()) {
                DoFrameBalancer doFrameBalancer = DoFrameBalancer.LIZ;
                DoFrameBalancer.LJ("ec_search_scroll");
            }
            if (ECSearchDoFrameOptStrategy.LIZJ() && ECSearchDoFrameOptStrategy.LJ()) {
                DoFrameController.setSendMode(0);
                return;
            }
            return;
        }
        if (i != 1) {
            return;
        }
        ECSearchDoFrameOptStrategy.LIZ.getClass();
        if (ECSearchDoFrameOptStrategy.LIZIZ() && ECSearchDoFrameOptStrategy.LJ()) {
            DoFrameBalancer.LIZ.LIZLLL("ec_search_scroll", new C1182120gl5());
        }
        if (!ECSearchDoFrameOptStrategy.LIZJ() || !ECSearchDoFrameOptStrategy.LJ()) {
            return;
        }
        DoFrameController.setSendMode(3);
    }

    public static final void onScrollStateChanged$11(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        DraweeController controller;
        Animatable animatable;
        DraweeController controller2;
        Animatable animatable2;
        DraweeController controller3;
        Animatable animatable3;
        DraweeController controller4;
        Animatable animatable4;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            SmartImageView smartImageView = ((C1187580gtt) aSListenerS16S0100000_26.l0).h;
            if (smartImageView != null && (controller4 = smartImageView.getController()) != null && (animatable4 = controller4.getAnimatable()) != null) {
                animatable4.start();
            }
            SmartImageView smartImageView2 = ((C1187580gtt) aSListenerS16S0100000_26.l0).i;
            if (smartImageView2 != null && (controller3 = smartImageView2.getController()) != null && (animatable3 = controller3.getAnimatable()) != null) {
                animatable3.start();
                return;
            }
            return;
        }
        SmartImageView smartImageView3 = ((C1187580gtt) aSListenerS16S0100000_26.l0).h;
        if (smartImageView3 != null && (controller2 = smartImageView3.getController()) != null && (animatable2 = controller2.getAnimatable()) != null) {
            animatable2.stop();
        }
        SmartImageView smartImageView4 = ((C1187580gtt) aSListenerS16S0100000_26.l0).i;
        if (smartImageView4 == null || (controller = smartImageView4.getController()) == null || (animatable = controller.getAnimatable()) == null) {
            return;
        }
        animatable.stop();
    }

    public static final void onScrollStateChanged$7(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            UIInfoStatus uIInfoStatus = ((C1182760gm7) ((FilterSelectStatusViewModel) aSListenerS16S0100000_26.l0).d.getValue()).LIZ;
            String format = null;
            if (uIInfoStatus != null) {
                format = uIInfoStatus.getFormat();
            }
            if (Intrinsics.areEqual(format, "double")) {
                ((FilterSelectStatusViewModel) aSListenerS16S0100000_26.l0).getClass();
                if (recyclerView.getChildCount() < 1 || recyclerView.getChildAdapterPosition(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, 0)) < 4) {
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
                        staggeredGridLayoutManager.invalidateSpanAssignments();
                    }
                    recyclerView.invalidateItemDecorations();
                    recyclerView.removeOnScrollListener(aSListenerS16S0100000_26);
                }
            }
        }
    }

    public static final void onScrollStateChanged$8(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        CopyOnWriteArrayList<InterfaceC1182780gm9> copyOnWriteArrayList = C1182770gm8.LIZ;
        Iterator<InterfaceC1182780gm9> it = C1182770gm8.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onScrollStateChanged(recyclerView, i);
        }
        ILegouGoldBoosterBizService iLegouGoldBoosterBizService = ILegouGoldBoosterBizService.Companion.get();
        if (iLegouGoldBoosterBizService != null) {
            iLegouGoldBoosterBizService.setScrollState(((ECSearchResultListPresenter) aSListenerS16S0100000_26.l0).getFragment().getActivity(), i, true);
        }
        if (i != 0) {
            if (i != 1) {
                if (((Boolean) FluencyOptAB.LIZ.getValue()).booleanValue()) {
                    Fresco.getImagePipeline().pause();
                    return;
                }
                return;
            }
            C1182040gkx c1182040gkx = ((ECSearchResultListPresenter) aSListenerS16S0100000_26.l0).d;
            if (c1182040gkx == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c1182040gkx = null;
            }
            if (c1182040gkx.bl1()) {
                ECSearchResultListPresenter eCSearchResultListPresenter = (ECSearchResultListPresenter) aSListenerS16S0100000_26.l0;
                if (!eCSearchResultListPresenter.H2) {
                    ECSearchResultListPresenter$initLayoutManager$1 eCSearchResultListPresenter$initLayoutManager$1 = eCSearchResultListPresenter.n;
                    if (eCSearchResultListPresenter$initLayoutManager$1 != null) {
                        eCSearchResultListPresenter$initLayoutManager$1.LJIILLIIL();
                    }
                    ((ECSearchResultListPresenter) aSListenerS16S0100000_26.l0).H2 = true;
                }
            }
            if (C222300mg.LIZ) {
                IHittingArea iHittingArea = ((ECSearchResultListPresenter) aSListenerS16S0100000_26.l0).R;
                if (iHittingArea instanceof C0YJ2) {
                    Intrinsics.checkNotNull(iHittingArea, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.callback.ILifeCycleObserver");
                    ((C0YJ2) iHittingArea).onPause();
                }
            }
            TimonTransmit.android_view_View_removeCallbacks(recyclerView, ((ECSearchResultListPresenter) aSListenerS16S0100000_26.l0).T);
            EventBusWrapper.post(new C0Z07(null));
            return;
        }
        ((ECSearchResultListPresenter) aSListenerS16S0100000_26.l0).getClass();
        if (!ECSearchResultListPresenter.LLJJL()) {
            TimonTransmit.android_view_View_postDelayed(recyclerView, ((ECSearchResultListPresenter) aSListenerS16S0100000_26.l0).T, PageSessionHandleDelay.DEFAULT);
        }
        if (!((Boolean) FluencyOptAB.LIZ.getValue()).booleanValue()) {
            return;
        }
        Fresco.getImagePipeline().resume();
    }

    public static final void onScrolled$1(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((C1215230hcU) aSListenerS16S0100000_26.l0).LIZ();
    }

    public static final void onScrolled$5(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((SearchFluencyMonitor) aSListenerS16S0100000_26.l0).al1(i2);
    }

    public static final void onScrolled$6(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((SearchFluencyMonitor) aSListenerS16S0100000_26.l0).al1(i2);
    }

    public static final void onScrolled$7(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        InterfaceC1193250h32 interfaceC1193250h32 = ((ECSearchListHelper) aSListenerS16S0100000_26.l0).LIZLLL;
        if (interfaceC1193250h32 != null) {
            interfaceC1193250h32.LIZ(recyclerView, i2);
        }
    }

    public static final void onScrolled$8(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C1218570hhs c1218570hhs = (C1218570hhs) aSListenerS16S0100000_26.l0;
        if (c1218570hhs.LJI != 0) {
            c1218570hhs.LIZLLL += i2;
        }
    }

    public static final void onScrolled$9(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0 && i2 == 0) {
            C1215220hcT.LIZ(recyclerView, (InterfaceC1094970eUW) aSListenerS16S0100000_26.l0);
        }
    }

    public static final void onScrolled$2(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i, int i2) {
        C1215270hcY c1215270hcY;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (recyclerView.getScrollState() == 0 && recyclerView.getVisibility() == 0 && recyclerView.isShown() && recyclerView.getGlobalVisibleRect(new Rect()) && (recyclerView2 = (c1215270hcY = (C1215270hcY) aSListenerS16S0100000_26.l0).LIZ) != null) {
            TimonTransmit.android_view_View_postDelayed(recyclerView2, new RunnableC1215260hcX(c1215270hcY), 300L);
        }
    }

    public static final void onScrolled$3(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (recyclerView.getScrollState() == 0 && recyclerView.getVisibility() == 0 && recyclerView.isShown() && recyclerView.getGlobalVisibleRect(new Rect())) {
            ((C1218760hiB) aSListenerS16S0100000_26.l0).LIZ();
        }
    }

    public static final void onScrolled$4(ASListenerS16S0100000_26 aSListenerS16S0100000_26, RecyclerView recyclerView, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ECSearchResultListPresenter eCSearchResultListPresenter = (ECSearchResultListPresenter) aSListenerS16S0100000_26.l0;
        if (eCSearchResultListPresenter.z != null) {
            boolean zCanScrollVertically = recyclerView.canScrollVertically(-1);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            boolean z2 = false;
            if (adapter != null && adapter.getItemCount() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!zCanScrollVertically || z) {
                z2 = true;
            }
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = eCSearchResultListPresenter.z;
            if (doubleBallSwipeRefreshLayout != null) {
                doubleBallSwipeRefreshLayout.g = z2;
                doubleBallSwipeRefreshLayout.setEnabled(z2);
            }
        }
        CopyOnWriteArrayList<InterfaceC1182780gm9> copyOnWriteArrayList = C1182770gm8.LIZ;
        Iterator<InterfaceC1182780gm9> it = C1182770gm8.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onScrolled(recyclerView, i, i2);
        }
        Function2<? super String, ? super Integer, Unit> function2 = C1179070ggA.LIZIZ;
        if (function2 != null) {
            function2.invoke("topTabMall", Integer.valueOf(i2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onScrolled$0(Y.ASListenerS16S0100000_26 r8, androidx.recyclerview.widget.RecyclerView r9, int r10, int r11) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ASListenerS16S0100000_26.onScrolled$0(Y.ASListenerS16S0100000_26, androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
