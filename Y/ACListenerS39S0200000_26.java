package Y;

import X.AbstractC1184630gp8;
import X.AbstractC1549270qJG;
import X.AbstractC887460Ykv;
import X.C029F;
import X.C029G;
import X.C041T;
import X.C09CR;
import X.C09F7;
import X.C0B8A;
import X.C0G0D;
import X.C0KIM;
import X.C0KOO;
import X.C0UUZ;
import X.C0XNL;
import X.C0YQ5;
import X.C0Z1B;
import X.C0ZHL;
import X.C0ZJ7;
import X.C1079290e5E;
import X.C1164320gIN;
import X.C1165070gJa;
import X.C1165090gJc;
import X.C1165300gJx;
import X.C1178580gfN;
import X.C1182640glv;
import X.C1184500gov;
import X.C1187590gtu;
import X.C1187770guC;
import X.C1187840guJ;
import X.C1188190gus;
import X.C1189870gxa;
import X.C1189890gxc;
import X.C1189990gxm;
import X.C1193540h3V;
import X.C1193700h3l;
import X.C1194610h5E;
import X.C1197500h9t;
import X.C1197580hA1;
import X.C1200420hEb;
import X.C1200500hEj;
import X.C1200530hEm;
import X.C1201570hGS;
import X.C1202560hI3;
import X.C1202970hIi;
import X.C1203130hIy;
import X.C1203740hJx;
import X.C1204600hLL;
import X.C1205140hMD;
import X.C1206640hOd;
import X.C1207160hPT;
import X.C1207240hPb;
import X.C1207310hPi;
import X.C1207490hQ0;
import X.C1207800hQV;
import X.C1215060hcD;
import X.C1216740hev;
import X.C1307250k0u;
import X.C1531970prM;
import X.C1543260q9Z;
import X.C1553510qQ6;
import X.C1972707hK;
import X.C19923312qa;
import X.C19923712qe;
import X.C1IUN;
import X.C20231413zB;
import X.C20741115zC;
import X.C2400771Iro;
import X.C882420Ycn;
import X.C886450YjI;
import X.C896600Yzf;
import X.C898510Z6o;
import X.C968230bC6;
import X.InterfaceC1164620gIr;
import X.InterfaceC1184530goy;
import X.InterfaceC1186810gse;
import X.InterfaceC1188230guw;
import X.InterfaceC1189960gxj;
import X.InterfaceC1194620h5F;
import X.InterfaceC1204180hKf;
import X.InterfaceC1206070hNi;
import X.InterfaceC1207360hPn;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import X.InterfaceC898080Z4x;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.PopupWindow;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.android.ClipboardCompat;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonObject;
import com.google.gson.internal.LinkedTreeMap;
import com.im.infra.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityCouponIndustryViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.discover.interest.viewholder.SearchInterestFilterViewHolder;
import com.ss.android.ugc.aweme.discover.interest.viewmodel.SearchInterestChannelViewModel;
import com.ss.android.ugc.aweme.discover.model.RemoteCityFilterCardStruct;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.commodity.coupon.CouponIndustry;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiOptionStruct;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneCardModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.poi.SearchRemoteCityFilterFactory;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.VideoStatusService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.AntiAddictionPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.ui.AntiAddictionInterpolatorKt;
import com.ss.android.ugc.aweme.feed.vm.SearchVTagViewModel;
import com.ss.android.ugc.aweme.feed.widget.VideoPinchViewContainer;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.c;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity.TabPageActivity;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiTTSViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.shortcut.SearchAiDesktopWidgetUtil;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QuerySelectIconPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.AiTextCard;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.search.common.filter.FilterSelectStatusViewModel;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageClickEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiTopBarAppGuideEntranceClickEvent;
import com.ss.android.ugc.aweme.search.components.filter.FilterBoard;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.components.filter.mob.CheckUpdateResultClick;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView;
import com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView;
import com.ss.android.ugc.aweme.search.filter.component.FilterBoardView;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterBoardDialog;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterBoardView;
import com.ss.android.ugc.aweme.search.icon.DynamicImageSetting;
import com.ss.android.ugc.aweme.search.mob.ChooseSearchFilterMobEvent;
import com.ss.android.ugc.aweme.search.mob.ClickFilterOptionMobEvent;
import com.ss.android.ugc.aweme.search.mob.ClickSearchFilterMobEvent;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchSugFragment;
import com.ss.android.ugc.aweme.search.visualsearch.model.SuggestWord;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.aweme.teen.discovery.ui.TeenBallSquareSubPageFragment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager;
import com.ss.ugc.android.cachalot.common.container.core.FeedRecyclerView;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.ICardLocationHelper;
import com.ss.ugc.aweme.AiSearchStruct;
import com.ss.ugc.aweme.VSearchTagStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class ACListenerS39S0200000_26 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
            case 21:
                onClick$21(this, view);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, view);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, view);
                break;
            case 24:
                onClick$24(this, view);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, view);
                break;
            case 26:
                onClick$26(this, view);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, view);
                break;
            case 28:
                onClick$28(this, view);
                break;
            case 29:
                onClick$29(this, view);
                break;
            case 30:
                onClick$30(this, view);
                break;
            case 31:
                onClick$31(this, view);
                break;
            case 32:
                onClick$32(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$0(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$1(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$1(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$10(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$9(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$11(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$10(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$12(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$11(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$13(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$12(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$14(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$13(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$15(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$14(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$16(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$15(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$17(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$16(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$18(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$17(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$19(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$18(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$20(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$19(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$21(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$20(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$22(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$21(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$23(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$22(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$24(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$23(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$25(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$24(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$26(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$25(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$27(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$26(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$28(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$27(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$29(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$28(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$3(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$2(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$30(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$29(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$32(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$30(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$4(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$3(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$5(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$4(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$6(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$5(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$7(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$6(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$8(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$7(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$9(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS39S0200000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0200000_26.class.getName());
            LIZ$8(aCListenerS39S0200000_26, view);
        }
    }

    public static final void onClick$31(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        C1165300gJx c1165300gJx = (C1165300gJx) aCListenerS39S0200000_26.l0;
        View view2 = (View) aCListenerS39S0200000_26.l1;
        if (c1165300gJx.f != null) {
            Context context = view2.getContext();
            if (context instanceof FragmentActivity) {
                C0Z1B.LIZIZ((FragmentActivity) context, new AObjectS194S0200000_26(c1165300gJx, view2, 4));
            }
            InterfaceC1164620gIr interfaceC1164620gIr = c1165300gJx.d;
            if (interfaceC1164620gIr != null) {
                interfaceC1164620gIr.rH(c1165300gJx.f.LIZ());
            }
        }
    }

    public static void LIZ$28(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        String text;
        C1189990gxm c1189990gxm;
        SuggestWord suggestWord = ((C1189870gxa) aCListenerS39S0200000_26.l0).c;
        String simpleName = null;
        if (suggestWord != null && (text = suggestWord.getText()) != null && (c1189990gxm = ((VisualSearchSugFragment) aCListenerS39S0200000_26.l1).d) != null) {
            c1189990gxm.c.setValue(new C1189890gxc(text, null, null, 14));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.fra.VisualSearchSugFragment$Adapter$VH$top$1$1", "com_ss_android_ugc_aweme_search_visualsearch_fragment_VisualSearchSugFragment$Adapter$VH$top$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$2(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        C1165090gJc c1165090gJc = (C1165090gJc) aCListenerS39S0200000_26.l0;
        View view2 = (View) aCListenerS39S0200000_26.l1;
        if (c1165090gJc.g != null) {
            C1165070gJa c1165070gJa = c1165090gJc.i;
            if (c1165070gJa != null) {
                c1165070gJa.Zk1(c1165090gJc.p, Integer.valueOf(c1165090gJc.h), "complete", c1165090gJc.g);
            }
            Context context = view2.getContext();
            if (context instanceof FragmentActivity) {
                C0Z1B.LIZIZ((FragmentActivity) context, new AObjectS194S0200000_26(c1165090gJc, view2, 1));
            }
            EventBusWrapper.post(new C1164320gIN(c1165090gJc.g.LIZ()));
            Task.callInBackground(new ACallableS55S0101000_26(c1165090gJc.h, c1165090gJc.g, 0));
        }
    }

    public static void LIZ$0(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        Integer numValueOf;
        SSWebView sSWebView;
        PopupWindow popupWindow;
        String simpleName = null;
        if (view != null) {
            aCListenerS39S0200000_26.getClass();
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        C1216740hev c1216740hev = ((C1543260q9Z) aCListenerS39S0200000_26.l0).p;
        if (c1216740hev != null && (popupWindow = c1216740hev.LIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        if (!TextUtils.isEmpty(((C1543260q9Z) aCListenerS39S0200000_26.l0).n) && numValueOf != null) {
            if (numValueOf.intValue() == R.id.v9w) {
                int i = C1531970prM.LIZ;
                C1531970prM.LJFF((Activity) aCListenerS39S0200000_26.l1, ((C1543260q9Z) aCListenerS39S0200000_26.l0).n, false);
            } else if (numValueOf.intValue() == R.id.v9y) {
                int i2 = C1531970prM.LIZ;
                Activity activity = (Activity) aCListenerS39S0200000_26.l1;
                String str = ((C1543260q9Z) aCListenerS39S0200000_26.l0).n;
                if (!StringUtils.isEmpty(str)) {
                    ClipboardCompat.setText(activity, "", str);
                }
                UIUtils.displayToastWithIcon((Activity) aCListenerS39S0200000_26.l1, R.drawable.__res_0x7f0852dd, R.string.__res_0x7f1176c0);
            } else if (numValueOf.intValue() == R.id.v9z && (sSWebView = ((C1543260q9Z) aCListenerS39S0200000_26.l0).f) != null) {
                sSWebView.reload();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.con.RifleCommonRootContainer$initPopupWindow$$inlined$let$lambda$1", "com_bytedance_ies_android_rifle_container_RifleCommonRootContainer$initPopupWindow$$inlined$let$lambda$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        String simpleName;
        c cVar = (c) aCListenerS39S0200000_26.l0;
        int i = ((C19923312qa) ((C19923712qe) aCListenerS39S0200000_26.l1)).LIZJ;
        cVar.getClass();
        Intent intent = new Intent(cVar.a, (Class<?>) TabPageActivity.class);
        intent.putIntegerArrayListExtra("model_code_list", cVar.b.LIZLLL);
        intent.putStringArrayListExtra("tab_name_list", cVar.b.LJ);
        intent.putStringArrayListExtra("tab_tag_list", cVar.b.LJFF);
        intent.putExtra("current_tab_index", i);
        intent.putExtra("from_source", cVar.d);
        intent.putExtra("log_extra", cVar.e);
        intent.putExtra("homepage_param_dict", cVar.f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(cVar.a, intent);
        Context context = cVar.a;
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(R.anim.__res_0x7f010016, R.anim.__res_0x7f010018);
        }
        int i2 = cVar.d;
        Integer num = cVar.b.LIZLLL.get(i);
        Intrinsics.checkNotNullExpressionValue(num, "get(...)");
        C20231413zB.LJIILLIIL(i2, num.intValue(), cVar.b.LJFF.get(i));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.fir3.ada.MiniAppLandingPageAdapter$onBindViewHolder$10", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_first_page_adapter_MiniAppLandingPageAdapter$onBindViewHolder$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        Activity activity;
        C20741115zC c20741115zC = (C20741115zC) aCListenerS39S0200000_26.l0;
        SimplePoiInfoStruct simplePoiInfoStruct = (SimplePoiInfoStruct) aCListenerS39S0200000_26.l1;
        c20741115zC.getClass();
        String rankUrl = simplePoiInfoStruct.getRankUrl();
        String simpleName = null;
        if (rankUrl != null && C041T.LIZ(rankUrl)) {
            C029F c029fLIZ = C029G.LIZ(rankUrl);
            String searchParams = c20741115zC.b.getSearchParams();
            if (searchParams == null) {
                searchParams = "";
            }
            c029fLIZ.LIZ("search_params", searchParams);
            String eventType = c20741115zC.b.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            c029fLIZ.LIZ("enter_from", eventType);
            c029fLIZ.LIZ("enter_method", "click_leaderboard_label");
            String string = c029fLIZ.LIZIZ().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            SmartRouter.buildRoute(c20741115zC.getContext(), string).open();
            Context context = c20741115zC.getContext();
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                activity.overridePendingTransition(R.anim.__res_0x7f0101d9, 0);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.f.PoiRankVideoWidget$fillRankWidget$2", "com_ss_android_ugc_aweme_poi_ui_feed_PoiRankVideoWidget$fillRankWidget$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        String str;
        LinkedTreeMap<String, String> linkedTreeMap;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS39S0200000_26.l0)) {
            Map<String, LinkedTreeMap<String, String>> mapLIZ = DynamicImageSetting.LIZ();
            if (mapLIZ != null && (linkedTreeMap = mapLIZ.get("ai_chat_page_title")) != null) {
                str = linkedTreeMap.get("search_ai_top_bar_schema");
            } else {
                str = null;
            }
            if (StringExtKt.isNotNullOrEmpty(str)) {
                SmartRouter.buildRoute(((C1202970hIi) aCListenerS39S0200000_26.l1).a, str).open();
                SearchAiTopBarAppGuideEntranceClickEvent searchAiTopBarAppGuideEntranceClickEvent = new SearchAiTopBarAppGuideEntranceClickEvent();
                searchAiTopBarAppGuideEntranceClickEvent.LJJIJIIJI("ai_search_page");
                searchAiTopBarAppGuideEntranceClickEvent.LJLJL(615883);
                searchAiTopBarAppGuideEntranceClickEvent.LJJI("show_position", "aichat_bot_logo");
                Intrinsics.checkNotNull(searchAiTopBarAppGuideEntranceClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiTopBarAppGuideEntranceMob");
                searchAiTopBarAppGuideEntranceClickEvent.LJJI("guide_type", "guide_card");
                Intrinsics.checkNotNull(searchAiTopBarAppGuideEntranceClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiTopBarAppGuideEntranceMob");
                searchAiTopBarAppGuideEntranceClickEvent.LJJI("click_button", "click_text");
                searchAiTopBarAppGuideEntranceClickEvent.LJJIIJ("a1128.b91781.c245537");
                searchAiTopBarAppGuideEntranceClickEvent.post();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.SearchAiPage$_init_$lambda$2$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_SearchAiPage$_init_$lambda$2$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        String simpleName;
        long j;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS39S0200000_26.l0)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1203740hJx pageSwitchVM = ((C1202970hIi) aCListenerS39S0200000_26.l1).getPageSwitchVM();
            if (pageSwitchVM != null) {
                j = pageSwitchVM.a;
            } else {
                j = 0;
            }
            SearchAiDesktopWidgetUtil.LIZIZ(jCurrentTimeMillis - j, new ALambdaS857S0100000_26((C1202970hIi) aCListenerS39S0200000_26.l1, 547));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.SearchAiPage$initButton$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_SearchAiPage$initButton$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        String enterFrom;
        Fragment fragment;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        String enterFromSecond;
        C1202560hI3 c1202560hI32;
        EnterMobParams enterMobParams2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS39S0200000_26.l0)) {
            C1203130hIy operationVM = ((C1202970hIi) aCListenerS39S0200000_26.l1).getOperationVM();
            if (operationVM != null) {
                operationVM.Yk1(null, false);
            }
            SearchAiViewModel viewModel = ((C1202970hIi) aCListenerS39S0200000_26.l1).getViewModel();
            String str = "";
            if (viewModel == null || (c1202560hI32 = viewModel.a) == null || (enterMobParams2 = c1202560hI32.LIZ) == null || (enterFrom = enterMobParams2.getEnterFrom()) == null) {
                enterFrom = "";
            }
            SearchAiViewModel viewModel2 = ((C1202970hIi) aCListenerS39S0200000_26.l1).getViewModel();
            if (viewModel2 != null && (c1202560hI3 = viewModel2.a) != null && (enterMobParams = c1202560hI3.LIZ) != null && (enterFromSecond = enterMobParams.getEnterFromSecond()) != null) {
                str = enterFromSecond;
            }
            SearchAiViewModel viewModel3 = ((C1202970hIi) aCListenerS39S0200000_26.l1).getViewModel();
            if (viewModel3 != null) {
                fragment = viewModel3.b;
            } else {
                fragment = null;
            }
            C1207800hQV.LIZ(fragment, enterFrom, str);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.SearchAiPage$initButton$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_SearchAiPage$initButton$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        String enterFrom;
        String enterFromSecond;
        String str;
        AiContainerScene aiContainerScene;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI3Yk12;
        EnterMobParams enterMobParams2;
        InterfaceC1194620h5F interfaceC1194620h5F = ((C1194610h5E) aCListenerS39S0200000_26.l0).e;
        if (interfaceC1194620h5F != null) {
            interfaceC1194620h5F.LJJJJZI((AiCardClientDataHolder) aCListenerS39S0200000_26.l1);
        }
        SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
        searchAiPageClickEvent.LJLJL("click_expand");
        C1200530hEm c1200530hEm = ((C1194610h5E) aCListenerS39S0200000_26.l0).f;
        String simpleName = null;
        if (c1200530hEm != null && (c1202560hI3Yk12 = c1200530hEm.Yk1()) != null && (enterMobParams2 = c1202560hI3Yk12.LIZ) != null) {
            enterFrom = enterMobParams2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        searchAiPageClickEvent.LJJIJIIJI(enterFrom);
        C1200530hEm c1200530hEm2 = ((C1194610h5E) aCListenerS39S0200000_26.l0).f;
        if (c1200530hEm2 != null && (c1202560hI3Yk1 = c1200530hEm2.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
            enterFromSecond = enterMobParams.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        searchAiPageClickEvent.LJJJLL(enterFromSecond);
        C1201570hGS c1201570hGS = ((C1194610h5E) aCListenerS39S0200000_26.l0).g;
        if (c1201570hGS != null) {
            str = c1201570hGS.c;
        } else {
            str = null;
        }
        searchAiPageClickEvent.LJJZ(str);
        C896600Yzf c896600Yzf = (C896600Yzf) ((C1194610h5E) aCListenerS39S0200000_26.l0).getContext().LIZLLL(C896600Yzf.class);
        if (c896600Yzf != null) {
            aiContainerScene = c896600Yzf.LIZIZ;
        } else {
            aiContainerScene = null;
        }
        C1207490hQ0.LIZIZ(searchAiPageClickEvent, aiContainerScene);
        searchAiPageClickEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.car.SearchAiViewMoreCard$onBindData$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_container_card_SearchAiViewMoreCard$onBindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        C1205140hMD c1205140hMDLJJJJIZL;
        InterfaceC1204180hKf interfaceC1204180hKfLJIIL;
        QuerySelectIconPresenter querySelectIconPresenter = (QuerySelectIconPresenter) aCListenerS39S0200000_26.l0;
        SearchAiQueryData searchAiQueryData = (SearchAiQueryData) aCListenerS39S0200000_26.l1;
        String simpleName = null;
        if (!querySelectIconPresenter.Z(searchAiQueryData)) {
            String string = querySelectIconPresenter.getContext().getString(R.string.__res_0x7f11782b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, querySelectIconPresenter.getContext(), string, null, null, 0, false, null, false, 252, null);
        } else {
            InterfaceC1206070hNi interfaceC1206070hNiV = querySelectIconPresenter.V();
            if (interfaceC1206070hNiV != null && (c1205140hMDLJJJJIZL = interfaceC1206070hNiV.LJJJJIZL()) != null && (interfaceC1204180hKfLJIIL = c1205140hMDLJJJJIZL.LJIIL()) != null) {
                interfaceC1204180hKfLJIIL.LLJJJJJIL(searchAiQueryData, false, null);
            }
            querySelectIconPresenter.a0(searchAiQueryData);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.car.que1.v2.pre.QuerySelectIconPresenter$updateSelectStatus$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_container_card_query_v2_presenter_QuerySelectIconPresenter$updateSelectStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        C1207310hPi c1207310hPi = (C1207310hPi) C09CR.LIZ(((AiTextCard) aCListenerS39S0200000_26.l0).l, C1207310hPi.class);
        String simpleName = null;
        if (c1207310hPi != null) {
            try {
                Object obj = ((LinkedHashMap) c1207310hPi.a).get(737614);
                if (obj instanceof InterfaceC1207360hPn) {
                    InterfaceC1207360hPn interfaceC1207360hPn = (InterfaceC1207360hPn) obj;
                    if (interfaceC1207360hPn != null) {
                        interfaceC1207360hPn.LLLJL(((AiTextCard) aCListenerS39S0200000_26.l0).l, (C1207240hPb) aCListenerS39S0200000_26.l1);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.car.q.deb.AiDebugVM", "getDebugHandler", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ai.specificbiz.con.car.q.tex.AiTextCard$onBind$3", "com_ss_android_ugc_aweme_search_ai_specificbiz_container_card_quick_text_AiTextCard$onBind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        FilterBoard filterBoard;
        InterfaceC1186810gse interfaceC1186810gse;
        BaseFilterSubBoardView baseFilterSubBoardView = (BaseFilterSubBoardView) aCListenerS39S0200000_26.l0;
        baseFilterSubBoardView.s = false;
        RenderItem renderItemLIZ = baseFilterSubBoardView.LIZ();
        if (renderItemLIZ != null) {
            ((BaseFilterSubBoardView) aCListenerS39S0200000_26.l0).LJIIJ(renderItemLIZ);
        }
        ((BaseFilterSubBoardView) aCListenerS39S0200000_26.l0).LJJJJI();
        FilterViewModel filterViewModel = ((BaseFilterSubBoardView) aCListenerS39S0200000_26.l0).b;
        if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null) {
            interfaceC1186810gse.setScrollable(true);
        }
        FilterViewModel filterViewModel2 = ((BaseFilterSubBoardView) aCListenerS39S0200000_26.l0).b;
        String simpleName = null;
        if (filterViewModel2 != null && (filterBoard = filterViewModel2.g) != null) {
            filterBoard.setOnHideListener(null);
        }
        View view2 = (View) aCListenerS39S0200000_26.l1;
        if (view2 != null) {
            final BaseFilterSubBoardView baseFilterSubBoardView2 = (BaseFilterSubBoardView) aCListenerS39S0200000_26.l0;
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0gsc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EcommerceService.LIZ.getClass();
                    EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                    if (ecommerceServiceLIZIZ != null && !ecommerceServiceLIZIZ.LJJIIZ(baseFilterSubBoardView2.a.getContext())) {
                        baseFilterSubBoardView2.LJJIZ();
                    }
                }
            });
        }
        FilterViewModel filterViewModel3 = ((BaseFilterSubBoardView) aCListenerS39S0200000_26.l0).b;
        if (filterViewModel3 != null) {
            filterViewModel3.al1();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.BaseFilterSubBoardView$showPanel$func$1$1", "com_ss_android_ugc_aweme_search_filter_component_BaseFilterSubBoardView$showPanel$func$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        String strW0;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob;
        FilterBoardView filterBoardView = (FilterBoardView) aCListenerS39S0200000_26.l0;
        CheckUpdateResultClick checkUpdateResultClick = new CheckUpdateResultClick();
        FilterViewModel filterViewModel = ((FilterBoardView) aCListenerS39S0200000_26.l0).b;
        String simpleName = null;
        if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
            strW0 = mob.w0();
        } else {
            strW0 = null;
        }
        checkUpdateResultClick.LJJIIZ(strW0);
        SearchResultParam searchResultParam = (SearchResultParam) aCListenerS39S0200000_26.l1;
        Context context = ((FilterBoardView) aCListenerS39S0200000_26.l0).a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        filterBoardView.LJJIIZI(checkUpdateResultClick, searchResultParam, context);
        checkUpdateResultClick.LJJIIJ(ProfileManager.VERSION);
        checkUpdateResultClick.post();
        FilterViewModel filterViewModel2 = ((FilterBoardView) aCListenerS39S0200000_26.l0).b;
        if (filterViewModel2 != null) {
            filterViewModel2.Zk1(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.FilterBoardView$getBoardContentView$1$6$1", "com_ss_android_ugc_aweme_search_filter_component_FilterBoardView$getBoardContentView$1$6$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        String strW0;
        GoodFilterBoardDialog goodFilterBoardDialog;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob;
        GoodFilterBoardView goodFilterBoardView = (GoodFilterBoardView) aCListenerS39S0200000_26.l0;
        CheckUpdateResultClick checkUpdateResultClick = new CheckUpdateResultClick();
        FilterViewModel filterViewModel = ((GoodFilterBoardView) aCListenerS39S0200000_26.l0).b;
        String simpleName = null;
        if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
            strW0 = mob.w0();
        } else {
            strW0 = null;
        }
        checkUpdateResultClick.LJJIIZ(strW0);
        SearchResultParam searchResultParam = (SearchResultParam) aCListenerS39S0200000_26.l1;
        Context context = ((GoodFilterBoardView) aCListenerS39S0200000_26.l0).a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        goodFilterBoardView.LJJIIZI(checkUpdateResultClick, searchResultParam, context);
        checkUpdateResultClick.LJJIIJ(ProfileManager.VERSION);
        checkUpdateResultClick.post();
        FilterViewModel filterViewModel2 = ((GoodFilterBoardView) aCListenerS39S0200000_26.l0).b;
        if (filterViewModel2 != null) {
            filterViewModel2.Zk1(false);
        }
        FilterViewModel filterViewModel3 = ((GoodFilterBoardView) aCListenerS39S0200000_26.l0).b;
        if (filterViewModel3 != null && (goodFilterBoardDialog = filterViewModel3.h) != null) {
            goodFilterBoardDialog.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.goo3.GoodFilterBoardView$getBoardContentView$1$3$1", "com_ss_android_ugc_aweme_search_filter_good_GoodFilterBoardView$getBoardContentView$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        String simpleName;
        if (!((C1197580hA1) aCListenerS39S0200000_26.l0).LJFF && !com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(view)) {
            C1197580hA1 c1197580hA1 = (C1197580hA1) aCListenerS39S0200000_26.l0;
            int i = c1197580hA1.LJI;
            C1197500h9t c1197500h9t = (C1197500h9t) aCListenerS39S0200000_26.l1;
            String str = c1197500h9t.i;
            String str2 = c1197580hA1.LJIIIZ;
            String str3 = c1197580hA1.LJIIIIZZ;
            String str4 = c1197580hA1.LJIIJ;
            String str5 = c1197500h9t.j;
            c1197500h9t.LIZIZ(Integer.valueOf(i), str, str2, str3, str4, c1197580hA1.LJII, str5, "switch_entity", null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.vid33.v.VideoThumbCard$addCropImageView$3", "com_ss_android_ugc_aweme_search_vision_videosearch_view_VideoThumbCard$addCropImageView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        InterfaceC1189960gxj interfaceC1189960gxj;
        String strLJIIL;
        InterfaceC1189960gxj interfaceC1189960gxj2;
        C1189870gxa c1189870gxa = (C1189870gxa) aCListenerS39S0200000_26.l0;
        SuggestWord suggestWord = c1189870gxa.c;
        String simpleName = null;
        if (suggestWord != null) {
            VisualSearchSugFragment visualSearchSugFragment = (VisualSearchSugFragment) aCListenerS39S0200000_26.l1;
            C1189990gxm c1189990gxm = visualSearchSugFragment.d;
            if (c1189990gxm != null) {
                String text = suggestWord.getText();
                if (text == null) {
                    text = "";
                }
                C1189990gxm c1189990gxm2 = visualSearchSugFragment.d;
                if (c1189990gxm2 != null && (interfaceC1189960gxj2 = c1189990gxm2.g) != null) {
                    strLJIIL = interfaceC1189960gxj2.LJIIL(suggestWord);
                } else {
                    strLJIIL = null;
                }
                c1189990gxm.b.setValue(new C968230bC6(text, strLJIIL));
            }
            C1189990gxm c1189990gxm3 = visualSearchSugFragment.d;
            if (c1189990gxm3 != null && (interfaceC1189960gxj = c1189990gxm3.g) != null) {
                interfaceC1189960gxj.LJIIJJI(suggestWord, c1189870gxa.getAdapterPosition());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.fra.VisualSearchSugFragment$Adapter$VH$2", "com_ss_android_ugc_aweme_search_visualsearch_fragment_VisualSearchSugFragment$Adapter$VH$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        TeenBallSquareSubPageFragment teenBallSquareSubPageFragment = (TeenBallSquareSubPageFragment) aCListenerS39S0200000_26.l0;
        String simpleName = null;
        if (!NetworkUtils.isNetworkAvailable(teenBallSquareSubPageFragment.getActivity())) {
            DmtStatusView dmtStatusView = teenBallSquareSubPageFragment.q;
            if (dmtStatusView != null) {
                dmtStatusView.showError(false);
            }
            DmtToast.makeNeutralToast(teenBallSquareSubPageFragment.getActivity(), teenBallSquareSubPageFragment.getString(R.string.__res_0x7f11891f)).show();
        } else {
            C1307250k0u c1307250k0u = teenBallSquareSubPageFragment.l;
            if (c1307250k0u != null) {
                String str = teenBallSquareSubPageFragment.v;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resourceId");
                    str = null;
                }
                c1307250k0u.Yk1(str);
            }
        }
        ((DmtStatusView) aCListenerS39S0200000_26.l1).showOnRefresh(false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.dis.ui.TeenBallSquareSubPageFragment$initStatusView$1$errorStatus$1", "com_ss_android_ugc_aweme_teen_discovery_ui_TeenBallSquareSubPageFragment$initStatusView$1$errorStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        Integer numValueOf;
        ((FoldCardManager) aCListenerS39S0200000_26.l0).LIZJ();
        ((FoldCardManager) aCListenerS39S0200000_26.l0).LJIILL();
        LottieAnimationView lottieAnimationView = ((FoldCardManager) aCListenerS39S0200000_26.l0).F;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        C1215060hcD c1215060hcD = ((FoldCardManager) aCListenerS39S0200000_26.l0).N;
        String simpleName = null;
        if (c1215060hcD != null) {
            numValueOf = Integer.valueOf(c1215060hcD.c);
        } else {
            numValueOf = null;
        }
        C886450YjI.LIZ("add_all", numValueOf, ((FoldCardManager) aCListenerS39S0200000_26.l0).c, (C0ZHL) aCListenerS39S0200000_26.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.topone.FoldCardManager$initExpandView$3", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_modules_page_module_topone_FoldCardManager$initExpandView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        boolean z;
        String str;
        Integer numValueOf;
        View view2 = ((TopOneCardModule) aCListenerS39S0200000_26.l0).E;
        if (view2 != null && view2.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            TopOneCardModule topOneCardModule = (TopOneCardModule) aCListenerS39S0200000_26.l0;
            if (topOneCardModule.V0() && (topOneCardModule.r.LJ instanceof C2400771Iro)) {
                str = "add_more";
            } else {
                str = "add_all";
            }
            Task.call(new ACallableS1S1201000_21(EventMapBuilder.newBuilder(), str, (C0ZHL) aCListenerS39S0200000_26.l1, ((TopOneCardModule) aCListenerS39S0200000_26.l0).q.getFoldHeight(), 1), ThreadPoolHelper.getBackgroundExecutor());
            ((TopOneCardModule) aCListenerS39S0200000_26.l0).L0(false);
            ((TopOneCardModule) aCListenerS39S0200000_26.l0).Z0();
            LottieAnimationView lottieAnimationView = ((TopOneCardModule) aCListenerS39S0200000_26.l0).H;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            C1215060hcD c1215060hcD = ((TopOneCardModule) aCListenerS39S0200000_26.l0).P;
            if (c1215060hcD != null) {
                numValueOf = Integer.valueOf(c1215060hcD.c);
            } else {
                numValueOf = null;
            }
            C886450YjI.LIZ(str, numValueOf, ((TopOneCardModule) aCListenerS39S0200000_26.l0).e, (C0ZHL) aCListenerS39S0200000_26.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.topone.TopOneCardModule$initExpandView$1", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_modules_page_module_topone_TopOneCardModule$initExpandView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        Integer numValueOf;
        PopupWindow popupWindow;
        String simpleName = null;
        if (view != null) {
            aCListenerS39S0200000_26.getClass();
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        C1553510qQ6 c1553510qQ6 = ((AbstractC1549270qJG) aCListenerS39S0200000_26.l0).x;
        if (c1553510qQ6 != null && (popupWindow = c1553510qQ6.LIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        if (!TextUtils.isEmpty(((AbstractC1549270qJG) aCListenerS39S0200000_26.l0).s) && numValueOf != null) {
            if (numValueOf.intValue() == R.id.slu) {
                Activity activity = (Activity) aCListenerS39S0200000_26.l1;
                String str = ((AbstractC1549270qJG) aCListenerS39S0200000_26.l0).s;
                if (!StringUtils.isEmpty(str)) {
                    try {
                        Intent intent = new Intent();
                        intent.setData(Uri.parse(str));
                        intent.setAction("android.intent.action.VIEW");
                        if (activity != null) {
                            AppJumpEntry.startActivity(activity, intent, (Cert) TokenCert.Companion.with("bpea-ad_open_browser_appjump"));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.mod.ba.com325", "stwebro2", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            } else if (numValueOf.intValue() == R.id.e8z) {
                Activity activity2 = (Activity) aCListenerS39S0200000_26.l1;
                String str2 = ((AbstractC1549270qJG) aCListenerS39S0200000_26.l0).s;
                if (!StringUtils.isEmpty(str2)) {
                    ClipboardCompat.setText(activity2, "", str2);
                    UIUtils.displayToastWithIcon(activity2, R.drawable.__res_0x7f0817b3, R.string.__res_0x7f118c02);
                }
            } else if (numValueOf.intValue() == R.id.vt6) {
                BulletContainerView bulletContainerViewLJI = ((AbstractC1549270qJG) aCListenerS39S0200000_26.l0).LJI();
                if (bulletContainerViewLJI != null) {
                    bulletContainerViewLJI.reLoadUri();
                } else {
                    SSWebView sSWebView = ((AbstractC1549270qJG) aCListenerS39S0200000_26.l0).k;
                    if (sSWebView != null) {
                        sSWebView.reload();
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.mod.ba.BaseCommonBizRootContainer$initPopupWindow$1$1", "com_ss_android_ugc_aweme_bullet_module_base_BaseCommonBizRootContainer$initPopupWindow$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        String str;
        String enterFrom;
        String enterFromSecond;
        String str2;
        String str3;
        NextLiveData<Boolean> nextLiveDataYk1;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI3Yk12;
        EnterMobParams enterMobParams2;
        aCListenerS39S0200000_26.getClass();
        String simpleName = null;
        if (!C0KOO.LIZ()) {
            boolean z = !((Boolean) ((Function0) aCListenerS39S0200000_26.l0).invoke()).booleanValue();
            SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
            if (z) {
                str = "click_read_open";
            } else {
                str = "click_read_close";
            }
            searchAiPageClickEvent.LJLJL(str);
            C1200530hEm c1200530hEmLJIIJ = ((C1206640hOd) aCListenerS39S0200000_26.l1).LJIIJ();
            if (c1200530hEmLJIIJ != null && (c1202560hI3Yk12 = c1200530hEmLJIIJ.Yk1()) != null && (enterMobParams2 = c1202560hI3Yk12.LIZ) != null) {
                enterFrom = enterMobParams2.getEnterFrom();
            } else {
                enterFrom = null;
            }
            searchAiPageClickEvent.LJJIJIIJI(enterFrom);
            C1200530hEm c1200530hEmLJIIJ2 = ((C1206640hOd) aCListenerS39S0200000_26.l1).LJIIJ();
            if (c1200530hEmLJIIJ2 != null && (c1202560hI3Yk1 = c1200530hEmLJIIJ2.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
                enterFromSecond = enterMobParams.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            searchAiPageClickEvent.LJJJLL(enterFromSecond);
            searchAiPageClickEvent.LJLJLLL("ai_chat");
            C1206640hOd c1206640hOd = (C1206640hOd) aCListenerS39S0200000_26.l1;
            c1206640hOd.getClass();
            C1201570hGS c1201570hGSLIZ = C0KIM.LIZ(c1206640hOd.a);
            if (c1201570hGSLIZ != null) {
                str2 = c1201570hGSLIZ.c;
            } else {
                str2 = null;
            }
            searchAiPageClickEvent.LJJZ(str2);
            searchAiPageClickEvent.post();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("全局播报按钮点击，点击后的状态isGlobalPlayOpenAfterClick: ");
            sb.append(z);
            sb.append("，搜索词：");
            C1206640hOd c1206640hOd2 = (C1206640hOd) aCListenerS39S0200000_26.l1;
            c1206640hOd2.getClass();
            C1201570hGS c1201570hGSLIZ2 = C0KIM.LIZ(c1206640hOd2.a);
            if (c1201570hGSLIZ2 != null) {
                str3 = c1201570hGSLIZ2.c;
            } else {
                str3 = null;
            }
            sb.append(str3);
            C1200500hEj.LIZIZ("SearchAiTTS", StringBuilderCache.release(sb));
            AiTTSViewModel aiTTSViewModelLJIIL = ((C1206640hOd) aCListenerS39S0200000_26.l1).LJIIL();
            if (aiTTSViewModelLJIIL != null && (nextLiveDataYk1 = aiTTSViewModelLJIIL.Yk1()) != null) {
                nextLiveDataYk1.setValue(Boolean.valueOf(z));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS39S0200000_26.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.tts1.SearchAiTTS$2$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_tts_SearchAiTTS$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$16(Y.ACListenerS39S0200000_26 r9, android.view.View r10) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS39S0200000_26.LIZ$16(Y.ACListenerS39S0200000_26, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f1  */
    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$18(Y.ACListenerS39S0200000_26 r16, android.view.View r17) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS39S0200000_26.LIZ$18(Y.ACListenerS39S0200000_26, android.view.View):void");
    }

    public static void LIZ$22(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        String simpleName;
        String strConcat;
        String str;
        String str2;
        String aid;
        String string;
        String str3;
        String string2;
        VSearchTagStruct vSearchTagStruct;
        String str4;
        NextLiveData<Pair<String, Boolean>> searchVTagVisible;
        String aid2;
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS39S0200000_26.l0)) {
            SearchVTagViewModel searchVTagViewModel = SearchVTagViewModel.Companion.get(((SearchTagView) aCListenerS39S0200000_26.l1).getFragment());
            String str5 = "";
            if (searchVTagViewModel != null && (searchVTagVisible = searchVTagViewModel.getSearchVTagVisible()) != null) {
                Aweme aweme = ((SearchTagView) aCListenerS39S0200000_26.l1).getAweme();
                if (aweme == null || (aid2 = aweme.getAid()) == null) {
                    aid2 = "";
                }
                searchVTagVisible.setValue(new Pair<>(aid2, Boolean.FALSE));
            }
            SearchVTagInfo tagInfo = ((SearchTagView) aCListenerS39S0200000_26.l1).getTagInfo();
            if (tagInfo == null || (str4 = tagInfo.tagType) == null) {
                strConcat = "";
            } else {
                strConcat = str4.concat("_tag");
            }
            HashMap map = new HashMap();
            SearchVTagInfo tagInfo2 = ((SearchTagView) aCListenerS39S0200000_26.l1).getTagInfo();
            if (tagInfo2 == null || (str = tagInfo2.tagUid) == null) {
                str = "";
            }
            map.put("tag_uid", str);
            SearchVTagInfo tagInfo3 = ((SearchTagView) aCListenerS39S0200000_26.l1).getTagInfo();
            if (tagInfo3 == null || (str2 = tagInfo3.tagName) == null) {
                str2 = "";
            }
            map.put("reality_tag_name", str2);
            map.put("tag_type", strConcat);
            Aweme aweme2 = ((SearchTagView) aCListenerS39S0200000_26.l1).getAweme();
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            map.put("group_id", aid);
            String enterFrom = ((SearchTagView) aCListenerS39S0200000_26.l1).getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            map.put("enter_from", enterFrom);
            Aweme aweme3 = ((SearchTagView) aCListenerS39S0200000_26.l1).getAweme();
            if (aweme3 == null || (string = Integer.valueOf(aweme3.getAwemeType()).toString()) == null) {
                string = "";
            }
            map.put("aweme_type", string);
            Aweme aweme4 = ((SearchTagView) aCListenerS39S0200000_26.l1).getAweme();
            if (aweme4 != null && (vSearchTagStruct = aweme4.vtagSearch) != null && vSearchTagStruct.defaultVtagEnable) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            map.put("group_intent", str3);
            Float lastPauseTime = ((SearchTagView) aCListenerS39S0200000_26.l1).getLastPauseTime();
            if (lastPauseTime != null && (string2 = lastPauseTime.toString()) != null) {
                str5 = string2;
            }
            map.put("pause_time", str5);
            map.put("tag_category", ((SearchTagView) aCListenerS39S0200000_26.l1).getTagCategory());
            C09F7.LIZ(((SearchTagView) aCListenerS39S0200000_26.l1).getFragment(), map);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pause_tag_close_click", map, "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView", "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_search_entrance_visual_pause_tag_ui_SearchTagView$special$$inlined$setDebounceClickListener$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.visual.pause_tag.ui.SearchTagView$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_search_entrance_visual_pause_tag_ui_SearchTagView$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        C898510Z6o c898510Z6oH;
        FeedStructModel struct;
        InterfaceC898080Z4x flatListHelper;
        TreeEditApi treeEditApi;
        View viewLJJIJL;
        RecyclerView.LayoutManager layoutManager;
        int iFindFirstVisibleItemPosition;
        int cardTop;
        JsonObject businessConfigJson;
        ICachalotCard iCachalotCardLLZLLIL;
        CachalotCard cachalotCard;
        ICardLocationHelper cardLocationHelper;
        Integer numValueOf;
        AbstractC887460Ykv<?> abstractC887460YkvLIZJ;
        ICardLocationHelper cardLocationHelper2;
        LinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView;
        SearchInterestChannelViewModel searchInterestChannelViewModel = ((SearchInterestFilterViewHolder) aCListenerS39S0200000_26.l0).A;
        String simpleName = null;
        if (searchInterestChannelViewModel != null) {
            String clickedChannelKey = ((C1193700h3l) aCListenerS39S0200000_26.l1).LIZ;
            Intrinsics.checkNotNullParameter(clickedChannelKey, "clickedChannelKey");
            String value = searchInterestChannelViewModel.g.getValue();
            if (value != null && !Intrinsics.areEqual(value, clickedChannelKey)) {
                AbstractC1184630gp8<C898510Z6o> abstractC1184630gp8 = searchInterestChannelViewModel.b;
                int iIntValue = 0;
                if (abstractC1184630gp8 != null && abstractC1184630gp8.f) {
                    abstractC1184630gp8.cancelAll();
                }
                Map<String, C1193540h3V> map = searchInterestChannelViewModel.k;
                InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb = searchInterestChannelViewModel.c;
                if (interfaceC887880Ylb != null) {
                    c898510Z6oH = interfaceC887880Ylb.h();
                } else {
                    c898510Z6oH = null;
                }
                ArrayList arrayList = new ArrayList();
                if (c898510Z6oH != null) {
                    struct = c898510Z6oH.getStruct();
                    flatListHelper = c898510Z6oH.getFlatListHelper();
                } else {
                    struct = null;
                    flatListHelper = null;
                }
                if (flatListHelper instanceof TreeEditApi) {
                    treeEditApi = (TreeEditApi) flatListHelper;
                } else {
                    treeEditApi = null;
                }
                searchInterestChannelViewModel.dl1(struct, treeEditApi, arrayList);
                InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = searchInterestChannelViewModel.d;
                if (interfaceC891850Ys0 != null) {
                    viewLJJIJL = interfaceC891850Ys0.LJJIJL();
                } else {
                    viewLJJIJL = null;
                }
                if ((viewLJJIJL instanceof FeedRecyclerView) && (recyclerView = (RecyclerView) viewLJJIJL) != null) {
                    layoutManager = recyclerView.getLayoutManager();
                } else {
                    layoutManager = null;
                }
                if ((layoutManager instanceof CachalotLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                } else {
                    iFindFirstVisibleItemPosition = 0;
                }
                InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys02 = searchInterestChannelViewModel.d;
                if (interfaceC891850Ys02 != null && (abstractC887460YkvLIZJ = interfaceC891850Ys02.LIZJ(iFindFirstVisibleItemPosition)) != null && (cardLocationHelper2 = abstractC887460YkvLIZJ.getCardLocationHelper()) != null) {
                    cardTop = cardLocationHelper2.getCardTop();
                } else {
                    cardTop = 0;
                }
                FeedStructModel feedStructModel = searchInterestChannelViewModel.l;
                if (feedStructModel != null) {
                    InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys03 = searchInterestChannelViewModel.d;
                    if (interfaceC891850Ys03 != null) {
                        iCachalotCardLLZLLIL = interfaceC891850Ys03.LLZLLIL(feedStructModel);
                    } else {
                        iCachalotCardLLZLLIL = null;
                    }
                    if ((iCachalotCardLLZLLIL instanceof CachalotCard) && (cachalotCard = (CachalotCard) iCachalotCardLLZLLIL) != null && (cardLocationHelper = cachalotCard.getCardLocationHelper()) != null && (numValueOf = Integer.valueOf(cardLocationHelper.getCardTop())) != null) {
                        iIntValue = numValueOf.intValue();
                    }
                }
                searchInterestChannelViewModel.f9404m = iIntValue;
                Triple triple = new Triple(Integer.valueOf(iFindFirstVisibleItemPosition), Integer.valueOf(cardTop), Integer.valueOf(iIntValue));
                if (c898510Z6oH != null) {
                    businessConfigJson = c898510Z6oH.getBusinessConfigJson();
                } else {
                    businessConfigJson = null;
                }
                map.put(value, new C1193540h3V(triple, arrayList, businessConfigJson));
                searchInterestChannelViewModel.g.setValue(clickedChannelKey);
                SearchInterestChannelViewModel.p = clickedChannelKey;
            }
        }
        ((SearchInterestFilterViewHolder) aCListenerS39S0200000_26.l0).x2();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.int27.vie.SearchInterestFilterViewHolder$initClickableAreaView$1", "com_ss_android_ugc_aweme_discover_interest_viewholder_SearchInterestFilterViewHolder$initClickableAreaView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        InterfaceC1186810gse interfaceC1186810gse;
        String strLIZ;
        String strLIZIZ;
        String filterOptionType;
        String str;
        RenderItem.FilterLogParams filterLogParams;
        RenderItem.FilterLogParams filterLogParams2;
        RenderItem.FilterLogParams filterLogParams3;
        aCListenerS39S0200000_26.getClass();
        String simpleName = null;
        if (C1187590gtu.k == null) {
            Context context = ((C1187590gtu) aCListenerS39S0200000_26.l0).a.getContext();
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            DmtToast.makeNeutralToast(context, "定位失败").show();
        } else {
            if (((C1187590gtu) aCListenerS39S0200000_26.l0).LIZIZ()) {
                ((C1187590gtu) aCListenerS39S0200000_26.l0).LJIILLIIL();
            } else {
                ((C1187590gtu) aCListenerS39S0200000_26.l0).LJIIJJI();
            }
            ((C1187590gtu) aCListenerS39S0200000_26.l0).LJI();
            FilterViewModel filterViewModel = (FilterViewModel) aCListenerS39S0200000_26.l1;
            if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null) {
                SearchResultParam searchResultParam = new SearchResultParam();
                C1187590gtu c1187590gtu = (C1187590gtu) aCListenerS39S0200000_26.l0;
                searchResultParam.scrollTo = "to_sort";
                CommodityResultParam commodityResultParam = searchResultParam.getCommodityResultParam();
                RenderItem renderItemLIZ = c1187590gtu.LIZ();
                if (renderItemLIZ != null && (filterLogParams3 = renderItemLIZ.getFilterLogParams()) != null) {
                    strLIZ = filterLogParams3.LIZ();
                } else {
                    strLIZ = null;
                }
                commodityResultParam.setFilterOption(strLIZ);
                CommodityResultParam commodityResultParam2 = searchResultParam.getCommodityResultParam();
                RenderItem renderItemLIZ2 = c1187590gtu.LIZ();
                if (renderItemLIZ2 != null && (filterLogParams2 = renderItemLIZ2.getFilterLogParams()) != null) {
                    strLIZIZ = filterLogParams2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                commodityResultParam2.setFilterOptionId(strLIZIZ);
                CommodityResultParam commodityResultParam3 = searchResultParam.getCommodityResultParam();
                RenderItem renderItemLIZ3 = c1187590gtu.LIZ();
                if (renderItemLIZ3 != null && (filterLogParams = renderItemLIZ3.getFilterLogParams()) != null) {
                    filterOptionType = filterLogParams.getFilterOptionType();
                } else {
                    filterOptionType = null;
                }
                commodityResultParam3.setFilterOptionType(filterOptionType);
                CommodityResultParam commodityResultParam4 = searchResultParam.getCommodityResultParam();
                if (c1187590gtu.LIZIZ()) {
                    str = "selected";
                } else {
                    str = "unchecked";
                }
                commodityResultParam4.setTabSearchType(str);
                searchResultParam.getCommodityResultParam().setIsHidden(ProfileManager.VERSION);
                interfaceC1186810gse.search(false, true, searchResultParam, false);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.LocationComponent$bind$1", "com_ss_android_ugc_aweme_search_filter_component_board_LocationComponent$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        SearchCommonMobParam searchCommonMobParamLIZ;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        C1184500gov c1184500gov = (C1184500gov) aCListenerS39S0200000_26.l0;
        PoiOptionStruct poiOptionStruct = c1184500gov.f3013m;
        String simpleName = null;
        if (poiOptionStruct != null) {
            InterfaceC1184530goy interfaceC1184530goy = (InterfaceC1184530goy) aCListenerS39S0200000_26.l1;
            if (!poiOptionStruct.isSelected && C0B8A.LIZ()) {
                c1184500gov.n.LIZIZ(c1184500gov.o, poiOptionStruct, c1184500gov.j);
                c1184500gov.u2(c1184500gov.o, !poiOptionStruct.isSelected);
                PoiClassFilterOptionStruct poiClassFilterOptionStruct = c1184500gov.h;
                if (poiClassFilterOptionStruct != null && (str7 = poiClassFilterOptionStruct.name) != null) {
                    interfaceC1184530goy.LJJIIZI(str7, poiOptionStruct);
                }
                ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                if (iSearchCommonMobParamProviderLIZ != null) {
                    searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ();
                } else {
                    searchCommonMobParamLIZ = null;
                }
                ClickSearchFilterMobEvent clickSearchFilterMobEvent = new ClickSearchFilterMobEvent();
                clickSearchFilterMobEvent.LJLIIIL("experience");
                if (searchCommonMobParamLIZ != null) {
                    str = searchCommonMobParamLIZ.LIZIZ;
                } else {
                    str = null;
                }
                clickSearchFilterMobEvent.LJJZ(str);
                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                if (searchCommonMobParamLIZ != null) {
                    str2 = searchCommonMobParamLIZ.LIZ;
                } else {
                    str2 = null;
                }
                clickSearchFilterMobEvent.LJJLIIIJL(c882420Ycn.LJFF(str2));
                if (searchCommonMobParamLIZ != null) {
                    str3 = searchCommonMobParamLIZ.LIZ;
                } else {
                    str3 = null;
                }
                clickSearchFilterMobEvent.LJJLL(str3);
                clickSearchFilterMobEvent.LJJLIIIJ(c1184500gov.LJJJIL().LJIILJJIL);
                clickSearchFilterMobEvent.post();
                ChooseSearchFilterMobEvent chooseSearchFilterMobEvent = new ChooseSearchFilterMobEvent();
                chooseSearchFilterMobEvent.LJLIIIL("experience");
                if (searchCommonMobParamLIZ != null) {
                    str4 = searchCommonMobParamLIZ.LIZIZ;
                } else {
                    str4 = null;
                }
                chooseSearchFilterMobEvent.LJJZ(str4);
                if (searchCommonMobParamLIZ != null) {
                    str5 = searchCommonMobParamLIZ.LIZ;
                } else {
                    str5 = null;
                }
                chooseSearchFilterMobEvent.LJJLIIIJL(c882420Ycn.LJFF(str5));
                if (searchCommonMobParamLIZ != null) {
                    str6 = searchCommonMobParamLIZ.LIZ;
                } else {
                    str6 = null;
                }
                chooseSearchFilterMobEvent.LJJLL(str6);
                chooseSearchFilterMobEvent.LJJI("filter_type", c1184500gov.k);
                chooseSearchFilterMobEvent.LJJI("filter_option", c1184500gov.l);
                chooseSearchFilterMobEvent.LJJLIIIJ(c1184500gov.LJJJIL().LJIILJJIL);
                chooseSearchFilterMobEvent.post();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.exp2.ExperienceFilterAdapter$ExperienceFilterViewHolder$1", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_experience_ExperienceFilterAdapter$ExperienceFilterViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        String searchType;
        String strW0;
        String strW02;
        String keyword;
        String enterFrom;
        SearchResultParam searchResultParamI0;
        SearchRemoteCityFilterFactory.RemoteCityFilterCard remoteCityFilterCard = (SearchRemoteCityFilterFactory.RemoteCityFilterCard) aCListenerS39S0200000_26.l0;
        RemoteCityFilterCardStruct remoteCityFilterCardStruct = (RemoteCityFilterCardStruct) aCListenerS39S0200000_26.l1;
        remoteCityFilterCard.getClass();
        C1187840guJ c1187840guJLJJLIIIJJIZ = SearchRemoteCityFilterFactory.RemoteCityFilterCard.LJJLIIIJJIZ(remoteCityFilterCardStruct);
        SearchRemoteCityFilterFactory.RemoteCityFilterCard remoteCityFilterCard2 = (SearchRemoteCityFilterFactory.RemoteCityFilterCard) aCListenerS39S0200000_26.l0;
        remoteCityFilterCard2.l.x = c1187840guJLJJLIIIJJIZ;
        remoteCityFilterCard2.LJJLIIIJLLLLLLLZ(c1187840guJLJJLIIIJJIZ.LJFF);
        InterfaceC1186810gse interfaceC1186810gse = ((SearchRemoteCityFilterFactory.RemoteCityFilterCard) aCListenerS39S0200000_26.l0).i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("已为您切换到");
        sb.append(((RemoteCityFilterCardStruct) aCListenerS39S0200000_26.l1).getLinkedText());
        interfaceC1186810gse.setFilterInfoToast(StringBuilderCache.release(sb));
        InterfaceC1188230guw mob = ((SearchRemoteCityFilterFactory.RemoteCityFilterCard) aCListenerS39S0200000_26.l0).i.getMob();
        ClickFilterOptionMobEvent clickFilterOptionMobEvent = new ClickFilterOptionMobEvent();
        clickFilterOptionMobEvent.LJJI("filter_type", "by_city");
        clickFilterOptionMobEvent.LJJI("filter_option", ((RemoteCityFilterCardStruct) aCListenerS39S0200000_26.l1).getCityName());
        String simpleName = null;
        if (mob != null) {
            searchType = mob.getSearchType();
        } else {
            searchType = null;
        }
        clickFilterOptionMobEvent.LJLIIIL(searchType);
        if (mob != null) {
            strW0 = mob.w0();
        } else {
            strW0 = null;
        }
        clickFilterOptionMobEvent.LJJLL(strW0);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (mob != null) {
            strW02 = mob.w0();
        } else {
            strW02 = null;
        }
        clickFilterOptionMobEvent.LJJLIIIJL(c882420Ycn.LJFF(strW02));
        if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
            keyword = searchResultParamI0.getKeyword();
        } else {
            keyword = null;
        }
        clickFilterOptionMobEvent.LJJZ(keyword);
        clickFilterOptionMobEvent.LJJI("is_hidden", "0");
        if (mob != null) {
            enterFrom = mob.getEnterFrom();
        } else {
            enterFrom = null;
        }
        clickFilterOptionMobEvent.LJJIJIIJI(enterFrom);
        clickFilterOptionMobEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS39S0200000_26.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.p.SearchRemoteCityFilterFactory$RemoteCityFilterCard$appendNormalTextLine$2$1", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_poi_SearchRemoteCityFilterFactory$RemoteCityFilterCard$appendNormalTextLine$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        String searchType;
        String strW0;
        String strW02;
        String keyword;
        String enterFrom;
        SearchResultParam searchResultParamI0;
        String simpleName = null;
        if (!((C1188190gus) aCListenerS39S0200000_26.l0).LIZIZ.isSelected()) {
            ArrayList<C1188190gus> arrayList = ((SearchRemoteCityFilterFactory.RemoteCityFilterCard) aCListenerS39S0200000_26.l1).j;
            C1188190gus c1188190gus = (C1188190gus) aCListenerS39S0200000_26.l0;
            Iterator<C1188190gus> it = arrayList.iterator();
            while (it.hasNext()) {
                C1188190gus next = it.next();
                if (!Intrinsics.areEqual(next, c1188190gus)) {
                    next.LIZIZ.setSelected(false);
                    next.LIZ();
                } else {
                    next.LIZIZ.setSelected(true);
                    next.LIZ();
                }
            }
            SearchRemoteCityFilterFactory.RemoteCityFilterCard remoteCityFilterCard = (SearchRemoteCityFilterFactory.RemoteCityFilterCard) aCListenerS39S0200000_26.l1;
            RemoteCityFilterCardStruct remoteCityFilterCardStruct = ((C1188190gus) aCListenerS39S0200000_26.l0).LIZIZ;
            remoteCityFilterCard.getClass();
            C1187840guJ c1187840guJLJJLIIIJJIZ = SearchRemoteCityFilterFactory.RemoteCityFilterCard.LJJLIIIJJIZ(remoteCityFilterCardStruct);
            SearchRemoteCityFilterFactory.RemoteCityFilterCard remoteCityFilterCard2 = (SearchRemoteCityFilterFactory.RemoteCityFilterCard) aCListenerS39S0200000_26.l1;
            remoteCityFilterCard2.l.x = c1187840guJLJJLIIIJJIZ;
            remoteCityFilterCard2.LJJLIIIJLLLLLLLZ(c1187840guJLJJLIIIJJIZ.LJFF);
        } else {
            ((C1188190gus) aCListenerS39S0200000_26.l0).LIZIZ.setSelected(false);
            SearchRemoteCityFilterFactory.RemoteCityFilterCard remoteCityFilterCard3 = (SearchRemoteCityFilterFactory.RemoteCityFilterCard) aCListenerS39S0200000_26.l1;
            remoteCityFilterCard3.l.x = null;
            remoteCityFilterCard3.LJJLIIIJLLLLLLLZ(null);
        }
        InterfaceC1188230guw mob = ((SearchRemoteCityFilterFactory.RemoteCityFilterCard) aCListenerS39S0200000_26.l1).i.getMob();
        ClickFilterOptionMobEvent clickFilterOptionMobEvent = new ClickFilterOptionMobEvent();
        clickFilterOptionMobEvent.LJJI("filter_type", "by_city");
        clickFilterOptionMobEvent.LJJI("filter_option", ((C1188190gus) aCListenerS39S0200000_26.l0).LIZIZ.getCityName());
        if (mob != null) {
            searchType = mob.getSearchType();
        } else {
            searchType = null;
        }
        clickFilterOptionMobEvent.LJLIIIL(searchType);
        if (mob != null) {
            strW0 = mob.w0();
        } else {
            strW0 = null;
        }
        clickFilterOptionMobEvent.LJJLL(strW0);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (mob != null) {
            strW02 = mob.w0();
        } else {
            strW02 = null;
        }
        clickFilterOptionMobEvent.LJJLIIIJL(c882420Ycn.LJFF(strW02));
        if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
            keyword = searchResultParamI0.getKeyword();
        } else {
            keyword = null;
        }
        clickFilterOptionMobEvent.LJJZ(keyword);
        clickFilterOptionMobEvent.LJJI("is_hidden", "0");
        if (mob != null) {
            enterFrom = mob.getEnterFrom();
        } else {
            enterFrom = null;
        }
        clickFilterOptionMobEvent.LJJIJIIJI(enterFrom);
        clickFilterOptionMobEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.p.SearchRemoteCityFilterFactory$RemoteCityFilterCard$getScrollableContainer$1$1", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_poi_SearchRemoteCityFilterFactory$RemoteCityFilterCard$getScrollableContainer$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        AntiAddictionPresenter antiAddictionPresenter;
        VideoItemParams videoItemParams;
        Float fValueOf;
        Float fValueOf2;
        ValueAnimator duration;
        String simpleName = null;
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS39S0200000_26.l0)) {
            VideoPinchViewContainer videoPinchViewContainer = ((AntiAddictionPresenter) aCListenerS39S0200000_26.l1).e;
            Intrinsics.checkNotNullExpressionValue(videoPinchViewContainer, "access$getVideoLayout$p(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(videoPinchViewContainer, 0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (videoItemParams = (antiAddictionPresenter = (AntiAddictionPresenter) aCListenerS39S0200000_26.l1).videoItemParams) != null && videoItemParams.getAweme() != null && antiAddictionPresenter.videoItemParams.getAweme().getVideo() != null) {
                Video video = antiAddictionPresenter.videoItemParams.getAweme().getVideo();
                Intrinsics.checkNotNull(video);
                if (video.getHeight() != 0) {
                    Video video2 = antiAddictionPresenter.videoItemParams.getAweme().getVideo();
                    Intrinsics.checkNotNull(video2);
                    if (video2.getWidth() != 0) {
                        AntiAddictionPresenter antiAddictionPresenter2 = (AntiAddictionPresenter) aCListenerS39S0200000_26.l1;
                        if (!antiAddictionPresenter2.h) {
                            DmtLoadingLayout dmtLoadingLayout = antiAddictionPresenter2.f;
                            if (dmtLoadingLayout != null && dmtLoadingLayout.getVisibility() == 0) {
                                CrashlyticsWrapper.log("AntiAddictionPresenter", "forbid to click video because it is buffering");
                            } else {
                                AntiAddictionPresenter antiAddictionPresenter3 = (AntiAddictionPresenter) aCListenerS39S0200000_26.l1;
                                if (antiAddictionPresenter3.q && antiAddictionPresenter3.v == -1 && antiAddictionPresenter3.w == -1 && antiAddictionPresenter3.x == -1 && antiAddictionPresenter3.y == -1) {
                                    antiAddictionPresenter3.v = antiAddictionPresenter3.e.getWidth();
                                    AntiAddictionPresenter antiAddictionPresenter4 = (AntiAddictionPresenter) aCListenerS39S0200000_26.l1;
                                    antiAddictionPresenter4.w = antiAddictionPresenter4.e.getHeight();
                                    ((AntiAddictionPresenter) aCListenerS39S0200000_26.l1).x = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth();
                                    ((AntiAddictionPresenter) aCListenerS39S0200000_26.l1).y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight();
                                }
                                AntiAddictionPresenter antiAddictionPresenter5 = (AntiAddictionPresenter) aCListenerS39S0200000_26.l1;
                                float f = antiAddictionPresenter5.v;
                                float f2 = antiAddictionPresenter5.o;
                                final float f3 = f - f2;
                                final float f4 = antiAddictionPresenter5.w - antiAddictionPresenter5.p;
                                if (antiAddictionPresenter5.videoItemParams.getAweme().getVideo() != null) {
                                    fValueOf = Float.valueOf(r0.getHeight());
                                } else {
                                    fValueOf = null;
                                }
                                float fLJFF = C0G0D.LJFF(fValueOf);
                                if (((AntiAddictionPresenter) aCListenerS39S0200000_26.l1).videoItemParams.getAweme().getVideo() != null) {
                                    fValueOf2 = Float.valueOf(r0.getWidth());
                                } else {
                                    fValueOf2 = null;
                                }
                                float fLJFF2 = fLJFF / C0G0D.LJFF(fValueOf2);
                                AntiAddictionPresenter antiAddictionPresenter6 = (AntiAddictionPresenter) aCListenerS39S0200000_26.l1;
                                final float f5 = antiAddictionPresenter6.x - f2;
                                final float f6 = antiAddictionPresenter6.y - (fLJFF2 * antiAddictionPresenter6.o);
                                final float top = ((antiAddictionPresenter6.w / 2) - (antiAddictionPresenter6.p / 2)) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(antiAddictionPresenter6.a, R.id.a0t).getTop();
                                final AntiAddictionPresenter antiAddictionPresenter7 = (AntiAddictionPresenter) aCListenerS39S0200000_26.l1;
                                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: X.0hlz
                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator it) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        Object animatedValue = it.getAnimatedValue();
                                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                        antiAddictionPresenter7.Y(((Float) animatedValue).floatValue(), f3, f4, f5, f6, top);
                                    }
                                };
                                boolean z = antiAddictionPresenter7.q;
                                final boolean z2 = !z;
                                Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.0BNC
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        antiAddictionPresenter7.h = false;
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        C0BN9 c0bn9;
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        AntiAddictionPresenter antiAddictionPresenter8 = antiAddictionPresenter7;
                                        antiAddictionPresenter8.h = false;
                                        if (!z2 && (c0bn9 = antiAddictionPresenter8.j) != null) {
                                            c0bn9.LIZ(TuplesKt.to(4, 0));
                                        }
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation) {
                                        C0BN9 c0bn9;
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        AntiAddictionPresenter antiAddictionPresenter8 = antiAddictionPresenter7;
                                        antiAddictionPresenter8.h = true;
                                        if (z2 && (c0bn9 = antiAddictionPresenter8.j) != null) {
                                            c0bn9.LIZ(TuplesKt.to(0, 4));
                                        }
                                    }
                                };
                                if (z) {
                                    duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1000L);
                                    Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                                    duration.setInterpolator((Interpolator) AntiAddictionInterpolatorKt.LIZIZ.getValue());
                                } else {
                                    duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(1000L);
                                    Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                                    duration.setInterpolator((Interpolator) AntiAddictionInterpolatorKt.LIZJ.getValue());
                                }
                                ((AntiAddictionPresenter) aCListenerS39S0200000_26.l1).q = !r1.q;
                                duration.addUpdateListener(animatorUpdateListener);
                                TimonTransmit.android_animation_Animator_addListener(duration, animatorListener);
                                duration.start();
                            }
                        }
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.ant.AntiAddictionPresenter$configVideoClickAnimation$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_antiaddiction_AntiAddictionPresenter$configVideoClickAnimation$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) {
        String str;
        String aid;
        String aid2;
        String nickname;
        String str2;
        boolean z;
        Video video;
        UrlModel cover;
        AiSearchStruct aiSearchStruct;
        User author;
        UrlModel avatarThumb;
        List<String> urlList;
        User author2;
        String aid3;
        AiSearchStruct aiSearchStruct2;
        String simpleName = null;
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS39S0200000_26.l0)) {
            C1207160hPT c1207160hPT = (C1207160hPT) aCListenerS39S0200000_26.l1;
            c1207160hPT.q = c1207160hPT.LJJIZ().mFeedContext.feedPlayerContext().LJIJJ();
            NextLiveData<C0UUZ> nextLiveData = C1204600hLL.LIZ;
            C1204600hLL.LIZIZ = ((C1207160hPT) aCListenerS39S0200000_26.l1).LJJIZ();
            C1207160hPT c1207160hPT2 = (C1207160hPT) aCListenerS39S0200000_26.l1;
            Aweme awemeLJJIJLIJ = c1207160hPT2.LJJIJLIJ();
            if (awemeLJJIJLIJ != null && (aid3 = awemeLJJIJLIJ.getAid()) != null) {
                String strLIZ = C1200420hEb.LIZ(aid3);
                C1IUN c1iun = C1IUN.LIZJ;
                if (c1iun.LLZILL().feedAiPrefetchRSData()) {
                    c1iun.LJLLL("/aweme/v1/search/gpt/aisearch/get_feed_rs", aid3, MapsKt__MapsKt.mapOf(TuplesKt.to("gid", aid3), TuplesKt.to("conversation_id", strLIZ), TuplesKt.to("source", "feed_avatar_above")));
                }
                Aweme awemeLJJIJLIJ2 = c1207160hPT2.LJJIJLIJ();
                if (c1iun.LLZILL().feedAiInsertSummaryCard() && awemeLJJIJLIJ2 != null && (aiSearchStruct2 = awemeLJJIJLIJ2.aiSearchStruct) != null && aiSearchStruct2.hasAiSearchSummary) {
                    c1iun.LJLLL("/aweme/v1/search/gpt/aisearch/get_video_summary/", aid3, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("gid", aid3)));
                }
            }
            C1207160hPT c1207160hPT3 = (C1207160hPT) aCListenerS39S0200000_26.l1;
            c1207160hPT3.getClass();
            C1IUN c1iun2 = C1IUN.LIZJ;
            if (c1iun2.LLZILL().feedAiSevenSplitScreenStyle()) {
                str = "seven_split_screen";
            } else {
                str = "full_screen";
            }
            if (Intrinsics.areEqual(str, "seven_split_screen")) {
                VideoStatusService.INSTANCE.interceptVideoPause("ai_chat", c1207160hPT3.h);
                C1079290e5E.LIZIZ.LIZJ().setInterruptPauseLoop(true);
            }
            boolean zFeedAiAutoOpenKeyboard = c1iun2.LLZILL().feedAiAutoOpenKeyboard();
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(c1207160hPT3.getView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("a1128.b0438.c925375.d0", pageFinderVia, null);
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c1207160hPT3.getQContext().context(), "//search/aigc");
            smartRouteBuildRoute.withParam("client_strategy_mode", 2);
            smartRouteBuildRoute.withParam("enter_type", str);
            smartRouteBuildRoute.withParam("enter_from", c1207160hPT3.h);
            Aweme awemeLJJIJLIJ3 = c1207160hPT3.LJJIJLIJ();
            if (awemeLJJIJLIJ3 != null) {
                aid = awemeLJJIJLIJ3.getAid();
            } else {
                aid = null;
            }
            smartRouteBuildRoute.withParam("group_id", aid);
            smartRouteBuildRoute.withParam("enter_from_second", "on_avatar");
            smartRouteBuildRoute.withParam("auto_open_keyboard", zFeedAiAutoOpenKeyboard);
            Aweme awemeLJJIJLIJ4 = c1207160hPT3.LJJIJLIJ();
            if (awemeLJJIJLIJ4 != null) {
                aid2 = awemeLJJIJLIJ4.getAid();
            } else {
                aid2 = null;
            }
            smartRouteBuildRoute.withParam("ai_search_video_id", aid2);
            Aweme awemeLJJIJLIJ5 = c1207160hPT3.LJJIJLIJ();
            if (awemeLJJIJLIJ5 != null && (author2 = awemeLJJIJLIJ5.getAuthor()) != null) {
                nickname = author2.getNickname();
            } else {
                nickname = null;
            }
            smartRouteBuildRoute.withParam("ai_search_video_author_name", nickname);
            Aweme awemeLJJIJLIJ6 = c1207160hPT3.LJJIJLIJ();
            if (awemeLJJIJLIJ6 != null && (author = awemeLJJIJLIJ6.getAuthor()) != null && (avatarThumb = author.getAvatarThumb()) != null && (urlList = avatarThumb.getUrlList()) != null) {
                str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            } else {
                str2 = null;
            }
            smartRouteBuildRoute.withParam("ai_search_video_author_avatar_url", str2);
            Aweme awemeLJJIJLIJ7 = c1207160hPT3.LJJIJLIJ();
            if (c1iun2.LLZILL().feedAiInsertSummaryCard() && awemeLJJIJLIJ7 != null && (aiSearchStruct = awemeLJJIJLIJ7.aiSearchStruct) != null && aiSearchStruct.hasAiSearchSummary) {
                z = true;
            } else {
                z = false;
            }
            smartRouteBuildRoute.withParam("ai_search_video_has_summary", z);
            smartRouteBuildRoute.withParam("source_btm_token", strCreateJumpSourceBtmToken);
            Aweme awemeLJJIJLIJ8 = c1207160hPT3.LJJIJLIJ();
            if (awemeLJJIJLIJ8 != null && (video = awemeLJJIJLIJ8.getVideo()) != null && (cover = video.getCover()) != null) {
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(cover.getUrlList());
                urlModel.setWidth(cover.getWidth());
                urlModel.setHeight(cover.getHeight());
                urlModel.setUri(cover.getUri());
                smartRouteBuildRoute.withParam("ai_search_video_cover_info", GsonUtil.toJson(urlModel));
                smartRouteBuildRoute.withParam("ai_search_is_video_query", false);
            }
            if (zFeedAiAutoOpenKeyboard) {
                smartRouteBuildRoute.withParam("input_mode", 0);
            }
            if (Intrinsics.areEqual(str, "seven_split_screen")) {
                smartRouteBuildRoute.withParam("seven_split_from_video", true);
            }
            smartRouteBuildRoute.open();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_chat_button_click", c1207160hPT3.LJJJJLI(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedAISearchPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedAISearchPresenter", "openAISearch", "()V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0200000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedAISearchPresenter$onAsyncBind$1$invoke$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedAISearchPresenter$onAsyncBind$1$invoke$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS39S0200000_26 aCListenerS39S0200000_26, View view) throws JSONException {
        String dataId;
        SelectItemStatus selectItemStatusLIZ;
        String type;
        String dataId2;
        SearchCommodityCouponIndustryViewHolder searchCommodityCouponIndustryViewHolder;
        C0YQ5 c0yq5;
        SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) aCListenerS39S0200000_26.l0;
        if (searchAggregateCommodity != null && (c0yq5 = (searchCommodityCouponIndustryViewHolder = (SearchCommodityCouponIndustryViewHolder) aCListenerS39S0200000_26.l1).x) != null) {
            c0yq5.LIZIZ(searchCommodityCouponIndustryViewHolder.LJJJIL(), searchCommodityCouponIndustryViewHolder.itemView.getContext(), searchAggregateCommodity);
        }
        CouponIndustry couponIndustry = ((SearchCommodityCouponIndustryViewHolder) aCListenerS39S0200000_26.l1).I;
        Map<String, String> rebackParams = null;
        if (couponIndustry != null && (dataId = couponIndustry.getDataId()) != null && !StringsKt__StringsKt.isBlank(dataId)) {
            List<RenderLine> listLJI = C1187770guC.LIZIZ(((SearchCommodityCouponIndustryViewHolder) aCListenerS39S0200000_26.l1).w).l.LJI();
            if (listLJI != null) {
                SearchCommodityCouponIndustryViewHolder searchCommodityCouponIndustryViewHolder2 = (SearchCommodityCouponIndustryViewHolder) aCListenerS39S0200000_26.l1;
                Iterator<T> it = listLJI.iterator();
                selectItemStatusLIZ = null;
                while (it.hasNext()) {
                    List<RenderItem> renderItemList = ((RenderLine) it.next()).getRenderItemList();
                    if (renderItemList != null) {
                        for (RenderItem renderItem : renderItemList) {
                            BusinessItem businessItem = renderItem.getBusinessItem();
                            if (businessItem != null) {
                                type = businessItem.getType();
                            } else {
                                type = null;
                            }
                            if (Intrinsics.areEqual(type, "filter")) {
                                String dataId3 = renderItem.getDataId();
                                CouponIndustry couponIndustry2 = searchCommodityCouponIndustryViewHolder2.I;
                                if (couponIndustry2 != null) {
                                    dataId2 = couponIndustry2.getDataId();
                                } else {
                                    dataId2 = null;
                                }
                                if (Intrinsics.areEqual(dataId3, dataId2)) {
                                    selectItemStatusLIZ = C1187770guC.LIZIZ(searchCommodityCouponIndustryViewHolder2.w).l.LIZ(renderItem);
                                    C1187770guC.LIZIZ(searchCommodityCouponIndustryViewHolder2.w).l.LJIL(renderItem.getDataId(), selectItemStatusLIZ, false);
                                }
                            }
                        }
                    }
                }
            } else {
                selectItemStatusLIZ = null;
            }
            if (((SearchCommodityCouponIndustryViewHolder) aCListenerS39S0200000_26.l1).y) {
                float f = FilterSelectStatusViewModel.l;
                view.getContext();
                FilterSelectStatusViewModel filterSelectStatusViewModelLIZ = C1182640glv.LIZ(((SearchCommodityCouponIndustryViewHolder) aCListenerS39S0200000_26.l1).w);
                if (filterSelectStatusViewModelLIZ != null) {
                    SearchResultParam searchResultParam = new SearchResultParam();
                    SearchAggregateCommodity searchAggregateCommodity2 = (SearchAggregateCommodity) aCListenerS39S0200000_26.l0;
                    searchResultParam.getCommodityResultParam().setTabSearchType("unchecked");
                    searchResultParam.getCommodityResultParam().setIsHidden("0");
                    if (selectItemStatusLIZ != null) {
                        searchResultParam.getCommodityResultParam().setFilterOption(selectItemStatusLIZ.getLogText());
                        searchResultParam.getCommodityResultParam().setFilterOptionId(selectItemStatusLIZ.getDataId());
                        searchResultParam.getCommodityResultParam().setFilterLogInfo(searchAggregateCommodity2.getLogInfo());
                    }
                    CouponIndustry couponIndustry3 = ((SearchCommodityCouponIndustryViewHolder) aCListenerS39S0200000_26.l1).I;
                    if (couponIndustry3 != null) {
                        rebackParams = couponIndustry3.getRebackParams();
                    }
                    searchResultParam.setRebackParams(rebackParams);
                    searchResultParam.setEnterMethod("coupon_banner_search");
                    filterSelectStatusViewModelLIZ.cl1(false, searchResultParam);
                }
            } else {
                float f2 = SelectStatusViewModel.o;
                SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(view.getContext());
                if (selectStatusViewModelLIZ != null) {
                    SearchResultParam searchResultParam2 = new SearchResultParam();
                    SearchAggregateCommodity searchAggregateCommodity3 = (SearchAggregateCommodity) aCListenerS39S0200000_26.l0;
                    searchResultParam2.getCommodityResultParam().setTabSearchType("unchecked");
                    searchResultParam2.getCommodityResultParam().setIsHidden("0");
                    if (selectItemStatusLIZ != null) {
                        searchResultParam2.getCommodityResultParam().setFilterOption(selectItemStatusLIZ.getLogText());
                        searchResultParam2.getCommodityResultParam().setFilterOptionId(selectItemStatusLIZ.getDataId());
                        searchResultParam2.getCommodityResultParam().setFilterLogInfo(searchAggregateCommodity3.getLogInfo());
                    }
                    CouponIndustry couponIndustry4 = ((SearchCommodityCouponIndustryViewHolder) aCListenerS39S0200000_26.l1).I;
                    if (couponIndustry4 != null) {
                        rebackParams = couponIndustry4.getRebackParams();
                    }
                    searchResultParam2.setRebackParams(rebackParams);
                    searchResultParam2.setEnterMethod("coupon_banner_search");
                    selectStatusViewModelLIZ.el1(false, searchResultParam2);
                }
            }
        } else if (((SearchCommodityCouponIndustryViewHolder) aCListenerS39S0200000_26.l1).y) {
            float f3 = FilterSelectStatusViewModel.l;
            view.getContext();
            FilterSelectStatusViewModel filterSelectStatusViewModelLIZ2 = C1182640glv.LIZ(((SearchCommodityCouponIndustryViewHolder) aCListenerS39S0200000_26.l1).w);
            if (filterSelectStatusViewModelLIZ2 != null) {
                SearchResultParam searchResultParam3 = new SearchResultParam();
                SearchAggregateCommodity searchAggregateCommodity4 = (SearchAggregateCommodity) aCListenerS39S0200000_26.l0;
                searchResultParam3.getCommodityResultParam().setTabSearchType("unchecked");
                searchResultParam3.getCommodityResultParam().setIsHidden("0");
                searchResultParam3.getCommodityResultParam().setFilterLogInfo(searchAggregateCommodity4.getLogInfo());
                CouponIndustry couponIndustry5 = ((SearchCommodityCouponIndustryViewHolder) aCListenerS39S0200000_26.l1).I;
                if (couponIndustry5 != null) {
                    rebackParams = couponIndustry5.getRebackParams();
                }
                searchResultParam3.setRebackParams(rebackParams);
                searchResultParam3.setEnterMethod("coupon_banner_search");
                filterSelectStatusViewModelLIZ2.cl1(false, searchResultParam3);
            }
        } else {
            float f4 = SelectStatusViewModel.o;
            SelectStatusViewModel selectStatusViewModelLIZ2 = C0ZJ7.LIZ(view.getContext());
            if (selectStatusViewModelLIZ2 != null) {
                SearchResultParam searchResultParam4 = new SearchResultParam();
                SearchAggregateCommodity searchAggregateCommodity5 = (SearchAggregateCommodity) aCListenerS39S0200000_26.l0;
                searchResultParam4.getCommodityResultParam().setTabSearchType("unchecked");
                searchResultParam4.getCommodityResultParam().setIsHidden("0");
                searchResultParam4.getCommodityResultParam().setFilterLogInfo(searchAggregateCommodity5.getLogInfo());
                CouponIndustry couponIndustry6 = ((SearchCommodityCouponIndustryViewHolder) aCListenerS39S0200000_26.l1).I;
                if (couponIndustry6 != null) {
                    rebackParams = couponIndustry6.getRebackParams();
                }
                searchResultParam4.setRebackParams(rebackParams);
                searchResultParam4.setEnterMethod("coupon_banner_search");
                selectStatusViewModelLIZ2.el1(false, searchResultParam4);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS39S0200000_26.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.SearchCommodityCouponIndustryViewHolder$bind$1", "com_ss_android_ugc_aweme_discover_commodity_holder_SearchCommodityCouponIndustryViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS39S0200000_26(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
