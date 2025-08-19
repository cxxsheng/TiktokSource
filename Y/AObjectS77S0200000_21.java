package Y;

import X.AbstractC1184630gp8;
import X.AbstractC887860YlZ;
import X.AbstractC892220Ysb;
import X.C010B;
import X.C0Y2W;
import X.C0YD0;
import X.C0YQD;
import X.C0YSH;
import X.C0YY1;
import X.C0YZN;
import X.C0Z0P;
import X.C0Z10;
import X.C0Z12;
import X.C0Z14;
import X.C0Z15;
import X.C0Z16;
import X.C0Z2H;
import X.C0Z65;
import X.C0Z6E;
import X.C0Z6F;
import X.C0Z73;
import X.C0Z91;
import X.C0Z9G;
import X.C0Z9K;
import X.C0Z9M;
import X.C0ZAQ;
import X.C0ZB2;
import X.C0ZCD;
import X.C0ZCE;
import X.C0ZCK;
import X.C0ZCL;
import X.C0ZCM;
import X.C0ZCZ;
import X.C0ZDW;
import X.C0ZF3;
import X.C0ZH3;
import X.C0ZHL;
import X.C0ZHU;
import X.C0ZHZ;
import X.C0ZII;
import X.C0ZIJ;
import X.C0ZIP;
import X.C0ZJ0;
import X.C0ZJ2;
import X.C0ZJ5;
import X.C1170960gT5;
import X.C1172020gUn;
import X.C1172820gW5;
import X.C1176080gbL;
import X.C1176270gbe;
import X.C1181120gjT;
import X.C1181130gjU;
import X.C1182980gmT;
import X.C1183050gma;
import X.C1184710gpG;
import X.C1184720gpH;
import X.C1193370h3E;
import X.C1200460hEf;
import X.C14HI;
import X.C1EKU;
import X.C201000jF;
import X.C2227308hI;
import X.C223700mu;
import X.C2380391I0c;
import X.C292320BRb;
import X.C819590Vyk;
import X.C860980XjJ;
import X.C860990XjK;
import X.C861390Xjy;
import X.C870190XyA;
import X.C872240Y3n;
import X.C874120YAt;
import X.C876030YIc;
import X.C878870YTa;
import X.C879500YVl;
import X.C879960YXf;
import X.C879970YXg;
import X.C880020YXl;
import X.C880050YXo;
import X.C880340YYr;
import X.C880470YZe;
import X.C880490YZg;
import X.C881050Yaa;
import X.C882300Ycb;
import X.C882590Yd4;
import X.C883020Ydl;
import X.C883890YfA;
import X.C883900YfB;
import X.C883940YfF;
import X.C883970YfI;
import X.C884290Yfo;
import X.C885760YiB;
import X.C886210Yiu;
import X.C887600Yl9;
import X.C888250YmC;
import X.C888780Yn3;
import X.C888790Yn4;
import X.C890520Ypr;
import X.C893920YvL;
import X.C894310Yvy;
import X.C895460Yxp;
import X.C895480Yxr;
import X.C897930Z4i;
import X.C898070Z4w;
import X.C898510Z6o;
import X.C898760Z7n;
import X.C898820Z7t;
import X.C899610ZAu;
import X.C900010ZCi;
import X.C901330ZHk;
import X.InterfaceC1182810gmC;
import X.InterfaceC1203780hK1;
import X.InterfaceC872170Y3g;
import X.InterfaceC880530YZk;
import X.InterfaceC887870Yla;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import X.InterfaceC897950Z4k;
import X.InterfaceC899590ZAs;
import Y.ACallableS1S1100100_21;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.ComponentActivity;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayer;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commercialize.model.AdPopConfig;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdStackInfo;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService;
import com.ss.android.ugc.aweme.commercialize.service.ISearchAdStackService;
import com.ss.android.ugc.aweme.commercialize.service.SearchAdLoadMoreParamsService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchDoubleColumnLoadMoreRemainsAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchExactlyHeightMobAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchLoadMoreRemainsAB;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandler;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter.SearchWordMobEventPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.SearchLynxViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchInnerReRankModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.widget.SearchInnerReRankPitayaManager;
import com.ss.android.ugc.aweme.discover.model.SearchRequestStateViewModel;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.FeedViewSignal;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ad.SearchAdPopModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient.SearchAmbientConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient.SearchAmbientModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.MixDataHandleModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.PoiDataHandleModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impression.SearchImpressionCollectModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.monitor.CardStatusMonitorModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamSignal;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.optimize.SearchOptimizeModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.preload.PreloadDynamicComponentModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.preload.PreloadResourceModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchGeneralOutFeedClientAiModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchMixInnerFeedRankModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchMixOutFeedRankModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.RequestParamsModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.shop.ShopCachalotViewModule;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.helper.adpop.SearchAdPopHelper;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import com.ss.android.ugc.aweme.helper.ambient.SearchAmbientController;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.helper.ambient.appbar.CorrectViewAmbientHelper;
import com.ss.android.ugc.aweme.helper.ambient.config.AmbientBindParams;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import com.ss.android.ugc.aweme.life.service.SearchLifeService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.rank.api.search.ISearchMixFeedRankDelegate;
import com.ss.android.ugc.aweme.rank.api.search.ISearchOutFeedDelegate;
import com.ss.android.ugc.aweme.rank.impl.search.warpper.SearchInFeedDelegateWrapper;
import com.ss.android.ugc.aweme.rank.impl.search.warpper.SearchOutFeedDelegateWrapper;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchPrefetchImageExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchPrefetchImageOptExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchPrefetchImageWhenAppendExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchPrefetchImageWhenStreamExperiment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module.SearchAiOriginalLoadModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.SearchAiSseDataHandleModule;
import com.ss.android.ugc.aweme.search.components.absettings.MonitorSearchEventExperiment;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.event.VerticalSearchMonitorEvent;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.android.ugc.aweme.search.monitor.SearchFastSlowSlideMonitor;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.android.ugc.aweme.search.monitor.TraceType;
import com.ss.android.ugc.aweme.search.optimize.SearchOptimizeConfig;
import com.ss.android.ugc.aweme.search.optimize.preload.monitor.SearchPreloadMonitorExp;
import com.ss.android.ugc.aweme.search.smart.rerank.strategy.SearchSmartTrigger;
import com.ss.android.ugc.aweme.search.utils.SearchCommonTools;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EmptySpannable;
import com.ss.android.ugc.aweme.utils.scrollcontroller.SearchScrollViewController;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.xsearch.videocomponent.SearchVideoComponentFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS434S0000000_21;
import kotlin.jvm.internal.ALambdaS31S0010000_21;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.ALambdaS99S0400000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class AObjectS77S0200000_21 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Throwable {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onChanged$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onChanged$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onChanged$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onChanged$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onChanged$39(this, obj);
                break;
            case 40:
                onChanged$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onChanged$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onChanged$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onChanged$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onChanged$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onChanged$45(this, obj);
                break;
        }
    }

    public static final void onChanged$19(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        C0Z16 c0z16 = (C0Z16) obj;
        if (c0z16.LIZ == RequestType.REFRESH && c0z16.LIZIZ == LoadState.START && ((CardStatusMonitorModule) aObjectS77S0200000_21.l0).f != null) {
            C881050Yaa.Zk1((C0ZHL) aObjectS77S0200000_21.l1);
        }
    }

    public static final void onChanged$17(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        C0Z15 c0z15 = (C0Z15) obj;
        RequestType requestType = c0z15.LIZ;
        RequestType requestType2 = RequestType.REFRESH;
        if (requestType == requestType2 && c0z15.LIZJ == LoadState.START) {
            ((C887600Yl9) aObjectS77S0200000_21.l0).h.LIZIZ = 0;
        }
        if (requestType == requestType2 && c0z15.LIZJ == LoadState.SUCCESS) {
            C887600Yl9 c887600Yl9 = (C887600Yl9) aObjectS77S0200000_21.l0;
            if (c887600Yl9.g) {
                c887600Yl9.K0(C897930Z4i.LJIIIIZZ((C0ZHL) aObjectS77S0200000_21.l1));
            }
        }
    }

    public static final void onChanged$24(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        C0Z16 c0z16 = (C0Z16) obj;
        int i = C880020YXl.LIZ[c0z16.LIZIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ((Ref.IntRef) aObjectS77S0200000_21.l1).element = 0;
            }
        } else {
            if (c0z16.LIZ != RequestType.REFRESH) {
                return;
            }
            ((PreloadResourceModule) aObjectS77S0200000_21.l0).f = true;
            ((PreloadResourceModule) aObjectS77S0200000_21.l0).d = 0;
            ((PreloadResourceModule) aObjectS77S0200000_21.l0).e = 0;
        }
    }

    public static final void onChanged$25(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        View view;
        FeedViewSignal feedViewSignal = (FeedViewSignal) obj;
        if (feedViewSignal != null && C0Z6F.LIZ[feedViewSignal.ordinal()] == 1 && (view = ((Fragment) aObjectS77S0200000_21.l0).getView()) != null) {
            final SearchGeneralOutFeedClientAiModule searchGeneralOutFeedClientAiModule = (SearchGeneralOutFeedClientAiModule) aObjectS77S0200000_21.l1;
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0hVu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1211170hVw interfaceC1211170hVwI0 = searchGeneralOutFeedClientAiModule.I0();
                    if (interfaceC1211170hVwI0 != null) {
                        interfaceC1211170hVwI0.LIZ(SearchSmartTrigger.REFRESH_VIEW_DRAW_END);
                    }
                }
            }, 100L);
        }
    }

    public static final void onChanged$33(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        String str;
        View view;
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 0) {
            Lazy lazy = SearchCommonTools.LIZ;
            TabFeedModel tabFeedModelLIZIZ = SearchCommonTools.LIZIZ((FragmentActivity) aObjectS77S0200000_21.l0);
            if (tabFeedModelLIZIZ != null) {
                str = tabFeedModelLIZIZ.tabType;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "shop") && (view = ((C901330ZHk) aObjectS77S0200000_21.l1).LJFF) != null) {
                view.setVisibility(4);
            }
        }
    }

    public static final void onChanged$35(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        FragmentActivity fragmentActivity;
        C0Z16 c0z16 = (C0Z16) obj;
        if (C897930Z4i.LIZIZ((C0ZHL) aObjectS77S0200000_21.l0) && c0z16.LIZIZ == LoadState.ERROR && C897930Z4i.LIZIZ((C0ZHL) aObjectS77S0200000_21.l0)) {
            SearchAiSseDataHandleModule searchAiSseDataHandleModule = (SearchAiSseDataHandleModule) aObjectS77S0200000_21.l1;
            Throwable th = c0z16.LJII;
            C0ZHL c0zhlB0 = searchAiSseDataHandleModule.B0();
            if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
                C819590Vyk.LJ(fragmentActivity, th);
            }
        }
    }

    public static final void onChanged$36(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        C898510Z6o c898510Z6o = (C898510Z6o) obj;
        if (!C897930Z4i.LIZ((C0ZHL) aObjectS77S0200000_21.l0)) {
            Task.callInBackground(new ACallableS55S0300000_21((C0ZHL) aObjectS77S0200000_21.l0, (C895480Yxr) aObjectS77S0200000_21.l1, c898510Z6o, 2));
            SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
            SearchDynamicTools.LIZJ(c898510Z6o, null, ((C0ZHL) aObjectS77S0200000_21.l0).LJ.LIZ, AFLambdaS434S0000000_21.get$arr$(12), null);
        }
    }

    public static final void onChanged$41(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        C860980XjJ c860980XjJ = (C860980XjJ) obj;
        Function2<String, Map<String, ? extends Object>, Unit> eventChangeListener = ((SearchVideoComponentFrameLayout) aObjectS77S0200000_21.l0).getEventChangeListener();
        if (eventChangeListener != null) {
            eventChangeListener.invoke("timeupdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("playTime", Long.valueOf(c860980XjJ.LIZIZ))));
        }
        InterfaceC872170Y3g interfaceC872170Y3g = (InterfaceC872170Y3g) ((Function0) aObjectS77S0200000_21.l1).invoke();
        if (interfaceC872170Y3g != null) {
            interfaceC872170Y3g.LIZIZ(c860980XjJ.LIZ);
        }
    }

    public static final void onChanged$42(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        C860990XjK c860990XjK = (C860990XjK) obj;
        Function2<String, Map<String, ? extends Object>, Unit> eventChangeListener = ((SearchVideoComponentFrameLayout) aObjectS77S0200000_21.l0).getEventChangeListener();
        if (eventChangeListener != null) {
            eventChangeListener.invoke("ended", MapsKt__MapsKt.emptyMap());
        }
        InterfaceC872170Y3g interfaceC872170Y3g = (InterfaceC872170Y3g) ((Function0) aObjectS77S0200000_21.l1).invoke();
        if (interfaceC872170Y3g != null) {
            interfaceC872170Y3g.LIZJ(c860990XjK.LIZ);
        }
    }

    public static final void onChanged$5(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        final RecomWordData recomWordData = (RecomWordData) obj;
        C2380391I0c c2380391I0c = ((SearchRecomWordModel) aObjectS77S0200000_21.l0).n;
        if (c2380391I0c != null) {
            TraceType traceType = TraceType.VIDEO_RECOMMEND_WORDS;
            final Observer observer = (Observer) aObjectS77S0200000_21.l1;
            c2380391I0c.Zk1(traceType, new Runnable() { // from class: X.0Yik
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    observer.onChanged(recomWordData);
                }
            });
            return;
        }
        ((Observer) aObjectS77S0200000_21.l1).onChanged(recomWordData);
    }

    public static final void onChanged$6(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        Object value = ((SearchWordMobEventPresenter) aObjectS77S0200000_21.l0).d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((View) value).getGlobalVisibleRect((Rect) aObjectS77S0200000_21.l1, null)) {
            ((SearchWordMobEventPresenter) aObjectS77S0200000_21.l0).W();
        } else {
            ((SearchWordMobEventPresenter) aObjectS77S0200000_21.l0).e = false;
        }
    }

    public static final void onChanged$11(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        View view = (View) aObjectS77S0200000_21.l0;
        if ((view instanceof ViewGroup) && view != null) {
            View view2 = (View) ((SearchAmbientModule) aObjectS77S0200000_21.l1).p.getValue();
            ALambdaS31S0010000_21 aLambdaS31S0010000_21 = new ALambdaS31S0010000_21(zBooleanValue, 0);
            if (view2 != null) {
                Object parent = view2.getParent();
                if (parent instanceof ViewGroup) {
                    View view3 = (View) parent;
                    while (view3 != null) {
                        aLambdaS31S0010000_21.invoke(view3);
                        if (!Intrinsics.areEqual(view3, view)) {
                            Object parent2 = view3.getParent();
                            if (parent2 instanceof ViewGroup) {
                                view3 = (View) parent2;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    public static final void onChanged$12(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        C1184710gpG c1184710gpG;
        C1184720gpH<?> c1184720gpH = (C1184720gpH) obj;
        if (c1184720gpH.LIZ == RequestType.REFRESH) {
            int i = C880340YYr.LIZIZ[c1184720gpH.LIZLLL.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((C0ZB2) aObjectS77S0200000_21.l0).I0(c1184720gpH, (C0ZHL) aObjectS77S0200000_21.l1);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (!(c1184720gpH instanceof C1184710gpG) || (c1184710gpG = (C1184710gpG) c1184720gpH) == null || c1184710gpG.LIZIZ == 0) {
                return;
            }
            int i2 = C880340YYr.LIZ[c1184710gpG.LJ.ordinal()];
            if (i2 != 1 && i2 != 2) {
                return;
            }
            ((C0ZB2) aObjectS77S0200000_21.l0).I0(c1184720gpH, (C0ZHL) aObjectS77S0200000_21.l1);
        }
    }

    public static final void onChanged$2(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        String str;
        int i;
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 0) {
            Lazy lazy = SearchCommonTools.LIZ;
            TabFeedModel tabFeedModelLIZIZ = SearchCommonTools.LIZIZ((FragmentActivity) aObjectS77S0200000_21.l0);
            if (tabFeedModelLIZIZ != null) {
                str = tabFeedModelLIZIZ.tabType;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, ((SearchGridCommodityFragment) aObjectS77S0200000_21.l1).getTabType())) {
                CoordinatorLayout coordinatorLayout = ((SearchGridCommodityFragment) aObjectS77S0200000_21.l1).p2;
                if (coordinatorLayout != null) {
                    if (SearchCommonTools.LIZJ) {
                        i = 4;
                    } else {
                        i = 8;
                    }
                    coordinatorLayout.setVisibility(i);
                }
                KiwiFruitHandler.DefaultImpls.closeKiwiMode$default(((SearchGridCommodityFragment) aObjectS77S0200000_21.l1).Q4, null, null, 3, null);
            }
        }
    }

    public static final void onChanged$21(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        final String str;
        RecyclerViewAbstract recyclerViewAbstractE;
        C0Z2H c0z2h;
        FeedViewSignal feedViewSignal = (FeedViewSignal) obj;
        if (feedViewSignal != null && C0Z6E.LIZ[feedViewSignal.ordinal()] == 1) {
            C0ZHL c0zhl = (C0ZHL) aObjectS77S0200000_21.l0;
            PageConfig pageConfig = null;
            if (c0zhl != null) {
                pageConfig = c0zhl.LJ;
            }
            if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null || (str = c0z2h.LIZJ) == null) {
                str = "";
            }
            final SearchOptimizeModule searchOptimizeModule = (SearchOptimizeModule) aObjectS77S0200000_21.l1;
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) searchOptimizeModule.g.getValue();
            if (interfaceC891850Ys0 != null && (recyclerViewAbstractE = interfaceC891850Ys0.e()) != null) {
                recyclerViewAbstractE.LJIJI(new Runnable() { // from class: X.0Z6G
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                        final SearchOptimizeModule searchOptimizeModule2 = searchOptimizeModule;
                        final String str2 = str;
                        iOExecutor.execute(new Runnable() { // from class: X.0Z6H
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                searchOptimizeModule2.d.LJIIIIZZ(str2);
                            }
                        });
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    public static final void onChanged$26(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        Object obj2;
        ?? EmptyList;
        FeedModel feedModel;
        List<FeedStructModel> flatList;
        Object data;
        C1184720gpH<Object> c1184720gpHLJJJZ;
        C1184720gpH c1184720gpH = (C1184720gpH) obj;
        if (c1184720gpH.LIZIZ != null) {
            C0ZHL c0zhl = (C0ZHL) aObjectS77S0200000_21.l0;
            SearchMixInnerFeedRankModule searchMixInnerFeedRankModule = (SearchMixInnerFeedRankModule) aObjectS77S0200000_21.l1;
            if (c1184720gpH.LIZLLL == ResponseType.COMMON && c1184720gpH.LIZ == RequestType.LOAD_MORE) {
                Lazy lazy = SearchInnerReRankPitayaManager.LIZIZ;
                String strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhl);
                C0Z12 c0z12 = searchMixInnerFeedRankModule.d;
                if (c0z12 != null && (c1184720gpHLJJJZ = c0z12.LJJJZ()) != null) {
                    obj2 = c1184720gpHLJJJZ.LIZIZ;
                } else {
                    obj2 = null;
                }
                if ((obj2 instanceof C898510Z6o) && (feedModel = (FeedModel) obj2) != null && (flatList = feedModel.getFlatList()) != null) {
                    EmptyList = new ArrayList();
                    Iterator<FeedStructModel> it = flatList.iterator();
                    while (it.hasNext()) {
                        BusinessDataItem businessDataItem = it.next().getBusinessDataItem();
                        if (businessDataItem != null) {
                            data = businessDataItem.getData();
                        } else {
                            data = null;
                        }
                        if ((data instanceof ISearchData) && data != null) {
                            EmptyList.add(data);
                        }
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                SearchInnerReRankPitayaManager.LJI("load_more", strLJIIIIZZ, EmptyList, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public static final void onChanged$27(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        C898510Z6o c898510Z6oH;
        ?? EmptyList;
        List<FeedStructModel> flatList;
        Object data;
        C0Z15 c0z15 = (C0Z15) obj;
        if (C0YY1.LIZ[c0z15.LIZJ.ordinal()] == 1 && c0z15.LIZ == RequestType.REFRESH) {
            SearchInnerReRankModel.Companion.LIZ(false);
            Lazy lazy = SearchInnerReRankPitayaManager.LIZIZ;
            String strLJIIIIZZ = C897930Z4i.LJIIIIZZ((C0ZHL) aObjectS77S0200000_21.l0);
            InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) ((SearchMixInnerFeedRankModule) aObjectS77S0200000_21.l1).e.getValue();
            if (interfaceC887880Ylb != null) {
                c898510Z6oH = interfaceC887880Ylb.h();
            } else {
                c898510Z6oH = null;
            }
            if ((c898510Z6oH instanceof C898510Z6o) && c898510Z6oH != null && (flatList = c898510Z6oH.getFlatList()) != null) {
                EmptyList = new ArrayList();
                Iterator<FeedStructModel> it = flatList.iterator();
                while (it.hasNext()) {
                    BusinessDataItem businessDataItem = it.next().getBusinessDataItem();
                    if (businessDataItem != null) {
                        data = businessDataItem.getData();
                    } else {
                        data = null;
                    }
                    if ((data instanceof ISearchData) && data != null) {
                        EmptyList.add(data);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            SearchInnerReRankPitayaManager.LJI("search", strLJIIIIZZ, EmptyList, null);
        }
    }

    public static final void onChanged$28(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        LoadState loadState;
        ISearchMixFeedRankDelegate iSearchMixFeedRankDelegateLIZJ;
        SearchAdStackInfo searchAdStackInfoLIZLLL;
        C0Z16 c0z16 = (C0Z16) obj;
        Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
        if (!C886210Yiu.LIZ(((C0ZHL) aObjectS77S0200000_21.l0).LIZ) && c0z16 != null && (loadState = c0z16.LIZIZ) != null && C890520Ypr.LIZIZ[loadState.ordinal()] == 1) {
            int i = C890520Ypr.LIZ[c0z16.LIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((SearchMixOutFeedRankModule) aObjectS77S0200000_21.l1).d.LIZ = new double[16];
                    return;
                }
                return;
            }
            ISearchAdStackService iSearchAdStackServiceLJ = SearchAdLoadMoreParamsService.LJ();
            if (iSearchAdStackServiceLJ != null && (searchAdStackInfoLIZLLL = iSearchAdStackServiceLJ.LIZLLL()) != null && searchAdStackInfoLIZLLL.getLoadMoreTypeForRerank() == 1) {
                SearchInFeedDelegateWrapper.LIZJ().onFetchNewData();
                return;
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchOutFeedDelegate.class, false);
            if (serviceFromMap != null) {
                iSearchMixFeedRankDelegateLIZJ = (ISearchMixFeedRankDelegate) serviceFromMap;
            } else {
                iSearchMixFeedRankDelegateLIZJ = SearchOutFeedDelegateWrapper.LIZJ();
            }
            iSearchMixFeedRankDelegateLIZJ.onFetchNewData();
        }
    }

    public static final void onChanged$29(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        SearchResultParam searchResultParamUT;
        String keyword;
        C1172020gUn c1172020gUn;
        SearchEnterParam searchEnterParam;
        C1172020gUn c1172020gUn2;
        InterfaceC897950Z4k interfaceC897950Z4k;
        C0Z16 c0z16 = (C0Z16) obj;
        if (c0z16.LIZIZ == LoadState.START) {
            ActivityResultCaller activityResultCaller = ((C0ZHL) aObjectS77S0200000_21.l0).LIZIZ;
            NewRequestType newRequestType = null;
            if ((activityResultCaller instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) != null) {
                searchResultParamUT = interfaceC897950Z4k.UT();
            } else {
                searchResultParamUT = null;
            }
            RequestParamsModule requestParamsModule = (RequestParamsModule) aObjectS77S0200000_21.l1;
            String str = requestParamsModule.e;
            if (searchResultParamUT == null || (keyword = searchResultParamUT.getKeyword()) == null) {
                keyword = "";
            }
            C0ZDW c0zdw = requestParamsModule.j;
            if (c0zdw != null) {
                Intrinsics.checkNotNull(c0zdw);
                if (TextUtils.isEmpty(c0zdw.d)) {
                    C0ZDW c0zdw2 = requestParamsModule.j;
                    Intrinsics.checkNotNull(c0zdw2);
                    c0zdw2.d = str;
                    C0ZDW c0zdw3 = requestParamsModule.j;
                    Intrinsics.checkNotNull(c0zdw3);
                    c0zdw3.e = keyword;
                }
            }
            if (C0ZCZ.LIZ(((C0ZHL) aObjectS77S0200000_21.l0).LJ.LIZ)) {
                C0Z0P c0z0p = c0z16.LJ;
                if (c0z0p != null && (c1172020gUn2 = c0z0p.LIZ) != null) {
                    newRequestType = c1172020gUn2.LJII;
                }
                if (newRequestType == NewRequestType.FIRST_BRUSH && c0z0p != null && (c1172020gUn = c0z0p.LIZ) != null && (searchEnterParam = c1172020gUn.LJIJI) != null) {
                    searchEnterParam.consumeIsAnchor();
                }
            }
        }
    }

    public static final void onChanged$31(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        C0ZJ2 c0zj2 = (C0ZJ2) obj;
        if (c0zj2 != null) {
            INetworkModule.RequestType requestType = c0zj2.LIZ.LIZ;
            INetworkModule.RequestType requestType2 = INetworkModule.RequestType.REFRESH;
            if (requestType == requestType2 && c0zj2.LIZIZ == INetworkModule.LoadState.START) {
                ((ShopCachalotViewModule) aObjectS77S0200000_21.l0).LJJIJ();
                ((C1193370h3E) aObjectS77S0200000_21.l1).LIZIZ();
                return;
            }
            if (requestType == requestType2 && c0zj2.LIZIZ == INetworkModule.LoadState.EMPTY) {
                ((ShopCachalotViewModule) aObjectS77S0200000_21.l0).LJJIIZI();
                ((ShopCachalotViewModule) aObjectS77S0200000_21.l0).l = false;
            } else if (requestType == requestType2 && c0zj2.LIZIZ == INetworkModule.LoadState.ERROR) {
                ((ShopCachalotViewModule) aObjectS77S0200000_21.l0).LJJIIZI();
                ((ShopCachalotViewModule) aObjectS77S0200000_21.l0).l = false;
            } else {
                if (requestType != requestType2 || c0zj2.LIZIZ != INetworkModule.LoadState.SUCCESS) {
                    return;
                }
                ((ShopCachalotViewModule) aObjectS77S0200000_21.l0).LJJIJ();
                ((ShopCachalotViewModule) aObjectS77S0200000_21.l0).l = true;
            }
        }
    }

    public static final void onChanged$32(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        INetworkModule.LoadState loadState;
        View view;
        C0ZJ2 c0zj2 = (C0ZJ2) obj;
        if (c0zj2 != null && (loadState = c0zj2.LIZIZ) != null) {
            int i = C0ZIP.LIZ[loadState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            View view2 = ((C901330ZHk) aObjectS77S0200000_21.l1).LJFF;
                            if (view2 != null && view2.getVisibility() == 4 && (view = ((C901330ZHk) aObjectS77S0200000_21.l1).LJFF) != null) {
                                view.setVisibility(0);
                            }
                            ((C0ZJ5) ViewModelProviders.of(((C901330ZHk) aObjectS77S0200000_21.l1).LIZJ).get(C0ZJ5.class)).Te(1);
                            return;
                        }
                        return;
                    }
                    C0ZF3 c0zf3 = ((C901330ZHk) aObjectS77S0200000_21.l1).LJIILJJIL;
                    if (c0zf3 == null) {
                        return;
                    }
                    C0ZJ0 c0zj0 = (C0ZJ0) aObjectS77S0200000_21.l0;
                    int i2 = ShopCachalotViewModule.u;
                    C0ZII.LIZ(c0zf3, c0zj0.u);
                    return;
                }
                ((C0ZJ0) aObjectS77S0200000_21.l0).u = true;
                return;
            }
            ((C0ZJ0) aObjectS77S0200000_21.l0).u = false;
        }
    }

    public static final void onChanged$4(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        AbstractC892220Ysb abstractC892220Ysb;
        if ((obj instanceof AbstractC892220Ysb) && (abstractC892220Ysb = (AbstractC892220Ysb) obj) != null) {
            BulletWrapperView bulletWrapperView = (BulletWrapperView) aObjectS77S0200000_21.l0;
            SearchBaseBulletDelegate searchBaseBulletDelegate = (SearchBaseBulletDelegate) aObjectS77S0200000_21.l1;
            Context context = bulletWrapperView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iLJJ = SearchTools.LJJ(abstractC892220Ysb.LIZIZ(C14HI.LIZIZ(bulletWrapperView.getContext(), null, null), context, null));
            IKitViewService iKitViewService = searchBaseBulletDelegate.q;
            if (iKitViewService != null) {
                iKitViewService.updateData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("containerWidth", Integer.valueOf(iLJJ)), TuplesKt.to("isLandscape", Integer.valueOf(abstractC892220Ysb.LIZLLL()))));
            }
        }
    }

    public static final void onChanged$1(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        String aid;
        String str = (String) obj;
        Aweme aweme = ((C861390Xjy) aObjectS77S0200000_21.l0).getAweme();
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(aid, str)) {
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            Aweme aweme2 = ((C861390Xjy) aObjectS77S0200000_21.l0).getAweme();
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (iAwemeServiceLJIJI.getAwemeById(aid2) == null) {
                AwemeService.LJIJI().LLIIIZ(((C861390Xjy) aObjectS77S0200000_21.l0).getAweme());
            }
            C872240Y3n.LIZ(((C861390Xjy) aObjectS77S0200000_21.l0).getQContext().activity()).al1(((C861390Xjy) aObjectS77S0200000_21.l0).getQContext().getUiManager(), ((C861390Xjy) aObjectS77S0200000_21.l0).getQContext().context(), ((SearchCardParams) aObjectS77S0200000_21.l1).a.LJIJI(), (KeepSurfaceTextureView) ((C861390Xjy) aObjectS77S0200000_21.l0).getQuery().findViewByIdFromParent(R.id._0ff_res_0x7f0aac3f));
            PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C861390Xjy) aObjectS77S0200000_21.l0).getQContext().getUiManager().rootView(), R.id._0ff_res_0x7f0aac3f), ((SearchCardParams) aObjectS77S0200000_21.l1).f8617m);
        }
    }

    public static final void onChanged$10(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        SearchBackgroundConfig searchBackgroundConfigLIZ;
        AmbientBindParams ambientBindParams;
        SearchImmersiveHelper searchImmersiveHelperLIZ;
        C0Z16 c0z16 = (C0Z16) obj;
        int i = C882300Ycb.LIZ[c0z16.LIZIZ.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3 && !(!SearchIterationCodeSettings.LIZIZ("fix_ambient_immersive_reset_time")) && c0z16.LIZ == RequestType.REFRESH && c0z16.LIZJ == ResponseType.COMMON && (searchImmersiveHelperLIZ = C0YQD.LIZ(((C0ZHL) aObjectS77S0200000_21.l1).LIZJ)) != null) {
                searchImmersiveHelperLIZ.reset();
                return;
            }
            return;
        }
        ((SearchAmbientModule) aObjectS77S0200000_21.l0).s = false;
        if (c0z16.LIZ != RequestType.REFRESH || c0z16.LIZJ != ResponseType.CHUNK_STREAM) {
            return;
        }
        SearchImmersiveHelper searchImmersiveHelperLIZ2 = C0YQD.LIZ(((C0ZHL) aObjectS77S0200000_21.l1).LIZJ);
        if (searchImmersiveHelperLIZ2 != null) {
            searchImmersiveHelperLIZ2.reset();
        }
        if (SearchAmbientRefactorAB.LIZ()) {
            SearchAmbientController searchAmbientControllerK0 = ((SearchAmbientModule) aObjectS77S0200000_21.l0).K0();
            if (searchAmbientControllerK0 != null && (ambientBindParams = searchAmbientControllerK0.d) != null) {
                ambientBindParams.setImmersiveConfig(null);
            }
            SearchAmbientController searchAmbientControllerK02 = ((SearchAmbientModule) aObjectS77S0200000_21.l0).K0();
            if (searchAmbientControllerK02 != null && (searchBackgroundConfigLIZ = C0ZIJ.LIZ(((C0ZHL) aObjectS77S0200000_21.l1).LIZJ, null, ((SearchAmbientModule) aObjectS77S0200000_21.l0).P0())) != null) {
                searchAmbientControllerK02.b = searchBackgroundConfigLIZ;
            }
        }
        SearchAmbientModule searchAmbientModule = (SearchAmbientModule) aObjectS77S0200000_21.l0;
        FragmentActivity fragmentActivity = ((C0ZHL) aObjectS77S0200000_21.l1).LIZJ;
        SearchAmbientConfig searchAmbientConfig = searchAmbientModule.d;
        if (searchAmbientConfig == null || !searchAmbientConfig.getResetBackgroundOnLoadStart()) {
            return;
        }
        C0ZIJ.LIZIZ(fragmentActivity).yS0(true);
    }

    public static final void onChanged$13(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        String string;
        CorrectViewAmbientHelper correctViewAmbientHelper;
        Object obj2;
        String str;
        int iIntValue;
        Integer intOrNull;
        Map<String, String> map;
        C0Z16 c0z16 = (C0Z16) obj;
        if (c0z16.LIZ == RequestType.REFRESH) {
            if (C0ZCZ.LIZ(((C0ZHL) aObjectS77S0200000_21.l0).LJ.LIZ) && c0z16.LIZIZ == LoadState.START) {
                C0Z0P c0z0p = c0z16.LJ;
                if (c0z0p != null && (map = c0z0p.LIZIZ) != null) {
                    str = map.get("query_correct_type");
                } else {
                    str = null;
                }
                C0ZB2 c0zb2 = (C0ZB2) aObjectS77S0200000_21.l1;
                if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 1;
                }
                c0zb2.g = iIntValue;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadStatusChanged, set correctingType: ");
                sb.append(((C0ZB2) aObjectS77S0200000_21.l1).g);
                CachalotALog.LJ("CorrectViewModule", StringBuilderCache.release(sb));
            }
            if (c0z16.LIZIZ == LoadState.START) {
                C0ZCL c0zcl = C0ZCK.N3;
                Map<String, Object> map2 = c0z16.LIZLLL;
                if (map2 == null || (obj2 = map2.get("search_source")) == null || (string = obj2.toString()) == null) {
                    string = "";
                }
                c0zcl.getClass();
                if (!C0ZCL.LIZ(string)) {
                    C899610ZAu c899610ZAu = ((C0ZB2) aObjectS77S0200000_21.l1).d;
                    if (c899610ZAu != null) {
                        c899610ZAu.setVisibility(8);
                    }
                    if (SearchAmbientRefactorAB.LIZ() && (correctViewAmbientHelper = ((C0ZB2) aObjectS77S0200000_21.l1).f) != null) {
                        correctViewAmbientHelper.LIZJ();
                    }
                }
            }
            if (c0z16.LIZIZ == LoadState.SUCCESS) {
                Map<String, Object> map3 = c0z16.LIZLLL;
                if (map3 != null && Intrinsics.areEqual(map3.get("query_correct_type"), (Object) 0)) {
                    CorrectViewAmbientHelper correctViewAmbientHelper2 = ((C0ZB2) aObjectS77S0200000_21.l1).f;
                    if (correctViewAmbientHelper2 != null) {
                        correctViewAmbientHelper2.LIZJ();
                    }
                    C899610ZAu c899610ZAu2 = ((C0ZB2) aObjectS77S0200000_21.l1).d;
                    if (c899610ZAu2 != null) {
                        c899610ZAu2.setVisibility(8);
                        return;
                    }
                    return;
                }
                C0ZB2 c0zb22 = (C0ZB2) aObjectS77S0200000_21.l1;
                C1184720gpH<?> c1184720gpH = c0z16.LJI;
                C0ZHL moduleContext = (C0ZHL) aObjectS77S0200000_21.l0;
                c0zb22.getClass();
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                c0zb22.I0(c1184720gpH, moduleContext);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$14(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        String str;
        FragmentActivity fragmentActivity;
        C1172020gUn c1172020gUn;
        C1172020gUn c1172020gUn2;
        C898510Z6o c898510Z6o;
        FragmentActivity fragmentActivity2;
        C898510Z6o c898510Z6o2;
        C898510Z6o c898510Z6o3;
        C0Z16 c0z16 = (C0Z16) obj;
        String str2 = null;
        C898510Z6o c898510Z6o4 = null;
        str2 = null;
        boolean z = false;
        if (c0z16.LIZIZ == LoadState.START) {
            if (c0z16.LIZ == RequestType.REFRESH) {
                MixDataHandleModule mixDataHandleModule = (MixDataHandleModule) aObjectS77S0200000_21.l0;
                mixDataHandleModule.g = 0;
                mixDataHandleModule.h = null;
                return;
            }
            return;
        }
        if (!C897930Z4i.LIZIZ((C0ZHL) aObjectS77S0200000_21.l1)) {
            return;
        }
        LoadState loadState = c0z16.LIZIZ;
        if (loadState == LoadState.SUCCESS) {
            C1184720gpH<?> c1184720gpH = c0z16.LJI;
            if (c1184720gpH != null) {
                c898510Z6o = c1184720gpH.LIZIZ;
            } else {
                c898510Z6o = null;
            }
            if ((c898510Z6o instanceof C898510Z6o) && (c898510Z6o3 = c898510Z6o) != null) {
                c898510Z6o3.LJIIL();
            }
            if (c0z16.LIZ == RequestType.REFRESH) {
                MixDataHandleModule mixDataHandleModule2 = (MixDataHandleModule) aObjectS77S0200000_21.l0;
                C1184720gpH<?> c1184720gpH2 = c0z16.LJI;
                if (c1184720gpH2 != null) {
                    c898510Z6o2 = c1184720gpH2.LIZIZ;
                } else {
                    c898510Z6o2 = null;
                }
                if (c898510Z6o2 instanceof C898510Z6o) {
                    c898510Z6o4 = c898510Z6o2;
                }
                mixDataHandleModule2.V0(c898510Z6o4);
                return;
            }
            C0ZHL c0zhlB0 = ((MixDataHandleModule) aObjectS77S0200000_21.l0).B0();
            if (c0zhlB0 == null || (fragmentActivity2 = c0zhlB0.LIZJ) == null) {
                return;
            }
            SearchViewCheckShowService.LJI().LJ(fragmentActivity2);
            C1170960gT5.LIZLLL("result", "general_search");
            return;
        }
        if (loadState != LoadState.ERROR || !C897930Z4i.LIZIZ((C0ZHL) aObjectS77S0200000_21.l1) || c0z16.LIZ == RequestType.LOAD_MORE) {
            return;
        }
        C0Z0P c0z0p = c0z16.LJ;
        if (c0z0p != null && (c1172020gUn2 = c0z0p.LIZ) != null) {
            str = c1172020gUn2.LJIILIIL;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "search_in_hubble_feed")) {
            C0Z0P c0z0p2 = c0z16.LJ;
            if (c0z0p2 != null && (c1172020gUn = c0z0p2.LIZ) != null) {
                str2 = c1172020gUn.LJIILIIL;
            }
            if (!Intrinsics.areEqual(str2, "homepage_search_result")) {
                z = true;
            }
        }
        MixDataHandleModule mixDataHandleModule3 = (MixDataHandleModule) aObjectS77S0200000_21.l0;
        Throwable th = c0z16.LJII;
        mixDataHandleModule3.getClass();
        C1170960gT5.LIZIZ("result", "general_search", th);
        C1176270gbe.LJIILL = "";
        C0ZHL c0zhlB02 = mixDataHandleModule3.B0();
        if (c0zhlB02 == null || (fragmentActivity = c0zhlB02.LIZJ) == null) {
            return;
        }
        PerfServiceImpl.LIZ().getRoutePageReportHelper("search", fragmentActivity).addDataFailedStage(fragmentActivity, 1, "dataFailed");
        if (!z) {
            return;
        }
        C819590Vyk.LJ(fragmentActivity, th);
    }

    public static final void onChanged$15(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        VerticalSearchMonitorEvent verticalSearchMonitorEvent;
        String str;
        String str2;
        String message;
        PageConfig pageConfig;
        Object obj2;
        C898510Z6o c898510Z6o;
        C0Z16 c0z16 = (C0Z16) obj;
        FragmentActivity fragmentActivity = null;
        if (c0z16.LIZIZ == LoadState.SUCCESS) {
            C1184720gpH<?> c1184720gpH = c0z16.LJI;
            if (c1184720gpH != null) {
                obj2 = c1184720gpH.LIZIZ;
            } else {
                obj2 = null;
            }
            if ((obj2 instanceof C898510Z6o) && (c898510Z6o = (C898510Z6o) obj2) != null) {
                c898510Z6o.LJIIL();
            }
            if (c0z16.LIZ == RequestType.REFRESH) {
                String strO0 = ((PoiDataHandleModule) aObjectS77S0200000_21.l0).O0();
                Intrinsics.checkNotNullParameter(strO0, "<set-?>");
                C1176270gbe.LJIILL = strO0;
            }
        }
        if (MonitorSearchEventExperiment.LIZIZ) {
            C0ZHL c0zhl = (C0ZHL) aObjectS77S0200000_21.l1;
            if (c0zhl != null) {
                fragmentActivity = c0zhl.LIZJ;
            }
            C0ZHZ c0zhzLIZ = C0ZHU.LIZ(fragmentActivity);
            if (c0zhzLIZ != null && (verticalSearchMonitorEvent = c0zhzLIZ.a) != null) {
                verticalSearchMonitorEvent.LJJJJI("end_request");
                C0ZHL c0zhl2 = (C0ZHL) aObjectS77S0200000_21.l1;
                String str3 = "";
                if (c0zhl2 == null || (pageConfig = c0zhl2.LJ) == null || (str = pageConfig.LIZ) == null) {
                    str = "";
                }
                verticalSearchMonitorEvent.LJJJJJ(str);
                String searchId = ((PoiDataHandleModule) aObjectS77S0200000_21.l0).O0();
                Intrinsics.checkNotNullParameter(searchId, "searchId");
                verticalSearchMonitorEvent.LJJI("search_id", searchId);
                if (c0z16.LIZ == RequestType.REFRESH) {
                    str2 = "refresh";
                } else {
                    str2 = "load_more";
                }
                verticalSearchMonitorEvent.LJJJJIZL(str2);
                String state = c0z16.LIZIZ.toString();
                Intrinsics.checkNotNullParameter(state, "state");
                verticalSearchMonitorEvent.LJJI("load_state", state);
                Throwable th = c0z16.LJII;
                if (th != null && (message = th.getMessage()) != null) {
                    str3 = message;
                }
                verticalSearchMonitorEvent.LJJI("error", str3);
                verticalSearchMonitorEvent.post();
            }
        }
        if (c0z16.LIZIZ == LoadState.START && c0z16.LIZ == RequestType.REFRESH) {
            SearchLifeService.LJIIJ().LJIIIZ().LIZJ();
        }
    }

    public static final void onChanged$18(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        Object obj2;
        FeedModel feedModel;
        JsonObject businessConfigJson;
        JsonObject asJsonObject;
        JsonObject asJsonObject2;
        String strLJIIIIZZ;
        C0Z2H c0z2h;
        String str;
        C898510Z6o c898510Z6o;
        BusinessConfig businessConfig;
        Map<String, String> nextPage;
        C0Z16 c0z16 = (C0Z16) obj;
        if (c0z16.LIZ == RequestType.REFRESH && c0z16.LIZIZ == LoadState.SUCCESS) {
            try {
                C1184720gpH<?> c1184720gpH = c0z16.LJI;
                PageConfig pageConfig = null;
                if (c1184720gpH != null) {
                    obj2 = c1184720gpH.LIZIZ;
                } else {
                    obj2 = null;
                }
                if ((obj2 instanceof FeedModel) && (feedModel = (FeedModel) obj2) != null && (businessConfigJson = feedModel.getBusinessConfigJson()) != null && (asJsonObject = businessConfigJson.getAsJsonObject(MiPushMessage.KEY_EXTRA)) != null && (asJsonObject2 = asJsonObject.getAsJsonObject("impression_server_log")) != null) {
                    SearchImpressionCollectModule searchImpressionCollectModule = (SearchImpressionCollectModule) aObjectS77S0200000_21.l0;
                    C0ZHL c0zhl = (C0ZHL) aObjectS77S0200000_21.l1;
                    if ((feedModel instanceof C898510Z6o) && (c898510Z6o = (C898510Z6o) feedModel) != null && (businessConfig = c898510Z6o.c) != null && (nextPage = businessConfig.getNextPage()) != null) {
                        strLJIIIIZZ = nextPage.get("search_id");
                    } else {
                        strLJIIIIZZ = null;
                    }
                    String str2 = "";
                    if (strLJIIIIZZ == null && (strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhl)) == null) {
                        strLJIIIIZZ = "";
                    }
                    C888790Yn4 c888790Yn4 = (C888790Yn4) searchImpressionCollectModule.d.getValue();
                    if (c888790Yn4 != null) {
                        C0ZHL c0zhlB0 = searchImpressionCollectModule.B0();
                        if (c0zhlB0 != null) {
                            pageConfig = c0zhlB0.LJ;
                        }
                        if ((pageConfig instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig) != null && (str = c0z2h.LIZLLL) != null) {
                            str2 = str;
                        }
                        C888780Yn3 c888780Yn3Zk1 = c888790Yn4.Zk1(str2);
                        c888780Yn3Zk1.getClass();
                        c888780Yn3Zk1.LIZIZ.put(strLJIIIIZZ, asJsonObject2);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.imp4.SearchImpressionCollectModule$onAllModulesAttached$1", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = SearchTool.LIZ;
                SearchTool.LJIILL(e.toString());
                SearchTool.LJIIL("SearchCommonCustomCrash", e);
            }
        }
    }

    public static final void onChanged$20(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        Object obj2;
        String str;
        PageConfig pageConfig;
        String str2;
        C0Z2H c0z2h;
        C0Z16 c0z16 = (C0Z16) obj;
        if (C882590Yd4.LIZ[c0z16.LIZIZ.ordinal()] == 1) {
            String strLJ = C897930Z4i.LJ((C0ZHL) aObjectS77S0200000_21.l0);
            Map<String, Object> map = c0z16.LIZLLL;
            if (map != null) {
                obj2 = map.get("search_source");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof String) {
                str = (String) obj2;
            } else {
                str = null;
            }
            C0ZHL c0zhl = (C0ZHL) aObjectS77S0200000_21.l0;
            if (c0zhl != null) {
                pageConfig = c0zhl.LJ;
            } else {
                pageConfig = null;
            }
            if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null || (str2 = c0z2h.LIZJ) == null) {
                str2 = "";
            }
            String strI0 = ((SearchOptimizeModule) aObjectS77S0200000_21.l1).I0(str2);
            if (SearchPreloadMonitorExp.LIZ()) {
                C898820Z7t.LIZ.put(str2, null);
            }
            SearchOptimizeModule searchOptimizeModule = (SearchOptimizeModule) aObjectS77S0200000_21.l1;
            searchOptimizeModule.d.LJIIIZ(searchOptimizeModule.h, new C898760Z7n(strLJ, str, str2, (String) null, strI0));
            ((SearchOptimizeModule) aObjectS77S0200000_21.l1).h = false;
        }
        Map<String, Object> map2 = C894310Yvy.LIZ;
        SearchOptimizeConfig searchOptimizeConfigLIZ = C894310Yvy.LIZ(((SearchOptimizeModule) aObjectS77S0200000_21.l1).getPageName());
        if (searchOptimizeConfigLIZ != null && searchOptimizeConfigLIZ.getPreloadBeforeRefresh() != null && c0z16.LIZ == RequestType.REFRESH) {
            int i = C882590Yd4.LIZIZ[c0z16.LIZJ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    if (c0z16.LIZIZ == LoadState.FINISH) {
                        LIZ$0((C0ZHL) aObjectS77S0200000_21.l0, (SearchOptimizeModule) aObjectS77S0200000_21.l1);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (c0z16.LIZIZ != LoadState.SUCCESS) {
                return;
            }
            LIZ$0((C0ZHL) aObjectS77S0200000_21.l0, (SearchOptimizeModule) aObjectS77S0200000_21.l1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$22(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        C1184710gpG c1184710gpG;
        C898510Z6o c898510Z6o;
        C1184720gpH c1184720gpH = (C1184720gpH) obj;
        int i = C883890YfA.LIZIZ[c1184720gpH.LIZLLL.ordinal()];
        C898510Z6o c898510Z6o2 = null;
        if (i != 1) {
            if (i == 2) {
                if (c1184720gpH.LIZ == RequestType.REFRESH && !((C883900YfB) aObjectS77S0200000_21.l0).LIZJ()) {
                    return;
                }
                if (c1184720gpH.LIZ == RequestType.LOAD_MORE && !((C883900YfB) aObjectS77S0200000_21.l0).LIZ()) {
                    return;
                }
                RESPONSE_BODY response_body = c1184720gpH.LIZIZ;
                if (response_body instanceof C898510Z6o) {
                    c898510Z6o2 = (C898510Z6o) response_body;
                }
                ((PreloadDynamicComponentModule) aObjectS77S0200000_21.l1).I0(c898510Z6o2);
                Log.INSTANCE.d("PreloadDynamicComponent", "CommonResponse");
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!(c1184720gpH instanceof C1184710gpG) || (c1184710gpG = (C1184710gpG) c1184720gpH) == null || (c898510Z6o = (C898510Z6o) c1184710gpG.LIZIZ) == null) {
            return;
        }
        int i2 = C883890YfA.LIZ[c1184710gpG.LJ.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3 && i2 != 4 && i2 != 5) {
                    return;
                }
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("chunkSignal:");
                sb.append(c1184710gpG.LJ);
                sb.append(' ');
                log.d("PreloadDynamicComponent", StringBuilderCache.release(sb));
                ((PreloadDynamicComponentModule) aObjectS77S0200000_21.l1).I0(c898510Z6o);
                return;
            }
            if (!((C883900YfB) aObjectS77S0200000_21.l0).LIZLLL()) {
                return;
            }
            PreloadDynamicComponentModule preloadDynamicComponentModule = (PreloadDynamicComponentModule) aObjectS77S0200000_21.l1;
            preloadDynamicComponentModule.I0(preloadDynamicComponentModule.f);
            return;
        }
        if (((C883900YfB) aObjectS77S0200000_21.l0).LIZLLL()) {
            ((PreloadDynamicComponentModule) aObjectS77S0200000_21.l1).f = c898510Z6o;
        } else {
            if (!((C883900YfB) aObjectS77S0200000_21.l0).LJ()) {
                return;
            }
            ((PreloadDynamicComponentModule) aObjectS77S0200000_21.l1).I0(c898510Z6o);
        }
    }

    public static final void onChanged$3(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        Object obj2;
        FeedModel feedModel;
        boolean z;
        Object next;
        Object next2;
        C0Z16 c0z16 = (C0Z16) obj;
        if (c0z16.LIZ == RequestType.REFRESH && c0z16.LIZIZ == LoadState.SUCCESS) {
            C1184720gpH<?> c1184720gpH = c0z16.LJI;
            Object obj3 = null;
            if (c1184720gpH != null) {
                obj2 = c1184720gpH.LIZIZ;
            } else {
                obj2 = null;
            }
            if ((obj2 instanceof C898510Z6o) && (feedModel = (FeedModel) obj2) != null) {
                List<FeedStructModel> flatList = feedModel.getFlatList();
                if ((flatList instanceof Collection) && flatList.isEmpty()) {
                    z = false;
                } else {
                    Iterator<T> it = flatList.iterator();
                    while (it.hasNext()) {
                        if (C885760YiB.LIZIZ((FeedStructModel) it.next())) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                }
                if (((C0ZCM) aObjectS77S0200000_21.l0).e && !z) {
                    C0ZHL c0zhl = (C0ZHL) aObjectS77S0200000_21.l1;
                    Iterator<T> it2 = c0zhl.LIZLLL.LIZIZ().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (next == null || (next instanceof C0ZCK)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (!(next instanceof C0ZCK)) {
                        next = null;
                    }
                    C0ZCK c0zck = (C0ZCK) next;
                    if (c0zck != null) {
                        c0zck.LLIIJLIL(null);
                        C0Z91 c0z91O = c0zck.O();
                        if (c0z91O != null) {
                            c0z91O.L0 = false;
                        }
                    }
                    Iterator<T> it3 = c0zhl.LIZLLL.LIZIZ().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            if (next2 == null || (next2 instanceof AbstractC1184630gp8)) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    if (next2 instanceof AbstractC1184630gp8) {
                        obj3 = next2;
                    }
                    AbstractC1184630gp8 abstractC1184630gp8 = (AbstractC1184630gp8) obj3;
                    if (abstractC1184630gp8 != null) {
                        abstractC1184630gp8.LLJJJIL();
                    }
                }
                ((C0ZCM) aObjectS77S0200000_21.l0).e = z;
            }
        }
    }

    public static final void onChanged$30(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        SearchResultParam searchResultParamLJIIIZ;
        Object next;
        Object obj2;
        FeedModel feedModel;
        C0ZHL c0zhl;
        C874120YAt c874120YAt;
        Object next2;
        Context context;
        Integer numValueOf;
        Long lValueOf;
        FilterOption filterOption;
        SearchResultParam searchResultParamLJIIIZ2;
        GlobalDoodleConfig globalDoodleConfigLJI;
        C1184720gpH<Object> c1184720gpHLJJJZ;
        if (C879500YVl.LIZ[((C0Z15) obj).LIZJ.ordinal()] == 1) {
            Iterator<T> it = ((C0ZHL) aObjectS77S0200000_21.l0).LIZLLL.LIZIZ().iterator();
            while (true) {
                searchResultParamLJIIIZ = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof C0Z12) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof C0Z12)) {
                next = null;
            }
            C0Z12 c0z12 = (C0Z12) next;
            if (c0z12 != null && (c1184720gpHLJJJZ = c0z12.LJJJZ()) != null) {
                obj2 = c1184720gpHLJJJZ.LIZIZ;
            } else {
                obj2 = null;
            }
            if ((obj2 instanceof C898510Z6o) && (feedModel = (FeedModel) obj2) != null && !feedModel.hasMore() && (c0zhl = (C0ZHL) aObjectS77S0200000_21.l0) != null && (c874120YAt = c0zhl.LIZLLL) != null) {
                Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (next2 instanceof InterfaceC891850Ys0) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                if (!(next2 instanceof InterfaceC891850Ys0)) {
                    next2 = null;
                }
                InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next2;
                if (interfaceC891850Ys0 != null) {
                    C0ZAQ c0zaq = (C0ZAQ) aObjectS77S0200000_21.l1;
                    C0ZHL c0zhlB0 = c0zaq.B0();
                    if (c0zhlB0 != null) {
                        context = c0zhlB0.LIZ;
                    } else {
                        context = null;
                    }
                    EmptySpannable.EmptyType emptyType = EmptySpannable.EmptyType.MIX;
                    C0ZHL c0zhlB02 = c0zaq.B0();
                    if (c0zhlB02 != null) {
                        numValueOf = Integer.valueOf(C0YZN.LIZ(c0zhlB02));
                    } else {
                        numValueOf = null;
                    }
                    if (feedModel != null && (globalDoodleConfigLJI = C898070Z4w.LJI(feedModel)) != null) {
                        lValueOf = Long.valueOf(globalDoodleConfigLJI.filterEntranceShowDot);
                    } else {
                        lValueOf = null;
                    }
                    ALambdaS905S0100000_21 aLambdaS905S0100000_21 = new ALambdaS905S0100000_21(c0zaq, 106);
                    ALambdaS958S0100000_21 aLambdaS958S0100000_21 = new ALambdaS958S0100000_21(c0zaq, 17);
                    C0ZHL c0zhlB03 = c0zaq.B0();
                    if (c0zhlB03 != null && (searchResultParamLJIIIZ2 = C897930Z4i.LJIIIZ(c0zhlB03)) != null) {
                        filterOption = searchResultParamLJIIIZ2.getFilterOption();
                    } else {
                        filterOption = null;
                    }
                    C0ZHL c0zhlB04 = c0zaq.B0();
                    if (c0zhlB04 != null) {
                        searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB04);
                    }
                    interfaceC891850Ys0.LLZZLLIL(C883020Ydl.LIZ(context, emptyType, numValueOf, lValueOf, aLambdaS905S0100000_21, aLambdaS958S0100000_21, filterOption, searchResultParamLJIIIZ));
                }
            }
        }
    }

    public static final void onChanged$38(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        String str;
        C874120YAt c874120YAt;
        Object next;
        C874120YAt c874120YAt2;
        Object next2;
        C1172020gUn c1172020gUn;
        C0Z16 c0z16 = (C0Z16) obj;
        if (c0z16.LIZIZ == LoadState.SUCCESS) {
            C1200460hEf c1200460hEf = (C1200460hEf) aObjectS77S0200000_21.l0;
            Intrinsics.checkNotNull(c0z16);
            c1200460hEf.getClass();
            if (c0z16.LIZ == RequestType.REFRESH) {
                C0Z0P c0z0p = c0z16.LJ;
                String strM0 = null;
                if (c0z0p != null && (c1172020gUn = c0z0p.LIZ) != null) {
                    str = c1172020gUn.LJIIIIZZ;
                } else {
                    str = null;
                }
                String str2 = c1200460hEf.d.LJ;
                if (str2 == null) {
                    if (c0z16.LIZJ == ResponseType.CHUNK_STREAM) {
                        C0ZHL c0zhlB0 = c1200460hEf.B0();
                        if (c0zhlB0 != null && (c874120YAt2 = c0zhlB0.LIZLLL) != null) {
                            Iterator<T> it = c874120YAt2.LIZIZ().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next2 = it.next();
                                    if (next2 instanceof C0Z10) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            if (!(next2 instanceof C0Z10)) {
                                next2 = null;
                            }
                            C0Z10 c0z10 = (C0Z10) next2;
                            if (c0z10 != null) {
                                strM0 = c0z10.LLLLIIIILLL();
                            }
                        }
                    } else {
                        C0ZHL c0zhlB02 = c1200460hEf.B0();
                        if (c0zhlB02 != null && (c874120YAt = c0zhlB02.LIZLLL) != null) {
                            Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    if (next instanceof C0Z10) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            if (!(next instanceof C0Z10)) {
                                next = null;
                            }
                            C0Z10 c0z102 = (C0Z10) next;
                            if (c0z102 != null) {
                                strM0 = c0z102.m0();
                            }
                        }
                    }
                } else {
                    strM0 = str2;
                }
                if (Intrinsics.areEqual(str, strM0)) {
                    ((C1200460hEf) aObjectS77S0200000_21.l0).I0((C0ZHL) aObjectS77S0200000_21.l1);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$39(Y.AObjectS77S0200000_21 r8, java.lang.Object r9) {
        /*
            X.0Z16 r9 = (X.C0Z16) r9
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState r0 = r9.LIZIZ
            int[] r1 = X.C879600YVv.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r4 = 1
            if (r0 != r4) goto L9c
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiTextMarkdownPreInitExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4f
            java.lang.Object r1 = r8.l0
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.optimize.SearchAiOptimizeModule r1 = (com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.optimize.SearchAiOptimizeModule) r1
            boolean r0 = r1.f
            if (r0 == 0) goto L4f
            kotlin.Lazy r0 = r1.g
            java.lang.Object r3 = r0.getValue()
            com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene r3 = (com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene) r3
            java.lang.Object r0 = r8.l1
            X.0ZHL r0 = (X.C0ZHL) r0
            android.content.Context r2 = r0.LIZ
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            if (r3 == 0) goto L4a
            int[] r1 = X.C1207540hQ5.LIZ
            int r0 = r3.ordinal()
            r1 = r1[r0]
            if (r1 == r4) goto La7
            r0 = 2
            if (r1 == r0) goto La1
            r0 = 3
            if (r1 == r0) goto La1
        L4a:
            X.0hQK r0 = X.C1207690hQK.LJ
            r0.LIZ(r2)
        L4f:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiCardPreloadEnableExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L95
            java.lang.Object r0 = r8.l1
            X.0ZHL r0 = (X.C0ZHL) r0
            java.lang.String r3 = X.C897930Z4i.LJ(r0)
            java.util.Map<java.lang.String, java.lang.Object> r2 = r9.LIZLLL
            r1 = 0
            if (r2 == 0) goto L9f
            java.lang.String r0 = "search_source"
            java.lang.Object r4 = r2.get(r0)
        L70:
            boolean r0 = r4 instanceof java.lang.String
            if (r0 == 0) goto L9d
            java.lang.String r4 = (java.lang.String) r4
        L76:
            java.lang.String r5 = "ai_chat"
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.optimize.SearchAiOptimizeModule r0 = (com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.optimize.SearchAiOptimizeModule) r0
            kotlin.Lazy r0 = r0.h
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.optimize.SearchOptimizeCore r1 = (com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.optimize.SearchOptimizeCore) r1
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.optimize.SearchAiOptimizeModule r0 = (com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.optimize.SearchAiOptimizeModule) r0
            boolean r0 = r0.f
            X.0Z7n r2 = new X.0Z7n
            r6 = 0
            java.lang.String r7 = ""
            r2.<init>(r3, r4, r5, r6, r7)
            r1.LJIIIZ(r0, r2)
        L95:
            java.lang.Object r1 = r8.l0
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.optimize.SearchAiOptimizeModule r1 = (com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.optimize.SearchAiOptimizeModule) r1
            r0 = 0
            r1.f = r0
        L9c:
            return
        L9d:
            r4 = r1
            goto L76
        L9f:
            r4 = r1
            goto L70
        La1:
            X.0hQN r0 = X.C1207720hQN.LJ
            r0.LIZ(r2)
            goto L4f
        La7:
            X.0hQJ r0 = X.C1207680hQJ.LJ
            r0.LIZ(r2)
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS77S0200000_21.onChanged$39(Y.AObjectS77S0200000_21, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$44(Y.AObjectS77S0200000_21 r6, java.lang.Object r7) {
        /*
            X.0Z16 r7 = (X.C0Z16) r7
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType r1 = r7.LIZ
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType r0 = com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType.REFRESH
            if (r1 != r0) goto L7e
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState r0 = r7.LIZIZ
            int[] r1 = X.C879950YXe.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r4 = 1
            if (r0 != r4) goto L7e
            java.lang.Object r3 = r6.l0
            X.0YXd r3 = (X.C879940YXd) r3
            com.ss.android.ugc.aweme.discover.model.SearchHistoryUtils r5 = com.ss.android.ugc.aweme.discover.model.SearchHistoryUtils.INSTANCE
            X.0YlZ<java.lang.Object> r0 = r3.f
            r2 = 0
            if (r0 == 0) goto La0
            X.0Z6o r1 = r0.h()
        L24:
            boolean r0 = r1 instanceof X.C898510Z6o
            if (r0 != 0) goto L29
            r1 = r2
        L29:
            r5.getClass()
            if (r1 == 0) goto L9d
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig r0 = r1.c
            if (r0 == 0) goto L81
            com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig r0 = r0.getGlobalDoodleConfig()
            if (r0 == 0) goto L7f
            java.lang.String r1 = r0.getEcomIntent()
        L3c:
            java.lang.String r0 = "intent_ecom_search_goods_4_middle_page"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L4d
            java.lang.String r0 = "intent_ecom_search_author_4_middle_page"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L4d
            r4 = 0
        L4d:
            r3.e = r4
            java.lang.Object r0 = r6.l0
            X.0YXd r0 = (X.C879940YXd) r0
            boolean r0 = r0.e
            if (r0 == 0) goto L7e
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchHistoryCompleteIsolationExp.LIZ()
            if (r0 != 0) goto L7e
            java.lang.Object r0 = r6.l1
            X.0ZHL r0 = (X.C0ZHL) r0
            if (r0 == 0) goto L65
            androidx.fragment.app.Fragment r2 = r0.LIZIZ
        L65:
            X.0Z14 r0 = X.C0YSH.LIZ(r2)
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.search.model.SearchResultParam r1 = r0.a
            if (r1 == 0) goto L7e
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r1.getSearchEnterParam()
            if (r0 == 0) goto L7e
            java.lang.String r0 = r0.getEnterSearchFrom()
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.discover.model.SearchHistoryUtils.LIZ(r0, r1)
        L7e:
            return
        L7f:
            if (r1 == 0) goto L9d
        L81:
            com.google.gson.JsonObject r1 = r1.getBusinessConfigJson()
            if (r1 == 0) goto L9d
            java.lang.String r0 = "extra"
            com.google.gson.JsonObject r1 = r1.getAsJsonObject(r0)
            if (r1 == 0) goto L9d
            java.lang.String r0 = "ecom_intent"
            com.google.gson.JsonPrimitive r0 = r1.getAsJsonPrimitive(r0)
            if (r0 == 0) goto L9d
            java.lang.String r1 = r0.getAsString()
            if (r1 != 0) goto L3c
        L9d:
            java.lang.String r1 = ""
            goto L3c
        La0:
            r1 = r2
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS77S0200000_21.onChanged$44(Y.AObjectS77S0200000_21, java.lang.Object):void");
    }

    public static final void onChanged$7(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        SearchLynxViewHolder searchLynxViewHolder;
        C880470YZe c880470YZe;
        MutableLiveData<Integer> mutableLiveData;
        ViewGroup viewGroup;
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 1) {
                C880490YZg c880490YZg = (C880490YZg) aObjectS77S0200000_21.l0;
                C880470YZe c880470YZe2 = c880490YZg.LIZJ;
                if (c880470YZe2 != null) {
                    c880470YZe2.c = false;
                }
                SearchLynxViewHolder searchLynxViewHolder2 = c880490YZg.LIZIZ;
                if (searchLynxViewHolder2 != null) {
                    searchLynxViewHolder2.LJI("viewDisappear", new JSONObject());
                }
                C880490YZg c880490YZg2 = (C880490YZg) aObjectS77S0200000_21.l0;
                ViewGroup viewGroup2 = c880490YZg2.LJ;
                if (viewGroup2 != null && (viewGroup = c880490YZg2.LIZLLL) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewGroup2);
                }
                C880490YZg c880490YZg3 = (C880490YZg) aObjectS77S0200000_21.l0;
                InterfaceC880530YZk interfaceC880530YZk = (InterfaceC880530YZk) aObjectS77S0200000_21.l1;
                if (c880490YZg3.LIZ) {
                    SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
                    if (!SearchMediaCenter.LJII) {
                        SearchMediaCenter.LJII = true;
                        SearchMediaCenter.LJIIZILJ();
                    }
                    if (interfaceC880530YZk != null) {
                        interfaceC880530YZk.resumeVideo();
                    }
                }
                SearchLynxViewHolder searchLynxViewHolder3 = ((C880490YZg) aObjectS77S0200000_21.l0).LIZIZ;
                if (searchLynxViewHolder3 != null) {
                    searchLynxViewHolder3.onDestroy();
                }
                C880490YZg c880490YZg4 = (C880490YZg) aObjectS77S0200000_21.l0;
                c880490YZg4.LIZIZ = null;
                c880490YZg4.LJ = null;
                Observer<Integer> observer = c880490YZg4.LJFF;
                if (observer != null && (c880470YZe = c880490YZg4.LIZJ) != null && (mutableLiveData = c880470YZe.a) != null) {
                    mutableLiveData.removeObserver(observer);
                }
                ((C880490YZg) aObjectS77S0200000_21.l0).LJFF = null;
                return;
            }
            if (num.intValue() == 2) {
                SearchLynxViewHolder searchLynxViewHolder4 = ((C880490YZg) aObjectS77S0200000_21.l0).LIZIZ;
                if (searchLynxViewHolder4 == null) {
                    return;
                }
                searchLynxViewHolder4.LJI("viewDisappear", new JSONObject());
                return;
            }
            if (num.intValue() != 0 || (searchLynxViewHolder = ((C880490YZg) aObjectS77S0200000_21.l0).LIZIZ) == null) {
                return;
            }
            searchLynxViewHolder.LJI("viewAppear", new JSONObject());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ$0(X.C0ZHL r13, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.optimize.SearchOptimizeModule r14) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS77S0200000_21.LIZ$0(X.0ZHL, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.optimize.SearchOptimizeModule):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$0(Y.AObjectS77S0200000_21 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS77S0200000_21.onChanged$0(Y.AObjectS77S0200000_21, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$16(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        Fragment fragment;
        SearchResultParam searchResultParam;
        boolean z;
        String strLJIIJ;
        C898510Z6o c898510Z6o;
        C898510Z6o c898510Z6o2;
        Integer numValueOf;
        RecyclerView.Adapter adapter;
        C1EKU c1eku;
        RecyclerView recyclerView;
        String strLJIIJ2;
        int iLIZ;
        GlobalDoodleConfig globalDoodleConfigLJFF;
        C0Z16 c0z16 = (C0Z16) obj;
        int i = C879960YXf.LIZ[c0z16.LIZIZ.ordinal()];
        SearchEnterParam searchEnterParam = null;
        adapter = null;
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter2 = null;
        searchEnterParam = null;
        int iIntValue = 1;
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && c0z16.LIZ == RequestType.REFRESH && (strLJIIJ = C897930Z4i.LJIIJ((C0ZHL) aObjectS77S0200000_21.l1)) != null) {
                    Map<String, Double> map = SearchDoubleColumnLoadMoreRemainsAB.LIZ;
                    if (SearchDoubleColumnLoadMoreRemainsAB.LIZ(strLJIIJ) > 0) {
                        com.bytedance.android.ug.Log.i("GeneralCachalotFeedViewModule", "GeneralCachalotFeedViewModule:LoadState.SUCCESS ");
                        GeneralCachalotFeedViewModule generalCachalotFeedViewModule = (GeneralCachalotFeedViewModule) aObjectS77S0200000_21.l0;
                        C1184720gpH<?> c1184720gpH = c0z16.LJI;
                        if (c1184720gpH != null) {
                            c898510Z6o = c1184720gpH.LIZIZ;
                        } else {
                            c898510Z6o = null;
                        }
                        if (c898510Z6o instanceof C898510Z6o) {
                            c898510Z6o2 = c898510Z6o;
                        } else {
                            c898510Z6o2 = null;
                        }
                        generalCachalotFeedViewModule.getClass();
                        if (c898510Z6o2 != null && (globalDoodleConfigLJFF = C898070Z4w.LJFF(c898510Z6o2)) != null) {
                            numValueOf = Integer.valueOf(globalDoodleConfigLJFF.getDoubleColumnButtonStyle());
                        } else {
                            numValueOf = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("updateLoadMoreThreshold****doubleColumnButtonStyle: ");
                        sb.append(numValueOf);
                        com.bytedance.android.ug.Log.i("GeneralCachalotFeedViewModule", StringBuilderCache.release(sb));
                        if (numValueOf != null) {
                            int iIntValue2 = numValueOf.intValue();
                            C0ZHL c0zhlB0 = generalCachalotFeedViewModule.B0();
                            if (c0zhlB0 != null && (strLJIIJ2 = C897930Z4i.LJIIJ(c0zhlB0)) != null) {
                                if (iIntValue2 == 2) {
                                    iLIZ = SearchDoubleColumnLoadMoreRemainsAB.LIZ(strLJIIJ2);
                                } else {
                                    iLIZ = SearchLoadMoreRemainsAB.LIZ(strLJIIJ2);
                                }
                                Integer numValueOf2 = Integer.valueOf(iLIZ);
                                if (numValueOf2 != null) {
                                    iIntValue = numValueOf2.intValue();
                                }
                            }
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("updateLoadMoreThreshold****threshold: ");
                        sb2.append(iIntValue);
                        com.bytedance.android.ug.Log.i("GeneralCachalotFeedViewModule", StringBuilderCache.release(sb2));
                        View viewLJJIJL = generalCachalotFeedViewModule.LJJIJL();
                        if ((viewLJJIJL instanceof RecyclerView) && (recyclerView = (RecyclerView) viewLJJIJL) != null) {
                            adapter = recyclerView.getAdapter();
                        } else {
                            adapter = null;
                        }
                        if ((adapter instanceof C1EKU) && (c1eku = (C1EKU) adapter) != null) {
                            adapter2 = c1eku.e;
                        }
                        Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
                        ((C0Z73) adapter2).I.LJIIIZ = iIntValue;
                        return;
                    }
                    return;
                }
                return;
            }
            GeneralCachalotFeedViewModule generalCachalotFeedViewModule2 = (GeneralCachalotFeedViewModule) aObjectS77S0200000_21.l0;
            C0Z65 c0z65 = generalCachalotFeedViewModule2.f;
            if (c0z65 == null) {
                return;
            }
            C893920YvL c893920YvL = generalCachalotFeedViewModule2.B;
            if (c0z16.LIZ == RequestType.REFRESH) {
                z = true;
            } else {
                z = false;
            }
            c893920YvL.getClass();
            int i2 = C223700mu.LIZ;
            if (i2 <= 0 && C201000jF.LIZ == 0.8f) {
                return;
            }
            if (z) {
                c893920YvL.LIZ = false;
            }
            if (c893920YvL.LIZ) {
                return;
            }
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            List list = C010B.LIZIZ;
            if (list == null) {
                list = C010B.LIZ;
            }
            TreeEditApi treeEditApiLLZZ = c0z65.LLZZ();
            if (treeEditApiLLZZ != null) {
                treeEditApiLLZZ.LIZLLL(new ALambdaS494S0200000_21(list, (List<String>) booleanRef, (Ref.BooleanRef) 37));
            }
            if (booleanRef.element) {
                c893920YvL.LIZ = true;
                float f = C201000jF.LIZ;
                c0z65.Y(0.8f, -1);
                return;
            }
            c0z65.Y(C201000jF.LIZ, i2);
            return;
        }
        if (c0z16.LIZ != RequestType.REFRESH) {
            return;
        }
        GeneralCachalotFeedViewModule generalCachalotFeedViewModule3 = (GeneralCachalotFeedViewModule) aObjectS77S0200000_21.l0;
        generalCachalotFeedViewModule3.getClass();
        C0ZHL c0zhlB02 = generalCachalotFeedViewModule3.B0();
        if (c0zhlB02 != null) {
            fragment = c0zhlB02.LIZIZ;
        } else {
            fragment = null;
        }
        C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
        if (c0z14LIZ != null && (searchResultParam = c0z14LIZ.a) != null) {
            searchEnterParam = searchResultParam.getSearchEnterParam();
        }
        C895460Yxp.LIZ(searchEnterParam);
        C870190XyA.LJ = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    public static final void onChanged$23(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        Object obj2;
        C1184710gpG c1184710gpG;
        List listLJJIIZ;
        ?? EmptyList;
        List<FeedStructModel> flatList;
        Object data;
        C1184720gpH c1184720gpH = (C1184720gpH) obj;
        String strLJIIJ = null;
        if (c1184720gpH != null && (obj2 = c1184720gpH.LIZIZ) != null && c1184720gpH.LIZLLL == ResponseType.CHUNK_STREAM && (c1184720gpH instanceof C1184710gpG) && (c1184710gpG = (C1184710gpG) c1184720gpH) != null) {
            int i = C883970YfI.LIZ[c1184710gpG.LJ.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3 && i != 4) {
                    return;
                }
                ((PreloadResourceModule) aObjectS77S0200000_21.l0).f = false;
                if (!SearchPrefetchImageWhenAppendExperiment.LIZ()) {
                    return;
                }
                if (SearchPrefetchImageOptExperiment.LIZIZ()) {
                    PreloadResourceModule.M0((PreloadResourceModule) aObjectS77S0200000_21.l0, 0, "first_screen", 12);
                    return;
                }
                PreloadResourceModule preloadResourceModule = (PreloadResourceModule) aObjectS77S0200000_21.l0;
                FeedModel feedModel = (FeedModel) c1184710gpG.LIZIZ;
                preloadResourceModule.getClass();
                if (feedModel != null && (flatList = feedModel.getFlatList()) != null) {
                    EmptyList = new ArrayList();
                    Iterator<FeedStructModel> it = flatList.iterator();
                    while (it.hasNext()) {
                        BusinessDataItem businessDataItem = it.next().getBusinessDataItem();
                        if (businessDataItem != null && (data = businessDataItem.getData()) != null) {
                            EmptyList.add(data);
                        }
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (EmptyList.isEmpty()) {
                    return;
                }
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(SearchPrefetchImageExperiment.LIZ() - ((Ref.IntRef) aObjectS77S0200000_21.l1).element, EmptyList.size());
                ((Ref.IntRef) aObjectS77S0200000_21.l1).element += iCoerceAtMost;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[observeResponse] ");
                sb.append(c1184710gpG.LJ);
                sb.append(", responseBody:");
                sb.append(obj2.hashCode());
                sb.append(", preloadSize: ");
                sb.append(iCoerceAtMost);
                C1181120gjT.LIZ("PreloadResourceModule", StringBuilderCache.release(sb));
                List listSubList = EmptyList.subList(0, iCoerceAtMost);
                C0ZHL c0zhlB0 = ((PreloadResourceModule) aObjectS77S0200000_21.l0).B0();
                if (c0zhlB0 != null) {
                    strLJIIJ = C897930Z4i.LJIIJ(c0zhlB0);
                }
                C888250YmC.LIZ(strLJIIJ, listSubList, SearchPrefetchImageWhenAppendExperiment.LIZ());
                return;
            }
            ((PreloadResourceModule) aObjectS77S0200000_21.l0).f = false;
            if (!SearchPrefetchImageWhenStreamExperiment.LIZ()) {
                return;
            }
            InterfaceC887870Yla interfaceC887870Yla = (InterfaceC887870Yla) ((PreloadResourceModule) aObjectS77S0200000_21.l0).i.getValue();
            if (interfaceC887870Yla != null) {
                listLJJIIZ = interfaceC887870Yla.LJJIIZ();
            } else {
                listLJJIIZ = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[onViewCreated][observeResponse] FORECAST_HIT responseBody:");
            sb2.append(obj2.hashCode());
            C1181120gjT.LIZ("PreloadResourceModule", StringBuilderCache.release(sb2));
            C0ZHL c0zhlB02 = ((PreloadResourceModule) aObjectS77S0200000_21.l0).B0();
            if (c0zhlB02 != null) {
                strLJIIJ = C897930Z4i.LJIIJ(c0zhlB02);
            }
            if (SearchPrefetchImageOptExperiment.LIZIZ()) {
                PreloadResourceModule.M0((PreloadResourceModule) aObjectS77S0200000_21.l0, 0, "first_screen", 12);
            } else {
                C888250YmC.LIZ(strLJIIJ, listLJJIIZ, SearchPrefetchImageWhenStreamExperiment.LIZ());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$34(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        Object obj2;
        Object next;
        DynamicCardData dynamicCardData;
        FeedStructModel struct;
        Object next2;
        FeedStructModel struct2;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        C0Z16 c0z16 = (C0Z16) obj;
        int i = C884290Yfo.LIZ[c0z16.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3 && i != 4 && i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1184720gpH<?> c1184720gpH = c0z16.LJI;
        if (c1184720gpH != null) {
            obj2 = c1184720gpH.LIZIZ;
        } else {
            obj2 = null;
        }
        boolean z = obj2 instanceof C898510Z6o;
        T t2 = obj2;
        if (!z) {
            t2 = 0;
        }
        objectRef.element = t2;
        LinkedHashMap<Integer, AiCardClientDataHolder> linkedHashMap = new LinkedHashMap<>();
        FeedModel feedModel = (FeedModel) objectRef.element;
        if (feedModel != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(feedModel)) != null) {
            flatFeedModelToListHelperLJIIIIZZ.i = true;
        }
        FeedModel feedModel2 = (FeedModel) objectRef.element;
        if (feedModel2 != null) {
            feedModel2.getFlatList();
        }
        FeedModel feedModel3 = (FeedModel) objectRef.element;
        if (feedModel3 != null && (struct2 = feedModel3.getStruct()) != null) {
            struct2.traverseNew(new ALambdaS99S0400000_21(objectRef, (Ref.ObjectRef<C898510Z6o>) linkedHashMap, (LinkedHashMap<Integer, AiCardClientDataHolder>) aObjectS77S0200000_21.l1, (C0ZHL) aObjectS77S0200000_21.l0, (SearchAiOriginalLoadModule) 5));
        }
        if (!linkedHashMap.isEmpty()) {
            Iterator<T> it = ((C0ZHL) aObjectS77S0200000_21.l1).LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (next2 instanceof InterfaceC1203780hK1) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof InterfaceC1203780hK1)) {
                next2 = null;
            }
            InterfaceC1203780hK1 interfaceC1203780hK1 = (InterfaceC1203780hK1) next2;
            if (interfaceC1203780hK1 != null) {
                interfaceC1203780hK1.LLILII(linkedHashMap);
            }
        }
        FeedModel feedModel4 = (FeedModel) objectRef.element;
        if (feedModel4 != null && (struct = feedModel4.getStruct()) != null) {
            struct.traverseNew(new ALambdaS905S0100000_21((SearchAiOriginalLoadModule) aObjectS77S0200000_21.l0, 156));
        }
        C898510Z6o c898510Z6o = (C898510Z6o) objectRef.element;
        if (c898510Z6o != null) {
            SearchAiOriginalLoadModule searchAiOriginalLoadModule = (SearchAiOriginalLoadModule) aObjectS77S0200000_21.l0;
            C0ZHL c0zhl = (C0ZHL) aObjectS77S0200000_21.l1;
            searchAiOriginalLoadModule.getClass();
            CopyOnWriteArrayList<BusinessDataItem> businessData = c898510Z6o.getBusinessData();
            if (businessData != null) {
                Iterator<BusinessDataItem> it2 = businessData.iterator();
                while (it2.hasNext()) {
                    Object data = it2.next().getData();
                    if ((data instanceof DynamicCardData) && (dynamicCardData = (DynamicCardData) data) != null) {
                        dynamicCardData.setFromAI(true);
                    }
                }
            }
            Iterator<T> it3 = c0zhl.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (next instanceof CachalotFeedViewModule) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof CachalotFeedViewModule)) {
                next = null;
            }
            CachalotFeedViewModule cachalotFeedViewModule = (CachalotFeedViewModule) next;
            if (cachalotFeedViewModule != null) {
                cachalotFeedViewModule.T0(c898510Z6o, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$37(Y.AObjectS77S0200000_21 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS77S0200000_21.onChanged$37(Y.AObjectS77S0200000_21, java.lang.Object):void");
    }

    public static final void onChanged$40(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        String str;
        String str2;
        Integer numValueOf;
        Integer numValueOf2;
        IPlayerManager iPlayerManager;
        IPlayerManager iPlayerManager2;
        p pVar;
        Integer num = (Integer) obj;
        Intrinsics.checkNotNull(num);
        String strLIZ = C0Y2W.LIZ(num.intValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setupView][setPlayStatusObserver] ");
        sb.append(strLIZ);
        sb.append(' ');
        sb.append(((SearchVideoComponentFrameLayout) aObjectS77S0200000_21.l0).getLogMsgIdentifier());
        C1181130gjU.LIZ("SearchVideoComponentFl", StringBuilderCache.release(sb));
        if (num.intValue() == 0) {
            Function2<String, Map<String, ? extends Object>, Unit> eventChangeListener = ((SearchVideoComponentFrameLayout) aObjectS77S0200000_21.l0).getEventChangeListener();
            if (eventChangeListener != null) {
                eventChangeListener.invoke("play", MapsKt__MapsKt.emptyMap());
                return;
            }
            return;
        }
        if (num.intValue() == 1) {
            Function2<String, Map<String, ? extends Object>, Unit> eventChangeListener2 = ((SearchVideoComponentFrameLayout) aObjectS77S0200000_21.l0).getEventChangeListener();
            if (eventChangeListener2 != null) {
                eventChangeListener2.invoke("play", MapsKt__MapsKt.emptyMap());
            }
            Fragment fragment = (Fragment) aObjectS77S0200000_21.l1;
            SearchVideoComponentFrameLayout searchVideoComponentFrameLayout = (SearchVideoComponentFrameLayout) aObjectS77S0200000_21.l0;
            FragmentActivity activity = fragment.getActivity();
            if (activity == null) {
                return;
            }
            C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(searchVideoComponentFrameLayout.e);
            Integer numValueOf3 = null;
            if (c0yd0LIZIZ != null) {
                str = c0yd0LIZIZ.LIZJ;
            } else {
                str = null;
            }
            SearchVideoPlayer searchVideoPlayerZk1 = C872240Y3n.LIZ(activity).Zk1(searchVideoComponentFrameLayout.a);
            if (searchVideoPlayerZk1 != null && (pVar = searchVideoPlayerZk1.LJIIIZ) != null) {
                str2 = pVar.LJII;
            } else {
                str2 = null;
            }
            p pVarLIZJ = q.a.LIZ.LIZJ(str2);
            if (pVarLIZJ != null) {
                if (searchVideoPlayerZk1 != null) {
                    iPlayerManager2 = searchVideoPlayerZk1.LJIIIIZZ;
                } else {
                    iPlayerManager2 = null;
                }
                pVarLIZJ.LJI = iPlayerManager2;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[setShareInfoPlayer] ");
            sb2.append(strLIZ);
            sb2.append(" player:");
            if (searchVideoPlayerZk1 != null && (iPlayerManager = searchVideoPlayerZk1.LJIIIIZZ) != null) {
                numValueOf = Integer.valueOf(iPlayerManager.hashCode());
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            sb2.append(" searchVideoPlayer:");
            if (searchVideoPlayerZk1 != null) {
                numValueOf2 = Integer.valueOf(searchVideoPlayerZk1.hashCode());
            } else {
                numValueOf2 = null;
            }
            sb2.append(numValueOf2);
            sb2.append(" followPlayShareInfo:");
            if (pVarLIZJ != null) {
                numValueOf3 = Integer.valueOf(pVarLIZJ.hashCode());
            }
            sb2.append(numValueOf3);
            sb2.append(" shareId:");
            sb2.append(str2);
            sb2.append(" lynxPlayShareId:");
            sb2.append(str);
            sb2.append(" shareId==lynxPlayShareId:");
            sb2.append(Intrinsics.areEqual(str2, str));
            sb2.append(' ');
            sb2.append(searchVideoComponentFrameLayout.getLogMsgIdentifier());
            C1181130gjU.LIZ("SearchVideoComponentFl", StringBuilderCache.release(sb2));
            return;
        }
        if (num.intValue() == 2) {
            Function2<String, Map<String, ? extends Object>, Unit> eventChangeListener3 = ((SearchVideoComponentFrameLayout) aObjectS77S0200000_21.l0).getEventChangeListener();
            if (eventChangeListener3 == null) {
                return;
            }
            eventChangeListener3.invoke("pause", MapsKt__MapsKt.emptyMap());
            return;
        }
        if (num.intValue() == 3) {
            Function2<String, Map<String, ? extends Object>, Unit> eventChangeListener4 = ((SearchVideoComponentFrameLayout) aObjectS77S0200000_21.l0).getEventChangeListener();
            if (eventChangeListener4 == null) {
                return;
            }
            eventChangeListener4.invoke("loading", MapsKt__MapsKt.emptyMap());
            return;
        }
        num.intValue();
    }

    public static final void onChanged$43(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        SearchFastSlowSlideMonitor searchFastSlowSlideMonitor;
        String strLJIIJ;
        PageConfig pageConfig;
        String str;
        PageConfig pageConfig2;
        String str2;
        Fragment fragment;
        InterfaceC1182810gmC interfaceC1182810gmC;
        SearchResultParam searchResultParam;
        String searchStyle;
        C0Z2H c0z2h;
        C0Z2H c0z2h2;
        final AppBarLayout appBarLayoutLJIILL;
        View feedView;
        C0Z16 c0z16 = (C0Z16) obj;
        int i = C880050YXo.LIZ[c0z16.LIZIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                InterfaceC891850Ys0<?> interfaceC891850Ys0 = ((C0Z9G) aObjectS77S0200000_21.l0).e;
                if (interfaceC891850Ys0 != null && (feedView = interfaceC891850Ys0.getFeedView()) != null) {
                    final C0Z9G c0z9g = (C0Z9G) aObjectS77S0200000_21.l0;
                    TimonTransmit.android_view_View_post(feedView, new Runnable() { // from class: X.0Z9I
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str3;
                            if (SearchExactlyHeightMobAB.LIZ()) {
                                C0Z9G c0z9g2 = c0z9g;
                                int i2 = c0z9g2.l;
                                long j = c0z9g2.k;
                                AbstractC887860YlZ<Object> abstractC887860YlZ = c0z9g2.i;
                                C898510Z6o c898510Z6oH = null;
                                if (abstractC887860YlZ != null) {
                                    c898510Z6oH = abstractC887860YlZ.h();
                                }
                                if (!(c898510Z6oH instanceof C898510Z6o) || c898510Z6oH == null || (str3 = c898510Z6oH.a) == null) {
                                    str3 = "";
                                }
                                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                                SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(c0z9g.D0());
                                if (SearchExactlyHeightMobAB.LIZ() && i2 != 1) {
                                    Task.callInBackground(new ACallableS1S1100100_21(System.currentTimeMillis() - j, searchResultShowEventLJIIIZ, str3, 0));
                                }
                            }
                        }
                    });
                }
                InterfaceC899590ZAs interfaceC899590ZAs = ((C0Z9G) aObjectS77S0200000_21.l0).j;
                if (interfaceC899590ZAs != null && (appBarLayoutLJIILL = interfaceC899590ZAs.LJIILL()) != null) {
                    final C0ZHL c0zhl = (C0ZHL) aObjectS77S0200000_21.l1;
                    final C0Z9G c0z9g2 = (C0Z9G) aObjectS77S0200000_21.l0;
                    TimonTransmit.android_view_View_post(appBarLayoutLJIILL, new Runnable() { // from class: X.0Z9H
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            final String str3;
                            final int height;
                            View viewLJJIJL;
                            if (SearchExactlyHeightMobAB.LIZ()) {
                                AppBarLayout appBarLayout = appBarLayoutLJIILL;
                                final int fixedScreenWidth = ScreenUtils.getFixedScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
                                final int i2 = c0zhl.LIZ.getResources().getDisplayMetrics().heightPixels;
                                final int i3 = c0zhl.LIZ.getResources().getDisplayMetrics().densityDpi;
                                AbstractC887860YlZ<Object> abstractC887860YlZ = c0z9g2.i;
                                C898510Z6o c898510Z6oH = null;
                                if (abstractC887860YlZ != null) {
                                    c898510Z6oH = abstractC887860YlZ.h();
                                }
                                if (!(c898510Z6oH instanceof C898510Z6o) || c898510Z6oH == null || (str3 = c898510Z6oH.a) == null) {
                                    str3 = "";
                                }
                                InterfaceC891850Ys0<?> interfaceC891850Ys02 = c0z9g2.e;
                                if (interfaceC891850Ys02 != null && (viewLJJIJL = interfaceC891850Ys02.LJJIJL()) != null) {
                                    height = viewLJJIJL.getHeight();
                                } else {
                                    height = -1;
                                }
                                if (appBarLayout != null && SearchExactlyHeightMobAB.LIZ()) {
                                    final Ref.IntRef intRef = new Ref.IntRef();
                                    int height2 = appBarLayout.getHeight();
                                    intRef.element = height2;
                                    if (height2 != 0) {
                                        Task.callInBackground(new Callable() { // from class: X.0Z9P
                                            @Override // java.util.concurrent.Callable
                                            public final Object call() throws JSONException {
                                                Object objValueOf;
                                                JSONObject jSONObject = new JSONObject();
                                                try {
                                                    int i4 = height;
                                                    if (i4 == 0) {
                                                        objValueOf = -1;
                                                    } else {
                                                        objValueOf = Float.valueOf((intRef.element / i4) * 1000);
                                                    }
                                                    jSONObject.put("card_height", objValueOf);
                                                    jSONObject.put("rank", -1);
                                                    jSONObject.put("card_name", "gs");
                                                    jSONObject.put("device_os", "android");
                                                    jSONObject.put("screen_width", fixedScreenWidth);
                                                    jSONObject.put("screen_height", i2);
                                                    jSONObject.put("screen_dpi", i3);
                                                    jSONObject.put("log_id", str3);
                                                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("exactly_height_card_info", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.ExactlyHeightMobHelper", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.ExactlyHeightMobHelper$mobGSExactlyHeightCardInfo$1", "call", "()V", "0");
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.mob.ExactlyHeightMobHelper$mobGSExactlyHeightCardInfo$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        });
                                    }
                                }
                            }
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        if (c0z16.LIZ != RequestType.REFRESH) {
            return;
        }
        C0Z9G c0z9g3 = (C0Z9G) aObjectS77S0200000_21.l0;
        if (c0z9g3.D0() == null) {
            return;
        }
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1183050gma c1183050gmaD0 = c0z9g3.D0();
        Intrinsics.checkNotNull(c1183050gmaD0);
        SearchResultShowEvent searchResultShowEventLJIILIIL = c1182980gmT.LJIILIIL(c1183050gmaD0);
        String str3 = "";
        if (searchResultShowEventLJIILIIL != null) {
            searchResultShowEventLJIILIIL.LJII(c0z9g3.g);
            if (c0z9g3.f) {
                searchResultShowEventLJIILIIL.LJIIL();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C0ZHL c0zhlB0 = c0z9g3.B0();
            if (c0zhlB0 != null) {
                pageConfig = c0zhlB0.LJ;
            } else {
                pageConfig = null;
            }
            if (!(pageConfig instanceof C0Z2H) || (c0z2h2 = (C0Z2H) pageConfig) == null || (str = c0z2h2.LIZJ) == null) {
                str = "";
            }
            linkedHashMap.put("tab_label_name", str);
            C0ZHL c0zhlB02 = c0z9g3.B0();
            if (c0zhlB02 != null) {
                pageConfig2 = c0zhlB02.LJ;
            } else {
                pageConfig2 = null;
            }
            if ((pageConfig2 instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig2) != null) {
                str2 = c0z2h.LIZLLL;
            } else {
                str2 = null;
            }
            linkedHashMap.put("tabType", Integer.valueOf(C0Z9K.LIZ(str2)));
            C0ZHL c0zhlB03 = c0z9g3.B0();
            if (c0zhlB03 != null) {
                fragment = c0zhlB03.LIZIZ;
            } else {
                fragment = null;
            }
            C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
            if (c0z14LIZ != null && (searchResultParam = c0z14LIZ.a) != null) {
                linkedHashMap.put("keyword", searchResultParam.getKeyword());
                linkedHashMap.put("search_from", searchResultParam.getSearchFrom());
                linkedHashMap.put("search_enter_from", searchResultParam.getSearchEnterFromPage());
                SearchEnterParam searchEnterParam = searchResultParam.getSearchEnterParam();
                if (searchEnterParam == null || (searchStyle = searchEnterParam.getSearchStyle()) == null) {
                    searchStyle = "";
                }
                linkedHashMap.put("search_style", searchStyle);
                String vosTouchType = searchResultParam.getVosTouchType();
                if (vosTouchType == null) {
                    vosTouchType = "";
                }
                linkedHashMap.put("vos_touch_type", vosTouchType);
                linkedHashMap.put("vos_soft_vad", Integer.valueOf(searchResultParam.getVosSoftVad()));
            }
            searchResultShowEventLJIILIIL.LJJIFFI(linkedHashMap);
            C0ZH3 c0zh3 = c0z9g3.d;
            if (c0zh3 != null) {
                interfaceC1182810gmC = c0zh3.LIZ;
            } else {
                interfaceC1182810gmC = null;
            }
            searchResultShowEventLJIILIIL.LJLJI = interfaceC1182810gmC;
        }
        c0z9g3.k = 0L;
        c0z9g3.l = 0;
        c0z9g3.f2651m = 0;
        SearchFluencyMonitor searchFluencyMonitor = c0z9g3.n;
        if (searchFluencyMonitor != null && (searchFastSlowSlideMonitor = searchFluencyMonitor.f12140t) != null) {
            C0ZHL c0zhlB04 = c0z9g3.B0();
            boolean z = c0z9g3.f;
            if (c0zhlB04 != null && (strLJIIJ = C897930Z4i.LJIIJ(c0zhlB04)) != null) {
                str3 = strLJIIJ;
            }
            if (C0Z9M.LIZ(str3)) {
                if (z) {
                    searchFastSlowSlideMonitor.LIZJ = System.currentTimeMillis();
                } else {
                    searchFastSlowSlideMonitor.LIZ();
                    SearchFastSlowSlideMonitor.LIZIZ(searchFastSlowSlideMonitor, 0, null, 2, 2);
                }
            }
        }
        if (!c0z9g3.f) {
            return;
        }
        c0z9g3.f = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$45(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        NextLiveData<Boolean> nextLiveData;
        FeedModel feedModel;
        BottomBarConfig bottomBarConfigLIZIZ;
        String searchSource;
        View viewLJJIJL;
        C898510Z6o c898510Z6oH;
        NextLiveData<Boolean> nextLiveData2;
        C0ZCD c0zcd;
        VosViewModel vosViewModelI0;
        String keyword;
        PageConfig pageConfig;
        String str;
        C0Z2H c0z2h;
        RecyclerView recyclerView;
        C0Z16 c0z16 = (C0Z16) obj;
        if (c0z16.LIZ == RequestType.REFRESH) {
            int i = C879970YXg.LIZ[c0z16.LIZIZ.ordinal()];
            if (i != 1) {
                FeedModel feedModel2 = null;
                String enterType = null;
                boolean hideVoiceSearch = false;
                if (i != 2) {
                    if (i == 3) {
                        SearchResultParam searchResultParamLJIIIZ = C897930Z4i.LJIIIZ((C0ZHL) aObjectS77S0200000_21.l1);
                        if (searchResultParamLJIIIZ != null) {
                            searchSource = searchResultParamLJIIIZ.getSearchSource();
                        } else {
                            searchSource = null;
                        }
                        if (Intrinsics.areEqual(searchSource, "voice_input_middle_page")) {
                            C0ZCD c0zcd2 = (C0ZCD) aObjectS77S0200000_21.l0;
                            if (!c0zcd2.h) {
                                C0ZCE c0zce = c0zcd2.g;
                                c0zce.a = 0;
                                c0zce.b = 0;
                                CachalotFeedViewModule cachalotFeedViewModule = c0zcd2.d;
                                if (cachalotFeedViewModule != null) {
                                    viewLJJIJL = cachalotFeedViewModule.LJJIJL();
                                } else {
                                    viewLJJIJL = null;
                                }
                                if ((viewLJJIJL instanceof RecyclerView) && (recyclerView = (RecyclerView) viewLJJIJL) != null) {
                                    C0ZCE c0zce2 = ((C0ZCD) aObjectS77S0200000_21.l0).g;
                                    int i2 = c0zce2.b;
                                    c0zce2.onScrolled(recyclerView, i2, i2);
                                }
                                AbstractC887860YlZ<Object> abstractC887860YlZ = ((C0ZCD) aObjectS77S0200000_21.l0).f;
                                if (abstractC887860YlZ != null) {
                                    c898510Z6oH = abstractC887860YlZ.h();
                                } else {
                                    c898510Z6oH = null;
                                }
                                if ((c898510Z6oH instanceof C898510Z6o) && c898510Z6oH != null && (vosViewModelI0 = (c0zcd = (C0ZCD) aObjectS77S0200000_21.l0).I0()) != null) {
                                    String str2 = c898510Z6oH.a;
                                    if (searchResultParamLJIIIZ != null) {
                                        keyword = searchResultParamLJIIIZ.getKeyword();
                                    } else {
                                        keyword = null;
                                    }
                                    String str3 = c898510Z6oH.a;
                                    C0ZHL c0zhlB0 = c0zcd.B0();
                                    if (c0zhlB0 != null) {
                                        pageConfig = c0zhlB0.LJ;
                                    } else {
                                        pageConfig = null;
                                    }
                                    if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null || (str = c0z2h.LIZLLL) == null) {
                                        str = "general";
                                    }
                                    if (searchResultParamLJIIIZ != null) {
                                        enterType = searchResultParamLJIIIZ.getEnterType();
                                    }
                                    vosViewModelI0.l = new C1172820gW5(str2, keyword, str3, str, enterType);
                                }
                                VosViewModel vosViewModelI02 = ((C0ZCD) aObjectS77S0200000_21.l0).I0();
                                if (vosViewModelI02 != null && (nextLiveData2 = vosViewModelI02.E) != null) {
                                    nextLiveData2.setValue(Boolean.TRUE);
                                    return;
                                }
                                return;
                            }
                        }
                        VosViewModel vosViewModelI03 = ((C0ZCD) aObjectS77S0200000_21.l0).I0();
                        if (vosViewModelI03 == null) {
                            return;
                        }
                        vosViewModelI03.l = null;
                        return;
                    }
                    return;
                }
                C0ZCD c0zcd3 = (C0ZCD) aObjectS77S0200000_21.l0;
                C1184720gpH<?> c1184720gpH = c0z16.LJI;
                if (c1184720gpH != null) {
                    feedModel2 = c1184720gpH.LIZIZ;
                }
                if ((feedModel2 instanceof C898510Z6o) && (feedModel = feedModel2) != null && (bottomBarConfigLIZIZ = C898070Z4w.LIZIZ(feedModel)) != null) {
                    hideVoiceSearch = bottomBarConfigLIZIZ.getHideVoiceSearch();
                }
                c0zcd3.h = hideVoiceSearch;
                return;
            }
            VosViewModel vosViewModelI04 = ((C0ZCD) aObjectS77S0200000_21.l0).I0();
            if (vosViewModelI04 == null || (nextLiveData = vosViewModelI04.E) == null) {
                return;
            }
            nextLiveData.setValue(Boolean.FALSE);
        }
    }

    public static final void onChanged$8(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) throws Throwable {
        AdPopConfig adPopConfigI0;
        FragmentActivity fragmentActivity;
        final SearchAdPopHelper searchAdPopHelper;
        Object obj2;
        C898510Z6o c898510Z6o;
        Context context;
        FragmentActivity fragmentActivity2;
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        Context context2;
        final DuxImageView duxImageView;
        final SmartImageView smartImageView;
        C0Z16 c0z16 = (C0Z16) obj;
        if (C878870YTa.LIZ[c0z16.LIZIZ.ordinal()] == 1 && c0z16.LIZ == RequestType.REFRESH && (adPopConfigI0 = ((SearchAdPopModule) aObjectS77S0200000_21.l0).I0()) != null) {
            C0ZHL moduleContext = (C0ZHL) aObjectS77S0200000_21.l1;
            SearchAdPopModule searchAdPopModule = (SearchAdPopModule) aObjectS77S0200000_21.l0;
            Context context3 = null;
            if (moduleContext != null && (fragmentActivity = moduleContext.LIZJ) != null && (searchAdPopHelper = (SearchAdPopHelper) ViewModelProviders.of(fragmentActivity).get(SearchAdPopHelper.class)) != null) {
                ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21(searchAdPopModule, 630);
                C1184720gpH<?> c1184720gpH = c0z16.LJI;
                if (c1184720gpH != null) {
                    obj2 = c1184720gpH.LIZIZ;
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof C898510Z6o) {
                    c898510Z6o = (C898510Z6o) obj2;
                } else {
                    c898510Z6o = null;
                }
                Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
                searchAdPopHelper.a = aLambdaS852S0100000_21;
                searchAdPopHelper.k = moduleContext;
                searchAdPopHelper.l = c898510Z6o;
                searchAdPopHelper.j = adPopConfigI0.getCountdownSecs() * 1000;
                searchAdPopHelper.c = false;
                searchAdPopHelper.b = adPopConfigI0;
                FrameLayout frameLayoutYk1 = searchAdPopHelper.Yk1();
                if (frameLayoutYk1 != null && (context2 = frameLayoutYk1.getContext()) != null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context2), R.layout.__res_0x7f0d2eca, searchAdPopHelper.Yk1(), false);
                    float f = 2;
                    ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams((int) C292320BRb.LIZ(context2, adPopConfigI0.getWidth() / f), (int) C292320BRb.LIZ(context2, adPopConfigI0.getHeight() / f));
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                        duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lj1);
                        smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.img_content);
                    } else {
                        duxImageView = null;
                        smartImageView = null;
                    }
                    FrameLayout frameLayoutYk12 = searchAdPopHelper.Yk1();
                    if (frameLayoutYk12 != null) {
                        frameLayoutYk12.setVisibility(8);
                    }
                    FrameLayout frameLayoutYk13 = searchAdPopHelper.Yk1();
                    if (frameLayoutYk13 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayoutYk13);
                    }
                    FrameLayout frameLayoutYk14 = searchAdPopHelper.Yk1();
                    if (frameLayoutYk14 != null) {
                        frameLayoutYk14.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(adPopConfigI0.getImageUrl()));
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    lightenImageRequestBuilderLoad.callerId("SearchAdPopHelper");
                    lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0YTZ
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onRelease(Uri uri) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onStart(Uri uri, View view) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri, View view, Throwable th) {
                            searchAdPopHelper.al1("othershow_fail", "素材加载失败");
                            SmartImageView smartImageView2 = smartImageView;
                            if (smartImageView2 != null) {
                                smartImageView2.setVisibility(8);
                            }
                            DuxImageView duxImageView2 = duxImageView;
                            if (duxImageView2 != null) {
                                duxImageView2.setVisibility(8);
                            }
                            FrameLayout frameLayoutYk15 = searchAdPopHelper.Yk1();
                            if (frameLayoutYk15 != null) {
                                frameLayoutYk15.setVisibility(8);
                            }
                            FrameLayout frameLayoutYk16 = searchAdPopHelper.Yk1();
                            if (frameLayoutYk16 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayoutYk16);
                            }
                            Job.DefaultImpls.cancel$default((Job) searchAdPopHelper.h, (CancellationException) null, 1, (Object) null);
                            searchAdPopHelper.cl1();
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                            searchAdPopHelper.al1("othershow", "");
                        }
                    });
                    if (smartImageView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS14S0400000_21(adPopConfigI0, adPopConfigI0, context2, searchAdPopHelper, 3));
                    }
                    if (duxImageView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS46S0100000_9(searchAdPopHelper, 6));
                    }
                    if (searchAdPopHelper.i) {
                        searchAdPopHelper.c = true;
                    }
                }
                FrameLayout frameLayoutYk15 = searchAdPopHelper.Yk1();
                if (frameLayoutYk15 != null) {
                    context = frameLayoutYk15.getContext();
                } else {
                    context = null;
                }
                if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                    lifecycle.addObserver(searchAdPopHelper.f);
                }
                FrameLayout frameLayoutYk16 = searchAdPopHelper.Yk1();
                if (frameLayoutYk16 != null) {
                    context3 = frameLayoutYk16.getContext();
                }
                if ((context3 instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) context3) != null) {
                    ((SearchTabStatusViewModel) ViewModelProviders.of(fragmentActivity2).get(SearchTabStatusViewModel.class)).Zk1().observe(fragmentActivity2, searchAdPopHelper.g);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$9(AObjectS77S0200000_21 aObjectS77S0200000_21, Object obj) {
        C898510Z6o c898510Z6o;
        SearchImmersiveHelper searchImmersiveHelperLIZ;
        C1184710gpG c1184710gpG;
        C898510Z6o c898510Z6o2;
        C898510Z6o c898510Z6oH;
        SearchImmersiveHelper searchImmersiveHelperLIZ2;
        boolean z;
        SearchImmersiveHelper searchImmersiveHelperLIZ3;
        C1184720gpH c1184720gpH = (C1184720gpH) obj;
        RESPONSE_BODY response_body = c1184720gpH.LIZIZ;
        if (response_body != 0 && c1184720gpH.LIZ == RequestType.REFRESH) {
            SearchScrollViewController searchScrollViewController = ((SearchAmbientModule) aObjectS77S0200000_21.l0).f9515m;
            if (searchScrollViewController != null) {
                searchScrollViewController.refresh();
            }
            int i = C883940YfF.LIZIZ[c1184720gpH.LIZLLL.ordinal()];
            List<FeedStructModel> flatList = null;
            if (i != 1) {
                if (i == 2) {
                    if (!(c1184720gpH instanceof C1184710gpG) || (c1184710gpG = (C1184710gpG) c1184720gpH) == null || (c898510Z6o2 = (C898510Z6o) c1184710gpG.LIZIZ) == null) {
                        return;
                    }
                    switch (C883940YfF.LIZ[c1184710gpG.LJ.ordinal()]) {
                        case 1:
                            if (SearchAmbientOptimizeSettings.LJIIIIZZ) {
                                ((SearchAmbientModule) aObjectS77S0200000_21.l0).I0(c898510Z6o2.getFlatList());
                                ((SearchAmbientModule) aObjectS77S0200000_21.l0).R0(false, c898510Z6o2);
                                break;
                            } else {
                                ((SearchAmbientModule) aObjectS77S0200000_21.l0).R0(false, c898510Z6o2);
                                ((SearchAmbientModule) aObjectS77S0200000_21.l0).I0(c898510Z6o2.getFlatList());
                                break;
                            }
                        case 2:
                            ((SearchAmbientModule) aObjectS77S0200000_21.l0).R0(true, c898510Z6o2);
                            break;
                        case 3:
                            if (SearchAmbientOptimizeSettings.LJII && (searchImmersiveHelperLIZ3 = C0YQD.LIZ(((C0ZHL) aObjectS77S0200000_21.l1).LIZJ)) != null) {
                                searchImmersiveHelperLIZ3.reset();
                                break;
                            }
                            break;
                        case 4:
                            SearchImmersiveHelper searchImmersiveHelperLIZ4 = C0YQD.LIZ(((C0ZHL) aObjectS77S0200000_21.l1).LIZJ);
                            if (searchImmersiveHelperLIZ4 != null) {
                                searchImmersiveHelperLIZ4.sl1(SearchImmersiveHelper.ImmersiveDisplay.BIND, null);
                            }
                            PropertyManager propertyManager = C0ZIJ.LIZIZ(((C0ZHL) aObjectS77S0200000_21.l1).LIZJ).a;
                            if (propertyManager != null) {
                                if (SearchAmbientRefactorAB.LIZ() && !(!SearchIterationCodeSettings.LIZIZ("fix_search_ambient_performance_opt"))) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                propertyManager.jl1(1.0f, 8, z, null);
                            }
                            C1176080gbL c1176080gbL = (C1176080gbL) ((SearchAmbientModule) aObjectS77S0200000_21.l0).k.getValue();
                            if (c1176080gbL != null) {
                                c1176080gbL.d.setValue(Boolean.valueOf(((SearchAmbientModule) aObjectS77S0200000_21.l0).L0()));
                            }
                            ((SearchAmbientModule) aObjectS77S0200000_21.l0).s = true;
                            break;
                        case 5:
                            if (SearchAmbientOptimizeSettings.LJII && (searchImmersiveHelperLIZ2 = C0YQD.LIZ(((C0ZHL) aObjectS77S0200000_21.l1).LIZJ)) != null) {
                                searchImmersiveHelperLIZ2.reset();
                            }
                            ((SearchAmbientModule) aObjectS77S0200000_21.l0).Q0(C898070Z4w.LIZ(c898510Z6o2));
                            ((SearchAmbientModule) aObjectS77S0200000_21.l0).r = C898070Z4w.LJIIIZ(c898510Z6o2);
                            ((SearchAmbientModule) aObjectS77S0200000_21.l0).I0(c898510Z6o2.getFlatList());
                            SearchAmbientModule searchAmbientModule = (SearchAmbientModule) aObjectS77S0200000_21.l0;
                            searchAmbientModule.LJJL(searchAmbientModule.O0(), true, true, true);
                            C1176080gbL c1176080gbL2 = (C1176080gbL) ((SearchAmbientModule) aObjectS77S0200000_21.l0).k.getValue();
                            if (c1176080gbL2 != null) {
                                c1176080gbL2.d.setValue(Boolean.valueOf(((SearchAmbientModule) aObjectS77S0200000_21.l0).L0()));
                                break;
                            }
                            break;
                        case 6:
                        case 7:
                            ((SearchAmbientModule) aObjectS77S0200000_21.l0).Q0(C898070Z4w.LIZ(c898510Z6o2));
                            SearchAmbientModule searchAmbientModule2 = (SearchAmbientModule) aObjectS77S0200000_21.l0;
                            InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) searchAmbientModule2.j.getValue();
                            if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null) {
                                flatList = c898510Z6oH.getFlatList();
                            }
                            searchAmbientModule2.I0(flatList);
                            if (SearchAmbientRefactorAB.LIZ()) {
                                if (c1184710gpG.LJ == ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_HIT) {
                                    SearchAmbientModule searchAmbientModule3 = (SearchAmbientModule) aObjectS77S0200000_21.l0;
                                    if (!searchAmbientModule3.s) {
                                        searchAmbientModule3.LJJL(searchAmbientModule3.O0(), true, true, true);
                                        C1176080gbL c1176080gbL3 = (C1176080gbL) ((SearchAmbientModule) aObjectS77S0200000_21.l0).k.getValue();
                                        if (c1176080gbL3 != null) {
                                            c1176080gbL3.d.setValue(Boolean.valueOf(((SearchAmbientModule) aObjectS77S0200000_21.l0).L0()));
                                            break;
                                        }
                                    }
                                }
                            } else if (SearchAmbientOptimizeSettings.LIZJ) {
                                if (c1184710gpG.LJ == ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_HIT) {
                                    SearchAmbientModule searchAmbientModule4 = (SearchAmbientModule) aObjectS77S0200000_21.l0;
                                    if (!searchAmbientModule4.s) {
                                        searchAmbientModule4.LJJL(searchAmbientModule4.O0(), true, true, true);
                                        break;
                                    }
                                }
                            } else {
                                SearchAmbientModule searchAmbientModule5 = (SearchAmbientModule) aObjectS77S0200000_21.l0;
                                searchAmbientModule5.LJJL(searchAmbientModule5.O0(), true, true, true);
                                break;
                            }
                            break;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else if ((response_body instanceof C898510Z6o) && (c898510Z6o = (C898510Z6o) response_body) != null) {
                C0ZHL c0zhl = (C0ZHL) aObjectS77S0200000_21.l1;
                SearchAmbientModule searchAmbientModule6 = (SearchAmbientModule) aObjectS77S0200000_21.l0;
                if ((!SearchIterationCodeSettings.LIZIZ("fix_ambient_immersive_reset_time")) && (searchImmersiveHelperLIZ = C0YQD.LIZ(c0zhl.LIZJ)) != null) {
                    searchImmersiveHelperLIZ.reset();
                }
                searchAmbientModule6.Q0(C898070Z4w.LIZ(c898510Z6o));
                searchAmbientModule6.r = C898070Z4w.LJIIIZ(c898510Z6o);
                searchAmbientModule6.I0(c898510Z6o.getFlatList());
                searchAmbientModule6.LJJL(searchAmbientModule6.O0(), true, true, true);
                C1176080gbL c1176080gbL4 = (C1176080gbL) searchAmbientModule6.k.getValue();
                if (c1176080gbL4 != null) {
                    c1176080gbL4.d.setValue(Boolean.valueOf(searchAmbientModule6.L0()));
                }
            }
            FragmentActivity fragmentActivity = ((C0ZHL) aObjectS77S0200000_21.l1).LIZJ;
            if (fragmentActivity != null) {
                SearchAmbientModule searchAmbientModule7 = (SearchAmbientModule) aObjectS77S0200000_21.l0;
                SearchRequestStateViewModel.Companion.getClass();
                SearchRequestStateViewModel.Companion.LIZ(fragmentActivity).Zk1(C900010ZCi.LIZ(fragmentActivity, searchAmbientModule7.P0()));
            }
        }
    }

    public AObjectS77S0200000_21(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObjectS77S0200000_21(X.C0ZHL r2, X.C0ZB2 r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 12 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS77S0200000_21.<init>(X.0ZHL, X.0ZB2, int):void");
    }
}
