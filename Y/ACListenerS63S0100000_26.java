package Y;

import X.AbstractC1186690gsS;
import X.AbstractC1190110gxy;
import X.AbstractC1549270qJG;
import X.C08RM;
import X.C0G0D;
import X.C0KOO;
import X.C0L0L;
import X.C0XNL;
import X.C0YWQ;
import X.C0Z9X;
import X.C0ZHL;
import X.C0ZKB;
import X.C0ZKC;
import X.C1044620dBJ;
import X.C1163530gH6;
import X.C1166180gLN;
import X.C1166630gM6;
import X.C1167420gNN;
import X.C1168140gOX;
import X.C1171560gU3;
import X.C1175930gb6;
import X.C1176650gcG;
import X.C1178010geS;
import X.C1179550ggw;
import X.C1180980gjF;
import X.C1181120gjT;
import X.C1184560gp1;
import X.C1187100gt7;
import X.C1187590gtu;
import X.C1187600gtv;
import X.C1187710gu6;
import X.C1187770guC;
import X.C1189180gwT;
import X.C1189990gxm;
import X.C1190120gxz;
import X.C1190370gyO;
import X.C1193370h3E;
import X.C1196190h7m;
import X.C1197400h9j;
import X.C1197420h9l;
import X.C1200530hEm;
import X.C1201420hGD;
import X.C1201490hGK;
import X.C1201600hGV;
import X.C1201820hGr;
import X.C1202100hHJ;
import X.C1202460hHt;
import X.C1202560hI3;
import X.C1202650hIC;
import X.C1202670hIE;
import X.C1203040hIp;
import X.C1203050hIq;
import X.C1203130hIy;
import X.C1203170hJ2;
import X.C1203550hJe;
import X.C1203740hJx;
import X.C1203850hK8;
import X.C1205380hMb;
import X.C1207800hQV;
import X.C1210460hUn;
import X.C1215740hdJ;
import X.C1216740hev;
import X.C1217830hgg;
import X.C1219000hiZ;
import X.C1219020hib;
import X.C1219190his;
import X.C1225570htA;
import X.C1225700htN;
import X.C1226210huC;
import X.C1226270huI;
import X.C1229530hzY;
import X.C1230400i0x;
import X.C1230410i0y;
import X.C1230420i0z;
import X.C1230450i12;
import X.C1230680i1P;
import X.C1230700i1R;
import X.C1281390jLC;
import X.C1344930kzg;
import X.C1351240l9r;
import X.C1543260q9Z;
import X.C1543300q9d;
import X.C1553800qQZ;
import X.C15LT;
import X.C15LU;
import X.C1972707hK;
import X.C1B63;
import X.C1HLD;
import X.C1HLE;
import X.C1IUN;
import X.C20545915La;
import X.C2230491CBo;
import X.C2230501CBp;
import X.C2401111IsM;
import X.C439001gX;
import X.C8398039t;
import X.C882420Ycn;
import X.C897670Z3i;
import X.C897720Z3n;
import X.C900120ZCt;
import X.InterfaceC1186810gse;
import X.InterfaceC1188230guw;
import X.InterfaceC1189960gxj;
import X.InterfaceC1201440hGF;
import X.InterfaceC1202820hIT;
import X.InterfaceC1203140hIz;
import X.InterfaceC1215650hdA;
import X.InterfaceC1219010hia;
import X.InterfaceC1219030hic;
import X.InterfaceC1992507kW;
import X.InterfaceC21628319du;
import X.RunnableC1187920guR;
import Y.AUListenerS193S0100000_6;
import Y.AUListenerS211S0100000_26;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.ChangeBounds;
import androidx.transition.Fade;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.android.rifle.views.popup.OperationButton;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.ComposerType;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchMixCreationUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchMixHotSpotFusionBottomBar;
import com.ss.android.ugc.aweme.discover.model.PopWindowViewModel;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment;
import com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomBarMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.FloatViewLayout;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.FloatViewVideoPlayer;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.presenter.ClickDescFeedLayerMaskScrollPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.related.adapter.RecycleViewParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.mix2btn.Mix2BtnViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SuperellipseAlienationSearchBarView;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMixPresenter;
import com.ss.android.ugc.aweme.flowfeed.utils.h;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.hotspot.HotSpotQuickChangeView;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.AutoRefreshRecallComponent;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.partshow.widget.AnimationType;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowScrollHelper;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.qrcode.view.ScanFragment;
import com.ss.android.ugc.aweme.qrcode.view.ScanSurfaceView;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiInputHotZoneExperiment;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.creationassistant.CreationAssistantPanel;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.DeepSeekStateManager;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.UserModelConfig;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.input.creationassistant.AiInputCreationAssistantPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputImageModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.navigator.AiNavigatorChatPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiPageStateV2;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.PageSwitchAction;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module.SearchAiOriginalAskBubbleModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.FeedPauseFeedInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.input.HandleSendBtnPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.AiRSViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSItemPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiModuleClickEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiTrendingWordsClickEvent;
import com.ss.android.ugc.aweme.search.common.ECSearchViewModel;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.result.sug.ECSearchSugFragment;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchContentType;
import com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonClickEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageClickEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiTopBarAppGuideEntranceClickEvent;
import com.ss.android.ugc.aweme.search.component.ui.input.panel.v2.ShootExecutorV2;
import com.ss.android.ugc.aweme.search.component.ui.input.plus.AiInputPlusPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagExitUtil;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView;
import com.ss.android.ugc.aweme.search.filter.component.PoiFilterBoardView;
import com.ss.android.ugc.aweme.search.filter.component.board.BaseBoardTextView;
import com.ss.android.ugc.aweme.search.filter.component.panel.FilterDropdownPanel;
import com.ss.android.ugc.aweme.search.helper.SearchColdBootHelper;
import com.ss.android.ugc.aweme.search.icon.DynamicImageSetting;
import com.ss.android.ugc.aweme.search.mob.CitySelectPanelShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.ClickSearchFilterMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.LinkingWordMobEvent;
import com.ss.android.ugc.aweme.search.mob.ReturnToTopClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchFilterClearClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.goldcoin.CoinTaskBoardClickEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.vision.PhotoSearchContainerFragment;
import com.ss.android.ugc.aweme.search.vision.ScanPageParams;
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.ResultPanelStatus;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment;
import com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchCloseEvent;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchContainerV1Fragment;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import com.ss.android.ugc.aweme.search.visualsearch.mob.MaskLayerClickEvent;
import com.ss.android.ugc.aweme.search.visualsearch.model.DeconstructEntity;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.aweme.service.lite.ISearchGoldService;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.trends.ui.TrendsDetailFragment;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel;
import com.ss.android.ugc.aweme.util.FeedVideoSnapshotUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.videoshop.utils.GlobalHandler;
import defpackage.SearchComponent;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class ACListenerS63S0100000_26 implements View.OnClickListener {
    public final int $t;
    public Object l0;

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
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onClick$37(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onClick$38(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onClick$39(this, view);
                break;
            case 40:
                onClick$40(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onClick$41(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onClick$42(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onClick$43(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onClick$44(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onClick$45(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onClick$46(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onClick$47(this, view);
                break;
            case 48:
                onClick$48(this, view);
                break;
            case 49:
                onClick$49(this, view);
                break;
            case 50:
                onClick$50(this, view);
                break;
            case 51:
                onClick$51(this, view);
                break;
            case 52:
                onClick$52(this, view);
                break;
            case 53:
                onClick$53(this, view);
                break;
            case 54:
                onClick$54(this, view);
                break;
            case 55:
                onClick$55(this, view);
                break;
            case 56:
                onClick$56(this, view);
                break;
            case 57:
                onClick$57(this, view);
                break;
            case 58:
                onClick$58(this, view);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onClick$59(this, view);
                break;
            case 60:
                onClick$60(this, view);
                break;
            case 61:
                onClick$61(this, view);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onClick$62(this, view);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onClick$63(this, view);
                break;
            case 64:
                onClick$64(this, view);
                break;
            case 65:
                onClick$65(this, view);
                break;
            case 66:
                onClick$66(this, view);
                break;
            case 67:
                onClick$67(this, view);
                break;
            case 68:
                onClick$68(this, view);
                break;
            case 69:
                onClick$69(this, view);
                break;
            case 70:
                onClick$70(this, view);
                break;
            case 71:
                onClick$71(this, view);
                break;
            case 72:
                onClick$72(this, view);
                break;
            case 73:
                onClick$73(this, view);
                break;
            case 74:
                onClick$74(this, view);
                break;
            case 75:
                onClick$75(this, view);
                break;
            case 76:
                onClick$76(this, view);
                break;
            case 77:
                onClick$77(this, view);
                break;
        }
    }

    public ACListenerS63S0100000_26(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$10(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        Runnable runnable = (Runnable) aCListenerS63S0100000_26.l0;
        C1181120gjT.LIZLLL("SearchLog", "mBtnClear container click.");
        runnable.run();
    }

    public static final void onClick$11(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        Runnable runnable = (Runnable) aCListenerS63S0100000_26.l0;
        C1181120gjT.LIZLLL("SearchLog", "mBtnClear click.");
        runnable.run();
    }

    public static final void onClick$9(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ((BaseDiscoveryAndSearchFragment) aCListenerS63S0100000_26.l0).WV(false);
    }

    public static final void onClick$0(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$0(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$1(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$1(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$12(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$8(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$13(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$9(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$14(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$10(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$15(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$11(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$16(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$12(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$17(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$13(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$18(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$14(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$19(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$15(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$2(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$2(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$20(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$16(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$21(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$17(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$22(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$18(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$23(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$19(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$24(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$20(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$25(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$21(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$26(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$22(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$27(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$23(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$28(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$24(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$29(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$25(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$30(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$26(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$31(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$27(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$32(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$28(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$33(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$29(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$34(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$30(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$35(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$31(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$36(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$32(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$37(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$33(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$38(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$34(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$39(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$35(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$4(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$3(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$40(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$36(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$41(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$37(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$42(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$38(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$43(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$39(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$44(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$40(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$45(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$41(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$46(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$42(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$47(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$43(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$48(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$44(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$49(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$45(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$5(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$4(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$50(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$46(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$51(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$47(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$52(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$48(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$53(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$49(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$54(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$50(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$55(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$51(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$56(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$52(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$57(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$53(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$58(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$54(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$59(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$55(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$6(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$5(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$60(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$56(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$56(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$61(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$57(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$57(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$62(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$58(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$58(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$63(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$59(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$59(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$64(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$60(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$60(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$65(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$61(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$61(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$66(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$62(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$62(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$67(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$63(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$63(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$68(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$64(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$64(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$69(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$65(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$65(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$7(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$6(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$70(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$66(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$66(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$71(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$67(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$67(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$72(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$68(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$68(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$73(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$69(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$69(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$74(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$70(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$70(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$75(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$71(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$71(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$76(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$72(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$72(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$77(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$73(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$73(aCListenerS63S0100000_26, view);
        }
    }

    public static final void onClick$8(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS63S0100000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS63S0100000_26.class.getName());
            LIZ$7(aCListenerS63S0100000_26, view);
        }
    }

    public static void LIZ$4(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        ((C1193370h3E) aCListenerS63S0100000_26.l0).LIZ.scrollToTop();
        C0ZKC c0zkc = ((C1193370h3E) aCListenerS63S0100000_26.l0).LIZIZ;
        c0zkc.getClass();
        ReturnToTopClickMobEvent returnToTopClickMobEvent = new ReturnToTopClickMobEvent();
        c0zkc.LIZ(returnToTopClickMobEvent);
        returnToTopClickMobEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.h.SearchBackToTopHelper$2", "com_ss_android_ugc_aweme_discover_commodity_helper_SearchBackToTopHelper$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        ((C1196190h7m) aCListenerS63S0100000_26.l0).LIZ.scrollToTop();
        C0ZKB c0zkb = ((C1196190h7m) aCListenerS63S0100000_26.l0).LIZIZ;
        c0zkb.getClass();
        ReturnToTopClickMobEvent returnToTopClickMobEvent = new ReturnToTopClickMobEvent();
        c0zkb.LIZ(returnToTopClickMobEvent);
        returnToTopClickMobEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.h.ECSearchBackToTopHelper$3", "com_ss_android_ugc_aweme_discover_commodity_helper_ECSearchBackToTopHelper$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$70(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        Boolean boolValueOf;
        TrendsDetailFragment trendsDetailFragment = (TrendsDetailFragment) aCListenerS63S0100000_26.l0;
        DmtStatusView dmtStatusView = trendsDetailFragment.f13651m;
        String simpleName = null;
        if (dmtStatusView != null) {
            boolValueOf = Boolean.valueOf(dmtStatusView.showOnRefresh(false));
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf)) {
            TrendsDetailViewModel trendsDetailViewModel = trendsDetailFragment.j;
            if (trendsDetailViewModel != null) {
                trendsDetailViewModel.bl1(trendsDetailFragment.e);
            }
            trendsDetailFragment.wV();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.ui.TrendsDetailFragment$initView$errorStatus$1$1", "com_ss_android_ugc_aweme_trends_ui_TrendsDetailFragment$initView$errorStatus$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$72(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        InterfaceC1219010hia interfaceC1219010hia = ((C2230501CBp) aCListenerS63S0100000_26.l0).LJIIIIZZ;
        if (interfaceC1219010hia != null) {
            ((C1219000hiZ) interfaceC1219010hia).LIZ.LIZJ().execCommand(2007);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.vi.plu.fea.pos4.PosterLayout$1", "com_minigame_merge_miniapp_video_plugin_feature_poster_PosterLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        PopupWindow popupWindowLIZ;
        boolean z;
        C1216740hev c1216740hev = ((C1543260q9Z) aCListenerS63S0100000_26.l0).p;
        if (c1216740hev != null) {
            List<Integer> list = c1216740hev.LJ;
            if (list != null && !((ArrayList) list).isEmpty()) {
                if (((ArrayList) c1216740hev.LJ).contains(Integer.valueOf(OperationButton.refresh.id))) {
                    C1543300q9d.LIZJ(c1216740hev.LIZIZ, 8);
                    z = false;
                } else {
                    C1543300q9d.LIZJ(c1216740hev.LIZIZ, 0);
                    z = true;
                }
                if (((ArrayList) c1216740hev.LJ).contains(Integer.valueOf(OperationButton.copylink.id))) {
                    c1216740hev.LIZJ.setVisibility(8);
                } else {
                    c1216740hev.LIZJ.setVisibility(0);
                    z = true;
                }
                if (((ArrayList) c1216740hev.LJ).contains(Integer.valueOf(OperationButton.openwithbrowser.id))) {
                    c1216740hev.LIZLLL.setVisibility(8);
                    if (z) {
                    }
                } else {
                    c1216740hev.LIZLLL.setVisibility(0);
                }
            } else {
                c1216740hev.LIZIZ.setVisibility(0);
                c1216740hev.LIZJ.setVisibility(0);
                c1216740hev.LIZLLL.setVisibility(0);
            }
            C1543260q9Z c1543260q9Z = (C1543260q9Z) aCListenerS63S0100000_26.l0;
            C1216740hev c1216740hev2 = c1543260q9Z.p;
            if (c1216740hev2 != null && (popupWindowLIZ = c1216740hev2.LIZ(c1543260q9Z.q)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindowLIZ, view, 0, -12);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.con.RifleCommonRootContainer$initNavBar$$inlined$apply$lambda$3", "com_bytedance_ies_android_rifle_container_RifleCommonRootContainer$initNavBar$$inlined$apply$lambda$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        ((ClickDescFeedLayerMaskScrollPresenter) aCListenerS63S0100000_26.l0).LJJJI("click_close");
        ClickDescFeedLayerMaskScrollPresenter clickDescFeedLayerMaskScrollPresenter = (ClickDescFeedLayerMaskScrollPresenter) aCListenerS63S0100000_26.l0;
        clickDescFeedLayerMaskScrollPresenter.f9947J = true;
        FloatViewLayout floatViewLayout = clickDescFeedLayerMaskScrollPresenter.K;
        if (floatViewLayout != null) {
            floatViewLayout.setVisibility(8);
        }
        C1230400i0x c1230400i0x = ((ClickDescFeedLayerMaskScrollPresenter) aCListenerS63S0100000_26.l0).f3093m;
        if (c1230400i0x != null && (qLiveData2 = c1230400i0x.d) != null) {
            qLiveData2.postValue(Boolean.TRUE);
        }
        C1230400i0x c1230400i0x2 = ((ClickDescFeedLayerMaskScrollPresenter) aCListenerS63S0100000_26.l0).f3093m;
        if (c1230400i0x2 != null && (qLiveData = c1230400i0x2.e) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
        FloatViewVideoPlayer floatViewVideoPlayer = ((ClickDescFeedLayerMaskScrollPresenter) aCListenerS63S0100000_26.l0).r;
        if (floatViewVideoPlayer != null && Intrinsics.areEqual(floatViewVideoPlayer.LJII, C1230700i1R.LIZ)) {
            floatViewVideoPlayer.LJII = C1230680i1P.LIZ;
            ISimPlayer iSimPlayer = floatViewVideoPlayer.LJFF;
            if (iSimPlayer != null) {
                iSimPlayer.pause();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.des6.q.pre.ClickDescFeedLayerMaskScrollPresenter$initFloatView$2", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_desclayermaskv2_quick_presenter_ClickDescFeedLayerMaskScrollPresenter$initFloatView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        AwemeRawAd awemeRawAdLIZIZ;
        C1225700htN c1225700htN = (C1225700htN) aCListenerS63S0100000_26.l0;
        String simpleName = null;
        SearchLongBarBaseView.LJIIIIZZ(c1225700htN, c1225700htN.getTopSearchKeyword(), null, null, ((C1225700htN) aCListenerS63S0100000_26.l0).getSearchParams(), 6);
        C1553800qQZ c1553800qQZ = C1553800qQZ.LIZ;
        Aweme currentAweme = ((C1225700htN) aCListenerS63S0100000_26.l0).getCurrentAweme();
        if (currentAweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentAweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        c1553800qQZ.onAdEvent(awemeRawAdLIZIZ, "realtime_click", "button_region");
        ((C1225700htN) aCListenerS63S0100000_26.l0).LJIIZILJ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.sea.lon9.top37.TopSearchSuperellipseBarView$initAction$1", "com_ss_android_ugc_aweme_feed_plato_business_search_longbar_topsearch_TopSearchSuperellipseBarView$initAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        C1225700htN c1225700htN = (C1225700htN) aCListenerS63S0100000_26.l0;
        AwemeRawAd awemeRawAdLIZIZ = null;
        SearchLongBarBaseView.LJIIIIZZ(c1225700htN, null, c1225700htN.getTopSearchKeyword(), null, ((C1225700htN) aCListenerS63S0100000_26.l0).getSearchParams(), 5);
        C1553800qQZ c1553800qQZ = C1553800qQZ.LIZ;
        Aweme currentAweme = ((C1225700htN) aCListenerS63S0100000_26.l0).getCurrentAweme();
        String simpleName = null;
        if (currentAweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentAweme);
        }
        c1553800qQZ.onAdEvent(awemeRawAdLIZIZ, "realtime_click", "non_button_region");
        ((C1225700htN) aCListenerS63S0100000_26.l0).LJIIZILJ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.sea.lon9.top37.TopSearchSuperellipseBarView$initAction$2", "com_ss_android_ugc_aweme_feed_plato_business_search_longbar_topsearch_TopSearchSuperellipseBarView$initAction$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        C1225700htN c1225700htN = (C1225700htN) aCListenerS63S0100000_26.l0;
        AwemeRawAd awemeRawAdLIZIZ = null;
        SearchLongBarBaseView.LJIIIIZZ(c1225700htN, null, c1225700htN.getTopSearchKeyword(), null, ((C1225700htN) aCListenerS63S0100000_26.l0).getSearchParams(), 5);
        C1553800qQZ c1553800qQZ = C1553800qQZ.LIZ;
        Aweme currentAweme = ((C1225700htN) aCListenerS63S0100000_26.l0).getCurrentAweme();
        String simpleName = null;
        if (currentAweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentAweme);
        }
        c1553800qQZ.onAdEvent(awemeRawAdLIZIZ, "realtime_click", "non_button_region");
        ((C1225700htN) aCListenerS63S0100000_26.l0).LJIIZILJ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.sea.lon9.top37.TopSearchSuperellipseBarView$initAction$4", "com_ss_android_ugc_aweme_feed_plato_business_search_longbar_topsearch_TopSearchSuperellipseBarView$initAction$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String strZk1;
        String strZk12;
        C1225570htA value;
        String str;
        String str2;
        SuperellipseAlienationSearchBarView superellipseAlienationSearchBarView = (SuperellipseAlienationSearchBarView) aCListenerS63S0100000_26.l0;
        SearchLongBarViewModel viewModel = superellipseAlienationSearchBarView.getViewModel();
        String simpleName = null;
        if (viewModel != null) {
            strZk1 = viewModel.Zk1();
        } else {
            strZk1 = null;
        }
        String str3 = null;
        SearchLongBarBaseView.LJIIIIZZ(superellipseAlienationSearchBarView, strZk1, null, null, ((SuperellipseAlienationSearchBarView) aCListenerS63S0100000_26.l0).getSearchParams(), 6);
        SearchLongBarViewModel viewModel2 = ((SuperellipseAlienationSearchBarView) aCListenerS63S0100000_26.l0).getViewModel();
        if (viewModel2 != null && (strZk12 = viewModel2.Zk1()) != null) {
            SearchLongBarViewModel viewModel3 = ((SuperellipseAlienationSearchBarView) aCListenerS63S0100000_26.l0).getViewModel();
            if (viewModel3 != null) {
                value = viewModel3.c.getValue();
            } else {
                value = null;
            }
            SuperellipseAlienationSearchBarView superellipseAlienationSearchBarView2 = (SuperellipseAlienationSearchBarView) aCListenerS63S0100000_26.l0;
            if (value != null) {
                str3 = value.LIZLLL;
                str = value.LJ;
                str2 = value.LJFF;
            } else {
                str = null;
                str2 = null;
            }
            superellipseAlienationSearchBarView2.getClass();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", superellipseAlienationSearchBarView2.LIZJ(str3, strZk12, str, str2), "com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView", "com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView", "trendingWordsClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.sea.lon9.v.SuperellipseAlienationSearchBarView$initAction$2", "com_ss_android_ugc_aweme_feed_plato_business_search_longbar_view_SuperellipseAlienationSearchBarView$initAction$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        String str;
        NextLiveData<String> nextLiveData;
        aCListenerS63S0100000_26.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            FeedBottomMixPresenter feedBottomMixPresenter = (FeedBottomMixPresenter) aCListenerS63S0100000_26.l0;
            int i = feedBottomMixPresenter.z;
            if (i != 0) {
                if (i != 1) {
                    str = "";
                } else {
                    str = "click_last_video";
                }
            } else {
                str = "click_next_video";
            }
            feedBottomMixPresenter.LJJLIIJ(str);
            if (FeedBottomBarMobHelper.INSTANCE.shouldFixBottomBarMob(((FeedBottomMixPresenter) aCListenerS63S0100000_26.l0).LJJJJLI())) {
                FeedBottomMixPresenter feedBottomMixPresenter2 = (FeedBottomMixPresenter) aCListenerS63S0100000_26.l0;
                feedBottomMixPresenter2.getClass();
                Task.call(new ACallableS413S0100000_26(feedBottomMixPresenter2, 9), MobClickHelper.getExecutorService());
            }
            Mix2BtnViewModel mix2BtnViewModel = (Mix2BtnViewModel) ((FeedBottomMixPresenter) aCListenerS63S0100000_26.l0).A.getValue();
            if (mix2BtnViewModel != null && (nextLiveData = mix2BtnViewModel.c) != null) {
                nextLiveData.postValue(str);
            }
            ((FeedBottomMixPresenter) aCListenerS63S0100000_26.l0).LJJLIIIJLLLLLLLZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedBottomMixPresenter$onSyncBind$2", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedBottomMixPresenter$onSyncBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        String str;
        NextLiveData<String> nextLiveData;
        aCListenerS63S0100000_26.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            FeedBottomMixPresenter feedBottomMixPresenter = (FeedBottomMixPresenter) aCListenerS63S0100000_26.l0;
            int i = feedBottomMixPresenter.z;
            if (i != 0) {
                if (i != 1) {
                    str = "";
                } else {
                    str = "click_last_video";
                }
            } else {
                str = "click_next_video";
            }
            Mix2BtnViewModel mix2BtnViewModel = (Mix2BtnViewModel) feedBottomMixPresenter.A.getValue();
            if (mix2BtnViewModel != null && (nextLiveData = mix2BtnViewModel.d) != null) {
                nextLiveData.postValue(str);
            }
            ((FeedBottomMixPresenter) aCListenerS63S0100000_26.l0).LJJLIIJ(str);
            if (FeedBottomBarMobHelper.INSTANCE.shouldFixBottomBarMob(((FeedBottomMixPresenter) aCListenerS63S0100000_26.l0).LJJJJLI())) {
                FeedBottomMixPresenter feedBottomMixPresenter2 = (FeedBottomMixPresenter) aCListenerS63S0100000_26.l0;
                feedBottomMixPresenter2.getClass();
                Task.call(new ACallableS413S0100000_26(feedBottomMixPresenter2, 9), MobClickHelper.getExecutorService());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedBottomMixPresenter$showLatestEpisodeStyle$2", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedBottomMixPresenter$showLatestEpisodeStyle$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        aCListenerS63S0100000_26.getClass();
        C1226270huI c1226270huI = C1226270huI.LIZIZ;
        c1226270huI.LIZJ();
        Bundle bundle = new Bundle();
        bundle.putString("login_title", "登录后，体验完整功能");
        bundle.putString("loginDesc", "登录后，体验完整功能");
        Context context = ((C1226210huC) aCListenerS63S0100000_26.l0).a.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        AccountProxyService.showLogin(context, "upleft_login_guide", "click_button", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0huF
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                ALog.i("LoginEntrance", "onResultOK");
                GlobalHandler.getMainHandler().postDelayed(new Runnable() { // from class: X.0huH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC829820Wa9 homeSideBarAbility;
                        if (C1226270huI.LIZIZ.LJ() && (homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility()) != null) {
                            homeSideBarAbility.LJJJJLI("upleft_login_guide", false);
                        }
                    }
                }, 200L);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle2) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
            }
        });
        if (c1226270huI.LIZ()) {
            Handler mainHandler = GlobalHandler.getMainHandler();
            final C1226210huC c1226210huC = (C1226210huC) aCListenerS63S0100000_26.l0;
            mainHandler.postDelayed(new Runnable() { // from class: X.0huE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewLJIILIIL = c1226210huC.LJIILIIL();
                    if (viewLJIILIIL != null) {
                        viewLJIILIIL.setVisibility(4);
                    }
                    C1226210huC c1226210huC2 = c1226210huC;
                    c1226210huC2.getClass();
                    InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
                    if (topCornerAbility != null) {
                        topCornerAbility.GE(c1226210huC2.LJI());
                    }
                }
            }, 100L);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.cta.ent.LoginEntrance$onEntranceCreated$1", "com_ss_android_ugc_aweme_homepage_cta_entrance_LoginEntrance$onEntranceCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        aCListenerS63S0100000_26.getClass();
        if (System.currentTimeMillis() - ((HotSpotQuickChangeView) aCListenerS63S0100000_26.l0).getLastTime() >= 1000) {
            ((HotSpotQuickChangeView) aCListenerS63S0100000_26.l0).setLastTime(System.currentTimeMillis());
            InterfaceC1215650hdA mQuickChangeViewClickListener = ((HotSpotQuickChangeView) aCListenerS63S0100000_26.l0).getMQuickChangeViewClickListener();
            if (mQuickChangeViewClickListener != null) {
                mQuickChangeViewClickListener.onClick();
            }
            if (ViewUtils.LJI(((HotSpotQuickChangeView) aCListenerS63S0100000_26.l0).a)) {
                ((HotSpotQuickChangeView) aCListenerS63S0100000_26.l0).getMKeva().storeBoolean("quick_change_view_clicked", true);
                final HotSpotQuickChangeView hotSpotQuickChangeView = (HotSpotQuickChangeView) aCListenerS63S0100000_26.l0;
                ViewParent parent = hotSpotQuickChangeView.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                TransitionSet transitionSet = new TransitionSet();
                transitionSet.addTransition(new ChangeBounds());
                transitionSet.addTransition(new Fade(2));
                transitionSet.addListener((Transition.TransitionListener) new TransitionListenerAdapter() { // from class: X.0hd9
                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    public final void onTransitionEnd(Transition transition) {
                        Intrinsics.checkNotNullParameter(transition, "transition");
                        super.onTransitionEnd(transition);
                        int iDp2px = UnitUtils.dp2px(4.0d);
                        int i = -iDp2px;
                        UIUtils.expandClickRegion(hotSpotQuickChangeView, i, i, iDp2px, iDp2px);
                    }
                });
                TransitionManager.beginDelayedTransition((ViewGroup) parent, transitionSet);
                ViewExtKt.setMarginStart(hotSpotQuickChangeView.b, UnitUtils.dp2px(0.0d));
                ViewExtKt.LIZJ(UnitUtils.dp2px(0.0d), hotSpotQuickChangeView.b);
                ImageView imageView = hotSpotQuickChangeView.b;
                if (imageView != null) {
                    imageView.requestLayout();
                }
                ImageView imageView2 = hotSpotQuickChangeView.b;
                if (imageView2 != null) {
                    imageView2.invalidate();
                }
                ViewUtils.LJIILIIL(hotSpotQuickChangeView.a, 8);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.HotSpotQuickChangeView$1", "com_ss_android_ugc_aweme_hotspot_HotSpotQuickChangeView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        BulletContainerView bulletContainerViewLJI = ((AbstractC1549270qJG) aCListenerS63S0100000_26.l0).LJI();
        if (bulletContainerViewLJI != null) {
            bulletContainerViewLJI.reLoadUri();
        } else {
            SSWebView sSWebView = ((AbstractC1549270qJG) aCListenerS63S0100000_26.l0).k;
            if (sSWebView != null) {
                sSWebView.reload();
            }
        }
        DmtStatusView dmtStatusView = ((AbstractC1549270qJG) aCListenerS63S0100000_26.l0).w;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.mod.ba.BaseCommonBizRootContainer$initErrorView$errorStatus$1", "com_ss_android_ugc_aweme_bullet_module_base_BaseCommonBizRootContainer$initErrorView$errorStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$20(Y.ACListenerS63S0100000_26 r8, android.view.View r9) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS63S0100000_26.LIZ$20(Y.ACListenerS63S0100000_26, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$21(Y.ACListenerS63S0100000_26 r8, android.view.View r9) {
        /*
            java.lang.Object r0 = r8.l0
            X.0htw r0 = (X.C1226050htw) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.f
            r7 = 0
            if (r0 == 0) goto L81
            com.ss.ugc.aweme.ImMsgPost r0 = r0.imMsgPost
            if (r0 == 0) goto L6a
            int r0 = r0.actionType
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            if (r3 == 0) goto L6b
            int r1 = r3.intValue()
            r0 = 1
            if (r1 != r0) goto L6b
            java.lang.Object r1 = r8.l0
            X.0htw r1 = (X.C1226050htw) r1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.f
            if (r0 == 0) goto L68
            com.ss.ugc.aweme.ImMsgPost r0 = r0.imMsgPost
            if (r0 == 0) goto L68
            java.lang.String r2 = r0.schema
            if (r2 == 0) goto L68
            java.lang.String r3 = "$ENTER_FROM"
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r1.videoItemParams
            if (r0 == 0) goto L38
            java.lang.String r4 = r0.getEventType()
            if (r4 != 0) goto L3a
        L38:
            java.lang.String r4 = "default"
        L3a:
            r5 = 0
            r6 = 4
            java.lang.String r2 = kotlin.text.StringsKt.replace$default(r2, r3, r4, r5, r6, r7)
            if (r2 == 0) goto L68
            java.lang.String r3 = "$ENTER_METHOD"
            java.lang.String r4 = "group_message_publish"
            r5 = 0
            r6 = 4
            java.lang.String r1 = kotlin.text.StringsKt.replace$default(r2, r3, r4, r5, r6, r7)
        L4c:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L5d
            android.content.Context r0 = r9.getContext()
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r0, r1)
            r0.open()
        L5d:
            java.lang.Object r2 = r8.l0
            X.0htw r2 = (X.C1226050htw) r2
            r1 = 0
            java.lang.String r0 = "im_message_publish_play_interaction_click"
            r2.T(r0, r1)
            goto L81
        L68:
            r1 = r7
            goto L4c
        L6a:
            r3 = r7
        L6b:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_MSG_PUBLISH
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "click feed group entrance, unsupport action type: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r0)
            goto L5d
        L81:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lcd
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lcd
            if (r0 == 0) goto Ld9
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lcd
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lcd
            if (r0 == 0) goto Ld9
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lcd
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lcd
            r2.<init>()     // Catch: java.lang.Exception -> Lcd
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lcd
            r2.append(r0)     // Catch: java.lang.Exception -> Lcd
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lcd
            java.lang.String r0 = r8.toString()     // Catch: java.lang.Exception -> Lcd
            r2.append(r0)     // Catch: java.lang.Exception -> Lcd
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lcd
            if (r9 == 0) goto Lba
            java.lang.Class r0 = r9.getClass()     // Catch: java.lang.Exception -> Lcd
            java.lang.String r7 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lcd
        Lba:
            r2.append(r7)     // Catch: java.lang.Exception -> Lcd
            r2.append(r1)     // Catch: java.lang.Exception -> Lcd
            r2.append(r3)     // Catch: java.lang.Exception -> Lcd
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lcd
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lcd
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lcd
            return
        Lcd:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.f.gr.pre.FeedEnterGroupEntrancePresenter$initClickListener$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_im_feed_group_presenter_FeedEnterGroupEntrancePresenter$initClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Ld9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS63S0100000_26.LIZ$21(Y.ACListenerS63S0100000_26, android.view.View):void");
    }

    public static void LIZ$23(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        AnimationType animationTypeLJFF;
        C1163530gH6 c1163530gH6;
        View.OnClickListener onClickListener;
        C1178010geS searchPartShowGestureHandleManager;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        SearchPartShowLayout searchPartShowLayout = ((C1176650gcG) aCListenerS63S0100000_26.l0).c;
        String simpleName = null;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager.LIZLLL) != null) {
            animationTypeLJFF = searchPartShowScrollHelper.LJFF();
        } else {
            animationTypeLJFF = null;
        }
        if (animationTypeLJFF != AnimationType.ANIMATION_PAGE_ENTER && (c1163530gH6 = ((C1176650gcG) aCListenerS63S0100000_26.l0).e) != null && (onClickListener = c1163530gH6.a) != null) {
            onClickListener.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.par11.h.del.SearchPartShowHeaderTwoDelegate$onCreate$2$1", "com_ss_android_ugc_aweme_partshow_helper_delegate_SearchPartShowHeaderTwoDelegate$onCreate$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        AnimationType animationTypeLJFF;
        C1163530gH6 c1163530gH6;
        View.OnClickListener onClickListener;
        C1178010geS searchPartShowGestureHandleManager;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        SearchPartShowLayout searchPartShowLayout = ((C1176650gcG) aCListenerS63S0100000_26.l0).c;
        String simpleName = null;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager.LIZLLL) != null) {
            animationTypeLJFF = searchPartShowScrollHelper.LJFF();
        } else {
            animationTypeLJFF = null;
        }
        if (animationTypeLJFF != AnimationType.ANIMATION_PAGE_ENTER && (c1163530gH6 = ((C1176650gcG) aCListenerS63S0100000_26.l0).e) != null && (onClickListener = c1163530gH6.b) != null) {
            onClickListener.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.par11.h.del.SearchPartShowHeaderTwoDelegate$onCreate$3", "com_ss_android_ugc_aweme_partshow_helper_delegate_SearchPartShowHeaderTwoDelegate$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        IQRCodeScanner iQRCodeScanner;
        C1HLD c1hld = (C1HLD) aCListenerS63S0100000_26.l0;
        String simpleName = null;
        if (c1hld.g) {
            c1hld.uV();
        } else {
            ScanSurfaceView scanSurfaceView = c1hld.s;
            if (scanSurfaceView != null && (iQRCodeScanner = scanSurfaceView.b) != null) {
                iQRCodeScanner.openLight();
            }
            c1hld.g = true;
            DmtTextView dmtTextView = c1hld.f4977t;
            if (dmtTextView != null) {
                dmtTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, c1hld.getResources().getDrawable(R.drawable.__res_0x7f0828cf), (Drawable) null, (Drawable) null);
            }
            DmtTextView dmtTextView2 = c1hld.f4977t;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(R.string.__res_0x7f115090);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.eco.ScanCommodityVesselFragment$initAction$1", "com_ss_android_ugc_aweme_qrcode_ecom_ScanCommodityVesselFragment$initAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        IQRCodeScanner iQRCodeScanner;
        C1HLE c1hle = (C1HLE) aCListenerS63S0100000_26.l0;
        String simpleName = null;
        if (c1hle.g) {
            c1hle.uV();
        } else {
            ScanSurfaceView scanSurfaceView = c1hle.s;
            if (scanSurfaceView != null && (iQRCodeScanner = scanSurfaceView.b) != null) {
                iQRCodeScanner.openLight();
            }
            c1hle.g = true;
            DmtTextView dmtTextView = c1hle.f4979t;
            if (dmtTextView != null) {
                dmtTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, c1hle.getResources().getDrawable(R.drawable.__res_0x7f0828cf), (Drawable) null, (Drawable) null);
            }
            DmtTextView dmtTextView2 = c1hle.f4979t;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(R.string.__res_0x7f115090);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.eco.ScanCommodityVesselNewFragment$initAction$1", "com_ss_android_ugc_aweme_qrcode_ecom_ScanCommodityVesselNewFragment$initAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        IQRCodeScanner iQRCodeScanner;
        ScanFragment scanFragment = (ScanFragment) aCListenerS63S0100000_26.l0;
        String simpleName = null;
        if (scanFragment.f) {
            scanFragment.uV();
        } else {
            ScanSurfaceView scanSurfaceView = scanFragment.q;
            if (scanSurfaceView != null && (iQRCodeScanner = scanSurfaceView.b) != null) {
                iQRCodeScanner.openLight();
            }
            scanFragment.f = true;
            DmtTextView dmtTextView = scanFragment.r;
            if (dmtTextView != null) {
                dmtTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, scanFragment.getResources().getDrawable(R.drawable.__res_0x7f0828cf), (Drawable) null, (Drawable) null);
            }
            DmtTextView dmtTextView2 = scanFragment.r;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(R.string.__res_0x7f115090);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.v.ScanFragment$initAction$1", "com_ss_android_ugc_aweme_qrcode_view_ScanFragment$initAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        SearchAIInputEditBar searchAIInputEditBar;
        SearchAIInputEditBar searchAIInputEditBar2;
        String enterFrom;
        String str;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        aCListenerS63S0100000_26.getClass();
        String simpleName = null;
        if (SearchAiInputHotZoneExperiment.LIZ()) {
            SearchAiModuleClickEvent searchAiModuleClickEvent = new SearchAiModuleClickEvent();
            searchAiModuleClickEvent.LJJI("button_type", "click_close");
            SearchAiViewModel viewModel = ((CreationAssistantPanel) aCListenerS63S0100000_26.l0).getViewModel();
            if (viewModel != null && (c1202560hI3 = viewModel.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
                enterFrom = enterMobParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
            searchAiModuleClickEvent.LJJIJIIJI(enterFrom);
            searchAiModuleClickEvent.LJLJL("help_me_write_panel");
            if (((CreationAssistantPanel) aCListenerS63S0100000_26.l0).getViewModel() != null) {
                str = "ai_chat";
            } else {
                str = null;
            }
            searchAiModuleClickEvent.LJLJLJ(str);
            searchAiModuleClickEvent.LJJIIZ(C897670Z3i.LIZIZ("a1128.b91781.c403345", ((CreationAssistantPanel) aCListenerS63S0100000_26.l0).getViewModel()));
            searchAiModuleClickEvent.post();
            ((CreationAssistantPanel) aCListenerS63S0100000_26.l0).LIZ();
        } else {
            SearchAiViewModel viewModel2 = ((CreationAssistantPanel) aCListenerS63S0100000_26.l0).getViewModel();
            if (viewModel2 != null && (searchAIInputEditBar2 = viewModel2.E) != null) {
                searchAIInputEditBar2.LJ();
            }
            SearchAiViewModel viewModel3 = ((CreationAssistantPanel) aCListenerS63S0100000_26.l0).getViewModel();
            if (viewModel3 != null && (searchAIInputEditBar = viewModel3.E) != null) {
                searchAIInputEditBar.LJIILL.clearFocus();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.bottomagent.creationassistant.CreationAssistantPanel$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_bottomagent_creationassistant_CreationAssistantPanel$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String enterFrom;
        String str;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        aCListenerS63S0100000_26.getClass();
        SearchAiModuleClickEvent searchAiModuleClickEvent = new SearchAiModuleClickEvent();
        searchAiModuleClickEvent.LJJI("button_type", "click_close");
        SearchAiViewModel viewModel = ((CreationAssistantPanel) aCListenerS63S0100000_26.l0).getViewModel();
        String simpleName = null;
        if (viewModel != null && (c1202560hI3 = viewModel.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
            enterFrom = enterMobParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        searchAiModuleClickEvent.LJJIJIIJI(enterFrom);
        searchAiModuleClickEvent.LJLJL("help_me_write_panel");
        if (((CreationAssistantPanel) aCListenerS63S0100000_26.l0).getViewModel() != null) {
            str = "ai_chat";
        } else {
            str = null;
        }
        searchAiModuleClickEvent.LJLJLJ(str);
        searchAiModuleClickEvent.LJJIIZ(C897670Z3i.LIZIZ("a1128.b91781.c403345", ((CreationAssistantPanel) aCListenerS63S0100000_26.l0).getViewModel()));
        searchAiModuleClickEvent.post();
        ((CreationAssistantPanel) aCListenerS63S0100000_26.l0).LIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.bottomagent.creationassistant.CreationAssistantPanel$2", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_bottomagent_creationassistant_CreationAssistantPanel$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        aCListenerS63S0100000_26.getClass();
        CoinTaskBoardClickEvent coinTaskBoardClickEvent = new CoinTaskBoardClickEvent();
        coinTaskBoardClickEvent.LJJI("show_position", "sug");
        coinTaskBoardClickEvent.LJJI("finish_task_num", String.valueOf(((C1166630gM6) aCListenerS63S0100000_26.l0).LJIIZILJ() - ((C1166630gM6) aCListenerS63S0100000_26.l0).LJIIIIZZ()));
        coinTaskBoardClickEvent.LJJI("total_task_num", String.valueOf(((C1166630gM6) aCListenerS63S0100000_26.l0).LJIIZILJ()));
        coinTaskBoardClickEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.sug1.SearchSugCoinTipViewHolder$tryShowView$1", "com_ss_android_ugc_aweme_discover_adapter_sug_SearchSugCoinTipViewHolder$tryShowView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String enterFrom;
        String str;
        String currentModel;
        UserModelConfig userModelConfig;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        aCListenerS63S0100000_26.getClass();
        AiInputButtonClickEvent aiInputButtonClickEvent = new AiInputButtonClickEvent();
        SearchAiViewModel searchAiViewModelLIZIZ = ((DeepSeekStateManager) aCListenerS63S0100000_26.l0).LIZIZ();
        String simpleName = null;
        if (searchAiViewModelLIZIZ != null && (c1202560hI3 = searchAiViewModelLIZIZ.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
            enterFrom = enterMobParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        aiInputButtonClickEvent.LJJIJIIJI(enterFrom);
        if (((DeepSeekStateManager) aCListenerS63S0100000_26.l0).LIZIZ() != null) {
            str = "ai_chat";
        } else {
            str = null;
        }
        aiInputButtonClickEvent.LJLJLLL(str);
        SearchAiViewModel searchAiViewModelLIZIZ2 = ((DeepSeekStateManager) aCListenerS63S0100000_26.l0).LIZIZ();
        if (searchAiViewModelLIZIZ2 != null && (userModelConfig = searchAiViewModelLIZIZ2.l) != null) {
            currentModel = userModelConfig.getCurrentModel();
        } else {
            currentModel = null;
        }
        aiInputButtonClickEvent.LJLJLJ(currentModel);
        aiInputButtonClickEvent.LJLL("click_model_off");
        aiInputButtonClickEvent.post();
        ((DeepSeekStateManager) aCListenerS63S0100000_26.l0).LIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.bottomagent.deepseek.DeepSeekStateManager$5", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_bottomagent_deepseek_DeepSeekStateManager$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        NextLiveData<Boolean> nextLiveData;
        aCListenerS63S0100000_26.getClass();
        SearchAiModuleClickEvent searchAiModuleClickEvent = new SearchAiModuleClickEvent();
        searchAiModuleClickEvent.LJJI("button_type", "click_close");
        searchAiModuleClickEvent.LJLJL("help_me_write_panel");
        searchAiModuleClickEvent.post();
        C1203040hIp c1203040hIpV = ((AiInputCreationAssistantPresenter) aCListenerS63S0100000_26.l0).V();
        if (c1203040hIpV != null && (nextLiveData = c1203040hIpV.a) != null) {
            nextLiveData.setValue(Boolean.FALSE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.inp.creationassistant.AiInputCreationAssistantPresenter$onBind$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_input_creationassistant_AiInputCreationAssistantPresenter$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        NextLiveData<Boolean> nextLiveData;
        aCListenerS63S0100000_26.getClass();
        SearchAiModuleClickEvent searchAiModuleClickEvent = new SearchAiModuleClickEvent();
        searchAiModuleClickEvent.LJJI("button_type", "click_close");
        searchAiModuleClickEvent.LJLJL("help_me_write_panel");
        searchAiModuleClickEvent.post();
        C1203040hIp c1203040hIpV = ((AiInputCreationAssistantPresenter) aCListenerS63S0100000_26.l0).V();
        if (c1203040hIpV != null && (nextLiveData = c1203040hIpV.a) != null) {
            nextLiveData.setValue(Boolean.FALSE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.inp.creationassistant.AiInputCreationAssistantPresenter$onBind$2", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_input_creationassistant_AiInputCreationAssistantPresenter$onBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String enterFrom;
        String enterFromSecond;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI32;
        EnterMobParams enterMobParams2;
        ((SearchAIInputImageModule) aCListenerS63S0100000_26.l0).LJFF.setImageResource(0);
        ((SearchAIInputImageModule) aCListenerS63S0100000_26.l0).LJ();
        SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
        searchAiPageClickEvent.LJLJL("click_resend_pic");
        SearchAiViewModel searchAiViewModelLIZIZ = ((SearchAIInputImageModule) aCListenerS63S0100000_26.l0).LIZIZ();
        String simpleName = null;
        if (searchAiViewModelLIZIZ != null && (c1202560hI32 = searchAiViewModelLIZIZ.a) != null && (enterMobParams2 = c1202560hI32.LIZ) != null) {
            enterFrom = enterMobParams2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        searchAiPageClickEvent.LJJIJIIJI(enterFrom);
        SearchAiViewModel searchAiViewModelLIZIZ2 = ((SearchAIInputImageModule) aCListenerS63S0100000_26.l0).LIZIZ();
        if (searchAiViewModelLIZIZ2 != null && (c1202560hI3 = searchAiViewModelLIZIZ2.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
            enterFromSecond = enterMobParams.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        searchAiPageClickEvent.LJJJLL(enterFromSecond);
        searchAiPageClickEvent.LJLJLLL("ai_chat");
        searchAiPageClickEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.inp.SearchAIInputImageModule$3$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_input_SearchAIInputImageModule$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String enterFrom;
        String enterFromSecond;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI32;
        EnterMobParams enterMobParams2;
        ((SearchAIInputImageModule) aCListenerS63S0100000_26.l0).LIZ.LJIILL.setText("");
        ((SearchAIInputImageModule) aCListenerS63S0100000_26.l0).LIZ.LIZLLL();
        SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
        searchAiPageClickEvent.LJLJL("click_delete_pic");
        SearchAiViewModel searchAiViewModelLIZIZ = ((SearchAIInputImageModule) aCListenerS63S0100000_26.l0).LIZIZ();
        String simpleName = null;
        if (searchAiViewModelLIZIZ != null && (c1202560hI32 = searchAiViewModelLIZIZ.a) != null && (enterMobParams2 = c1202560hI32.LIZ) != null) {
            enterFrom = enterMobParams2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        searchAiPageClickEvent.LJJIJIIJI(enterFrom);
        SearchAiViewModel searchAiViewModelLIZIZ2 = ((SearchAIInputImageModule) aCListenerS63S0100000_26.l0).LIZIZ();
        if (searchAiViewModelLIZIZ2 != null && (c1202560hI3 = searchAiViewModelLIZIZ2.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
            enterFromSecond = enterMobParams.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        searchAiPageClickEvent.LJJJLL(enterFromSecond);
        searchAiPageClickEvent.LJLJLLL("ai_chat");
        searchAiPageClickEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.inp.SearchAIInputImageModule$2", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_input_SearchAIInputImageModule$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        SearchAiViewModel searchAiViewModelLJIIJ;
        ((SearchAIInputEditBar) aCListenerS63S0100000_26.l0).LJFF();
        SearchAIInputEditBar searchAIInputEditBar = (SearchAIInputEditBar) aCListenerS63S0100000_26.l0;
        InputMode inputMode = searchAIInputEditBar.LJJJJJ;
        if (inputMode != null && inputMode == InputMode.VOICE && (searchAiViewModelLJIIJ = searchAIInputEditBar.LJIIJ()) != null) {
            searchAiViewModelLJIIJ.el1(inputMode, false);
        }
        ((SearchAIInputEditBar) aCListenerS63S0100000_26.l0).LJ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("btm", "a1128.b91781.c536179");
        eventMapBuilderNewBuilder.appendParam("enter_from", "middle_page_ai_icon");
        eventMapBuilderNewBuilder.appendParam("button_type", "click_cancel");
        eventMapBuilderNewBuilder.appendParam("page_name", "ai_chat_trending");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_ai_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiSearchNewUserSecondPageEvent", "com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiSearchNewUserSecondPageEvent", "mobClickClose", "()V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.inp.SearchAIInputEditBar$setNewUserSecondPage$3", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_input_SearchAIInputEditBar$setNewUserSecondPage$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        InputMode value;
        String enterFrom;
        String str;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        SearchAiViewModel searchAiViewModelLIZIZ;
        NextLiveData<InputMode> nextLiveData;
        aCListenerS63S0100000_26.getClass();
        String simpleName = null;
        if (!C0KOO.LIZ()) {
            C1203550hJe c1203550hJe = (C1203550hJe) aCListenerS63S0100000_26.l0;
            if (c1203550hJe.LJIIIZ) {
                c1203550hJe.LIZ();
                ((C1203550hJe) aCListenerS63S0100000_26.l0).LIZIZ.LJIILLIIL();
            } else {
                c1203550hJe.LIZIZ.LJFF();
                SearchAiViewModel searchAiViewModelLIZIZ2 = ((C1203550hJe) aCListenerS63S0100000_26.l0).LIZIZ();
                if (searchAiViewModelLIZIZ2 != null && (nextLiveData = searchAiViewModelLIZIZ2.r) != null) {
                    value = nextLiveData.getValue();
                } else {
                    value = null;
                }
                if (value == InputMode.VOICE && (searchAiViewModelLIZIZ = ((C1203550hJe) aCListenerS63S0100000_26.l0).LIZIZ()) != null) {
                    searchAiViewModelLIZIZ.el1(InputMode.MANUAL, false);
                }
                ((C1203550hJe) aCListenerS63S0100000_26.l0).LIZLLL();
                AiInputButtonClickEvent aiInputButtonClickEvent = new AiInputButtonClickEvent();
                SearchAiViewModel searchAiViewModelLIZIZ3 = ((C1203550hJe) aCListenerS63S0100000_26.l0).LIZIZ();
                if (searchAiViewModelLIZIZ3 != null && (c1202560hI3 = searchAiViewModelLIZIZ3.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
                    enterFrom = enterMobParams.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                aiInputButtonClickEvent.LJJIJIIJI(enterFrom);
                if (((C1203550hJe) aCListenerS63S0100000_26.l0).LIZIZ() != null) {
                    str = "ai_chat";
                } else {
                    str = null;
                }
                aiInputButtonClickEvent.LJLJLLL(str);
                aiInputButtonClickEvent.LJLL("plus_sign");
                aiInputButtonClickEvent.post();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.inp.pa.SearchAIInputPanel$2", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_input_panel_SearchAIInputPanel$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String str;
        LinkedTreeMap<String, String> linkedTreeMap;
        aCListenerS63S0100000_26.getClass();
        Map<String, LinkedTreeMap<String, String>> mapLIZ = DynamicImageSetting.LIZ();
        String simpleName = null;
        if (mapLIZ != null && (linkedTreeMap = mapLIZ.get("ai_chat_page_title")) != null) {
            str = linkedTreeMap.get("search_ai_top_bar_schema");
        } else {
            str = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            SmartRouter.buildRoute(QPresenterKt.getActivity((AiNavigatorChatPresenter) aCListenerS63S0100000_26.l0), str).open();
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
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.pag.v2.navigator.AiNavigatorChatPresenter$onBind$1$2", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_page_v2_navigator_AiNavigatorChatPresenter$onBind$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        aCListenerS63S0100000_26.getClass();
        GlobalPropsHelper globalPropsHelper = GlobalPropsHelper.INSTANCE;
        FragmentActivity fragmentActivityActivity = ((AiNavigatorChatPresenter) aCListenerS63S0100000_26.l0).getQContext().activity();
        globalPropsHelper.getClass();
        GlobalPropsHelper.LJIL(fragmentActivityActivity);
        C1203740hJx c1203740hJx = (C1203740hJx) ((AiNavigatorChatPresenter) aCListenerS63S0100000_26.l0).c.getValue();
        if (c1203740hJx != null) {
            PageSwitchAction action = PageSwitchAction.OPEN;
            Intrinsics.checkNotNullParameter(action, "action");
            c1203740hJx.c.setValue(new C1203850hK8(action, null, null, true, 6));
        }
        ((AiNavigatorChatPresenter) aCListenerS63S0100000_26.l0).V("click_history_settings");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.pag.v2.navigator.AiNavigatorChatPresenter$onBind$3", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_page_v2_navigator_AiNavigatorChatPresenter$onBind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        AiPageStateV2 value;
        InterfaceC1203140hIz interfaceC1203140hIz;
        NextLiveData<AiPageStateV2> nextLiveData;
        ((AiNavigatorChatPresenter) aCListenerS63S0100000_26.l0).V("click_new_chat");
        C1203740hJx c1203740hJx = (C1203740hJx) ((AiNavigatorChatPresenter) aCListenerS63S0100000_26.l0).c.getValue();
        String simpleName = null;
        if (c1203740hJx != null && (nextLiveData = c1203740hJx.i) != null) {
            value = nextLiveData.getValue();
        } else {
            value = null;
        }
        AiPageStateV2 aiPageStateV2 = AiPageStateV2.WELCOME;
        if (value == aiPageStateV2) {
            DuxToastV2.INSTANCE.LJFF(QPresenterKt.getActivity((AiNavigatorChatPresenter) aCListenerS63S0100000_26.l0), new DuxToastContent.DuxToastTextContent("已经在新会话中"), null, new DuxToastTopLocation(0, DuxUnitExtensionKt.dp2px(76)), 3000, true, false, false);
        } else {
            C1203740hJx c1203740hJx2 = (C1203740hJx) ((AiNavigatorChatPresenter) aCListenerS63S0100000_26.l0).c.getValue();
            if (c1203740hJx2 != null) {
                c1203740hJx2.g.setValue(Boolean.TRUE);
            }
            C1203740hJx c1203740hJx3 = (C1203740hJx) ((AiNavigatorChatPresenter) aCListenerS63S0100000_26.l0).c.getValue();
            if (c1203740hJx3 != null) {
                c1203740hJx3.al1(PageSwitchAction.OPEN, aiPageStateV2, null);
            }
            C1203050hIq c1203050hIq = (C1203050hIq) ((AiNavigatorChatPresenter) aCListenerS63S0100000_26.l0).d.getValue();
            if (c1203050hIq != null && (interfaceC1203140hIz = c1203050hIq.b) != null) {
                interfaceC1203140hIz.LJJLIIIJLLLLLLLZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.pag.v2.navigator.AiNavigatorChatPresenter$onBind$4", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_page_v2_navigator_AiNavigatorChatPresenter$onBind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String enterFrom;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        String enterFromSecond;
        C1202560hI3 c1202560hI3Yk12;
        EnterMobParams enterMobParams2;
        C1205380hMb c1205380hMb = (C1205380hMb) aCListenerS63S0100000_26.l0;
        c1205380hMb.getClass();
        C1203130hIy c1203130hIyLIZ = C897720Z3n.LIZ(QPresenterKt.getActivity(c1205380hMb));
        String simpleName = null;
        if (c1203130hIyLIZ != null) {
            c1203130hIyLIZ.Yk1(null, false);
        }
        C1200530hEm c1200530hEmT = ((C1205380hMb) aCListenerS63S0100000_26.l0).T();
        String str = "";
        if (c1200530hEmT == null || (c1202560hI3Yk12 = c1200530hEmT.Yk1()) == null || (enterMobParams2 = c1202560hI3Yk12.LIZ) == null || (enterFrom = enterMobParams2.getEnterFrom()) == null) {
            enterFrom = "";
        }
        C1200530hEm c1200530hEmT2 = ((C1205380hMb) aCListenerS63S0100000_26.l0).T();
        if (c1200530hEmT2 != null && (c1202560hI3Yk1 = c1200530hEmT2.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null && (enterFromSecond = enterMobParams.getEnterFromSecond()) != null) {
            str = enterFromSecond;
        }
        C1207800hQV.LIZ(QPresenterKt.getFragment((C1205380hMb) aCListenerS63S0100000_26.l0), enterFrom, str);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.pag.v2.navigator.AiNavigatorSharePresenter$shareStatusChange$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_page_v2_navigator_AiNavigatorSharePresenter$shareStatusChange$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String str;
        String enterFrom;
        String enterFrom2;
        String enterFromSecond;
        ECSearchViewModel eCSearchViewModel = ((ECSearchSugFragment) aCListenerS63S0100000_26.l0).h;
        if (eCSearchViewModel == null || (str = eCSearchViewModel.b) == null) {
            str = "";
        }
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setKeyword(str);
        searchResultParam.setSearchFrom("search_linking");
        ECSearchViewModel eCSearchViewModel2 = ((ECSearchSugFragment) aCListenerS63S0100000_26.l0).h;
        if (eCSearchViewModel2 != null) {
            eCSearchViewModel2.i = searchResultParam;
            eCSearchViewModel2.Yk1(ECSearchContentType.RESULT, false);
        }
        C1166180gLN c1166180gLN = new C1166180gLN("linking_words_click");
        c1166180gLN.LIZJ("raw_query", str);
        ECSearchParam eCSearchParamVV = ((ECSearchSugFragment) aCListenerS63S0100000_26.l0).vV();
        String simpleName = null;
        if (eCSearchParamVV != null) {
            enterFrom = eCSearchParamVV.getEnterFrom();
        } else {
            enterFrom = null;
        }
        c1166180gLN.LIZJ("enter_from", enterFrom);
        ECSearchParam eCSearchParamVV2 = ((ECSearchSugFragment) aCListenerS63S0100000_26.l0).vV();
        if (eCSearchParamVV2 != null) {
            enterFrom2 = eCSearchParamVV2.getEnterFrom();
        } else {
            enterFrom2 = null;
        }
        c1166180gLN.LIZJ("search_position", enterFrom2);
        ECSearchParam eCSearchParamVV3 = ((ECSearchSugFragment) aCListenerS63S0100000_26.l0).vV();
        if (eCSearchParamVV3 != null) {
            enterFromSecond = eCSearchParamVV3.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        c1166180gLN.LIZJ("enter_from_second", enterFromSecond);
        c1166180gLN.LIZLLL();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.sug1.ECSearchSugFragment$showSugHint$2", "com_ss_android_ugc_aweme_search_common_result_sug_ECSearchSugFragment$showSugHint$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String str;
        String str2;
        String str3;
        ImageView imageView = ((C1201490hGK) aCListenerS63S0100000_26.l0).l;
        if (imageView != null) {
            imageView.setImageResource(0);
        }
        ((C1201490hGK) aCListenerS63S0100000_26.l0).c0();
        SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
        searchAiPageClickEvent.LJLJL("click_resend_pic");
        C1202670hIE c1202670hIEX = ((C1201490hGK) aCListenerS63S0100000_26.l0).X();
        String simpleName = null;
        if (c1202670hIEX != null) {
            str = c1202670hIEX.b;
        } else {
            str = null;
        }
        searchAiPageClickEvent.LJJIJIIJI(str);
        C1202670hIE c1202670hIEX2 = ((C1201490hGK) aCListenerS63S0100000_26.l0).X();
        if (c1202670hIEX2 != null) {
            str2 = c1202670hIEX2.c;
        } else {
            str2 = null;
        }
        searchAiPageClickEvent.LJJJLL(str2);
        C1202670hIE c1202670hIEX3 = ((C1201490hGK) aCListenerS63S0100000_26.l0).X();
        if (c1202670hIEX3 != null) {
            str3 = c1202670hIEX3.e;
        } else {
            str3 = null;
        }
        searchAiPageClickEvent.LJLJLLL(str3);
        searchAiPageClickEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ui.inp.ima.AiInputImageShowPresenter$initListener$2$1", "com_ss_android_ugc_aweme_search_component_ui_input_image_AiInputImageShowPresenter$initListener$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String str;
        String str2;
        String str3;
        InterfaceC1202820hIT interfaceC1202820hIT;
        InterfaceC1202820hIT interfaceC1202820hIT2;
        C1202650hIC c1202650hICZ = ((C1201490hGK) aCListenerS63S0100000_26.l0).Z();
        if (c1202650hICZ != null && (interfaceC1202820hIT2 = c1202650hICZ.a) != null) {
            interfaceC1202820hIT2.clearText();
        }
        C1202650hIC c1202650hICZ2 = ((C1201490hGK) aCListenerS63S0100000_26.l0).Z();
        if (c1202650hICZ2 != null && (interfaceC1202820hIT = c1202650hICZ2.a) != null) {
            interfaceC1202820hIT.LLII();
        }
        SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
        searchAiPageClickEvent.LJLJL("click_delete_pic");
        C1202670hIE c1202670hIEX = ((C1201490hGK) aCListenerS63S0100000_26.l0).X();
        String simpleName = null;
        if (c1202670hIEX != null) {
            str = c1202670hIEX.b;
        } else {
            str = null;
        }
        searchAiPageClickEvent.LJJIJIIJI(str);
        C1202670hIE c1202670hIEX2 = ((C1201490hGK) aCListenerS63S0100000_26.l0).X();
        if (c1202670hIEX2 != null) {
            str2 = c1202670hIEX2.c;
        } else {
            str2 = null;
        }
        searchAiPageClickEvent.LJJJLL(str2);
        C1202670hIE c1202670hIEX3 = ((C1201490hGK) aCListenerS63S0100000_26.l0).X();
        if (c1202670hIEX3 != null) {
            str3 = c1202670hIEX3.e;
        } else {
            str3 = null;
        }
        searchAiPageClickEvent.LJLJLLL(str3);
        searchAiPageClickEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ui.inp.ima.AiInputImageShowPresenter$initListener$1", "com_ss_android_ugc_aweme_search_component_ui_input_image_AiInputImageShowPresenter$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String enterFrom;
        aCListenerS63S0100000_26.getClass();
        String simpleName = null;
        if (!C1202460hHt.LIZ()) {
            ((C0L0L) aCListenerS63S0100000_26.l0).LIZ();
            AiInputButtonClickEvent aiInputButtonClickEvent = new AiInputButtonClickEvent();
            EnterMobParams enterMobParams = ((C0L0L) aCListenerS63S0100000_26.l0).LIZIZ.LIZLLL;
            if (enterMobParams != null) {
                enterFrom = enterMobParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
            aiInputButtonClickEvent.LJJIJIIJI(enterFrom);
            aiInputButtonClickEvent.LJLJLLL("ai_chat");
            aiInputButtonClickEvent.LJLL(((C0L0L) aCListenerS63S0100000_26.l0).LIZIZ.LIZJ);
            aiInputButtonClickEvent.post();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ui.inp.pa.SearchAIPanelItem$1", "com_ss_android_ugc_aweme_search_component_ui_input_panel_SearchAIPanelItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$54(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ItemMobParam itemMobParam;
        List<RenderItem> childrenComponent;
        RenderItem renderItem = ((FilterDropdownPanel) aCListenerS63S0100000_26.l0).LJIILJJIL;
        String simpleName = null;
        if (renderItem != null && (childrenComponent = renderItem.getChildrenComponent()) != null) {
            FilterDropdownPanel filterDropdownPanel = (FilterDropdownPanel) aCListenerS63S0100000_26.l0;
            for (RenderItem renderItem2 : childrenComponent) {
                if (renderItem2.getCurrentStatus() != null) {
                    filterDropdownPanel.LIZ.l.LJIL(renderItem2.getStatusPath(), null, false);
                }
            }
        }
        ((FilterDropdownPanel) aCListenerS63S0100000_26.l0).LIZ.Zk1(false);
        SearchFilterClearClickMobEvent searchFilterClearClickMobEvent = new SearchFilterClearClickMobEvent();
        Object obj = ((FilterDropdownPanel) aCListenerS63S0100000_26.l0).LIZ.o.get(ItemMobParam.class);
        if (obj instanceof ItemMobParam) {
            itemMobParam = (ItemMobParam) obj;
        } else {
            itemMobParam = null;
        }
        FilterDropdownPanel filterDropdownPanel2 = (FilterDropdownPanel) aCListenerS63S0100000_26.l0;
        C1187600gtv.LIZ(searchFilterClearClickMobEvent, itemMobParam, filterDropdownPanel2.LJIILJJIL, filterDropdownPanel2.LIZ);
        searchFilterClearClickMobEvent.LJLLI("0");
        searchFilterClearClickMobEvent.post();
        AbstractC1186690gsS.LJJIJIIJI(((FilterDropdownPanel) aCListenerS63S0100000_26.l0).LIZJ, null, 6);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.pa.FilterDropdownPanel$3", "com_ss_android_ugc_aweme_search_filter_component_panel_FilterDropdownPanel$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$57(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String searchEnterFrom;
        aCListenerS63S0100000_26.getClass();
        PicSearchCloseEvent picSearchCloseEvent = new PicSearchCloseEvent();
        picSearchCloseEvent.LJJI("return_type", "click_half_page_background");
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        picSearchCloseEvent.LJ("words_source", "photo_search", c8398039t);
        PhotoEnterModel photoEnterModel = ((PhotoSearchContainerFragment) aCListenerS63S0100000_26.l0).n;
        String simpleName = null;
        if (photoEnterModel != null) {
            searchEnterFrom = photoEnterModel.getSearchEnterFrom();
        } else {
            searchEnterFrom = null;
        }
        picSearchCloseEvent.LJ("enter_from", searchEnterFrom, c8398039t);
        picSearchCloseEvent.post();
        ((PhotoSearchContainerFragment) aCListenerS63S0100000_26.l0).back(true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.PhotoSearchContainerFragment$onViewCreated$1", "com_ss_android_ugc_aweme_search_vision_PhotoSearchContainerFragment$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$59(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String searchEnterFrom;
        aCListenerS63S0100000_26.getClass();
        PicSearchCloseEvent picSearchCloseEvent = new PicSearchCloseEvent();
        picSearchCloseEvent.LJJI("return_type", "click_half_page_background");
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        picSearchCloseEvent.LJ("words_source", "photo_search", c8398039t);
        PhotoEnterModel photoEnterModel = ((PhotoSearchContainerV1Fragment) aCListenerS63S0100000_26.l0).n;
        String simpleName = null;
        if (photoEnterModel != null) {
            searchEnterFrom = photoEnterModel.getSearchEnterFrom();
        } else {
            searchEnterFrom = null;
        }
        picSearchCloseEvent.LJ("enter_from", searchEnterFrom, c8398039t);
        picSearchCloseEvent.post();
        ((PhotoSearchContainerV1Fragment) aCListenerS63S0100000_26.l0).back(true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.PhotoSearchContainerV1Fragment$onViewCreated$1", "com_ss_android_ugc_aweme_search_vision_result_v1_PhotoSearchContainerV1Fragment$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$6(Y.ACListenerS63S0100000_26 r5, android.view.View r6) {
        /*
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper r0 = (com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper) r0
            com.ss.android.ugc.aweme.player.player.PlaybackState r0 = r0.el1()
            if (r0 == 0) goto L1e
            boolean r1 = r0.isPlayingState()
            r0 = 1
            if (r1 != r0) goto L1e
        L11:
            r4 = 0
            if (r0 == 0) goto L20
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper r0 = (com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper) r0
            com.ss.android.ugc.aweme.music.MusicServiceController r0 = r0.g
            r0.LJIIIIZZ()
            goto L2f
        L1e:
            r0 = 0
            goto L11
        L20:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper r0 = (com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper) r0
            com.ss.android.ugc.aweme.music.MusicServiceController r0 = r0.g
            X.1Ao9 r0 = r0.LJ()
            if (r0 == 0) goto L2f
            r0.resume(r4)
        L2f:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L7b
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L7b
            if (r0 == 0) goto L87
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L7b
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L7b
            if (r0 == 0) goto L87
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L7b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7b
            r2.<init>()     // Catch: java.lang.Exception -> L7b
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L7b
            r2.append(r0)     // Catch: java.lang.Exception -> L7b
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L7b
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> L7b
            r2.append(r0)     // Catch: java.lang.Exception -> L7b
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L7b
            if (r6 == 0) goto L68
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> L7b
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> L7b
        L68:
            r2.append(r4)     // Catch: java.lang.Exception -> L7b
            r2.append(r1)     // Catch: java.lang.Exception -> L7b
            r2.append(r3)     // Catch: java.lang.Exception -> L7b
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L7b
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L7b
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L7b
            return
        L7b:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.h.MusicPlayHelper$bindMinibar$1$2"
            java.lang.String r2 = "com_ss_android_ugc_aweme_discover_helper_MusicPlayHelper$bindMinibar$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS63S0100000_26.LIZ$6(Y.ACListenerS63S0100000_26, android.view.View):void");
    }

    public static void LIZ$61(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ResultPanelStatus resultPanelPattern;
        PhotoSearchUIConfig photoSearchUIConfig;
        aCListenerS63S0100000_26.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && !((C1197400h9j) aCListenerS63S0100000_26.l0).handleBackPressed()) {
            C1189180gwT c1189180gwT = ((C1197400h9j) aCListenerS63S0100000_26.l0).g;
            if (c1189180gwT != null && (photoSearchUIConfig = c1189180gwT.b) != null) {
                resultPanelPattern = photoSearchUIConfig.getResultPanelPattern();
            } else {
                resultPanelPattern = null;
            }
            if (resultPanelPattern != ResultPanelStatus.FULLSCREEN) {
                ((C1197400h9j) aCListenerS63S0100000_26.l0).getClass();
            } else {
                FragmentActivity activity = ((C1197400h9j) aCListenerS63S0100000_26.l0).getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.vid33.VideoSearchResultFragment$inflatePhotoSearchTopLayoutNew$3$1", "com_ss_android_ugc_aweme_search_vision_videosearch_VideoSearchResultFragment$inflatePhotoSearchTopLayoutNew$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$62(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ResultPanelStatus resultPanelPattern;
        PhotoSearchUIConfig photoSearchUIConfig;
        aCListenerS63S0100000_26.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && !((C1197400h9j) aCListenerS63S0100000_26.l0).handleBackPressed()) {
            C1189180gwT c1189180gwT = ((C1197400h9j) aCListenerS63S0100000_26.l0).g;
            if (c1189180gwT != null && (photoSearchUIConfig = c1189180gwT.b) != null) {
                resultPanelPattern = photoSearchUIConfig.getResultPanelPattern();
            } else {
                resultPanelPattern = null;
            }
            if (resultPanelPattern != ResultPanelStatus.FULLSCREEN) {
                ((C1197400h9j) aCListenerS63S0100000_26.l0).getClass();
            } else {
                FragmentActivity activity = ((C1197400h9j) aCListenerS63S0100000_26.l0).getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.vid33.VideoSearchResultFragment$inflatePhotoSearchTopLayoutOld$2$2", "com_ss_android_ugc_aweme_search_vision_videosearch_VideoSearchResultFragment$inflatePhotoSearchTopLayoutOld$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$65(Y.ACListenerS63S0100000_26 r6, android.view.View r7) throws org.json.JSONException {
        /*
            r6.getClass()
            boolean r0 = com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultTextEnable.LIZ()
            r4 = 0
            if (r0 == 0) goto L6a
            java.lang.String[] r0 = com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultTextBlackList.LIZ
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity r0 = (com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity) r0
            com.ss.android.ugc.aweme.search.visualsearch.model.VisualTextSearchEnterParams r0 = r0.i
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.search.visualsearch.model.MobParams r0 = r0.getMobParams()
            if (r0 == 0) goto L68
            java.lang.String r0 = r0.getEnterFromSecond()
        L1e:
            boolean r0 = com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultTextBlackList.LIZ(r0)
            if (r0 == 0) goto L6a
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity r0 = (com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity) r0
            android.widget.EditText r5 = r0.a
            if (r5 == 0) goto L39
            r0 = 12
            float r0 = X.C938603ev.LIZ(r0)
            int r3 = (int) r0
            r2 = -1
            r1 = -1
            r0 = -1
            com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt.LJII(r5, r3, r1, r0, r2)
        L39:
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity r0 = (com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity) r0
            com.ss.android.ugc.aweme.search.ui.RoundSmartImageView r0 = r0.e
            r1 = 8
            if (r0 == 0) goto L46
            r0.setVisibility(r1)
        L46:
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity r0 = (com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity) r0
            android.view.View r0 = r0.g
            if (r0 == 0) goto L51
            r0.setVisibility(r1)
        L51:
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity r0 = (com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity) r0
            com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchSugFragment r2 = r0.q
            if (r2 == 0) goto L7c
            X.0gxb r1 = r2.g
            if (r1 == 0) goto L64
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r1.LLLLIL(r0)
        L64:
            r0 = 1
            r2.h = r0
            goto L7c
        L68:
            r0 = r4
            goto L1e
        L6a:
            java.lang.Object r1 = r6.l0
            com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity r1 = (com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity) r1
            java.lang.String r0 = "click_pic_x"
            r1.X3(r0)
            java.lang.Object r1 = r6.l0
            com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity r1 = (com.ss.android.ugc.aweme.search.visualsearch.VisualIntermediateActivity) r1
            java.lang.String r0 = "pic_x"
            r1.a4(r0)
        L7c:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lc8
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto Ld4
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lc8
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lc8
            if (r0 == 0) goto Ld4
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lc8
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lc8
            r2.<init>()     // Catch: java.lang.Exception -> Lc8
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lc8
            r2.append(r0)     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lc8
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> Lc8
            r2.append(r0)     // Catch: java.lang.Exception -> Lc8
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lc8
            if (r7 == 0) goto Lb5
            java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Exception -> Lc8
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lc8
        Lb5:
            r2.append(r4)     // Catch: java.lang.Exception -> Lc8
            r2.append(r1)     // Catch: java.lang.Exception -> Lc8
            r2.append(r3)     // Catch: java.lang.Exception -> Lc8
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lc8
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lc8
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lc8
            return
        Lc8:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.vis1.VisualIntermediateActivity$onCreate$7"
            java.lang.String r2 = "com_ss_android_ugc_aweme_search_visualsearch_VisualIntermediateActivity$onCreate$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS63S0100000_26.LIZ$65(Y.ACListenerS63S0100000_26, android.view.View):void");
    }

    public static void LIZ$68(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        DeconstructEntity deconstructEntityYk1;
        InterfaceC1189960gxj interfaceC1189960gxj;
        C1190120gxz c1190120gxz = (C1190120gxz) ((AbstractC1190110gxy) aCListenerS63S0100000_26.l0);
        C1189990gxm c1189990gxm = c1190120gxz.l;
        String simpleName = null;
        if (c1189990gxm != null) {
            deconstructEntityYk1 = c1189990gxm.Yk1();
        } else {
            deconstructEntityYk1 = null;
        }
        if (!Intrinsics.areEqual(deconstructEntityYk1, c1190120gxz.j)) {
            C1189990gxm c1189990gxm2 = c1190120gxz.l;
            if (c1189990gxm2 != null) {
                c1189990gxm2.f.setValue(c1190120gxz.j);
            }
            C1189990gxm c1189990gxm3 = c1190120gxz.l;
            if (c1189990gxm3 != null && (interfaceC1189960gxj = c1189990gxm3.g) != null) {
                interfaceC1189960gxj.LJIILJJIL(c1190120gxz.k);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.ui.gs.VisualGuideSearchHolder$2", "com_ss_android_ugc_aweme_search_visualsearch_ui_gs_VisualGuideSearchHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$69(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String enterFrom;
        String enterFromSecond;
        String searchFrom;
        String groupId;
        aCListenerS63S0100000_26.getClass();
        MaskLayerClickEvent maskLayerClickEvent = new MaskLayerClickEvent();
        maskLayerClickEvent.LJJIII(((C1190370gyO) aCListenerS63S0100000_26.l0).LIZ, "c19303.d0");
        maskLayerClickEvent.LJJI("button_type", "cross");
        VisualSearchParams visualSearchParams = ((C1190370gyO) aCListenerS63S0100000_26.l0).LJIIZILJ;
        String simpleName = null;
        if (visualSearchParams != null) {
            enterFrom = visualSearchParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        maskLayerClickEvent.LJJIJIIJI(enterFrom);
        VisualSearchParams visualSearchParams2 = ((C1190370gyO) aCListenerS63S0100000_26.l0).LJIIZILJ;
        if (visualSearchParams2 != null) {
            enterFromSecond = visualSearchParams2.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        maskLayerClickEvent.LJJJLL(enterFromSecond);
        VisualSearchParams visualSearchParams3 = ((C1190370gyO) aCListenerS63S0100000_26.l0).LJIIZILJ;
        if (visualSearchParams3 != null) {
            searchFrom = visualSearchParams3.getSearchFrom();
        } else {
            searchFrom = null;
        }
        maskLayerClickEvent.LJJJLZIJ(searchFrom);
        VisualSearchParams visualSearchParams4 = ((C1190370gyO) aCListenerS63S0100000_26.l0).LJIIZILJ;
        if (visualSearchParams4 != null) {
            groupId = visualSearchParams4.getGroupId();
        } else {
            groupId = null;
        }
        maskLayerClickEvent.LJJIJIL(groupId);
        maskLayerClickEvent.post();
        ((C1190370gyO) aCListenerS63S0100000_26.l0).LIZIZ.finish();
        ((C1190370gyO) aCListenerS63S0100000_26.l0).LIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.ui.VisualCircleSearchPageMaskView$4", "com_ss_android_ugc_aweme_search_visualsearch_ui_VisualCircleSearchPageMaskView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        aCListenerS63S0100000_26.getClass();
        if (h.LIZ()) {
            SearchMixHotSpotFusionBottomBar searchMixHotSpotFusionBottomBar = (SearchMixHotSpotFusionBottomBar) aCListenerS63S0100000_26.l0;
            searchMixHotSpotFusionBottomBar.getClass();
            C1215740hdJ.LIZJ(searchMixHotSpotFusionBottomBar.k);
            C1344930kzg c1344930kzgLJFF = ((SearchMixHotSpotFusionBottomBar) aCListenerS63S0100000_26.l0).LJFF(ComposerType.VIDEO_TYPE);
            Context context = ((SearchMixHotSpotFusionBottomBar) aCListenerS63S0100000_26.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SearchMixCreationUtils.LIZIZ(context, c1344930kzgLJFF);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.w.SearchMixHotSpotFusionBottomBar$cameraClickListener$1", "com_ss_android_ugc_aweme_discover_mixfeed_ui_widget_SearchMixHotSpotFusionBottomBar$cameraClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$71(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        InterfaceC1219030hic interfaceC1219030hic = ((C2230491CBo) aCListenerS63S0100000_26.l0).LJFF;
        if (interfaceC1219030hic != null) {
            C1219020hib c1219020hib = (C1219020hib) interfaceC1219030hic;
            c1219020hib.LIZ.LJIIJ(false);
            c1219020hib.LIZ.LJIIIZ(true);
            if (c1219020hib.LIZ.LIZJ() != null) {
                c1219020hib.LIZ.LIZJ().execCommand(2012);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.vi.plu.fea.loa5.VideoLoadingLayout$1", "com_minigame_merge_miniapp_video_plugin_feature_loading_VideoLoadingLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String enterFromSecond;
        String editText = ((ISearchKeywordContract$IKeywordPresenter) ((SearchIntermediateFragment) aCListenerS63S0100000_26.l0).p.getValue()).getEditText();
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setKeyword(editText);
        searchResultParam.setSearchFrom("search_linking");
        searchResultParam.setOpenNewSearchContainer(false);
        SearchIntermediateFragment searchIntermediateFragment = (SearchIntermediateFragment) aCListenerS63S0100000_26.l0;
        Intrinsics.checkNotNull(searchResultParam);
        searchIntermediateFragment.UV(searchResultParam);
        LinkingWordMobEvent linkingWordMobEvent = new LinkingWordMobEvent("linking_words_click");
        linkingWordMobEvent.LJJIJIIJI(((SearchIntermediateFragment) aCListenerS63S0100000_26.l0).getSearchEnterFrom());
        linkingWordMobEvent.LJZ(editText);
        linkingWordMobEvent.LJZI(((SearchIntermediateFragment) aCListenerS63S0100000_26.l0).getSearchEnterFrom());
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(((SearchIntermediateFragment) aCListenerS63S0100000_26.l0).getActivity());
        String simpleName = null;
        if (searchEnterParamLJIJJLI != null) {
            enterFromSecond = searchEnterParamLJIJJLI.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        linkingWordMobEvent.LJJJLL(enterFromSecond);
        linkingWordMobEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.SearchIntermediateFragment$showDefaultSugHint$2", "com_ss_android_ugc_aweme_discover_ui_SearchIntermediateFragment$showDefaultSugHint$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View v) throws JSONException {
        String strLJ;
        int i;
        String str;
        aCListenerS63S0100000_26.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        SearchComponent searchComponent = (SearchComponent) aCListenerS63S0100000_26.l0;
        String eventType = searchComponent.LJIJJLI().getEventType();
        String eventType2 = searchComponent.LJIJJLI().getEventType();
        if (TextUtils.equals(eventType2, "search_order_center") || TextUtils.equals(eventType2, "search_good_things") || C1IUN.LIZJ.LLJJJIL(eventType2)) {
            eventType = eventType2;
        }
        if (searchComponent.LJJ()) {
            eventType = C1217830hgg.LIZLLL(searchComponent.LJIJJLI());
            strLJ = C1217830hgg.LJ(searchComponent.LJIJJLI());
        } else {
            strLJ = null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enter_from", eventType);
            if (strLJ != null) {
                jSONObject.put("enter_from_second", strLJ);
            }
            jSONObject.put("launch_type", SearchColdBootHelper.INSTANCE.getLaunchTypeValue());
            if (searchComponent.LJIL().b) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_half_screen", i);
            if (searchComponent.LJIL().a) {
                str = "input";
            } else {
                str = "icon";
            }
            jSONObject.put("search_entrance_style", str);
            ISearchGoldService iSearchGoldServiceLLLLZI = C1IUN.LIZJ.LLLLZI();
            jSONObject.put("is_coin", iSearchGoldServiceLLLLZI.getGoldTypeMobParam("search"));
            jSONObject.put("is_ad_coin", iSearchGoldServiceLLLLZI.getGoldTypeMobParam("search_ad"));
            jSONObject.put("is_ecom_coin", iSearchGoldServiceLLLLZI.getGoldTypeMobParam("search_ecom"));
            jSONObject.put("task_type", iSearchGoldServiceLLLLZI.getGoldTaskTypeParam());
            jSONObject.put("life_trace_params", GsonUtil.toJson(C2401111IsM.LIZIZ.LIZLLL()));
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ApmAgent.monitorEvent("pull_search", jSONObject, null, null);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pull_search", jSONObject, "SearchComponent", "SearchComponent", "mobPullSearch", "()V", "0");
        SearchComponent searchComponent2 = (SearchComponent) aCListenerS63S0100000_26.l0;
        C1281390jLC c1281390jLC = new C1281390jLC("video_detail", "click", null);
        searchComponent2.getClass();
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.ss.android.ugc.aweme.search_lite_plugin"}, c1281390jLC);
        AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
        asyncServiceFrom.withDialog(searchComponent2.LJIILL().getActivity());
        asyncServiceFrom.setSnapshot(c1281390jLC);
        asyncServiceFrom.execute(new ALambdaS499S0200000_26(searchComponent2, v, 2));
        if (v == ((SearchComponent) aCListenerS63S0100000_26.l0).LJIL().c && ((SearchComponent) aCListenerS63S0100000_26.l0).LJIL().b) {
            ((SearchComponent) aCListenerS63S0100000_26.l0).LJIL().b = false;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
                sb.append(',');
                sb.append(v.getClass().getSimpleName());
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    public static void LIZ$11(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        C1230420i0z c1230420i0z;
        Aweme aweme;
        String str;
        String str2;
        String aid;
        String str3;
        QLiveData<VideoItemParams> qLiveData;
        VideoItemParams value;
        Aweme aweme2;
        String aid2;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Integer> qLiveData3;
        QLiveData<VideoItemParams> qLiveData4;
        VideoItemParams value2;
        Aweme aweme3;
        aCListenerS63S0100000_26.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && (aweme = (c1230420i0z = (C1230420i0z) aCListenerS63S0100000_26.l0).o) != null) {
            Context context = c1230420i0z.f3095m;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            if (!NetworkUtils.isNetworkAvailable(context)) {
                DmtToast.makeNeutralToast(c1230420i0z.f3095m, R.string.network_unavailable).show();
            } else {
                RecycleViewParams recycleViewParams = c1230420i0z.n;
                if (recycleViewParams != null) {
                    str = recycleViewParams.LIZ;
                } else {
                    str = null;
                }
                if (StringUtilsKt.isNonNullOrEmpty(str)) {
                    RecycleViewParams recycleViewParams2 = c1230420i0z.n;
                    if (recycleViewParams2 != null) {
                        str2 = recycleViewParams2.LIZ;
                    } else {
                        str2 = null;
                    }
                    Intrinsics.checkNotNull(str2);
                } else {
                    str2 = "recommend_page";
                }
                String aid3 = aweme.getAid();
                String str4 = "";
                if (aid3 == null) {
                    aid3 = "";
                }
                String authorUid = aweme.getAuthorUid();
                if (authorUid == null) {
                    authorUid = "";
                }
                C1229530hzY c1229530hzY = c1230420i0z.p;
                if (c1229530hzY == null || (qLiveData4 = c1229530hzY.a) == null || (value2 = qLiveData4.getValue()) == null || (aweme3 = value2.getAweme()) == null || (aid = aweme3.getAid()) == null) {
                    aid = "";
                }
                float f = C1230420i0z.f3094t;
                C1230410i0y.LIZ(aid3, authorUid, aid, C1230450i12.LIZ(aweme), str2, new ALambdaS499S0200000_26(c1230420i0z, aweme, 32));
                C1229530hzY c1229530hzY2 = c1230420i0z.p;
                if (c1229530hzY2 != null && (qLiveData3 = c1229530hzY2.i) != null) {
                    qLiveData3.setValue(Integer.valueOf(c1230420i0z.getLayoutPosition()));
                }
                C1230400i0x c1230400i0x = c1230420i0z.q;
                if (c1230400i0x != null && (qLiveData2 = c1230400i0x.b) != null) {
                    qLiveData2.setValue(Boolean.FALSE);
                }
                Fragment fragment = c1230420i0z.a;
                RecycleViewParams recycleViewParams3 = c1230420i0z.n;
                if (recycleViewParams3 == null || (str3 = recycleViewParams3.LIZ) == null) {
                    str3 = "";
                }
                C1229530hzY c1229530hzY3 = c1230420i0z.p;
                if (c1229530hzY3 != null && (qLiveData = c1229530hzY3.a) != null && (value = qLiveData.getValue()) != null && (aweme2 = value.getAweme()) != null && (aid2 = aweme2.getAid()) != null) {
                    str4 = aid2;
                }
                UtilsKt.LIZIZ(fragment, aweme, str3, str4);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.des6.rel6.hol.RelatedRecVideoVH$1", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_desclayermaskv2_related_holder_RelatedRecVideoVH$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator listener;
        RecyclerView recyclerView;
        Drawable background;
        final AutoRefreshRecallComponent autoRefreshRecallComponent = (AutoRefreshRecallComponent) aCListenerS63S0100000_26.l0;
        List<? extends Aweme> list = autoRefreshRecallComponent.j;
        String simpleName = null;
        if (list != null) {
            for (Aweme aweme : list) {
                PullType pullType = autoRefreshRecallComponent.b;
                Intrinsics.checkNotNullParameter(aweme, "<this>");
                aweme.putOtherParams("ML_VIDEO_REFRESH_RECALL_CARD", pullType);
            }
            ImageView imageView = autoRefreshRecallComponent.d;
            if (imageView != null) {
                System.currentTimeMillis();
                C1B63 c1b63 = autoRefreshRecallComponent.LJIILIIL().getViewContext().LIZ;
                if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(recyclerView.getWidth(), recyclerView.getHeight(), Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    View view2 = autoRefreshRecallComponent.LJIILIIL().getFragment().getView();
                    if (view2 != null && (background = view2.getBackground()) != null) {
                        background.draw(canvas);
                    }
                    recyclerView.draw(canvas);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth() / 2, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight() / 2, true);
                    imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_refresh_recall_btn_click", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.AutoRefreshRecallComponent", "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.AutoRefreshRecallComponent", "mobClickEvent", "()V", "0");
            autoRefreshRecallComponent.LJIILIIL().getDataContext().addAll(0, list);
            final C1B63 c1b632 = autoRefreshRecallComponent.LJIILIIL().getViewContext().LIZ;
            if (c1b632 != null) {
                c1b632.LJ();
                RecyclerView recyclerView2 = c1b632.getRecyclerView();
                if (recyclerView2 != null) {
                    recyclerView2.setAlpha(0.0f);
                    recyclerView2.animate().alpha(1.0f).setDuration(400L).setInterpolator(new DecelerateInterpolator()).setStartDelay(100L).start();
                    ImageView imageView2 = autoRefreshRecallComponent.d;
                    if (imageView2 != null && (viewPropertyAnimatorAnimate = imageView2.animate()) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(recyclerView2.getHeight())) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(500L)) != null && (interpolator = duration.setInterpolator(new DecelerateInterpolator())) != null && (listener = interpolator.setListener(new Animator.AnimatorListener() { // from class: X.03dy
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ImageView imageView3 = autoRefreshRecallComponent.d;
                            if (imageView3 != null) {
                                ViewExtensionsKt.LJIIIIZZ(imageView3);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ImageView imageView3 = autoRefreshRecallComponent.d;
                            if (imageView3 != null) {
                                ViewExtensionsKt.makeGone(imageView3);
                            }
                            ImageView imageView4 = autoRefreshRecallComponent.d;
                            if (imageView4 != null) {
                                imageView4.setTranslationY(0.0f);
                            }
                            autoRefreshRecallComponent.LJJIIJZLJL();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ImageView imageView3 = autoRefreshRecallComponent.d;
                            if (imageView3 != null) {
                                ViewExtensionsKt.makeGone(imageView3);
                            }
                            ImageView imageView4 = autoRefreshRecallComponent.d;
                            if (imageView4 != null) {
                                imageView4.setTranslationY(0.0f);
                            }
                            autoRefreshRecallComponent.LJJIIJZLJL();
                        }
                    })) != null) {
                        listener.start();
                    }
                    c1b632.LIZ();
                    TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.1B96
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            OScrollStateHelper oScrollStateHelperLJIIJJI = c1b632.LJIIJJI();
                            if (oScrollStateHelperLJIIJJI != null) {
                                oScrollStateHelperLJIIJJI.LJ(CardContextState.TriggerReason.DATA_CHANGE);
                            }
                        }
                    });
                }
            }
            autoRefreshRecallComponent.LJIILIIL().vl0().TC(autoRefreshRecallComponent.LJIILIIL().vl0().r20() + list.size());
        }
        View view3 = autoRefreshRecallComponent.c;
        if (view3 != null) {
            ViewExtensionsKt.makeGone(view3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.com3.AutoRefreshRecallComponent$onViewCreated$1$1$2$1", "com_ss_android_ugc_aweme_ml_video_channel_newarch_component_AutoRefreshRecallComponent$onViewCreated$1$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        aCListenerS63S0100000_26.getClass();
        String simpleName = null;
        if (AccountProxyService.userService().isLogin()) {
            SearchAiOriginalAskBubbleModule searchAiOriginalAskBubbleModule = (SearchAiOriginalAskBubbleModule) aCListenerS63S0100000_26.l0;
            C1210460hUn c1210460hUn = searchAiOriginalAskBubbleModule.k;
            if (c1210460hUn == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bubbleData");
                c1210460hUn = null;
            }
            String str = c1210460hUn.LIZLLL;
            C1210460hUn c1210460hUn2 = ((SearchAiOriginalAskBubbleModule) aCListenerS63S0100000_26.l0).k;
            if (c1210460hUn2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bubbleData");
                c1210460hUn2 = null;
            }
            searchAiOriginalAskBubbleModule.I0(str, c1210460hUn2.LJ);
        } else {
            C0ZHL c0zhlB0 = ((SearchAiOriginalAskBubbleModule) aCListenerS63S0100000_26.l0).B0();
            Intrinsics.checkNotNull(c0zhlB0);
            FragmentActivity fragmentActivity = c0zhlB0.LIZJ;
            Bundle bundle = new Bundle();
            C0ZHL c0zhlB02 = ((SearchAiOriginalAskBubbleModule) aCListenerS63S0100000_26.l0).B0();
            Intrinsics.checkNotNull(c0zhlB02);
            bundle.putString("login_title", c0zhlB02.LIZJ.getString(R.string.__res_0x7f1104b7));
            final SearchAiOriginalAskBubbleModule searchAiOriginalAskBubbleModule2 = (SearchAiOriginalAskBubbleModule) aCListenerS63S0100000_26.l0;
            AccountProxyService.showLogin(fragmentActivity, "ai_search_original", "click_ai", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0hUo
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    SearchAiOriginalAskBubbleModule searchAiOriginalAskBubbleModule3 = searchAiOriginalAskBubbleModule2;
                    C1210460hUn c1210460hUn3 = searchAiOriginalAskBubbleModule3.k;
                    C1210460hUn c1210460hUn4 = null;
                    if (c1210460hUn3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bubbleData");
                        c1210460hUn3 = null;
                    }
                    String str2 = c1210460hUn3.LIZLLL;
                    C1210460hUn c1210460hUn5 = searchAiOriginalAskBubbleModule2.k;
                    if (c1210460hUn5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bubbleData");
                    } else {
                        c1210460hUn4 = c1210460hUn5;
                    }
                    searchAiOriginalAskBubbleModule3.I0(str2, c1210460hUn4.LJ);
                }
            });
        }
        C0Z9X c0z9x = ((SearchAiOriginalAskBubbleModule) aCListenerS63S0100000_26.l0).d;
        String str2 = c0z9x.LIZJ;
        Aweme aweme = c0z9x.LIZ;
        Intrinsics.checkNotNull(aweme);
        C1210460hUn c1210460hUn3 = ((SearchAiOriginalAskBubbleModule) aCListenerS63S0100000_26.l0).k;
        if (c1210460hUn3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bubbleData");
            c1210460hUn3 = null;
        }
        String str3 = c1210460hUn3.LJFF;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        C1210460hUn c1210460hUn4 = ((SearchAiOriginalAskBubbleModule) aCListenerS63S0100000_26.l0).k;
        if (c1210460hUn4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bubbleData");
            c1210460hUn4 = null;
        }
        String str5 = c1210460hUn4.LJ;
        if (str5 != null) {
            str4 = str5;
        }
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("ai_chat_button_position", "ai_chat_original_page");
        eventMapBuilderNewBuilder.appendParam("search_id", str3);
        eventMapBuilderNewBuilder.appendParam("search_keyword", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_chat_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalMobUtils", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalMobUtils", "mobAiChatButtonClickEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.con4.mod.SearchAiOriginalAskBubbleModule$showPopover$1$1$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_content_module_SearchAiOriginalAskBubbleModule$showPopover$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String str;
        C1201600hGV c1201600hGVT;
        InterfaceC1201440hGF interfaceC1201440hGF;
        C1201420hGD c1201420hGD;
        String str2;
        String str3;
        String aid;
        Context context;
        NextLiveData<Unit> nextLiveData;
        C1201420hGD c1201420hGD2;
        FeedPauseFeedInfo feedPauseFeedInfo;
        UrlModel urlModelLJ;
        Aweme selectedAwemeInCurTab;
        C1201420hGD c1201420hGD3;
        FeedPauseFeedInfo feedPauseFeedInfo2;
        String strLIZ;
        NextLiveData<String> nextLiveData2;
        String value;
        C1201420hGD c1201420hGD4;
        NextLiveData<String> nextLiveData3;
        String value2;
        aCListenerS63S0100000_26.getClass();
        String simpleName = null;
        if (!C0KOO.LIZ()) {
            String strU = ((HandleSendBtnPresenter) aCListenerS63S0100000_26.l0).U();
            if (strU != null && strU.length() != 0) {
                C1201600hGV c1201600hGVT2 = ((HandleSendBtnPresenter) aCListenerS63S0100000_26.l0).T();
                if (c1201600hGVT2 != null && c1201600hGVT2.e) {
                    DuxToast.showText(((HandleSendBtnPresenter) aCListenerS63S0100000_26.l0).getQContext().context(), "最多不超过 600 字");
                } else {
                    C1201600hGV c1201600hGVT3 = ((HandleSendBtnPresenter) aCListenerS63S0100000_26.l0).T();
                    if (c1201600hGVT3 != null) {
                        c1201600hGVT3.j = true;
                    }
                    C1201600hGV c1201600hGVT4 = ((HandleSendBtnPresenter) aCListenerS63S0100000_26.l0).T();
                    if (c1201600hGVT4 == null || (nextLiveData3 = c1201600hGVT4.f) == null || (value2 = nextLiveData3.getValue()) == null || value2.length() == 0) {
                        C1201600hGV c1201600hGVT5 = ((HandleSendBtnPresenter) aCListenerS63S0100000_26.l0).T();
                        if (c1201600hGVT5 != null && (c1201420hGD = c1201600hGVT5.a) != null) {
                            str = c1201420hGD.LIZ;
                        } else {
                            str = null;
                        }
                        if (Intrinsics.areEqual(strU, str) && (c1201600hGVT = ((HandleSendBtnPresenter) aCListenerS63S0100000_26.l0).T()) != null && (interfaceC1201440hGF = c1201600hGVT.d) != null) {
                            interfaceC1201440hGF.setText(strU);
                        }
                    }
                    HandleSendBtnPresenter handleSendBtnPresenter = (HandleSendBtnPresenter) aCListenerS63S0100000_26.l0;
                    handleSendBtnPresenter.getClass();
                    Bundle bundle = new Bundle();
                    C1201600hGV c1201600hGVT6 = handleSendBtnPresenter.T();
                    if (c1201600hGVT6 != null && (c1201420hGD4 = c1201600hGVT6.a) != null) {
                        str2 = c1201420hGD4.LIZIZ;
                    } else {
                        str2 = null;
                    }
                    bundle.putString("enter_from", str2);
                    C1201600hGV c1201600hGVT7 = handleSendBtnPresenter.T();
                    if (c1201600hGVT7 != null && (nextLiveData2 = c1201600hGVT7.f) != null && (value = nextLiveData2.getValue()) != null && value.length() != 0) {
                        str3 = "pause_ai_input";
                    } else {
                        str3 = "pause_default_words";
                    }
                    bundle.putString("enter_method", str3);
                    bundle.putString("enter_from_second", "feed_pause_middle_page");
                    bundle.putString("search_keyword", strU);
                    C1201600hGV c1201600hGVT8 = handleSendBtnPresenter.T();
                    if (c1201600hGVT8 != null && (c1201420hGD3 = c1201600hGVT8.a) != null && (feedPauseFeedInfo2 = c1201420hGD3.LJ) != null && (strLIZ = feedPauseFeedInfo2.LIZ()) != null) {
                        bundle.putString("ai_search_video_id", strLIZ);
                    }
                    bundle.putString("enter_type", "full_screen");
                    InterfaceC21628319du mainPageAbility = EzHomePage.INSTANCE.getMainPageAbility();
                    if (mainPageAbility == null || (selectedAwemeInCurTab = mainPageAbility.getSelectedAwemeInCurTab()) == null || (aid = selectedAwemeInCurTab.getAid()) == null) {
                        aid = "";
                    }
                    bundle.putString("group_id", aid);
                    C1201600hGV c1201600hGVT9 = handleSendBtnPresenter.T();
                    if (c1201600hGVT9 != null && (c1201420hGD2 = c1201600hGVT9.a) != null && (feedPauseFeedInfo = c1201420hGD2.LJ) != null && (urlModelLJ = feedPauseFeedInfo.LJ()) != null) {
                        bundle.putString("ai_search_video_cover_info", GsonUtil.toJson(urlModelLJ));
                    }
                    QContext qContext = handleSendBtnPresenter.getQuery().getQContext();
                    if (qContext != null) {
                        context = qContext.context();
                    } else {
                        context = null;
                    }
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//search/aigc");
                    smartRouteBuildRoute.withParam(bundle);
                    smartRouteBuildRoute.open();
                    C1201600hGV c1201600hGVT10 = ((HandleSendBtnPresenter) aCListenerS63S0100000_26.l0).T();
                    if (c1201600hGVT10 != null && (nextLiveData = c1201600hGVT10.n) != null) {
                        nextLiveData.postValue(Unit.INSTANCE);
                    }
                }
            } else {
                DuxToast.showText(((HandleSendBtnPresenter) aCListenerS63S0100000_26.l0).getQContext().context(), R.string.__res_0x7f117822);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.inp.HandleSendBtnPresenter$onBind$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_feedpause_middlepage_input_HandleSendBtnPresenter$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        InputMode value;
        String str;
        C1201420hGD c1201420hGD;
        NextLiveData<InputMode> nextLiveData;
        String str2;
        C1201420hGD c1201420hGD2;
        NextLiveData<InputMode> nextLiveData2;
        NextLiveData<InputMode> nextLiveData3;
        aCListenerS63S0100000_26.getClass();
        String simpleName = null;
        if (!C0KOO.LIZ()) {
            C1201600hGV c1201600hGVT = ((C1202100hHJ) aCListenerS63S0100000_26.l0).T();
            if (c1201600hGVT != null && (nextLiveData3 = c1201600hGVT.i) != null) {
                value = nextLiveData3.getValue();
            } else {
                value = null;
            }
            InputMode inputMode = InputMode.VOICE;
            if (value == inputMode) {
                C1201600hGV c1201600hGVT2 = ((C1202100hHJ) aCListenerS63S0100000_26.l0).T();
                if (c1201600hGVT2 != null && (nextLiveData2 = c1201600hGVT2.i) != null) {
                    nextLiveData2.setValue(InputMode.MANUAL);
                }
                AiInputButtonClickEvent aiInputButtonClickEvent = new AiInputButtonClickEvent();
                C1201600hGV c1201600hGVT3 = ((C1202100hHJ) aCListenerS63S0100000_26.l0).T();
                if (c1201600hGVT3 != null && (c1201420hGD2 = c1201600hGVT3.a) != null) {
                    str2 = c1201420hGD2.LIZIZ;
                } else {
                    str2 = null;
                }
                aiInputButtonClickEvent.LJJIJIIJI(str2);
                aiInputButtonClickEvent.LJLJLLL("feed_pause_middle_page");
                aiInputButtonClickEvent.LJLL("keyboard");
                aiInputButtonClickEvent.LJJIIZ(C897670Z3i.LIZ(((C1202100hHJ) aCListenerS63S0100000_26.l0).getQContext().getUiManager().getFragment(), "a1128.b076101.c507440"));
                aiInputButtonClickEvent.post();
            } else {
                C1201600hGV c1201600hGVT4 = ((C1202100hHJ) aCListenerS63S0100000_26.l0).T();
                if (c1201600hGVT4 != null && (nextLiveData = c1201600hGVT4.i) != null) {
                    nextLiveData.setValue(inputMode);
                }
                AiInputButtonClickEvent aiInputButtonClickEvent2 = new AiInputButtonClickEvent();
                C1201600hGV c1201600hGVT5 = ((C1202100hHJ) aCListenerS63S0100000_26.l0).T();
                if (c1201600hGVT5 != null && (c1201420hGD = c1201600hGVT5.a) != null) {
                    str = c1201420hGD.LIZIZ;
                } else {
                    str = null;
                }
                aiInputButtonClickEvent2.LJJIJIIJI(str);
                aiInputButtonClickEvent2.LJLJLLL("feed_pause_middle_page");
                aiInputButtonClickEvent2.LJLL("microphone");
                aiInputButtonClickEvent2.LJJIIZ(C897670Z3i.LIZ(((C1202100hHJ) aCListenerS63S0100000_26.l0).getQContext().getUiManager().getFragment(), "a1128.b076101.c507440"));
                aiInputButtonClickEvent2.post();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.inp.voi.HandleSwitchBtnPresenter$initObserver$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_feedpause_middlepage_input_voice_HandleSwitchBtnPresenter$initObserver$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$50(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        NextLiveData<Unit> nextLiveData;
        NextLiveData<Unit> nextLiveData2;
        String str5;
        String str6;
        String str7;
        String str8;
        NextLiveData<Boolean> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        NextLiveData<Boolean> nextLiveData5;
        Boolean value;
        NextLiveData<Unit> nextLiveData6;
        aCListenerS63S0100000_26.getClass();
        boolean zBooleanValue = false;
        if (C08RM.LIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (!z && !C08RM.LIZIZ()) {
            C1202650hIC c1202650hICZ = ((AiInputPlusPresenter) aCListenerS63S0100000_26.l0).Z();
            if (c1202650hICZ != null && (nextLiveData5 = c1202650hICZ.g) != null && (value = nextLiveData5.getValue()) != null && (zBooleanValue = value.booleanValue())) {
                C1202650hIC c1202650hICZ2 = ((AiInputPlusPresenter) aCListenerS63S0100000_26.l0).Z();
                if (c1202650hICZ2 != null && (nextLiveData6 = c1202650hICZ2.q) != null) {
                    nextLiveData6.postValue(Unit.INSTANCE);
                }
            } else {
                C1202650hIC c1202650hICZ3 = ((AiInputPlusPresenter) aCListenerS63S0100000_26.l0).Z();
                if (c1202650hICZ3 != null && (nextLiveData2 = c1202650hICZ3.p) != null) {
                    nextLiveData2.postValue(Unit.INSTANCE);
                }
            }
            C1203170hJ2 c1203170hJ2U = ((AiInputPlusPresenter) aCListenerS63S0100000_26.l0).U();
            if (c1203170hJ2U != null && (nextLiveData4 = c1203170hJ2U.a) != null) {
                nextLiveData4.postValue(Boolean.valueOf(!zBooleanValue));
            }
            C1202650hIC c1202650hICZ4 = ((AiInputPlusPresenter) aCListenerS63S0100000_26.l0).Z();
            if (c1202650hICZ4 != null && (nextLiveData3 = c1202650hICZ4.g) != null) {
                nextLiveData3.setValue(Boolean.valueOf(!zBooleanValue));
            }
            AiInputButtonClickEvent aiInputButtonClickEvent = new AiInputButtonClickEvent();
            C1202670hIE c1202670hIEX = ((AiInputPlusPresenter) aCListenerS63S0100000_26.l0).X();
            if (c1202670hIEX != null) {
                str5 = c1202670hIEX.b;
            } else {
                str5 = null;
            }
            aiInputButtonClickEvent.LJJIJIIJI(str5);
            C1202670hIE c1202670hIEX2 = ((AiInputPlusPresenter) aCListenerS63S0100000_26.l0).X();
            if (c1202670hIEX2 != null) {
                str6 = c1202670hIEX2.e;
            } else {
                str6 = null;
            }
            aiInputButtonClickEvent.LJLJLLL(str6);
            aiInputButtonClickEvent.LJLL("plus_sign");
            AiInputPlusPresenter aiInputPlusPresenter = (AiInputPlusPresenter) aCListenerS63S0100000_26.l0;
            C1202670hIE c1202670hIEX3 = aiInputPlusPresenter.X();
            if (c1202670hIEX3 != null && (str7 = c1202670hIEX3.g) != null) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                C1202670hIE c1202670hIEX4 = aiInputPlusPresenter.X();
                if (c1202670hIEX4 != null) {
                    str8 = c1202670hIEX4.f;
                } else {
                    str8 = null;
                }
                PageFinder pageFinderVia = PageFinder.via(str8);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                aiInputButtonClickEvent.LJJIIZ(btmSDK.createReportParams(str7, pageFinderVia));
            }
            aiInputButtonClickEvent.post();
        } else {
            C1201820hGr c1201820hGrA0 = ((AiInputPlusPresenter) aCListenerS63S0100000_26.l0).a0();
            if (c1201820hGrA0 != null) {
                c1201820hGrA0.Yk1(InputMode.MANUAL, false);
            }
            C1202650hIC c1202650hICZ5 = ((AiInputPlusPresenter) aCListenerS63S0100000_26.l0).Z();
            if (c1202650hICZ5 != null && (nextLiveData = c1202650hICZ5.p) != null) {
                nextLiveData.setValue(Unit.INSTANCE);
            }
            AiInputButtonClickEvent aiInputButtonClickEvent2 = new AiInputButtonClickEvent();
            C1202670hIE c1202670hIEX5 = ((AiInputPlusPresenter) aCListenerS63S0100000_26.l0).X();
            if (c1202670hIEX5 != null) {
                str = c1202670hIEX5.b;
            } else {
                str = null;
            }
            aiInputButtonClickEvent2.LJJIJIIJI(str);
            C1202670hIE c1202670hIEX6 = ((AiInputPlusPresenter) aCListenerS63S0100000_26.l0).X();
            if (c1202670hIEX6 != null) {
                str2 = c1202670hIEX6.e;
            } else {
                str2 = null;
            }
            aiInputButtonClickEvent2.LJLJLLL(str2);
            aiInputButtonClickEvent2.LJLL("overt_shoot");
            AiInputPlusPresenter aiInputPlusPresenter2 = (AiInputPlusPresenter) aCListenerS63S0100000_26.l0;
            C1202670hIE c1202670hIEX7 = aiInputPlusPresenter2.X();
            if (c1202670hIEX7 != null && (str3 = c1202670hIEX7.g) != null) {
                BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                C1202670hIE c1202670hIEX8 = aiInputPlusPresenter2.X();
                if (c1202670hIEX8 != null) {
                    str4 = c1202670hIEX8.f;
                } else {
                    str4 = null;
                }
                PageFinder pageFinderVia2 = PageFinder.via(str4);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                aiInputButtonClickEvent2.LJJIIZ(btmSDK2.createReportParams(str3, pageFinderVia2));
            }
            aiInputButtonClickEvent2.post();
            new ShootExecutorV2(((AiInputPlusPresenter) aCListenerS63S0100000_26.l0).getQContext().activity()).LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ui.inp.plus.AiInputPlusPresenter$onBind$3", "com_ss_android_ugc_aweme_search_component_ui_input_plus_AiInputPlusPresenter$onBind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$51(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String str;
        Bitmap bitmapInvoke;
        final FragmentActivity fragmentActivity;
        String aid;
        final String strLJJIIJZLJL;
        String aid2;
        String authorUid;
        final SearchTagView searchTagView = (SearchTagView) aCListenerS63S0100000_26.l0;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(searchTagView.a) && !Intrinsics.areEqual("record_inspire_detail", searchTagView.k)) {
            SearchVTagInfo searchVTagInfo = searchTagView.b;
            if (searchVTagInfo != null) {
                str = searchVTagInfo.targetChannel;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "aweme_general")) {
                Context context = searchTagView.getContext();
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                    final Ref.LongRef longRef = new Ref.LongRef();
                    C1167420gNN c1167420gNN = (C1167420gNN) ViewModelProviders.of(fragmentActivity).get(C1167420gNN.class);
                    Aweme aweme = searchTagView.g;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    String str2 = "";
                    if (aid == null) {
                        aid = "";
                    }
                    long jYk1 = c1167420gNN.Yk1(aid);
                    if (jYk1 > 0) {
                        longRef.element = System.currentTimeMillis() - jYk1;
                    }
                    if (Intrinsics.areEqual(searchTagView.k, "homepage_fresh")) {
                        strLJJIIJZLJL = C2401111IsM.LIZIZ.LJJIIJZLJL();
                    } else {
                        strLJJIIJZLJL = searchTagView.k;
                    }
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("search_enter_from", searchTagView.k);
                    pairArr[1] = TuplesKt.to("search_enter_method", "search");
                    Aweme aweme2 = searchTagView.g;
                    if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
                        aid2 = "";
                    }
                    pairArr[2] = TuplesKt.to("search_group_id", aid2);
                    Aweme aweme3 = searchTagView.g;
                    if (aweme3 != null && (authorUid = aweme3.getAuthorUid()) != null) {
                        str2 = authorUid;
                    }
                    pairArr[3] = TuplesKt.to("search_author_id", str2);
                    final String json = GsonUtil.toJson(MapsKt__MapsKt.mutableMapOf(pairArr));
                    AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
                    asyncServiceFrom.withDialog(fragmentActivity);
                    asyncServiceFrom.execute(new Function1() { // from class: com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView$openNormalSearch$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            String str3;
                            String aid3;
                            String authorUid2;
                            ISearchService execute = (ISearchService) obj;
                            Intrinsics.checkNotNullParameter(execute, "$this$execute");
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "//search");
                            SearchVTagInfo tagInfo = searchTagView.getTagInfo();
                            if (tagInfo != null) {
                                str3 = tagInfo.tagName;
                            } else {
                                str3 = null;
                            }
                            smartRouteBuildRoute.withParam("keyword", str3);
                            Aweme aweme4 = searchTagView.getAweme();
                            String str4 = "";
                            if (aweme4 == null || (aid3 = aweme4.getAid()) == null) {
                                aid3 = "";
                            }
                            smartRouteBuildRoute.withParam("group_id", aid3);
                            Aweme aweme5 = searchTagView.getAweme();
                            if (aweme5 != null && (authorUid2 = aweme5.getAuthorUid()) != null) {
                                str4 = authorUid2;
                            }
                            smartRouteBuildRoute.withParam("author_id", str4);
                            smartRouteBuildRoute.withParam("enter_from", strLJJIIJZLJL);
                            smartRouteBuildRoute.withParam("enter_from_second", "feed_pause_tag");
                            smartRouteBuildRoute.withParam("search_from", "pause_tag_click");
                            smartRouteBuildRoute.withParam("tab_status", 1);
                            smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
                            smartRouteBuildRoute.withParam("feed_play_duration", longRef.element);
                            smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
                            smartRouteBuildRoute.withParam("entrance_log", json);
                            smartRouteBuildRoute.open();
                            return null;
                        }
                    }).onFailure(AFLambdaS383S0000000_25.get$arr$(523));
                }
                searchTagView.LJ();
            } else if (Intrinsics.areEqual(str, "douyin_general_multi_modality_search")) {
                if (searchTagView.b.isDrawCircleTag()) {
                    ((Keva) SearchTagExitUtil.LIZ.getValue()).clear();
                    ((Keva) SearchTagExitUtil.LIZIZ.getValue()).clear();
                }
                if (searchTagView.getContext() instanceof FragmentActivity) {
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    Bitmap bitmap = searchTagView.o;
                    if (bitmap != null) {
                        searchTagView.LIZLLL(jCurrentTimeMillis, bitmap);
                    } else {
                        Aweme aweme4 = searchTagView.g;
                        if (aweme4 != null && aweme4.isMultiImage()) {
                            Function0<Bitmap> function0 = searchTagView.j;
                            if (function0 != null) {
                                bitmapInvoke = function0.invoke();
                            } else {
                                bitmapInvoke = null;
                            }
                            searchTagView.LIZLLL(jCurrentTimeMillis, bitmapInvoke);
                        } else {
                            FeedVideoSnapshotUtils.LIZ(searchTagView.i, searchTagView.k, searchTagView.getSearchFromByTagInfo(), true, null, null, new Function2<Bitmap, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView$openVisualSearch$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap2, Integer num) {
                                    num.intValue();
                                    searchTagView.LIZLLL(jCurrentTimeMillis, bitmap2);
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                    }
                }
                searchTagView.LJ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.visual.pause_tag.ui.SearchTagView$1", "com_ss_android_ugc_aweme_search_entrance_visual_pause_tag_ui_SearchTagView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$52(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        InterfaceC1188230guw mob;
        String type;
        String strW0;
        String strW02;
        String keyword;
        String searchType;
        SearchResultParam searchResultParamI0;
        String keyword2;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1188230guw mob2;
        InterfaceC1186810gse interfaceC1186810gse3;
        InterfaceC1188230guw mob3;
        SearchResultParam searchResultParamI02;
        List<RenderItem> childrenComponent;
        RenderItem renderItem;
        BusinessItem businessItem;
        InterfaceC1186810gse interfaceC1186810gse4;
        List<RenderItem> childrenComponent2;
        SelectStatusHelper selectStatusHelper;
        RenderItem renderItemLIZ = ((PoiFilterBoardView) aCListenerS63S0100000_26.l0).LIZ();
        String simpleName = null;
        if (renderItemLIZ != null && (childrenComponent2 = renderItemLIZ.getChildrenComponent()) != null) {
            PoiFilterBoardView poiFilterBoardView = (PoiFilterBoardView) aCListenerS63S0100000_26.l0;
            for (RenderItem renderItem2 : childrenComponent2) {
                FilterViewModel filterViewModel = poiFilterBoardView.b;
                if (filterViewModel != null && (selectStatusHelper = filterViewModel.l) != null) {
                    selectStatusHelper.LJIL(renderItem2.getStatusPath(), null, false);
                }
            }
        }
        FilterViewModel filterViewModel2 = ((PoiFilterBoardView) aCListenerS63S0100000_26.l0).b;
        if (filterViewModel2 != null && (interfaceC1186810gse4 = filterViewModel2.p) != null) {
            mob = interfaceC1186810gse4.getMob();
        } else {
            mob = null;
        }
        ClickSearchFilterMobEvent clickSearchFilterMobEvent = new ClickSearchFilterMobEvent();
        clickSearchFilterMobEvent.LJJI("button_type", "reset");
        RenderItem renderItemLIZ2 = ((PoiFilterBoardView) aCListenerS63S0100000_26.l0).LIZ();
        if (renderItemLIZ2 != null && (childrenComponent = renderItemLIZ2.getChildrenComponent()) != null && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(childrenComponent, 0)) != null && (businessItem = renderItem.getBusinessItem()) != null) {
            type = businessItem.getType();
        } else {
            type = null;
        }
        clickSearchFilterMobEvent.LJJI("filter_type", type);
        if (mob != null) {
            strW0 = mob.w0();
        } else {
            strW0 = null;
        }
        clickSearchFilterMobEvent.LJJLL(strW0);
        if (mob != null) {
            strW02 = mob.w0();
        } else {
            strW02 = null;
        }
        clickSearchFilterMobEvent.LJJLIIIJ(strW02);
        if (mob != null && (searchResultParamI02 = mob.i0()) != null) {
            keyword = searchResultParamI02.getKeyword();
        } else {
            keyword = null;
        }
        clickSearchFilterMobEvent.LJJZ(keyword);
        FilterViewModel filterViewModel3 = ((PoiFilterBoardView) aCListenerS63S0100000_26.l0).b;
        if (filterViewModel3 != null && (interfaceC1186810gse3 = filterViewModel3.p) != null && (mob3 = interfaceC1186810gse3.getMob()) != null) {
            searchType = mob3.getSearchType();
        } else {
            searchType = null;
        }
        clickSearchFilterMobEvent.LJLIIIL(searchType);
        clickSearchFilterMobEvent.post();
        FilterViewModel filterViewModel4 = ((PoiFilterBoardView) aCListenerS63S0100000_26.l0).b;
        if (filterViewModel4 != null && (interfaceC1186810gse2 = filterViewModel4.p) != null && (mob2 = interfaceC1186810gse2.getMob()) != null) {
            searchResultParamI0 = mob2.i0();
        } else {
            searchResultParamI0 = null;
        }
        SearchResultParam searchResultParam = new SearchResultParam();
        if (searchResultParamI0 != null) {
            keyword2 = searchResultParamI0.getKeyword();
        } else {
            keyword2 = null;
        }
        searchResultParam.setKeyword(keyword2);
        searchResultParam.setCurrentRenderItemDataId("hotel_filter_reset");
        searchResultParam.setHidden(true);
        searchResultParam.setDisableForecast(1);
        FilterViewModel filterViewModel5 = ((PoiFilterBoardView) aCListenerS63S0100000_26.l0).b;
        if (filterViewModel5 != null && (interfaceC1186810gse = filterViewModel5.p) != null) {
            Intrinsics.checkNotNull(searchResultParam);
            interfaceC1186810gse.search(false, true, searchResultParam, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.PoiFilterBoardView$getBoardContentView$1$4", "com_ss_android_ugc_aweme_search_filter_component_PoiFilterBoardView$getBoardContentView$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$53(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        InterfaceC1188230guw mob;
        String type;
        String strW0;
        String strW02;
        String keyword;
        String searchType;
        String strSubstring;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob2;
        SearchResultParam searchResultParamI0;
        List<RenderItem> childrenComponent;
        RenderItem renderItem;
        BusinessItem businessItem;
        InterfaceC1186810gse interfaceC1186810gse2;
        List<String> listLJJJLZIJ = ((PoiFilterBoardView) aCListenerS63S0100000_26.l0).LJJJLZIJ();
        FilterViewModel filterViewModel = ((PoiFilterBoardView) aCListenerS63S0100000_26.l0).b;
        String simpleName = null;
        if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null) {
            mob = interfaceC1186810gse2.getMob();
        } else {
            mob = null;
        }
        ClickSearchFilterMobEvent clickSearchFilterMobEvent = new ClickSearchFilterMobEvent();
        clickSearchFilterMobEvent.LJJI("button_type", "click_result_show");
        RenderItem renderItemLIZ = ((PoiFilterBoardView) aCListenerS63S0100000_26.l0).LIZ();
        if (renderItemLIZ != null && (childrenComponent = renderItemLIZ.getChildrenComponent()) != null && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(childrenComponent, 0)) != null && (businessItem = renderItem.getBusinessItem()) != null) {
            type = businessItem.getType();
        } else {
            type = null;
        }
        clickSearchFilterMobEvent.LJJI("filter_type", type);
        ArrayList arrayList = (ArrayList) listLJJJLZIJ;
        clickSearchFilterMobEvent.LJJI("filter_option_num", String.valueOf(arrayList.size()));
        if (mob != null) {
            strW0 = mob.w0();
        } else {
            strW0 = null;
        }
        clickSearchFilterMobEvent.LJJLL(strW0);
        if (mob != null) {
            strW02 = mob.w0();
        } else {
            strW02 = null;
        }
        clickSearchFilterMobEvent.LJJLIIIJ(strW02);
        if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
            keyword = searchResultParamI0.getKeyword();
        } else {
            keyword = null;
        }
        clickSearchFilterMobEvent.LJJZ(keyword);
        FilterViewModel filterViewModel2 = ((PoiFilterBoardView) aCListenerS63S0100000_26.l0).b;
        if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob2 = interfaceC1186810gse.getMob()) != null) {
            searchType = mob2.getSearchType();
        } else {
            searchType = null;
        }
        clickSearchFilterMobEvent.LJLIIIL(searchType);
        if (arrayList.size() > 0) {
            String string = listLJJJLZIJ.toString();
            int length = string.length();
            if (length < 2) {
                strSubstring = "";
            } else {
                strSubstring = string.substring(1, length - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            clickSearchFilterMobEvent.LJJI("filter_option_list", strSubstring);
        }
        clickSearchFilterMobEvent.post();
        FilterViewModel filterViewModel3 = ((PoiFilterBoardView) aCListenerS63S0100000_26.l0).b;
        if (filterViewModel3 != null) {
            filterViewModel3.Zk1(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.PoiFilterBoardView$getBoardContentView$1$5$1", "com_ss_android_ugc_aweme_search_filter_component_PoiFilterBoardView$getBoardContentView$1$5$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$55(Y.ACListenerS63S0100000_26 r8, android.view.View r9) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS63S0100000_26.LIZ$55(Y.ACListenerS63S0100000_26, android.view.View):void");
    }

    public static void LIZ$56(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        SearchEnterParam searchEnterParam;
        InterfaceC1188230guw mob;
        String searchType;
        String strW0;
        String strW02;
        String keyword;
        SearchResultParam searchResultParamI0;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob2;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1186810gse interfaceC1186810gse3;
        InterfaceC1188230guw mob3;
        SearchResultParam searchResultParamI02;
        aCListenerS63S0100000_26.getClass();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(UGFileUtilsKt.getContext(), "aweme://nearby/select/nearby");
        smartRouteBuildRoute.withParam("custom_style", true);
        smartRouteBuildRoute.withParam("hide_history", ((C1187710gu6) aCListenerS63S0100000_26.l0).LJIJJLI);
        ((C1187710gu6) aCListenerS63S0100000_26.l0).getClass();
        smartRouteBuildRoute.withParam("hide_hot_city", false);
        smartRouteBuildRoute.withParam("custom_hint", ((C1187710gu6) aCListenerS63S0100000_26.l0).LJIL);
        smartRouteBuildRoute.withParam("only_show_l2", ((C1187710gu6) aCListenerS63S0100000_26.l0).LJJ);
        smartRouteBuildRoute.withParam("business_type", 100);
        FilterViewModel filterViewModel = ((C1187710gu6) aCListenerS63S0100000_26.l0).LIZ;
        String simpleName = null;
        if (filterViewModel != null && (interfaceC1186810gse3 = filterViewModel.p) != null && (mob3 = interfaceC1186810gse3.getMob()) != null && (searchResultParamI02 = mob3.i0()) != null) {
            searchEnterParam = searchResultParamI02.getSearchEnterParam();
        } else {
            searchEnterParam = null;
        }
        if (C1187770guC.LIZJ(searchEnterParam)) {
            smartRouteBuildRoute.withParam("channel_type", 1);
        }
        smartRouteBuildRoute.open();
        FilterViewModel filterViewModel2 = ((C1187710gu6) aCListenerS63S0100000_26.l0).LIZ;
        if (filterViewModel2 != null && (interfaceC1186810gse2 = filterViewModel2.p) != null) {
            mob = interfaceC1186810gse2.getMob();
        } else {
            mob = null;
        }
        ClickSearchFilterMobEvent clickSearchFilterMobEvent = new ClickSearchFilterMobEvent();
        clickSearchFilterMobEvent.LJJI("filter_type", "by_city");
        clickSearchFilterMobEvent.LJJI("button_type", "open_filter");
        FilterViewModel filterViewModel3 = ((C1187710gu6) aCListenerS63S0100000_26.l0).LIZ;
        if (filterViewModel3 != null && (interfaceC1186810gse = filterViewModel3.p) != null && (mob2 = interfaceC1186810gse.getMob()) != null) {
            searchType = mob2.getSearchType();
        } else {
            searchType = null;
        }
        clickSearchFilterMobEvent.LJLIIIL(searchType);
        if (mob != null) {
            strW0 = mob.w0();
        } else {
            strW0 = null;
        }
        clickSearchFilterMobEvent.LJJLL(strW0);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (mob != null) {
            strW02 = mob.w0();
        } else {
            strW02 = null;
        }
        clickSearchFilterMobEvent.LJJLIIIJL(c882420Ycn.LJFF(strW02));
        if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
            keyword = searchResultParamI0.getKeyword();
        } else {
            keyword = null;
        }
        clickSearchFilterMobEvent.LJJZ(keyword);
        clickSearchFilterMobEvent.LJJI("is_hidden", ProfileManager.VERSION);
        clickSearchFilterMobEvent.post();
        new CitySelectPanelShowMobEvent().post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.pa.FilterMultiSelectWithBarPanel$updateBarView$1", "com_ss_android_ugc_aweme_search_filter_component_panel_FilterMultiSelectWithBarPanel$updateBarView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$58(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) throws JSONException {
        PhotoSearchResultFragment photoSearchResultFragment;
        FragmentActivity activity;
        PhotoEnterModel photoEnterModel;
        String enterFromSecond;
        String enterFrom;
        String groupId;
        JSONObject jSONObject;
        String strOptString;
        String videoGuideMall;
        String strOptString2;
        String middleInfoExtra;
        ScanPageParams scanPageParams;
        aCListenerS63S0100000_26.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && (activity = (photoSearchResultFragment = (PhotoSearchResultFragment) aCListenerS63S0100000_26.l0).getActivity()) != null) {
            PhotoSearchModel photoSearchModel = photoSearchResultFragment.g;
            if (photoSearchModel != null) {
                photoEnterModel = photoSearchModel.d;
            } else {
                photoEnterModel = null;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//search");
            smartRouteBuildRoute.withParam("enter_from", Utils.LIZIZ(photoEnterModel));
            smartRouteBuildRoute.withParam("search_style", "commodity_center");
            if (photoEnterModel != null) {
                enterFromSecond = photoEnterModel.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            smartRouteBuildRoute.withParam("enter_from_second", enterFromSecond);
            if (photoEnterModel != null) {
                enterFrom = photoEnterModel.getEnterFrom();
            } else {
                enterFrom = null;
            }
            smartRouteBuildRoute.withParam("search_from", enterFrom);
            if (photoEnterModel != null) {
                groupId = photoEnterModel.getGroupId();
            } else {
                groupId = null;
            }
            smartRouteBuildRoute.withParam("group_id", groupId);
            try {
                if (photoEnterModel != null && (scanPageParams = photoEnterModel.getScanPageParams()) != null) {
                    middleInfoExtra = scanPageParams.getMiddleInfoExtra();
                } else {
                    middleInfoExtra = null;
                }
                jSONObject = new JSONObject(middleInfoExtra);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.con4.pho9", "opsea", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            JSONObject jSONObject2 = C1171560gU3.LIZ;
            if (jSONObject2 != null) {
                strOptString = jSONObject2.optString("entrance");
            } else {
                strOptString = null;
            }
            if (Intrinsics.areEqual(strOptString, "trending_words_change")) {
                if (jSONObject2 != null) {
                    strOptString2 = jSONObject2.optString("pitaya_upload_info");
                } else {
                    strOptString2 = null;
                }
                jSONObject.putOpt("pitaya_upload_info", strOptString2);
            }
            if (photoEnterModel != null) {
                videoGuideMall = photoEnterModel.getVideoGuideMall();
            } else {
                videoGuideMall = null;
            }
            jSONObject.putOpt("video_guide_mall", videoGuideMall);
            smartRouteBuildRoute.withParam("middleInfoExtra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            smartRouteBuildRoute.open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis.res.con4.PhotoSearchResultFragment$inflatePhotoSearchTopLayoutOld$4$1", "com_ss_android_ugc_aweme_search_vision_result_content_PhotoSearchResultFragment$inflatePhotoSearchTopLayoutOld$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$60(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) throws JSONException {
        PhotoSearchResultV1Fragment photoSearchResultV1Fragment;
        FragmentActivity activity;
        PhotoEnterModel photoEnterModel;
        String enterFromSecond;
        String enterFrom;
        String groupId;
        JSONObject jSONObject;
        String strOptString;
        String videoGuideMall;
        String strOptString2;
        String middleInfoExtra;
        ScanPageParams scanPageParams;
        aCListenerS63S0100000_26.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && (activity = (photoSearchResultV1Fragment = (PhotoSearchResultV1Fragment) aCListenerS63S0100000_26.l0).getActivity()) != null) {
            PhotoSearchModelV1 photoSearchModelV1 = photoSearchResultV1Fragment.g;
            if (photoSearchModelV1 != null) {
                photoEnterModel = photoSearchModelV1.e;
            } else {
                photoEnterModel = null;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//search");
            smartRouteBuildRoute.withParam("enter_from", Utils.LIZIZ(photoEnterModel));
            smartRouteBuildRoute.withParam("search_style", "commodity_center");
            if (photoEnterModel != null) {
                enterFromSecond = photoEnterModel.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            smartRouteBuildRoute.withParam("enter_from_second", enterFromSecond);
            if (photoEnterModel != null) {
                enterFrom = photoEnterModel.getEnterFrom();
            } else {
                enterFrom = null;
            }
            smartRouteBuildRoute.withParam("search_from", enterFrom);
            if (photoEnterModel != null) {
                groupId = photoEnterModel.getGroupId();
            } else {
                groupId = null;
            }
            smartRouteBuildRoute.withParam("group_id", groupId);
            try {
                if (photoEnterModel != null && (scanPageParams = photoEnterModel.getScanPageParams()) != null) {
                    middleInfoExtra = scanPageParams.getMiddleInfoExtra();
                } else {
                    middleInfoExtra = null;
                }
                jSONObject = new JSONObject(middleInfoExtra);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.pho8", "opsea", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            JSONObject jSONObject2 = C1171560gU3.LIZ;
            if (jSONObject2 != null) {
                strOptString = jSONObject2.optString("entrance");
            } else {
                strOptString = null;
            }
            if (Intrinsics.areEqual(strOptString, "trending_words_change")) {
                if (jSONObject2 != null) {
                    strOptString2 = jSONObject2.optString("pitaya_upload_info");
                } else {
                    strOptString2 = null;
                }
                jSONObject.putOpt("pitaya_upload_info", strOptString2);
            }
            if (photoEnterModel != null) {
                videoGuideMall = photoEnterModel.getVideoGuideMall();
            } else {
                videoGuideMall = null;
            }
            jSONObject.putOpt("video_guide_mall", videoGuideMall);
            smartRouteBuildRoute.withParam("middleInfoExtra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            smartRouteBuildRoute.open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis.res.v1.PhotoSearchResultV1Fragment$inflatePhotoSearchTopLayoutOld$4$1", "com_ss_android_ugc_aweme_search_vision_result_v1_PhotoSearchResultV1Fragment$inflatePhotoSearchTopLayoutOld$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$63(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) throws JSONException {
        C1197400h9j c1197400h9j;
        FragmentActivity activity;
        PhotoEnterModel photoEnterModel;
        String enterFromSecond;
        String enterFrom;
        String groupId;
        JSONObject jSONObject;
        String strOptString;
        String videoGuideMall;
        String strOptString2;
        String middleInfoExtra;
        ScanPageParams scanPageParams;
        aCListenerS63S0100000_26.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && (activity = (c1197400h9j = (C1197400h9j) aCListenerS63S0100000_26.l0).getActivity()) != null) {
            C1197420h9l c1197420h9l = c1197400h9j.f;
            if (c1197420h9l != null) {
                photoEnterModel = c1197420h9l.d;
            } else {
                photoEnterModel = null;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//search");
            smartRouteBuildRoute.withParam("enter_from", Utils.LIZIZ(photoEnterModel));
            smartRouteBuildRoute.withParam("search_style", "commodity_center");
            if (photoEnterModel != null) {
                enterFromSecond = photoEnterModel.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            smartRouteBuildRoute.withParam("enter_from_second", enterFromSecond);
            if (photoEnterModel != null) {
                enterFrom = photoEnterModel.getEnterFrom();
            } else {
                enterFrom = null;
            }
            smartRouteBuildRoute.withParam("search_from", enterFrom);
            if (photoEnterModel != null) {
                groupId = photoEnterModel.getGroupId();
            } else {
                groupId = null;
            }
            smartRouteBuildRoute.withParam("group_id", groupId);
            try {
                if (photoEnterModel != null && (scanPageParams = photoEnterModel.getScanPageParams()) != null) {
                    middleInfoExtra = scanPageParams.getMiddleInfoExtra();
                } else {
                    middleInfoExtra = null;
                }
                jSONObject = new JSONObject(middleInfoExtra);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.vid33.vid34", "opsea", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            JSONObject jSONObject2 = C1171560gU3.LIZ;
            if (jSONObject2 != null) {
                strOptString = jSONObject2.optString("entrance");
            } else {
                strOptString = null;
            }
            if (Intrinsics.areEqual(strOptString, "trending_words_change")) {
                if (jSONObject2 != null) {
                    strOptString2 = jSONObject2.optString("pitaya_upload_info");
                } else {
                    strOptString2 = null;
                }
                jSONObject.putOpt("pitaya_upload_info", strOptString2);
            }
            if (photoEnterModel != null) {
                videoGuideMall = photoEnterModel.getVideoGuideMall();
            } else {
                videoGuideMall = null;
            }
            jSONObject.putOpt("video_guide_mall", videoGuideMall);
            smartRouteBuildRoute.withParam("middleInfoExtra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            smartRouteBuildRoute.open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis.vid33.VideoSearchResultFragment$inflatePhotoSearchTopLayoutOld$4$1", "com_ss_android_ugc_aweme_search_vision_videosearch_VideoSearchResultFragment$inflatePhotoSearchTopLayoutOld$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$64(Y.ACListenerS63S0100000_26 r16, android.view.View r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS63S0100000_26.LIZ$64(Y.ACListenerS63S0100000_26, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$67(Y.ACListenerS63S0100000_26 r9, android.view.View r10) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS63S0100000_26.LIZ$67(Y.ACListenerS63S0100000_26, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.0guQ] */
    public static void LIZ$73(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        Drawable drawable;
        Activity activity;
        final C1187590gtu c1187590gtu = (C1187590gtu) aCListenerS63S0100000_26.l0;
        BaseBoardTextView baseBoardTextView = c1187590gtu.f;
        Integer num = c1187590gtu.j;
        baseBoardTextView.a.setVisibility(0);
        IndicatorExternalsKt.LIZ(baseBoardTextView.a, DuxUnitExtensionKt.dp2px(16));
        C1044620dBJ.LJJJLL(baseBoardTextView.a, DuxUnitExtensionKt.dp2px(16));
        ImageView imageView = baseBoardTextView.a;
        if (baseBoardTextView.e) {
            if (num != null) {
                Context context = baseBoardTextView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                drawable = C1184560gp1.LIZJ(R.drawable.__res_0x7f0854ff, num.intValue(), context);
            } else {
                drawable = ContextCompat.getDrawable(baseBoardTextView.getContext(), R.drawable.__res_0x7f0854ff);
            }
        } else if (num != null) {
            Context context2 = baseBoardTextView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            drawable = C1184560gp1.LIZJ(R.drawable.__res_0x7f0854fc, num.intValue(), context2);
        } else {
            drawable = AppCompatResources.getDrawable(baseBoardTextView.getContext(), R.drawable.__res_0x7f0854fc);
        }
        RotatingDrawable rotatingDrawable = new RotatingDrawable(drawable);
        rotatingDrawable.start();
        imageView.setImageDrawable(rotatingDrawable);
        String simpleName = null;
        c1187590gtu.f.setMainTitleText((String) null);
        c1187590gtu.g.setMainTitleText("重新定位");
        if (c1187590gtu.j != null) {
            try {
                BaseBoardTextView baseBoardTextView2 = c1187590gtu.g;
                Context context3 = c1187590gtu.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                Integer num2 = c1187590gtu.j;
                Intrinsics.checkNotNull(num2);
                baseBoardTextView2.setMainTitleTextColor(Integer.valueOf(C1184560gp1.LIZIZ(context3, R.color.__res_0x7f060187, num2.intValue(), false)));
                BaseBoardTextView baseBoardTextView3 = c1187590gtu.g;
                Context context4 = c1187590gtu.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                Integer num3 = c1187590gtu.j;
                Intrinsics.checkNotNull(num3);
                baseBoardTextView3.LIZIZ(14, 14, 2, C1184560gp1.LIZJ(R.drawable.__res_0x7f085503, num3.intValue(), context4));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.loc14", "sesta1loa", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            BaseBoardTextView baseBoardTextView4 = c1187590gtu.g;
            Context context5 = c1187590gtu.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            baseBoardTextView4.setMainTitleTextColor(Integer.valueOf(C1187100gt7.LIZJ(R.color.__res_0x7f060187, context5)));
            c1187590gtu.g.LIZJ(14, 14, Integer.valueOf(R.drawable.__res_0x7f085503), 2);
        }
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            TimonTransmit.android_view_View_post(c1187590gtu.a, new RunnableC1187920guR(c1187590gtu));
        } else {
            IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
            Context context6 = c1187590gtu.a.getContext();
            if (context6 instanceof Activity) {
                activity = (Activity) context6;
            } else {
                activity = null;
            }
            iPoiServiceLLJJJJLIIL.LLIIIL(activity, c1187590gtu.i, new C15LU() { // from class: X.0guQ
                @Override // X.C15LU
                public final void onPermissionGranted() {
                    C1187590gtu c1187590gtu2 = c1187590gtu;
                    TimonTransmit.android_view_View_post(c1187590gtu2.a, new RunnableC1187920guR(c1187590gtu2));
                }

                @Override // X.C15LU
                public void onPermissionEvent(int i, String str) {
                    C20546815Lj.onPermissionEvent(this, i, str);
                }

                @Override // X.C15LU
                public final void LIZ(int i, String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    c1187590gtu.LJJIJL();
                }
            }, new C20545915La(true, true, new C15LT("开启定位授权，查看本地商品", "便于快速筛选本地的商品", "开启", "以后再说", null, 48), null));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.fi.com3.boa.LocationComponent$bind$2", "com_ss_android_ugc_aweme_search_filter_component_board_LocationComponent$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String simpleName;
        int height;
        ViewGroup viewGroup;
        C1179550ggw c1179550ggw = (C1179550ggw) aCListenerS63S0100000_26.l0;
        c1179550ggw.s = -1;
        if (!c1179550ggw.getPopWindow().LJII) {
            List<PoiClassFilterOptionStruct> listLJFF = c1179550ggw.LJFF();
            if (listLJFF != null) {
                if (c1179550ggw.LIZLLL()) {
                    C0YWQ.LIZ().storeBoolean("search_filter_tip_click", true);
                    c1179550ggw.LJIJ();
                }
                c1179550ggw.getPopWindow().LJFF(listLJFF);
            }
            int containerHeight = c1179550ggw.a.getContainerHeight() - c1179550ggw.getHeight();
            View view2 = c1179550ggw.q;
            if (view2 != null) {
                height = view2.getHeight();
            } else {
                height = 0;
            }
            int i = containerHeight - height;
            final C1180980gjF popWindow = c1179550ggw.getPopWindow();
            View view3 = c1179550ggw.q;
            if (!popWindow.LJI) {
                popWindow.LJIIJ = false;
                C900120ZCt.LIZ.getClass();
                ViewGroup viewGroup2 = popWindow.LJIIIIZZ;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(4);
                }
                if (i <= 0) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        popWindow.setHeight(-2);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popWindow, view3, 0, 0);
                } else {
                    popWindow.setHeight(i);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popWindow, view3, 8388691, 0, 0);
                }
                Animator animator = popWindow.LJIIZILJ;
                if (animator != null) {
                    animator.cancel();
                }
                Animator animator2 = popWindow.LJIJ;
                if (animator2 != null) {
                    animator2.cancel();
                }
                popWindow.LJI(popWindow.getHeight());
                if (C1175930gb6.LIZ() && (viewGroup = popWindow.LJIIIZ) != null) {
                    viewGroup.setVisibility(0);
                }
                View view4 = popWindow.LJ;
                if (view4 != null) {
                    TimonTransmit.android_view_View_post(view4, new Runnable() { // from class: X.0gh8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1180980gjF c1180980gjF = popWindow;
                            int[] iArr = new int[2];
                            int height2 = 0;
                            iArr[0] = 0;
                            if (C1175930gb6.LIZ()) {
                                C1180980gjF c1180980gjF2 = popWindow;
                                View view5 = c1180980gjF2.LJ;
                                if (view5 != null) {
                                    height2 = view5.getHeight();
                                }
                                height2 = c1180980gjF2.LIZLLL(height2);
                            } else {
                                View view6 = popWindow.LJ;
                                if (view6 != null) {
                                    height2 = view6.getHeight();
                                }
                            }
                            iArr[1] = height2;
                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
                            final C1180980gjF c1180980gjF3 = popWindow;
                            valueAnimatorOfInt.addUpdateListener(new AUListenerS211S0100000_26(c1180980gjF3, 44));
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0gh7
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    c1180980gjF3.LJI(-2);
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    c1180980gjF3.LJI = false;
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    C1180980gjF c1180980gjF4 = c1180980gjF3;
                                    c1180980gjF4.LJI = true;
                                    c1180980gjF4.LJII = true;
                                    ViewGroup viewGroup3 = c1180980gjF4.LJIIIIZZ;
                                    if (viewGroup3 != null) {
                                        viewGroup3.setVisibility(0);
                                    }
                                }
                            });
                            valueAnimatorOfInt.setDuration(100L);
                            valueAnimatorOfInt.setInterpolator(new AccelerateInterpolator());
                            valueAnimatorOfInt.start();
                            c1180980gjF.LJIJ = valueAnimatorOfInt;
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.5f);
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS193S0100000_6(popWindow, 24));
                            valueAnimatorOfFloat.setDuration(100L);
                            valueAnimatorOfFloat.start();
                        }
                    });
                }
            }
            c1179550ggw.p = true;
            c1179550ggw.LJIILIIL(true, false);
            c1179550ggw.LJIIL(c1179550ggw.LJIIIIZZ(c1179550ggw.f2991t), true);
            c1179550ggw.LJIIJ(true, false);
            PopWindowViewModel popWindowViewModel = c1179550ggw.i;
            if (popWindowViewModel != null) {
                popWindowViewModel.Zk1(true);
            }
            Context context = c1179550ggw.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C1219190his.LIZ((FragmentActivity) context).Zk1(false);
            View filterContainer = c1179550ggw.getFilterContainer();
            Lazy lazy = SearchTools.LIZ;
            filterContainer.announceForAccessibility(SearchTools.LJIILIIL(R.string.__res_0x7f110c0f));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchFilterView$2", "com_ss_android_ugc_aweme_discover_widget_SearchFilterView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$3(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) throws JSONException {
        String strLJ;
        int i;
        String str;
        C1351240l9r c1351240l9r = (C1351240l9r) aCListenerS63S0100000_26.l0;
        int i2 = C1351240l9r.S;
        String enterFrom = c1351240l9r.getEnterFrom();
        String eventType = c1351240l9r.q.getEventType();
        if (TextUtils.equals(eventType, "search_order_center") || TextUtils.equals(eventType, "search_good_things") || C1IUN.LIZJ.LLJJJIL(eventType)) {
            enterFrom = eventType;
        }
        if (c1351240l9r.TV()) {
            enterFrom = C1217830hgg.LIZLLL(c1351240l9r.q);
            strLJ = C1217830hgg.LJ(c1351240l9r.q);
        } else {
            strLJ = null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enter_from", enterFrom);
            if (strLJ != null) {
                jSONObject.put("enter_from_second", strLJ);
            }
            jSONObject.put("launch_type", SearchColdBootHelper.INSTANCE.getLaunchTypeValue());
            if (c1351240l9r.OV().b) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_half_screen", i);
            if (c1351240l9r.OV().a) {
                str = "input";
            } else {
                str = "icon";
            }
            jSONObject.put("search_entrance_style", str);
            ISearchGoldService iSearchGoldServiceLLLLZI = C1IUN.LIZJ.LLLLZI();
            jSONObject.put("is_coin", iSearchGoldServiceLLLLZI.getGoldTypeMobParam("search"));
            jSONObject.put("is_ad_coin", iSearchGoldServiceLLLLZI.getGoldTypeMobParam("search_ad"));
            jSONObject.put("is_ecom_coin", iSearchGoldServiceLLLLZI.getGoldTypeMobParam("search_ecom"));
            jSONObject.put("task_type", iSearchGoldServiceLLLLZI.getGoldTaskTypeParam());
            jSONObject.put("life_trace_params", GsonUtil.toJson(C2401111IsM.LIZIZ.LIZLLL()));
            c1351240l9r.KV().LJJLIIIJ(jSONObject, "pull_search");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.det1", "mpulsea", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ApmAgent.monitorEvent("pull_search", jSONObject, null, null);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pull_search", jSONObject, "com.ss.android.ugc.aweme.detail.ui.DetailPageFragment", "com.ss.android.ugc.aweme.detail.ui.DetailPageFragment", "mobPullSearch", "()V", "0");
        C1281390jLC c1281390jLC = new C1281390jLC("video_detail", "click", null);
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.ss.android.ugc.aweme.search_lite_plugin"}, c1281390jLC);
        AsyncService asyncServiceFrom = AsyncService.from(ISearchService.class);
        asyncServiceFrom.withDialog(c1351240l9r.getActivity());
        asyncServiceFrom.setSnapshot(c1281390jLC);
        asyncServiceFrom.execute(new AObjectS194S0200000_26(c1351240l9r, view, 0));
        if (view == c1351240l9r.OV().c && c1351240l9r.OV().b) {
            c1351240l9r.OV().b = false;
        }
    }

    public static void LIZ$45(ACListenerS63S0100000_26 aCListenerS63S0100000_26, View view) {
        String str;
        String strLIZ;
        String str2;
        C1201420hGD c1201420hGD;
        FeedPauseFeedInfo feedPauseFeedInfo;
        UrlModel urlModelLJ;
        C1201420hGD c1201420hGD2;
        FeedPauseFeedInfo feedPauseFeedInfo2;
        String strLIZ2;
        String str3;
        String str4;
        String strLIZ3;
        String str5;
        C1201420hGD c1201420hGD3;
        FeedPauseFeedInfo feedPauseFeedInfo3;
        C1201420hGD c1201420hGD4;
        C1201420hGD c1201420hGD5;
        C1201600hGV c1201600hGV;
        NextLiveData<Unit> nextLiveData;
        UrlModel urlModelLIZIZ;
        C1201420hGD c1201420hGD6;
        FeedPauseFeedInfo feedPauseFeedInfo4;
        C1201420hGD c1201420hGD7;
        FeedPauseFeedInfo feedPauseFeedInfo5;
        byte[] bArr;
        C1201600hGV c1201600hGV2;
        MutableLiveData<C439001gX> mutableLiveData;
        C439001gX value;
        String strLIZ4;
        C1201420hGD c1201420hGD8;
        FeedPauseFeedInfo feedPauseFeedInfo6;
        C1201420hGD c1201420hGD9;
        C1201600hGV c1201600hGV3;
        AiRSViewModel aiRSViewModelT = ((RSItemPresenter) aCListenerS63S0100000_26.l0).T();
        if (aiRSViewModelT != null && (c1201600hGV3 = aiRSViewModelT.a) != null) {
            c1201600hGV3.j = true;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((RSItemPresenter) aCListenerS63S0100000_26.l0).getView().getContext(), "//search/aigc");
        AiRSViewModel aiRSViewModelT2 = ((RSItemPresenter) aCListenerS63S0100000_26.l0).T();
        String simpleName = null;
        if (aiRSViewModelT2 != null && (c1201420hGD9 = aiRSViewModelT2.b) != null) {
            str = c1201420hGD9.LIZIZ;
        } else {
            str = null;
        }
        smartRouteBuildRoute.withParam("enter_from", str);
        smartRouteBuildRoute.withParam("enter_from_second", "feed_pause_middle_page");
        smartRouteBuildRoute.withParam("search_keyword", ((RSItemPresenter) aCListenerS63S0100000_26.l0).a.LIZ());
        AiRSViewModel aiRSViewModelT3 = ((RSItemPresenter) aCListenerS63S0100000_26.l0).T();
        if (aiRSViewModelT3 != null && (c1201420hGD8 = aiRSViewModelT3.b) != null && (feedPauseFeedInfo6 = c1201420hGD8.LJ) != null) {
            strLIZ = feedPauseFeedInfo6.LIZ();
        } else {
            strLIZ = null;
        }
        smartRouteBuildRoute.withParam("group_id", strLIZ);
        if (((RSItemPresenter) aCListenerS63S0100000_26.l0).a.LIZIZ()) {
            str2 = "pause_recom_pic";
        } else {
            str2 = "pause_recom_text";
        }
        smartRouteBuildRoute.withParam("enter_method", str2);
        smartRouteBuildRoute.withParam("enter_type", "full_screen");
        RSItemPresenter rSItemPresenter = (RSItemPresenter) aCListenerS63S0100000_26.l0;
        AiRSViewModel aiRSViewModelT4 = rSItemPresenter.T();
        if (aiRSViewModelT4 != null && (c1201600hGV2 = aiRSViewModelT4.a) != null && (mutableLiveData = c1201600hGV2.b) != null && (value = mutableLiveData.getValue()) != null && (strLIZ4 = value.LIZ()) != null) {
            HashMap map = new HashMap();
            map.put("ai_video_recom_rs_logid", strLIZ4);
            smartRouteBuildRoute.withParam("request_params_extra", GsonUtil.toJson(map));
        }
        if (rSItemPresenter.a.LIZIZ()) {
            AiRSViewModel aiRSViewModelT5 = rSItemPresenter.T();
            if (aiRSViewModelT5 != null && (c1201420hGD7 = aiRSViewModelT5.b) != null && (feedPauseFeedInfo5 = c1201420hGD7.LJ) != null && (bArr = feedPauseFeedInfo5.LJI) != null) {
                smartRouteBuildRoute.withParam("image_info_bitmap", bArr);
            }
            AiRSViewModel aiRSViewModelT6 = rSItemPresenter.T();
            if (aiRSViewModelT6 != null && ((urlModelLIZIZ = aiRSViewModelT6.c) != null || ((c1201420hGD6 = aiRSViewModelT6.b) != null && (feedPauseFeedInfo4 = c1201420hGD6.LJ) != null && (urlModelLIZIZ = feedPauseFeedInfo4.LIZIZ()) != null))) {
                smartRouteBuildRoute.withParam("image_info", GsonUtil.toJson(urlModelLIZIZ));
            }
        } else {
            AiRSViewModel aiRSViewModelT7 = rSItemPresenter.T();
            if (aiRSViewModelT7 != null && (c1201420hGD2 = aiRSViewModelT7.b) != null && (feedPauseFeedInfo2 = c1201420hGD2.LJ) != null && (strLIZ2 = feedPauseFeedInfo2.LIZ()) != null) {
                smartRouteBuildRoute.withParam("ai_search_video_id", strLIZ2);
            }
            AiRSViewModel aiRSViewModelT8 = rSItemPresenter.T();
            if (aiRSViewModelT8 != null && (c1201420hGD = aiRSViewModelT8.b) != null && (feedPauseFeedInfo = c1201420hGD.LJ) != null && (urlModelLJ = feedPauseFeedInfo.LJ()) != null) {
                smartRouteBuildRoute.withParam("ai_search_video_cover_info", GsonUtil.toJson(urlModelLJ));
            }
        }
        smartRouteBuildRoute.open();
        AiRSViewModel aiRSViewModelT9 = ((RSItemPresenter) aCListenerS63S0100000_26.l0).T();
        if (aiRSViewModelT9 != null && (c1201600hGV = aiRSViewModelT9.a) != null && (nextLiveData = c1201600hGV.n) != null) {
            nextLiveData.postValue(Unit.INSTANCE);
        }
        SearchAiTrendingWordsClickEvent searchAiTrendingWordsClickEvent = new SearchAiTrendingWordsClickEvent();
        AiRSViewModel aiRSViewModelT10 = ((RSItemPresenter) aCListenerS63S0100000_26.l0).T();
        if (aiRSViewModelT10 != null && (c1201420hGD5 = aiRSViewModelT10.b) != null) {
            str3 = c1201420hGD5.LIZIZ;
        } else {
            str3 = null;
        }
        searchAiTrendingWordsClickEvent.LJJIJIIJI(str3);
        AiRSViewModel aiRSViewModelT11 = ((RSItemPresenter) aCListenerS63S0100000_26.l0).T();
        if (aiRSViewModelT11 != null && (c1201420hGD4 = aiRSViewModelT11.b) != null) {
            str4 = c1201420hGD4.LIZJ;
        } else {
            str4 = null;
        }
        searchAiTrendingWordsClickEvent.LJJJLL(str4);
        AiRSViewModel aiRSViewModelT12 = ((RSItemPresenter) aCListenerS63S0100000_26.l0).T();
        if (aiRSViewModelT12 != null && (c1201420hGD3 = aiRSViewModelT12.b) != null && (feedPauseFeedInfo3 = c1201420hGD3.LJ) != null) {
            strLIZ3 = feedPauseFeedInfo3.LIZ();
        } else {
            strLIZ3 = null;
        }
        searchAiTrendingWordsClickEvent.LJJIJIIJIL(strLIZ3);
        if (((RSItemPresenter) aCListenerS63S0100000_26.l0).a.LIZIZ()) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        searchAiTrendingWordsClickEvent.LJJI("has_pic", str5);
        searchAiTrendingWordsClickEvent.LJJI("search_position", "feed_pause_middle_page");
        Intrinsics.checkNotNull(searchAiTrendingWordsClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiTrendingEvent");
        searchAiTrendingWordsClickEvent.LJJI("words_content", ((RSItemPresenter) aCListenerS63S0100000_26.l0).a.LIZ());
        searchAiTrendingWordsClickEvent.LJJI("words_position", String.valueOf(((RSItemPresenter) aCListenerS63S0100000_26.l0).c));
        searchAiTrendingWordsClickEvent.LJJI("words_source", "ai_video_recom");
        Intrinsics.checkNotNull(searchAiTrendingWordsClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiTrendingEvent");
        searchAiTrendingWordsClickEvent.LJJIIZ(C897670Z3i.LIZ(((RSItemPresenter) aCListenerS63S0100000_26.l0).getQContext().getUiManager().getFragment(), "a1128.b076101.c941629"));
        searchAiTrendingWordsClickEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ5 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS63S0100000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ5);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.rs.RSItemPresenter$onBind$4", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_feedpause_middlepage_rs_RSItemPresenter$onBind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$66(Y.ACListenerS63S0100000_26 r28, android.view.View r29) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS63S0100000_26.LIZ$66(Y.ACListenerS63S0100000_26, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$37(Y.ACListenerS63S0100000_26 r23, android.view.View r24) {
        /*
            Method dump skipped, instructions count: 1114
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS63S0100000_26.LIZ$37(Y.ACListenerS63S0100000_26, android.view.View):void");
    }
}
