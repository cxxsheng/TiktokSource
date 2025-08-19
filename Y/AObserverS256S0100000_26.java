package Y;

import O.O;
import X.AbstractC1190590gyk;
import X.AbstractC1206410hOG;
import X.C014H;
import X.C02Q0;
import X.C03BU;
import X.C03UJ;
import X.C08NC;
import X.C099T;
import X.C0CVW;
import X.C0YNH;
import X.C0Z4H;
import X.C0Z91;
import X.C0ZHI;
import X.C0ZHL;
import X.C1047503wU;
import X.C10867046s;
import X.C1163010gGG;
import X.C1171180gTR;
import X.C1172030gUo;
import X.C1172670gVq;
import X.C1172680gVr;
import X.C1172690gVs;
import X.C1174280gYR;
import X.C1175010gZc;
import X.C1175040gZf;
import X.C1175810gau;
import X.C1180040ghj;
import X.C1180050ghk;
import X.C1181120gjT;
import X.C1181130gjU;
import X.C1182040gkx;
import X.C1182400glX;
import X.C1182410glY;
import X.C1182520glj;
import X.C1182640glv;
import X.C1182760gm7;
import X.C1182880gmJ;
import X.C1182900gmL;
import X.C1183260gmv;
import X.C1184770gpM;
import X.C1184790gpO;
import X.C1187770guC;
import X.C1190600gyl;
import X.C1190610gym;
import X.C1190630gyo;
import X.C1190670gys;
import X.C1193490h3Q;
import X.C1193520h3T;
import X.C1194860h5d;
import X.C1195140h65;
import X.C1195150h66;
import X.C1200500hEj;
import X.C1201600hGV;
import X.C1201690hGe;
import X.C1201820hGr;
import X.C1202090hHI;
import X.C1202310hHe;
import X.C1202330hHg;
import X.C1202640hIB;
import X.C1202650hIC;
import X.C1202830hIU;
import X.C1202900hIb;
import X.C1203040hIp;
import X.C1203850hK8;
import X.C1204110hKY;
import X.C1205020hM1;
import X.C1205090hM8;
import X.C1205480hMl;
import X.C1206020hNd;
import X.C1206250hO0;
import X.C1207510hQ2;
import X.C1208270hRG;
import X.C1208330hRM;
import X.C1208520hRf;
import X.C1208560hRj;
import X.C1209290hSu;
import X.C1209300hSv;
import X.C1209330hSy;
import X.C1209560hTL;
import X.C1209580hTN;
import X.C1223410hpg;
import X.C1226430huY;
import X.C1230420i0z;
import X.C20234413zf;
import X.C21050086j;
import X.C3263018g;
import X.C517530KBg;
import X.C858760Xfj;
import X.C867790XuI;
import X.C874120YAt;
import X.C881690Ybc;
import X.C883510YeY;
import X.C890840YqN;
import X.C893960YvP;
import X.C899440ZAd;
import X.C938603ev;
import X.C960420azV;
import X.C972450bIu;
import X.InterfaceC1174800gZH;
import X.InterfaceC1175240gZz;
import X.InterfaceC1178390gf4;
import X.InterfaceC1181990gks;
import X.InterfaceC1182210glE;
import X.InterfaceC1190580gyj;
import X.InterfaceC1195200h6B;
import X.InterfaceC1195860h7F;
import X.InterfaceC1202430hHq;
import X.InterfaceC1202680hIF;
import X.InterfaceC1202820hIT;
import X.InterfaceC1203780hK1;
import X.InterfaceC1206260hO1;
import X.InterfaceC1208950hSM;
import X.InterfaceC1208960hSN;
import X.InterfaceC1208980hSP;
import X.InterfaceC1209350hT0;
import X.InterfaceC21538819Ax;
import X.InterfaceC889820Yoj;
import X.InterfaceC889970Yoy;
import X.InterfaceC897950Z4k;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtTextLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.PhotosDetailContainerFragment;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.Gson;
import com.lynx.tasm.LynxUpdateMeta;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ai.lynx.AiInputLynxCard;
import com.ss.android.ugc.aweme.ai.model.AiInputBoxModel;
import com.ss.android.ugc.aweme.ai.presenter.ECAiSearchInputBarPresenter;
import com.ss.android.ugc.aweme.ai.presenter.ECAiSearchResultListPresenter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.ViewPagerFragmentComponent;
import com.ss.android.ugc.aweme.discover.commodity.absettings.ECSearchTabFilterExperimrnt;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.PageData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.SuspensionLayer;
import com.ss.android.ugc.aweme.discover.commodity.helper.CommodityHasMoreTabHelper;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.status.UIInfoStatus;
import com.ss.android.ugc.aweme.discover.commodity.view.SearchNoResultView;
import com.ss.android.ugc.aweme.discover.hotspot_ai.HotSpotDynamicTab;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchClickLinkConfig;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.discover.ui.status.SearchStatusName;
import com.ss.android.ugc.aweme.discover.ui.visionsearch.SearchFilterViewHelper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.experiment.OpenPushFeedEncryptExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.ClickDescLayerMaskPopViewFragment;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPopupWindow;
import com.ss.android.ugc.aweme.feed.search_article.presenter.FeedLongArticleLynxPresenter;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.newhubble.ability.EventType;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiInputHotZoneExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBarAiConfig;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.canvas.presenter.AiCanvasSwitchPresenter;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.error.AiErrorComponentModule;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.input.copilotpanel.CopilotPanelPresenter;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.AiOperationComponentModule;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextMarkdownControlPresenter;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextTypingPresenter;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.viewmodel.AiTextTypeWriterState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.second_page.NewUserSecondPageAdapter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.mix.MixCommandInterceptor;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.drawer.AiDrawerHistoryAbility;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiStreamState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.PageSwitchAction;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.ui.SearchAiOriginalActivity;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.input.voice.HandleVoiceInputContainerPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.QueryImageStatePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.error.AiErrorPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.AiTextCard;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.AiTextCardState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.AiErrorUiPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.AiDataHolderViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.deepthink.SearchAiDeepThinkModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.pullloadmore.AiHistoryPullLoadMoreModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.stream.AiStreamTypingStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchResultShowEvent;
import com.ss.android.ugc.aweme.search.ai.typewriter.ITypeWriterService;
import com.ss.android.ugc.aweme.search.common.ab.ECSearchABSkeletonDiagramView;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.filter.FilterSelectStatusViewModel;
import com.ss.android.ugc.aweme.search.common.list.ESCommonList;
import com.ss.android.ugc.aweme.search.common.list.ESCommonListAdapter;
import com.ss.android.ugc.aweme.search.common.result.ECSearchEmptyView;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter;
import com.ss.android.ugc.aweme.search.common.result.LoadStatus;
import com.ss.android.ugc.aweme.search.common.result.RefreshTrigger;
import com.ss.android.ugc.aweme.search.common.tab.ECTabFeedManager;
import com.ss.android.ugc.aweme.search.common.tab.guide.ECTabGuideHelper;
import com.ss.android.ugc.aweme.search.common.viewpager.customview.ECLazyRtlViewPager;
import com.ss.android.ugc.aweme.search.component.framework.viewmodel.ComponentAttachState;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.search.component.ui.input.voice.AiInputVoiceRecordingPresenter;
import com.ss.android.ugc.aweme.search.container.MemoryMonitorAbility;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.SearchAbilityDispatcher;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.VideoSearchTagPresenter;
import com.ss.android.ugc.aweme.search.filter.good.SkeletonCroppedImageView;
import com.ss.android.ugc.aweme.search.model.QueryContentType;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper;
import com.ss.android.ugc.aweme.search.tabguide.model.GuideIconInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.IconInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.TabGuideDataFromByteSync;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagContainerFixAB;
import com.ss.android.ugc.aweme.search.visualsearch.ability.VisualMemoryMonitorAbility;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchResultMainFragment;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchResultPanelFragment;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.holder.MixCircleBackgroundHolder;
import com.ss.android.ugc.aweme.search.visualsearch.ui.DrawCircleView;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualResultState;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleProfileScrollManagerPresenter;
import com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings;
import com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS602S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class AObserverS256S0100000_26 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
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
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onChanged$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onChanged$47(this, obj);
                break;
            case 48:
                onChanged$48(this, obj);
                break;
            case 49:
                onChanged$49(this, obj);
                break;
            case 50:
                onChanged$50(this, obj);
                break;
            case 51:
                onChanged$51(this, obj);
                break;
            case 52:
                onChanged$52(this, obj);
                break;
            case 53:
                onChanged$53(this, obj);
                break;
            case 54:
                onChanged$54(this, obj);
                break;
            case 55:
                onChanged$55(this, obj);
                break;
            case 56:
                onChanged$56(this, obj);
                break;
            case 57:
                onChanged$57(this, obj);
                break;
            case 58:
                onChanged$58(this, obj);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onChanged$59(this, obj);
                break;
            case 60:
                onChanged$60(this, obj);
                break;
            case 61:
                onChanged$61(this, obj);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onChanged$62(this, obj);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onChanged$63(this, obj);
                break;
            case 64:
                onChanged$64(this, obj);
                break;
            case 65:
                onChanged$65(this, obj);
                break;
            case 66:
                onChanged$66(this, obj);
                break;
            case 67:
                onChanged$67(this, obj);
                break;
            case 68:
                onChanged$68(this, obj);
                break;
            case 69:
                onChanged$69(this, obj);
                break;
            case 70:
                onChanged$70(this, obj);
                break;
            case 71:
                onChanged$71(this, obj);
                break;
            case 72:
                onChanged$72(this, obj);
                break;
            case 73:
                onChanged$73(this, obj);
                break;
            case 74:
                onChanged$74(this, obj);
                break;
            case 75:
                onChanged$75(this, obj);
                break;
            case 76:
                onChanged$76(this, obj);
                break;
            case 77:
                onChanged$77(this, obj);
                break;
            case 78:
                onChanged$78(this, obj);
                break;
            case 79:
                onChanged$79(this, obj);
                break;
            case 80:
                onChanged$80(this, obj);
                break;
            case 81:
                onChanged$81(this, obj);
                break;
            case 82:
                onChanged$82(this, obj);
                break;
            case 83:
                onChanged$83(this, obj);
                break;
            case 84:
                onChanged$84(this, obj);
                break;
            case 85:
                onChanged$85(this, obj);
                break;
            case 86:
                onChanged$86(this, obj);
                break;
            case 87:
                onChanged$87(this, obj);
                break;
            case 88:
                onChanged$88(this, obj);
                break;
            case 89:
                onChanged$89(this, obj);
                break;
            case 90:
                onChanged$90(this, obj);
                break;
            case 91:
                onChanged$91(this, obj);
                break;
            case 92:
                onChanged$92(this, obj);
                break;
            case 93:
                onChanged$93(this, obj);
                break;
            case 94:
                onChanged$94(this, obj);
                break;
            case 95:
                onChanged$95(this, obj);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                onChanged$96(this, obj);
                break;
            case 97:
                onChanged$97(this, obj);
                break;
            case 98:
                onChanged$98(this, obj);
                break;
            case 99:
                onChanged$99(this, obj);
                break;
            case 100:
                onChanged$100(this, obj);
                break;
            case 101:
                onChanged$101(this, obj);
                break;
            case 102:
                onChanged$102(this, obj);
                break;
            case 103:
                onChanged$103(this, obj);
                break;
            case 104:
                onChanged$104(this, obj);
                break;
        }
    }

    public static final void onChanged$50(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        ((C1202090hHI) aObserverS256S0100000_26.l0).U();
    }

    public static final void onChanged$51(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        ((C1202090hHI) aObserverS256S0100000_26.l0).W();
    }

    public static final void onChanged$82(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        ((C1202830hIU) aObserverS256S0100000_26.l0).b0();
    }

    public static final void onChanged$83(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        ((C1202640hIB) aObserverS256S0100000_26.l0).b0();
    }

    public static final void onChanged$84(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        ((C1202640hIB) aObserverS256S0100000_26.l0).d0();
    }

    public static final void onChanged$86(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        ((C1202640hIB) aObserverS256S0100000_26.l0).LLLLII();
    }

    public static final void onChanged$87(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        ((C1202640hIB) aObserverS256S0100000_26.l0).c7();
    }

    public AObserverS256S0100000_26(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$12(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        int i = C1175810gau.P0;
        ((C1175810gau) aObserverS256S0100000_26.l0).hW((GuideIconInfo) obj);
    }

    public static final void onChanged$13(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        int i = C1175810gau.P0;
        ((C1175810gau) aObserverS256S0100000_26.l0).RV((TabGuideDataFromByteSync) obj);
    }

    public static final void onChanged$26(AObserverS256S0100000_26 aObserverS256S0100000_26, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PopupWindow popupWindow = ScreenshotPopupWindow.LIZ;
        ScreenshotPopupWindow.LIZIZ((PopupWindow) aObserverS256S0100000_26.l0);
    }

    public static final void onChanged$55(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        AiStreamState state = (AiStreamState) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        ((AbstractC1206410hOG) aObserverS256S0100000_26.l0).LJJLJ(state);
    }

    public static final void onChanged$76(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        SearchCommodityAggregateResponse it = (SearchCommodityAggregateResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).LLLI(it, true);
    }

    public static final void onChanged$93(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        ((Number) obj).intValue();
        ((VideoSearchTagPresenter) aObserverS256S0100000_26.l0).k0();
    }

    public static final void onChanged$98(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        ArrayList<C1195150h66> array = (ArrayList) obj;
        Intrinsics.checkNotNullParameter(array, "array");
        ((MixCircleBackgroundHolder) aObserverS256S0100000_26.l0).LJJIFFI(array);
    }

    public static final void onChanged$101(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        InterfaceC21538819Ax scrollChecker = (InterfaceC21538819Ax) obj;
        Intrinsics.checkNotNullParameter(scrollChecker, "scrollChecker");
        ScrollableViewPager scrollableViewPager = ((ArticleProfileScrollManagerPresenter) aObserverS256S0100000_26.l0).b;
        if (scrollableViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            scrollableViewPager = null;
        }
        scrollableViewPager.z4 = scrollChecker;
    }

    public static final void onChanged$102(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        ((Number) obj).intValue();
        ((CommonHorizonPresenter) aObserverS256S0100000_26.l0).a0().tryDismissInteractStickerPop();
    }

    public static final void onChanged$11(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1175810gau c1175810gau = (C1175810gau) aObserverS256S0100000_26.l0;
        int i = C1175810gau.P0;
        c1175810gau.getClass();
        c1175810gau.mW(!r2.booleanValue());
        c1175810gau.eW((Boolean) obj);
    }

    public static final void onChanged$14(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1175810gau c1175810gau = (C1175810gau) aObserverS256S0100000_26.l0;
        int i = C1175810gau.P0;
        c1175810gau.getClass();
        c1175810gau.mW(!r2.booleanValue());
        c1175810gau.eW((Boolean) obj);
    }

    public static final void onChanged$15(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        Integer num = (Integer) obj;
        DmtTabLayout dmtTabLayout = ((C1175810gau) aObserverS256S0100000_26.l0).f2986m;
        if (dmtTabLayout != null) {
            dmtTabLayout.setSelectedTabIndicatorColor(num.intValue());
        }
    }

    public static final void onChanged$18(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1175810gau c1175810gau = (C1175810gau) aObserverS256S0100000_26.l0;
        int i = C1175810gau.P0;
        c1175810gau.getClass();
        c1175810gau.sW(((Integer) obj).intValue(), c1175810gau.L.HB(), c1175810gau.L.U51());
    }

    public static final void onChanged$19(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1175810gau c1175810gau = (C1175810gau) aObserverS256S0100000_26.l0;
        int i = C1175810gau.P0;
        c1175810gau.getClass();
        c1175810gau.pW(((Integer) obj).intValue(), c1175810gau.L.getCanScroll().booleanValue());
    }

    public static final void onChanged$2(AObserverS256S0100000_26 aObserverS256S0100000_26, Object loadStatus) {
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        if (((ECAiSearchInputBarPresenter) aObserverS256S0100000_26.l0).getFragment().isAdded() && loadStatus == LoadStatus.Initialize) {
            ((ECAiSearchInputBarPresenter) aObserverS256S0100000_26.l0).LLJL();
        }
    }

    public static final void onChanged$20(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1175810gau c1175810gau = (C1175810gau) aObserverS256S0100000_26.l0;
        int i = C1175810gau.P0;
        c1175810gau.getClass();
        c1175810gau.rW(((Boolean) obj).booleanValue());
    }

    public static final void onChanged$21(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1175810gau c1175810gau = (C1175810gau) aObserverS256S0100000_26.l0;
        int i = C1175810gau.P0;
        c1175810gau.getClass();
        if (((Integer) obj).intValue() == 1) {
            c1175810gau.f2984X = Boolean.FALSE;
        }
    }

    public static final void onChanged$28(AObserverS256S0100000_26 aObserverS256S0100000_26, Object it) throws JSONException {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedLongArticleLynxPresenter feedLongArticleLynxPresenter = (FeedLongArticleLynxPresenter) aObserverS256S0100000_26.l0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "play");
        feedLongArticleLynxPresenter.W("playback", jSONObject);
    }

    public static final void onChanged$29(AObserverS256S0100000_26 aObserverS256S0100000_26, Object it) throws JSONException {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedLongArticleLynxPresenter feedLongArticleLynxPresenter = (FeedLongArticleLynxPresenter) aObserverS256S0100000_26.l0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "pause");
        feedLongArticleLynxPresenter.W("playback", jSONObject);
    }

    public static final void onChanged$30(AObserverS256S0100000_26 aObserverS256S0100000_26, Object it) throws JSONException {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedLongArticleLynxPresenter feedLongArticleLynxPresenter = (FeedLongArticleLynxPresenter) aObserverS256S0100000_26.l0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "play");
        feedLongArticleLynxPresenter.W("playback", jSONObject);
    }

    public static final void onChanged$31(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        ((Number) obj).intValue();
        ((FeedLongArticleLynxPresenter) aObserverS256S0100000_26.l0).X();
        ((FeedLongArticleLynxPresenter) aObserverS256S0100000_26.l0).V();
    }

    public static final void onChanged$35(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        NextLiveData<Boolean> nextLiveData;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1205480hMl c1205480hMlD0 = ((CopilotPanelPresenter) aObserverS256S0100000_26.l0).d0();
        if (c1205480hMlD0 != null && (nextLiveData = c1205480hMlD0.n) != null) {
            nextLiveData.setValue(Boolean.valueOf(zBooleanValue));
        }
    }

    public static final void onChanged$36(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((CopilotPanelPresenter) aObserverS256S0100000_26.l0).e0("OPTIONAL");
        }
    }

    public static final void onChanged$4(AObserverS256S0100000_26 aObserverS256S0100000_26, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((ECAiSearchInputBarPresenter) aObserverS256S0100000_26.l0).getFragment().isAdded()) {
            return;
        }
        ((ECAiSearchInputBarPresenter) aObserverS256S0100000_26.l0).LLJLILLLLZIIL(it);
    }

    public static final void onChanged$47(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C03BU c03bu = (C03BU) obj;
        if (c03bu != null) {
            ((AiDrawerHistoryAbility) aObserverS256S0100000_26.l0).LJIJ(c03bu);
            C1205020hM1 c1205020hM1LJIILLIIL = ((AiDrawerHistoryAbility) aObserverS256S0100000_26.l0).LJIILLIIL();
            if (c1205020hM1LJIILLIIL != null) {
                c1205020hM1LJIILLIIL.b.setValue(null);
            }
        }
    }

    public static final void onChanged$56(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1208560hRj c1208560hRj = (C1208560hRj) ((AiErrorPresenter) aObserverS256S0100000_26.l0).c.getValue();
        if (c1208560hRj != null) {
            c1208560hRj.a.setValue(Boolean.FALSE);
        }
    }

    public static final void onChanged$57(AObserverS256S0100000_26 aObserverS256S0100000_26, Object state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == AiTextCardState.END) {
            ((AiTextCard) aObserverS256S0100000_26.l0).LJJLJ(AiStreamState.GENERATE_FINISHED);
        }
    }

    public static final void onChanged$58(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        ((AiErrorUiPresenter) aObserverS256S0100000_26.l0).getQContext().getUiManager().setVisibility(AiErrorComponentModule.class, 8);
    }

    public static final void onChanged$59(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        ((C1208330hRM) aObserverS256S0100000_26.l0).getQContext().getUiManager().setVisibility(AiOperationComponentModule.class, 8);
    }

    public static final void onChanged$6(AObserverS256S0100000_26 aObserverS256S0100000_26, Object loadStatus) {
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        if (((C1182880gmJ) aObserverS256S0100000_26.l0).getFragment().isAdded() && loadStatus == LoadStatus.Initialize) {
            ((C1182880gmJ) aObserverS256S0100000_26.l0).LLJJL();
        }
    }

    public static final void onChanged$60(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        SearchAIInputEditBar searchAIInputEditBar;
        SearchAiViewModel searchAiViewModelLIZIZ = ((SearchAiDeepThinkModule) aObserverS256S0100000_26.l0).LIZIZ();
        if (searchAiViewModelLIZIZ != null && (searchAIInputEditBar = searchAiViewModelLIZIZ.E) != null) {
            searchAIInputEditBar.LJJII();
        }
        ((SearchAiDeepThinkModule) aObserverS256S0100000_26.l0).LIZJ();
    }

    public static final void onChanged$61(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        SearchAIInputEditBar searchAIInputEditBar;
        SearchAiViewModel searchAiViewModelLIZIZ = ((SearchAiDeepThinkModule) aObserverS256S0100000_26.l0).LIZIZ();
        if (searchAiViewModelLIZIZ != null && (searchAIInputEditBar = searchAiViewModelLIZIZ.E) != null) {
            searchAIInputEditBar.LJJII();
        }
        ((SearchAiDeepThinkModule) aObserverS256S0100000_26.l0).LJ();
    }

    public static final void onChanged$73(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            C1182900gmL c1182900gmL = (C1182900gmL) aObserverS256S0100000_26.l0;
            if (c1182900gmL.e) {
                c1182900gmL.e = false;
                c1182900gmL.LLJJL();
            }
        }
    }

    public static final void onChanged$8(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        InterfaceC21538819Ax scrollChecker = (InterfaceC21538819Ax) obj;
        Intrinsics.checkNotNullParameter(scrollChecker, "scrollChecker");
        ScrollableViewPager scrollableViewPager = ((ViewPagerFragmentComponent) aObserverS256S0100000_26.l0).f;
        if (scrollableViewPager != null) {
            scrollableViewPager.z4 = scrollChecker;
        }
    }

    public static final void onChanged$91(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((VideoSearchTagPresenter) aObserverS256S0100000_26.l0).i0();
        } else {
            ((VideoSearchTagPresenter) aObserverS256S0100000_26.l0).T(false);
        }
    }

    public static final void onChanged$96(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        DrawCircleView drawCircleView = ((MixCircleBackgroundHolder) aObserverS256S0100000_26.l0).LJJIJLIJ;
        if (drawCircleView != null) {
            drawCircleView.setNoRectFlag(zBooleanValue);
        }
        DrawCircleView drawCircleView2 = ((MixCircleBackgroundHolder) aObserverS256S0100000_26.l0).LJJIJLIJ;
        if (drawCircleView2 != null) {
            drawCircleView2.invalidate();
        }
    }

    public static final void onChanged$0(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        String str = (String) obj;
        C858760Xfj c858760Xfj = ((PhotosDetailContainerFragment) aObserverS256S0100000_26.l0).g;
        if (c858760Xfj != null) {
            if (!C02Q0.LIZ(c858760Xfj.f)) {
                c858760Xfj.LJJIJIL(str);
            } else {
                Task.call(new ACallableS16S1100000_26(c858760Xfj, str, 0), Task.UI_THREAD_EXECUTOR);
            }
        }
    }

    public static final void onChanged$10(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        String strLIZLLL;
        HotSpotDynamicTab hotSpotDynamicTab;
        HotSpotDynamicTab hotSpotDynamicTab2;
        if (((Boolean) obj).booleanValue()) {
            C1193490h3Q c1193490h3Q = (C1193490h3Q) aObserverS256S0100000_26.l0;
            C1193520h3T c1193520h3T = c1193490h3Q.LIZIZ;
            if (c1193520h3T != null && (hotSpotDynamicTab2 = c1193520h3T.b) != null) {
                c1193490h3Q.LIZJ(hotSpotDynamicTab2.LIZLLL());
                return;
            }
            return;
        }
        C1193490h3Q c1193490h3Q2 = (C1193490h3Q) aObserverS256S0100000_26.l0;
        C1193520h3T c1193520h3T2 = c1193490h3Q2.LIZIZ;
        if (c1193520h3T2 != null && (hotSpotDynamicTab = c1193520h3T2.b) != null) {
            strLIZLLL = hotSpotDynamicTab.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        c1193490h3Q2.LIZIZ(strLIZLLL);
    }

    public static final void onChanged$100(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C858760Xfj c858760Xfj;
        String str = (String) obj;
        ScrollableViewPager scrollableViewPager = ((ArticleProfileScrollManagerPresenter) aObserverS256S0100000_26.l0).b;
        if (scrollableViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            scrollableViewPager = null;
        }
        PagerAdapter adapter = scrollableViewPager.getAdapter();
        if ((adapter instanceof C858760Xfj) && (c858760Xfj = (C858760Xfj) adapter) != null) {
            if (!C02Q0.LIZ(c858760Xfj.f)) {
                c858760Xfj.LJJIJIL(str);
            } else {
                Task.call(new ACallableS16S1100000_26(c858760Xfj, str, 5), Task.UI_THREAD_EXECUTOR);
            }
        }
    }

    public static final void onChanged$23(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        String closeMethod = (String) obj;
        Intrinsics.checkNotNullParameter(closeMethod, "closeMethod");
        ((ClickDescLayerMaskPopViewFragment) aObserverS256S0100000_26.l0).titleToastCloseEvent(closeMethod);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ClickDescLayerMaskPopViewFragment$setDismissObserver$1$1_onChanged");
        final ClickDescLayerMaskPopViewFragment clickDescLayerMaskPopViewFragment = (ClickDescLayerMaskPopViewFragment) aObserverS256S0100000_26.l0;
        transmitHandler.post(new Runnable() { // from class: X.0i0m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                clickDescLayerMaskPopViewFragment.dismissAllowingStateLoss();
            }
        });
    }

    public static final void onChanged$24(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        if (((Number) obj).intValue() == ((C1230420i0z) aObserverS256S0100000_26.l0).getAdapterPosition()) {
            ((C1230420i0z) aObserverS256S0100000_26.l0).e.setVisibility(0);
        } else {
            ((C1230420i0z) aObserverS256S0100000_26.l0).e.setVisibility(8);
        }
    }

    public static final void onChanged$37(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        if (((Boolean) obj).booleanValue()) {
            C1205480hMl c1205480hMlD0 = ((CopilotPanelPresenter) aObserverS256S0100000_26.l0).d0();
            if (c1205480hMlD0 != null && (nextLiveData2 = c1205480hMlD0.f3067m) != null) {
                nextLiveData2.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        C1205480hMl c1205480hMlD02 = ((CopilotPanelPresenter) aObserverS256S0100000_26.l0).d0();
        if (c1205480hMlD02 == null || (nextLiveData = c1205480hMlD02.f3067m) == null) {
            return;
        }
        nextLiveData.setValue(Boolean.FALSE);
    }

    public static final void onChanged$38(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1208270hRG c1208270hRGW;
        C1184790gpO<C1209580hTN> c1184790gpO;
        if (obj != null && (c1208270hRGW = ((AiTextMarkdownControlPresenter) aObserverS256S0100000_26.l0).W()) != null && (c1184790gpO = c1208270hRGW.f) != null) {
            c1184790gpO.setValue(new C1209580hTN(((AiTextMarkdownControlPresenter) aObserverS256S0100000_26.l0).b0()));
        }
    }

    public static final void onChanged$49(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1226430huY c1226430huY;
        String str = (String) obj;
        if (str != null && (c1226430huY = ((SearchAiOriginalActivity) aObserverS256S0100000_26.l0).h) != null) {
            if (!C02Q0.LIZ(c1226430huY.g)) {
                c1226430huY.LJJIIJ(str);
            } else {
                Task.call(new ACallableS16S1100000_26(c1226430huY, str, 2), Task.UI_THREAD_EXECUTOR);
            }
        }
    }

    public static final void onChanged$53(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1184770gpM<Float> c1184770gpM;
        if (((Boolean) obj).booleanValue()) {
            ((QueryImageStatePresenter) aObserverS256S0100000_26.l0).b0();
            C1206020hNd c1206020hNdZ = ((QueryImageStatePresenter) aObserverS256S0100000_26.l0).Z();
            if (c1206020hNdZ != null && (c1184770gpM = c1206020hNdZ.a) != null) {
                c1184770gpM.setValue(Float.valueOf(1.0f));
            }
        }
    }

    public static final void onChanged$54(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1184770gpM<Float> c1184770gpM;
        float fFloatValue = ((Number) obj).floatValue();
        C1206020hNd c1206020hNdZ = ((QueryImageStatePresenter) aObserverS256S0100000_26.l0).Z();
        if (c1206020hNdZ != null && (c1184770gpM = c1206020hNdZ.a) != null) {
            if (fFloatValue > 0.0f) {
                c1184770gpM.setValue(Float.valueOf(fFloatValue));
            } else {
                if (fFloatValue > 0.0f || Intrinsics.areEqual(c1184770gpM.getValue(), 0.0f)) {
                    return;
                }
                c1184770gpM.setValue(Float.valueOf(0.0f));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003c A[PHI: r1
      0x003c: PHI (r1v1 long) = (r1v0 long), (r1v3 long) binds: [B:20:0x0039, B:8:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$62(Y.AObserverS256S0100000_26 r5, java.lang.Object r6) {
        /*
            X.0hH6 r6 = (X.C1201970hH6) r6
            X.0hN4 r4 = new X.0hN4
            if (r6 == 0) goto L37
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r0 = r6.LIZ
            if (r0 == 0) goto L37
            long r1 = r0.f12005m
        Lc:
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r0 = r6.LIZ
            if (r0 == 0) goto L3c
            int r3 = r0.a
        L12:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.dynamic.SearchAiDynamicModule r0 = (com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.dynamic.SearchAiDynamicModule) r0
            X.0ZHL r0 = r0.B0()
            if (r0 == 0) goto L2e
            android.content.Context r0 = r0.LIZ
            if (r0 == 0) goto L2e
            int r0 = r0.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto L30
        L2e:
            java.lang.String r0 = ""
        L30:
            r4.<init>(r1, r3, r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r4)
            return
        L37:
            r1 = 0
            if (r6 == 0) goto L3c
            goto Lc
        L3c:
            r3 = -1
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS256S0100000_26.onChanged$62(Y.AObserverS256S0100000_26, java.lang.Object):void");
    }

    public static final void onChanged$64(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        MutableLiveData<Boolean> mutableLiveData;
        if (((Boolean) obj).booleanValue()) {
            C0Z91 c0z91 = ((AiHistoryPullLoadMoreModule) aObserverS256S0100000_26.l0).g;
            if (c0z91 != null) {
                c0z91.setEnabled(true);
            }
            AiHistoryPullLoadMoreModule aiHistoryPullLoadMoreModule = (AiHistoryPullLoadMoreModule) aObserverS256S0100000_26.l0;
            C1204110hKY c1204110hKY = (C1204110hKY) aiHistoryPullLoadMoreModule.f.getValue();
            if (c1204110hKY != null && (mutableLiveData = c1204110hKY.a) != null) {
                mutableLiveData.removeObserver(aiHistoryPullLoadMoreModule.i);
            }
        }
    }

    public static final void onChanged$65(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C0Z91 c0z91;
        C899440ZAd result = (C899440ZAd) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        C0Z91 c0z912 = ((AiHistoryPullLoadMoreModule) aObserverS256S0100000_26.l0).g;
        if (c0z912 != null && c0z912.isRefreshing()) {
            LoadState loadState = result.LIZ;
            if ((loadState == LoadState.ERROR || loadState == LoadState.SUCCESS || loadState == LoadState.CANCEL) && (c0z91 = ((AiHistoryPullLoadMoreModule) aObserverS256S0100000_26.l0).g) != null) {
                c0z91.setRefreshing(false);
            }
        }
    }

    public static final void onChanged$7(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        Pair block = (Pair) obj;
        Intrinsics.checkNotNullParameter(block, "block");
        ScrollableViewPager scrollableViewPager = ((ViewPagerFragmentComponent) aObserverS256S0100000_26.l0).f;
        if (scrollableViewPager != null) {
            scrollableViewPager.LJJJJL((String) block.getSecond(), ((Boolean) block.getFirst()).booleanValue());
        }
    }

    public static final void onChanged$71(AObserverS256S0100000_26 aObserverS256S0100000_26, Object it) {
        SkeletonCroppedImageView skeletonCroppedImageView;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).a.L.hideKiwiSheetWindow();
        if (it != RefreshTrigger.SearchPullRefresh && !C014H.LIZLLL()) {
            ECSearchResultListPresenter eCSearchResultListPresenter = (ECSearchResultListPresenter) aObserverS256S0100000_26.l0;
            CoordinatorLayout coordinatorLayout = eCSearchResultListPresenter.y;
            if (coordinatorLayout != null) {
                coordinatorLayout.setVisibility(8);
            }
            InterfaceC1181990gks interfaceC1181990gksLLJLILLLLZIIL = eCSearchResultListPresenter.LLJLILLLLZIIL();
            if (interfaceC1181990gksLLJLILLLLZIIL != null && interfaceC1181990gksLLJLILLLLZIIL.LJIILIIL() && (skeletonCroppedImageView = eCSearchResultListPresenter.A) != null) {
                skeletonCroppedImageView.setVisibility(0);
            }
        }
    }

    public static final void onChanged$79(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1202650hIC c1202650hICZ;
        if (!((Boolean) obj).booleanValue() && (c1202650hICZ = ((C1202900hIb) aObserverS256S0100000_26.l0).Z()) != null && c1202650hICZ.Yk1()) {
            C1202900hIb c1202900hIb = (C1202900hIb) aObserverS256S0100000_26.l0;
            View view = c1202900hIb.k;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = c1202900hIb.k;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, null);
            }
        }
    }

    public static final void onChanged$81(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        MutableLiveData<C1202310hHe> mutableLiveData;
        if (!((Boolean) obj).booleanValue()) {
            ((C1202830hIU) aObserverS256S0100000_26.l0).b0();
            return;
        }
        C1203040hIp c1203040hIpV = ((C1202830hIU) aObserverS256S0100000_26.l0).V();
        if (c1203040hIpV == null || (mutableLiveData = c1203040hIpV.d) == null || mutableLiveData.getValue() == null) {
            return;
        }
        final C1202830hIU c1202830hIU = (C1202830hIU) aObserverS256S0100000_26.l0;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hIV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MutableLiveData<Boolean> mutableLiveData2;
                C1202270hHa c1202270hHaY = c1202830hIU.Y();
                if (c1202270hHaY != null && (mutableLiveData2 = c1202270hHaY.g) != null) {
                    mutableLiveData2.setValue(Boolean.TRUE);
                }
            }
        });
    }

    public static final void onChanged$85(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            SmartImageView smartImageView = ((C1202640hIB) aObserverS256S0100000_26.l0).i;
            if (smartImageView != null) {
                smartImageView.setVisibility(8);
                return;
            }
            return;
        }
        SmartImageView smartImageView2 = ((C1202640hIB) aObserverS256S0100000_26.l0).i;
        if (smartImageView2 == null) {
            return;
        }
        smartImageView2.setVisibility(0);
    }

    public static final void onChanged$89(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        AbstractC1190590gyk abstractC1190590gyk;
        List<SearchData> list;
        C1190610gym it = (C1190610gym) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == EventType.PRE_START_NEW_SEARCH && (abstractC1190590gyk = (AbstractC1190590gyk) ((VisualMemoryMonitorAbility) ((MemoryMonitorAbility) aObserverS256S0100000_26.l0)).d.getValue()) != null && (list = abstractC1190590gyk.a) != null && (!((ArrayList) list).isEmpty())) {
            MemoryMonitorAbility.LJIIIZ((MemoryMonitorAbility) aObserverS256S0100000_26.l0, "start_new_search");
        }
    }

    public static final void onChanged$9(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        String strLIZLLL;
        HotSpotDynamicTab hotSpotDynamicTab;
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 1 && iIntValue != 2 && iIntValue != 3) {
            ((C1193490h3Q) aObserverS256S0100000_26.l0).LJFF = false;
            return;
        }
        C1193490h3Q c1193490h3Q = (C1193490h3Q) aObserverS256S0100000_26.l0;
        C1193520h3T c1193520h3T = c1193490h3Q.LIZIZ;
        if (c1193520h3T != null && (hotSpotDynamicTab = c1193520h3T.b) != null) {
            strLIZLLL = hotSpotDynamicTab.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        c1193490h3Q.LIZIZ(strLIZLLL);
        ((C1193490h3Q) aObserverS256S0100000_26.l0).LJFF = true;
    }

    public static final void onChanged$90(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((VideoSearchTagPresenter) aObserverS256S0100000_26.l0).i0();
            VideoSearchTagPresenter videoSearchTagPresenter = (VideoSearchTagPresenter) aObserverS256S0100000_26.l0;
            videoSearchTagPresenter.h = -1.0f;
            videoSearchTagPresenter.i = null;
            videoSearchTagPresenter.k = new ArrayList<>();
            videoSearchTagPresenter.f12116m = 0;
        }
    }

    public static final void onChanged$99(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "pair");
        ScrollableViewPager scrollableViewPager = ((ArticleProfileScrollManagerPresenter) aObserverS256S0100000_26.l0).b;
        if (scrollableViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            scrollableViewPager = null;
        }
        scrollableViewPager.LJJJJL((String) pair.getSecond(), ((Boolean) pair.getFirst()).booleanValue());
    }

    public static final void onChanged$104(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        FragmentActivity fragmentActivity;
        AiDataHolderViewModel aiDataHolderViewModelLIZ;
        SearchAiStreamControlManageVM searchAiStreamControlManageVMLJIIIZ;
        C1190610gym event = (C1190610gym) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C1190600gyl.LIZ[event.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (searchAiStreamControlManageVMLJIIIZ = ((C1190670gys) aObserverS256S0100000_26.l0).LJIIIZ()) != null) {
                    SearchAiStreamControlManageVM.el1(searchAiStreamControlManageVMLJIIIZ, null, false, 1);
                    return;
                }
                return;
            }
            SearchAiStreamControlManageVM searchAiStreamControlManageVMLJIIIZ2 = ((C1190670gys) aObserverS256S0100000_26.l0).LJIIIZ();
            if (searchAiStreamControlManageVMLJIIIZ2 != null) {
                searchAiStreamControlManageVMLJIIIZ2.Yk1();
            }
            C1190630gyo c1190630gyo = ((C1190670gys) aObserverS256S0100000_26.l0).a;
            if (c1190630gyo == null || (fragmentActivity = c1190630gyo.LIZIZ) == null || (aiDataHolderViewModelLIZ = C517530KBg.LIZ(fragmentActivity)) == null) {
                return;
            }
            aiDataHolderViewModelLIZ.clear();
            return;
        }
        SearchAiStreamControlManageVM searchAiStreamControlManageVMLJIIIZ3 = ((C1190670gys) aObserverS256S0100000_26.l0).LJIIIZ();
        if (searchAiStreamControlManageVMLJIIIZ3 != null) {
            SearchAiStreamControlManageVM.el1(searchAiStreamControlManageVMLJIIIZ3, null, true, 1);
        }
        SearchAiStreamControlManageVM searchAiStreamControlManageVMLJIIIZ4 = ((C1190670gys) aObserverS256S0100000_26.l0).LJIIIZ();
        if (searchAiStreamControlManageVMLJIIIZ4 == null) {
            return;
        }
        searchAiStreamControlManageVMLJIIIZ4.c.setValue(null);
    }

    public static final void onChanged$17(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        BaseDiscoveryAndSearchFragment baseDiscoveryAndSearchFragment = (BaseDiscoveryAndSearchFragment) aObserverS256S0100000_26.l0;
        Integer num = (Integer) obj;
        baseDiscoveryAndSearchFragment.getClass();
        int i = C3263018g.LIZ;
        if (i == 1 || i == 2) {
            baseDiscoveryAndSearchFragment.zV(baseDiscoveryAndSearchFragment.f.getText());
        }
        ARunnableS362S0100000_26 aRunnableS362S0100000_26 = new ARunnableS362S0100000_26(baseDiscoveryAndSearchFragment, 4);
        if (C1163010gGG.LIZ(baseDiscoveryAndSearchFragment.getActivity())) {
            if (num.intValue() != baseDiscoveryAndSearchFragment.f9478J) {
                if (num.intValue() == 1) {
                    TimonTransmit.android_view_View_post(baseDiscoveryAndSearchFragment.c, aRunnableS362S0100000_26);
                } else if (num.intValue() == 2 && SearchInputBarAiConfig.LIZ().getMaxLine() > 1) {
                    TimonTransmit.android_view_View_post(baseDiscoveryAndSearchFragment.c, aRunnableS362S0100000_26);
                }
            }
        } else if (num.intValue() != baseDiscoveryAndSearchFragment.f9478J) {
            TimonTransmit.android_view_View_post(baseDiscoveryAndSearchFragment.c, aRunnableS362S0100000_26);
        }
        baseDiscoveryAndSearchFragment.f9478J = num.intValue();
    }

    public static final void onChanged$27(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) throws JSONException {
        if (((Boolean) obj).booleanValue()) {
            AnnieXLynxView annieXLynxView = ((FeedLongArticleLynxPresenter) aObserverS256S0100000_26.l0).c;
            if (annieXLynxView != null) {
                annieXLynxView.onShow();
            }
            FeedLongArticleLynxPresenter feedLongArticleLynxPresenter = (FeedLongArticleLynxPresenter) aObserverS256S0100000_26.l0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "start");
            feedLongArticleLynxPresenter.W("playback", jSONObject);
            return;
        }
        AnnieXLynxView annieXLynxView2 = ((FeedLongArticleLynxPresenter) aObserverS256S0100000_26.l0).c;
        if (annieXLynxView2 != null) {
            annieXLynxView2.onHide();
        }
        FeedLongArticleLynxPresenter feedLongArticleLynxPresenter2 = (FeedLongArticleLynxPresenter) aObserverS256S0100000_26.l0;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "stop");
        feedLongArticleLynxPresenter2.W("playback", jSONObject2);
        ((FeedLongArticleLynxPresenter) aObserverS256S0100000_26.l0).W("resetArticle", null);
    }

    public static final void onChanged$3(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) throws JSONException {
        if (!((ECAiSearchInputBarPresenter) aObserverS256S0100000_26.l0).getFragment().isAdded()) {
            return;
        }
        ECAiSearchInputBarPresenter eCAiSearchInputBarPresenter = (ECAiSearchInputBarPresenter) aObserverS256S0100000_26.l0;
        Intrinsics.checkNotNull(obj);
        C1181120gjT.LIZLLL("ECAiSearchInputBarPresenter", O.C("triggerInputForProductInquiry: data: ", FormatExtensionKtKt.toJSONString(obj)));
        if (eCAiSearchInputBarPresenter.c != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("data", obj);
                C1181120gjT.LIZLLL("ECAiSearchInputBarPresenter", O.C("triggerInputForProductInquiry: param: ", FormatExtensionKtKt.toJSONString(jSONObject)));
                AiInputLynxCard aiInputLynxCard = eCAiSearchInputBarPresenter.c;
                if (aiInputLynxCard != null) {
                    aiInputLynxCard.LIZIZ("triggerInputForProductInquiry", jSONObject);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.pre.ECAiSearchInputBarPresenter", "triggerInputForProductInquiry", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$34(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        boolean z;
        InterfaceC1208960hSN interfaceC1208960hSN;
        String str = (String) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentFoldIdObserver: ");
        sb.append(str);
        sb.append(" tabConfig is null: ");
        if (((AiCanvasSwitchPresenter) aObserverS256S0100000_26.l0).W() == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1200500hEj.LIZIZ("AiCanvasSwitchPresenter", StringBuilderCache.release(sb));
        if (str != null) {
            AiCanvasSwitchPresenter aiCanvasSwitchPresenter = (AiCanvasSwitchPresenter) aObserverS256S0100000_26.l0;
            C1208520hRf c1208520hRf = (C1208520hRf) aiCanvasSwitchPresenter.b;
            if (c1208520hRf != null && (interfaceC1208960hSN = c1208520hRf.LIZJ) != null) {
                interfaceC1208960hSN.LIZJ(str);
            }
            aiCanvasSwitchPresenter.Z(str);
        }
    }

    public static final void onChanged$39(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1184790gpO<AiTextTypeWriterState> c1184790gpO;
        if (obj == AiStreamTypingStateValue.PAUSE) {
            AiTextTypingPresenter aiTextTypingPresenter = ((AiTextMarkdownControlPresenter) aObserverS256S0100000_26.l0).i;
            if (aiTextTypingPresenter != null) {
                Lazy<ITypeWriterService> lazy = AiTextTypingPresenter.LJII;
                C1209330hSy.LIZIZ().pause(aiTextTypingPresenter.LIZ());
            }
            C1208270hRG c1208270hRGW = ((AiTextMarkdownControlPresenter) aObserverS256S0100000_26.l0).W();
            if (c1208270hRGW != null && (c1184790gpO = c1208270hRGW.d) != null) {
                c1184790gpO.setValue(AiTextTypeWriterState.PAUSE);
                return;
            }
            return;
        }
        AiTextTypingPresenter aiTextTypingPresenter2 = ((AiTextMarkdownControlPresenter) aObserverS256S0100000_26.l0).i;
        if (aiTextTypingPresenter2 == null) {
            return;
        }
        Lazy<ITypeWriterService> lazy2 = AiTextTypingPresenter.LJII;
        C1209330hSy.LIZIZ().resume(aiTextTypingPresenter2.LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$40(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        InterfaceC1209350hT0 interfaceC1209350hT0;
        Map<String, Object> map;
        if (obj == ComponentAttachState.ATTACHED) {
            C1209560hTL c1209560hTLZ = ((C1209300hSv) aObserverS256S0100000_26.l0).Z();
            if (c1209560hTLZ != null) {
                C1209300hSv c1209300hSv = (C1209300hSv) aObserverS256S0100000_26.l0;
                SearchResultShowEvent searchResultShowEvent = new SearchResultShowEvent();
                C1209290hSu c1209290hSu = (C1209290hSu) c1209300hSv.b;
                Map<String, Object> map2 = null;
                if (c1209290hSu != null) {
                    map = c1209290hSu.e;
                } else {
                    map = null;
                }
                searchResultShowEvent.LJJ(map, false);
                C1209290hSu c1209290hSu2 = (C1209290hSu) c1209300hSv.b;
                if (c1209290hSu2 != null) {
                    map2 = c1209290hSu2.f;
                }
                searchResultShowEvent.LJJIIZ(map2);
                searchResultShowEvent.post();
                c1209560hTLZ.LIZLLL = SystemClock.elapsedRealtime();
                return;
            }
            return;
        }
        if (obj != ComponentAttachState.DETACHED) {
            return;
        }
        ((C1209300hSv) aObserverS256S0100000_26.l0).b0();
        C1209290hSu c1209290hSu3 = (C1209290hSu) ((C1209300hSv) aObserverS256S0100000_26.l0).b;
        if (c1209290hSu3 != null && (interfaceC1209350hT0 = c1209290hSu3.i) != null && Intrinsics.areEqual(interfaceC1209350hT0.LJFF(), Boolean.TRUE)) {
            return;
        }
        ((C1209300hSv) aObserverS256S0100000_26.l0).c0();
    }

    public static final void onChanged$44(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        InterfaceC1208980hSP interfaceC1208980hSP;
        MutableLiveData mutableLiveDataLLJJL;
        AiCardClientDataHolder aiCardClientDataHolder = (AiCardClientDataHolder) obj;
        if (aiCardClientDataHolder != null && ((MixCommandInterceptor) aObserverS256S0100000_26.l0).LIZJ.a == aiCardClientDataHolder.a) {
            MixCommandInterceptor mixCommandInterceptor = (MixCommandInterceptor) aObserverS256S0100000_26.l0;
            InterfaceC1203780hK1 interfaceC1203780hK1LJ = mixCommandInterceptor.LJII.LJ();
            if (interfaceC1203780hK1LJ != null && (mutableLiveDataLLJJL = interfaceC1203780hK1LJ.LLJJL()) != null) {
                mutableLiveDataLLJJL.removeObserver(mixCommandInterceptor.LJJIFFI);
            }
            MixCommandInterceptor mixCommandInterceptor2 = (MixCommandInterceptor) aObserverS256S0100000_26.l0;
            if (mixCommandInterceptor2.LJIIIZ && (interfaceC1208980hSP = (InterfaceC1208980hSP) mixCommandInterceptor2.LJIJI.getValue()) != null) {
                interfaceC1208980hSP.LIZ(mixCommandInterceptor2.LIZJ.a, mixCommandInterceptor2.LJJII);
            }
            MixCommandInterceptor mixCommandInterceptor3 = (MixCommandInterceptor) aObserverS256S0100000_26.l0;
            if (mixCommandInterceptor3.LJIIJJI) {
                mixCommandInterceptor3.LJIIIIZZ();
            }
        }
    }

    public static final void onChanged$46(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        DynamicCardContext dynamicCardContextLJIIJJI;
        SearchAbilityDispatcher searchAbilityDispatcher;
        InterfaceC889820Yoj interfaceC889820Yoj;
        InterfaceC889970Yoy interfaceC889970YoyLIZJ;
        DynamicCardEngine dynamicCardEngineLJLILLLLZI;
        AnnieXLynxView annieXLynxView;
        TemplateData templateData;
        AnnieXLynxModel annieXLynxModel;
        C1203850hK8 value = (C1203850hK8) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.LIZLLL && value.LIZ == PageSwitchAction.OPEN && (dynamicCardContextLJIIJJI = ((AiDrawerHistoryAbility) aObserverS256S0100000_26.l0).LJIIJJI()) != null && (searchAbilityDispatcher = dynamicCardContextLJIIJJI.f12103m) != null && (interfaceC889820Yoj = searchAbilityDispatcher.b) != null && (interfaceC889970YoyLIZJ = interfaceC889820Yoj.LIZJ()) != null && (dynamicCardEngineLJLILLLLZI = interfaceC889970YoyLIZJ.LJLILLLLZI()) != null && (annieXLynxView = dynamicCardEngineLJLILLLLZI.e) != null) {
            AiDrawerHistoryAbility aiDrawerHistoryAbility = (AiDrawerHistoryAbility) aObserverS256S0100000_26.l0;
            LynxUpdateMeta.Builder builder = new LynxUpdateMeta.Builder();
            C893960YvP c893960YvP = aiDrawerHistoryAbility.b;
            if (c893960YvP != null && (annieXLynxModel = c893960YvP.LIZ) != null && (templateData = annieXLynxModel.getTemplateData()) != null) {
                templateData.put("current_select", aiDrawerHistoryAbility.LJIILL());
            } else {
                templateData = null;
            }
            builder.setUpdatedData(templateData);
            annieXLynxView.updateMetaData(builder.build());
        }
    }

    public static final void onChanged$48(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        SearchAiViewModel searchAiViewModelLIZJ;
        NextLiveData<Boolean> nextLiveData;
        final String str = (String) obj;
        C1201690hGe c1201690hGe = (C1201690hGe) aObserverS256S0100000_26.l0;
        if (c1201690hGe.LJIJJLI.LIZIZ && (searchAiViewModelLIZJ = c1201690hGe.LIZJ()) != null && (nextLiveData = searchAiViewModelLIZJ.s) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) {
            Intrinsics.checkNotNull(str);
            if (str.length() != 0) {
                C10867046s c10867046s = ((C1201690hGe) aObserverS256S0100000_26.l0).LJIIZILJ;
                if (c10867046s != null) {
                    c10867046s.LIZ(false);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("asrTextLiveData: ");
                sb.append(str);
                C1200500hEj.LIZIZ("VoiceInputMode", StringBuilderCache.release(sb));
                final C10867046s c10867046s2 = ((C1201690hGe) aObserverS256S0100000_26.l0).LJIIZILJ;
                if (c10867046s2 != null) {
                    final int screenHeight = (ScreenUtils.getScreenHeight(c10867046s2.getContext()) * 4) / 10;
                    DuxTextView duxTextView = c10867046s2.a;
                    if (duxTextView != null) {
                        TimonTransmit.android_view_View_post(duxTextView, new Runnable() { // from class: X.046v
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                DuxTextView duxTextView2 = c10867046s2.a;
                                if (duxTextView2 != null) {
                                    String strRelease = str;
                                    int i = screenHeight;
                                    duxTextView2.setText(strRelease);
                                    int width = (duxTextView2.getWidth() - duxTextView2.getPaddingStart()) - duxTextView2.getPaddingEnd();
                                    while (true) {
                                        duxTextView2.setText(strRelease, TextView.BufferType.NORMAL);
                                        duxTextView2.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), 0);
                                        if (duxTextView2.getMeasuredHeight() <= i || strRelease.length() <= 3) {
                                            break;
                                        }
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        String strSubstring = StringsKt__StringsKt.trim(strRelease, '.').substring(0, strRelease.length() - 4);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                        sb2.append(strSubstring);
                                        sb2.append("...");
                                        strRelease = StringBuilderCache.release(sb2);
                                    }
                                    duxTextView2.setText(strRelease);
                                }
                            }
                        });
                    }
                }
            }
        }
    }

    public static final void onChanged$52(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1201600hGV c1201600hGVT;
        NextLiveData<Boolean> nextLiveData;
        String str = (String) obj;
        if (((HandleVoiceInputContainerPresenter) aObserverS256S0100000_26.l0).V().LIZIZ && (c1201600hGVT = ((HandleVoiceInputContainerPresenter) aObserverS256S0100000_26.l0).T()) != null && (nextLiveData = c1201600hGVT.k) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) {
            Intrinsics.checkNotNull(str);
            if (str.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("asrTextLiveData: ");
                sb.append(str);
                C1200500hEj.LIZIZ("VoiceInputMode", StringBuilderCache.release(sb));
            }
        }
    }

    public static final void onChanged$68(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1175010gZc c1175010gZc = (C1175010gZc) aObserverS256S0100000_26.l0;
        Boolean bool = (Boolean) obj;
        ECSearchParam eCSearchParam = c1175010gZc.c;
        if (eCSearchParam != null && !CommodityHasMoreTabHelper.saasHasMoreTabs(eCSearchParam.getSearchEnterParam())) {
            c1175010gZc.CV(false);
        }
        c1175010gZc.CV(!bool.booleanValue());
        c1175010gZc.c.setHideTabs(bool.booleanValue());
        if (ECSearchTabFilterExperimrnt.LIZ() == 1 && bool.booleanValue()) {
            ((ECLazyRtlViewPager) c1175010gZc.g).setScroll(Boolean.FALSE);
        }
    }

    public static final void onChanged$69(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1175010gZc c1175010gZc = (C1175010gZc) aObserverS256S0100000_26.l0;
        Integer num = (Integer) obj;
        if (c1175010gZc.h != null) {
            if (!CommodityHasMoreTabHelper.saasHasMoreTabs(c1175010gZc.c.getSearchEnterParam())) {
                c1175010gZc.h.setVisibility(8);
            }
            if (num.intValue() == 0) {
                c1175010gZc.h.setVisibility(4);
            } else {
                if ((num.intValue() != 1 && num.intValue() != 2) || c1175010gZc.h.getVisibility() != 4) {
                    return;
                }
                c1175010gZc.h.setVisibility(0);
            }
        }
    }

    public static final void onChanged$74(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        InterfaceC1182210glE interfaceC1182210glE;
        InterfaceC1174800gZH interfaceC1174800gZH;
        ((Number) obj).intValue();
        ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).LLLFFI();
        if (C1174280gYR.LIZ()) {
            ECSearchResultListPresenter eCSearchResultListPresenter = (ECSearchResultListPresenter) aObserverS256S0100000_26.l0;
            C1182040gkx c1182040gkx = eCSearchResultListPresenter.d;
            if (c1182040gkx != null && SearchTabIndexRollbackSwitchSettings.LIZIZ(c1182040gkx.d) && (interfaceC1174800gZH = eCSearchResultListPresenter.g1) != null) {
                ((C1175040gZf) interfaceC1174800gZH).LIZLLL();
            }
            ECSearchResultListPresenter eCSearchResultListPresenter2 = (ECSearchResultListPresenter) aObserverS256S0100000_26.l0;
            C1182040gkx c1182040gkx2 = eCSearchResultListPresenter2.d;
            if (c1182040gkx2 != null && SearchTabIndexRollbackSwitchSettings.LIZIZ(c1182040gkx2.d) && (interfaceC1182210glE = eCSearchResultListPresenter2.p1) != null) {
                interfaceC1182210glE.LIZ();
            }
        }
        RecyclerView recyclerView = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).b;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
        AppBarLayout appBarLayout = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).F;
        if (appBarLayout != null) {
            appBarLayout.setExpanded(true);
        }
    }

    public static final void onChanged$75(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECSearchResultListPresenter eCSearchResultListPresenter = (ECSearchResultListPresenter) aObserverS256S0100000_26.l0;
        C881690Ybc c881690Ybc = eCSearchResultListPresenter.c;
        if (c881690Ybc != null) {
            eCSearchResultListPresenter.LLLIIIIL(it, c881690Ybc);
        }
        float f = FilterSelectStatusViewModel.l;
        FilterSelectStatusViewModel filterSelectStatusViewModelLIZ = C1182640glv.LIZ(((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).getFragment());
        if (filterSelectStatusViewModelLIZ != null) {
            C1182040gkx c1182040gkx = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).d;
            if (c1182040gkx == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c1182040gkx = null;
            }
            String strAl1 = c1182040gkx.al1();
            C1182760gm7 c1182760gm7 = (C1182760gm7) filterSelectStatusViewModelLIZ.d.getValue();
            c1182760gm7.getClass();
            UIInfoStatus uIInfoStatus = new UIInfoStatus();
            uIInfoStatus.setFormat(strAl1);
            c1182760gm7.LIZ = uIInfoStatus;
        }
        ESCommonList eSCommonList = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).C2;
        if (eSCommonList != null) {
            eSCommonList.LJI(it, true);
        }
    }

    public static final void onChanged$78(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        InterfaceC1202820hIT interfaceC1202820hIT;
        C1201820hGr c1201820hGrA0;
        InterfaceC1202820hIT interfaceC1202820hIT2;
        InterfaceC1202820hIT interfaceC1202820hIT3;
        MutableLiveData<String> mutableLiveData;
        NextLiveData<Unit> nextLiveData;
        C1202900hIb c1202900hIb = (C1202900hIb) aObserverS256S0100000_26.l0;
        C1202650hIC c1202650hICZ = c1202900hIb.Z();
        if (c1202650hICZ != null && (nextLiveData = c1202650hICZ.p) != null) {
            nextLiveData.setValue(Unit.INSTANCE);
        }
        Button button = c1202900hIb.l;
        if (button != null) {
            button.setBackgroundResource(R.drawable.__res_0x7f08740a);
        }
        C1202650hIC c1202650hICZ2 = c1202900hIb.Z();
        if (c1202650hICZ2 != null && (mutableLiveData = c1202650hICZ2.n) != null) {
            mutableLiveData.setValue("");
        }
        C1202650hIC c1202650hICZ3 = c1202900hIb.Z();
        if (c1202650hICZ3 != null && (interfaceC1202820hIT3 = c1202650hICZ3.a) != null) {
            interfaceC1202820hIT3.setText(c1202900hIb.i);
        }
        C1202650hIC c1202650hICZ4 = c1202900hIb.Z();
        if (c1202650hICZ4 != null && (interfaceC1202820hIT2 = c1202650hICZ4.a) != null) {
            interfaceC1202820hIT2.LLIIIZ();
        }
        InputMode inputMode = c1202900hIb.j;
        if (inputMode != null && (c1201820hGrA0 = c1202900hIb.a0()) != null) {
            c1201820hGrA0.Yk1(inputMode, false);
        }
        View view = c1202900hIb.k;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = c1202900hIb.k;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, null);
        }
        C1202650hIC c1202650hICZ5 = c1202900hIb.Z();
        if (c1202650hICZ5 != null && (interfaceC1202820hIT = c1202650hICZ5.a) != null) {
            interfaceC1202820hIT.LLII();
        }
    }

    public static final void onChanged$80(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        InputMode value;
        C1202650hIC c1202650hICZ;
        InterfaceC1202820hIT interfaceC1202820hIT;
        C1202650hIC c1202650hICZ2;
        InterfaceC1202820hIT interfaceC1202820hIT2;
        NextLiveData<Unit> nextLiveData;
        C1201820hGr c1201820hGrA0;
        NextLiveData<InputMode> nextLiveData2;
        NextLiveData<InputMode> nextLiveData3;
        C1202310hHe c1202310hHe = (C1202310hHe) obj;
        if (c1202310hHe != null) {
            C1202830hIU c1202830hIU = (C1202830hIU) aObserverS256S0100000_26.l0;
            C1201820hGr c1201820hGrA02 = c1202830hIU.a0();
            if (c1201820hGrA02 != null && (nextLiveData3 = c1201820hGrA02.h) != null) {
                nextLiveData3.getValue();
            }
            C1201820hGr c1201820hGrA03 = c1202830hIU.a0();
            if (c1201820hGrA03 != null && (nextLiveData2 = c1201820hGrA03.h) != null) {
                value = nextLiveData2.getValue();
            } else {
                value = null;
            }
            InputMode inputMode = InputMode.MANUAL;
            if (value != inputMode && (c1201820hGrA0 = c1202830hIU.a0()) != null) {
                c1201820hGrA0.Yk1(inputMode, false);
            }
            C1202650hIC c1202650hICZ3 = c1202830hIU.Z();
            if (c1202650hICZ3 != null && (nextLiveData = c1202650hICZ3.q) != null) {
                nextLiveData.setValue(Unit.INSTANCE);
            }
            if (c1202310hHe.LIZ() && (c1202650hICZ2 = c1202830hIU.Z()) != null && (interfaceC1202820hIT2 = c1202650hICZ2.a) != null) {
                interfaceC1202820hIT2.LLII();
            }
            if (c1202310hHe.LJFF != null && (c1202650hICZ = c1202830hIU.Z()) != null && (interfaceC1202820hIT = c1202650hICZ.a) != null) {
                String str = c1202310hHe.LJFF;
                if (str == null) {
                    str = "";
                }
                interfaceC1202820hIT.setText(str);
            }
        }
    }

    public static final void onChanged$88(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1201820hGr c1201820hGrA0;
        NextLiveData<Boolean> nextLiveData;
        final String str = (String) obj;
        if (((AiInputVoiceRecordingPresenter) aObserverS256S0100000_26.l0).c0().LIZIZ && (c1201820hGrA0 = ((AiInputVoiceRecordingPresenter) aObserverS256S0100000_26.l0).a0()) != null && (nextLiveData = c1201820hGrA0.a) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) {
            Intrinsics.checkNotNull(str);
            if (str.length() != 0) {
                String str2 = ((AiInputVoiceRecordingPresenter) aObserverS256S0100000_26.l0).x;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("asrTextLiveData: ");
                sb.append(str);
                C972450bIu.LIZ(str2, StringBuilderCache.release(sb));
                final AiInputVoiceRecordingPresenter aiInputVoiceRecordingPresenter = (AiInputVoiceRecordingPresenter) aObserverS256S0100000_26.l0;
                aiInputVoiceRecordingPresenter.getClass();
                final double screenHeight = ScreenUtils.getScreenHeight(QPresenterKt.getActivity(aiInputVoiceRecordingPresenter)) * 0.15d;
                TextView textView = aiInputVoiceRecordingPresenter.v;
                if (textView != null) {
                    TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.046w
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TextView textView2 = aiInputVoiceRecordingPresenter.v;
                            if (textView2 != null) {
                                String strTrim = str;
                                double d = screenHeight;
                                textView2.setText(strTrim);
                                int width = (textView2.getWidth() - textView2.getPaddingStart()) - textView2.getPaddingEnd();
                                while (true) {
                                    textView2.setText(strTrim, TextView.BufferType.NORMAL);
                                    textView2.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), 0);
                                    if (textView2.getMeasuredHeight() <= d || strTrim.length() <= 3) {
                                        break;
                                    }
                                    strTrim = StringsKt__StringsKt.trim(strTrim, '.');
                                    if (strTrim.length() > 3) {
                                        String strSubstring = strTrim.substring(2);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("...");
                                        sb2.append(strSubstring);
                                        strTrim = StringBuilderCache.release(sb2);
                                    }
                                }
                                textView2.setText(strTrim);
                            }
                        }
                    });
                }
            }
        }
    }

    public static final void onChanged$92(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        ViewGroup.LayoutParams layoutParams;
        C1223410hpg it = (C1223410hpg) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout frameLayout = ((VideoSearchTagPresenter) aObserverS256S0100000_26.l0).g;
        FrameLayout.LayoutParams layoutParams2 = null;
        if (frameLayout != null) {
            layoutParams = frameLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        }
        if (it.LIZ == 80) {
            if (layoutParams2 != null) {
                layoutParams2.gravity = 80;
                layoutParams2.bottomMargin = it.LIZIZ;
            }
        } else if (layoutParams2 != null) {
            layoutParams2.gravity = 17;
            layoutParams2.bottomMargin = it.LIZIZ;
        }
        FrameLayout frameLayout2 = ((VideoSearchTagPresenter) aObserverS256S0100000_26.l0).g;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams2);
        }
        if (((Boolean) SearchVisionTagContainerFixAB.LIZ.getValue()).booleanValue()) {
            ((VideoSearchTagPresenter) aObserverS256S0100000_26.l0).k0();
        }
    }

    public static final void onChanged$94(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        Object next;
        String str = (String) obj;
        Intrinsics.checkNotNullParameter(str, "str");
        Iterator it = ((ArrayList) ((VisualSearchResultMainFragment) aObserverS256S0100000_26.l0).G).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1195140h65) next).LIZ instanceof C1194860h5d) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1195140h65 c1195140h65 = (C1195140h65) next;
        if (c1195140h65 != null) {
            VisualSearchResultMainFragment visualSearchResultMainFragment = (VisualSearchResultMainFragment) aObserverS256S0100000_26.l0;
            if (c1195140h65.LIZ instanceof C1194860h5d) {
                InterfaceC1195200h6B interfaceC1195200h6B = c1195140h65.LIZJ;
                if (interfaceC1195200h6B != null) {
                    interfaceC1195200h6B.LJFF(str);
                }
                VisualSearchResultViewModel visualSearchResultViewModel = visualSearchResultMainFragment.I;
                if (visualSearchResultViewModel != null) {
                    visualSearchResultViewModel.r = str;
                }
            }
        }
    }

    public static final void onChanged$97(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        MutableLiveData<Boolean> mutableLiveData;
        if (((Boolean) obj).booleanValue()) {
            DrawCircleView drawCircleView = ((MixCircleBackgroundHolder) aObserverS256S0100000_26.l0).LJJIJLIJ;
            if (drawCircleView != null) {
                drawCircleView.u.set(drawCircleView.getOCRDegradeRect());
                drawCircleView.P1.clear();
                drawCircleView.LIZ();
                drawCircleView.LJIIL();
                drawCircleView.T = false;
                drawCircleView.LJI();
                InterfaceC1195860h7F interfaceC1195860h7F = drawCircleView.V1;
                if (interfaceC1195860h7F != null) {
                    interfaceC1195860h7F.LIZ(null, drawCircleView.LJIIIIZZ(drawCircleView.u));
                }
                drawCircleView.setupPopupType(DrawCircleView.PopupType.ALERT);
            }
            VisualSearchResultViewModel visualSearchResultViewModel = ((MixCircleBackgroundHolder) aObserverS256S0100000_26.l0).LJIILJJIL;
            if (visualSearchResultViewModel != null && (mutableLiveData = visualSearchResultViewModel.fl1("vision_general").LJIIIIZZ) != null) {
                mutableLiveData.postValue(Boolean.FALSE);
            }
            VisualSearchResultViewModel visualSearchResultViewModel2 = ((MixCircleBackgroundHolder) aObserverS256S0100000_26.l0).LJIILJJIL;
            if (visualSearchResultViewModel2 != null) {
                visualSearchResultViewModel2.k = false;
            }
        }
    }

    public static final void onChanged$1(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        Object aiInputBox;
        String schema;
        SuspensionLayer suspensionLayer;
        Triple it = (Triple) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((ECAiSearchInputBarPresenter) aObserverS256S0100000_26.l0).getFragment().isAdded()) {
            int iIntValue = ((Number) it.getFirst()).intValue();
            ECSearchCommodityResponse eCSearchCommodityResponse = (ECSearchCommodityResponse) it.getSecond();
            if (iIntValue == 1 && ((ECAiSearchInputBarPresenter) aObserverS256S0100000_26.l0).c == null) {
                PageData pageDataLJJLIIIJLLLLLLLZ = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ();
                String jSONString = null;
                if (pageDataLJJLIIIJLLLLLLLZ != null && (suspensionLayer = pageDataLJJLIIIJLLLLLLLZ.getSuspensionLayer()) != null) {
                    aiInputBox = suspensionLayer.getAiInputBox();
                } else {
                    aiInputBox = null;
                }
                try {
                    C1183260gmv c1183260gmv = ((ECAiSearchInputBarPresenter) aObserverS256S0100000_26.l0).b;
                    if (c1183260gmv == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c1183260gmv = null;
                    }
                    Gson gson = c1183260gmv.b;
                    if (aiInputBox != null) {
                        jSONString = FormatExtensionKtKt.toJSONString(aiInputBox);
                    }
                    AiInputBoxModel aiInputBoxModel = (AiInputBoxModel) gson.fromJson(jSONString, AiInputBoxModel.class);
                    if (aiInputBoxModel != null && (schema = aiInputBoxModel.getSchema()) != null && StringExtKt.isNotNullOrEmpty(schema)) {
                        ECAiSearchInputBarPresenter eCAiSearchInputBarPresenter = (ECAiSearchInputBarPresenter) aObserverS256S0100000_26.l0;
                        String schema2 = aiInputBoxModel.getSchema();
                        if (schema2 == null) {
                            schema2 = "";
                        }
                        eCAiSearchInputBarPresenter.LLJJL(schema2, false);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.pre.ECAiSearchInputBarPresenter$initData$1", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public static final void onChanged$103(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C874120YAt c874120YAt;
        Object next;
        C1206250hO0 c1206250hO0;
        C0ZHL c0zhlB0;
        C874120YAt c874120YAt2;
        Object next2;
        C874120YAt c874120YAt3;
        Object next3;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = null;
        if (!zBooleanValue) {
            C0ZHL c0zhlB02 = ((C1206250hO0) aObserverS256S0100000_26.l0).B0();
            if (c0zhlB02 != null && (c874120YAt3 = c0zhlB02.LIZLLL) != null) {
                Iterator<T> it = c874120YAt3.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next3 = it.next();
                        if (next3 instanceof InterfaceC1206260hO1) {
                            break;
                        }
                    } else {
                        next3 = null;
                        break;
                    }
                }
                if (next3 instanceof InterfaceC1206260hO1) {
                    obj2 = next3;
                }
                InterfaceC1206260hO1 interfaceC1206260hO1 = (InterfaceC1206260hO1) obj2;
                if (interfaceC1206260hO1 != null) {
                    C1206250hO0 c1206250hO02 = (C1206250hO0) aObserverS256S0100000_26.l0;
                    interfaceC1206260hO1.V(c1206250hO02.d, c1206250hO02.e);
                    return;
                }
                return;
            }
            return;
        }
        C0ZHL c0zhlB03 = ((C1206250hO0) aObserverS256S0100000_26.l0).B0();
        if (c0zhlB03 == null || (c874120YAt = c0zhlB03.LIZLLL) == null) {
            return;
        }
        Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (next instanceof InterfaceC1206260hO1) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC1206260hO1)) {
            next = null;
        }
        InterfaceC1206260hO1 interfaceC1206260hO12 = (InterfaceC1206260hO1) next;
        if (interfaceC1206260hO12 == null) {
            return;
        }
        C1206250hO0 c1206250hO03 = (C1206250hO0) aObserverS256S0100000_26.l0;
        if (interfaceC1206260hO12.LLLL(c1206250hO03.d, c1206250hO03.e) == null || !(!r0.values().contains(Boolean.TRUE)) || (c0zhlB0 = (c1206250hO0 = (C1206250hO0) aObserverS256S0100000_26.l0).B0()) == null || (c874120YAt2 = c0zhlB0.LIZLLL) == null) {
            return;
        }
        Iterator<T> it3 = c874120YAt2.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next2 = it3.next();
                if (next2 instanceof InterfaceC1206260hO1) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof InterfaceC1206260hO1) {
            obj2 = next2;
        }
        InterfaceC1206260hO1 interfaceC1206260hO13 = (InterfaceC1206260hO1) obj2;
        if (interfaceC1206260hO13 == null) {
            return;
        }
        interfaceC1206260hO13.LJIJJLI(c1206250hO0.d, c1206250hO0.e);
    }

    public static final void onChanged$32(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        final C20234413zf c20234413zf = (C20234413zf) aObserverS256S0100000_26.l0;
        int i = C20234413zf.Z;
        if (c20234413zf.getActivity() != null) {
            final FragmentActivity activity = c20234413zf.getActivity();
            Intrinsics.checkNotNullParameter(activity, "activity");
            final String stringExtra = activity.getIntent().getStringExtra("gids");
            boolean booleanExtra = activity.getIntent().getBooleanExtra("onNewIntent", false);
            final String stringExtra2 = activity.getIntent().getStringExtra("push_params");
            final String stringExtra3 = activity.getIntent().getStringExtra("card_type");
            final String stringExtra4 = activity.getIntent().getStringExtra("refer");
            final int intExtra = activity.getIntent().getIntExtra("duplicate", 0);
            final int intExtra2 = activity.getIntent().getIntExtra("insertTop", 0);
            final String stringExtra5 = activity.getIntent().getStringExtra("push_ids");
            if (booleanExtra) {
                if (TextUtils.isEmpty(stringExtra)) {
                    RouteMonitor.LJJJJLL().LJIILJJIL(activity, "/aweme/v1/multi/aweme/detail/", activity.getIntent().getStringExtra("gd_label"), false, stringExtra, null);
                    return;
                }
                Task.callInBackground(new Callable() { // from class: X.0ctm
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        try {
                            if (!((Boolean) OpenPushFeedEncryptExp.LIZ.getValue()).booleanValue()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append('[');
                                sb.append(stringExtra);
                                sb.append(']');
                                String strRelease = StringBuilderCache.release(sb);
                                String str = stringExtra2;
                                String str2 = stringExtra4;
                                String str3 = stringExtra3;
                                DetailFeedManager.LIZ.getClass();
                                return DetailFeedManager.LIZ().queryBatchAweme(strRelease, str, str2, str3);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append('[');
                            sb2.append(stringExtra);
                            sb2.append(']');
                            String strRelease2 = StringBuilderCache.release(sb2);
                            String str4 = stringExtra5;
                            String str5 = stringExtra2;
                            String str6 = stringExtra4;
                            String str7 = stringExtra3;
                            DetailFeedManager.LIZ.getClass();
                            return DetailFeedManager.LIZ().queryBatchAwemeWithPushIds(strRelease2, str4, str5, str6, str7);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.HotSearchInsertToFeed$checkHotSearchVideo$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                            return null;
                        }
                    }
                }).continueWithTask(new Continuation() { // from class: X.0hu2
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        BatchDetailList batchDetailList;
                        boolean z;
                        boolean z2;
                        boolean z3;
                        BatchDetailList batchDetailList2;
                        List<Aweme> items;
                        Aweme aweme;
                        InterfaceC1226140hu5 interfaceC1226140hu5 = c20234413zf;
                        String aid = null;
                        if (task != null) {
                            batchDetailList = (BatchDetailList) task.getResult();
                        } else {
                            batchDetailList = null;
                        }
                        if (intExtra == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (intExtra2 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ((C20234413zf) interfaceC1226140hu5).aW(batchDetailList, z, z2);
                        IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
                        Activity activity2 = activity;
                        String stringExtra6 = activity2.getIntent().getStringExtra("gd_label");
                        if (task != null && task.getResult() != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        String str = stringExtra;
                        if (task != null && (batchDetailList2 = (BatchDetailList) task.getResult()) != null && (items = batchDetailList2.getItems()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(items, 0)) != null) {
                            aid = aweme.getAid();
                        }
                        iRouteMonitorApiLJJJJLL.LJIILJJIL(activity2, "/aweme/v1/multi/aweme/detail/", stringExtra6, z3, str, aid);
                        return task;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                activity.getIntent().removeExtra("gids");
                activity.getIntent().removeExtra("onNewIntent");
                FeedSwipeRefreshLayout feedSwipeRefreshLayout = c20234413zf.o;
                if (feedSwipeRefreshLayout == null) {
                    return;
                }
                feedSwipeRefreshLayout.setOnRefreshListener(null);
                c20234413zf.o.setRefreshing(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0086 A[PHI: r3
      0x0086: PHI (r3v1 boolean) = (r3v0 boolean), (r3v3 boolean) binds: [B:30:0x0083, B:20:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$33(Y.AObserverS256S0100000_26 r4, java.lang.Object r5) {
        /*
            X.0hM5 r5 = (X.C1205060hM5) r5
            r2 = 1
            if (r5 == 0) goto L82
            kotlin.Pair<com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand, com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.CommandHandleState> r0 = r5.LIZIZ
            if (r0 == 0) goto L82
            java.lang.Object r0 = r0.getFirst()
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand r0 = (com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand) r0
            if (r0 == 0) goto L82
            X.0Z6o r0 = r0.getContainerInfo()
            if (r0 == 0) goto L82
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r0.getStruct()
            if (r0 == 0) goto L82
            java.util.concurrent.CopyOnWriteArrayList r0 = r0.getChildren()
            if (r0 == 0) goto L82
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r0
            if (r0 == 0) goto L82
            boolean r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt.LJIIJJI(r0)
            if (r0 != r2) goto L82
            r3 = 1
        L32:
            kotlin.Pair<com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand, com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.CommandHandleState> r0 = r5.LIZIZ
            if (r0 == 0) goto L86
            java.lang.Object r1 = r0.getSecond()
        L3a:
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.CommandHandleState r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.CommandHandleState.END
            if (r1 != r0) goto L81
            if (r3 == 0) goto L81
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.search.ai.commonbiz.component.canvas.presenter.AiCanvasSwitchPresenter r0 = (com.ss.android.ugc.aweme.search.ai.commonbiz.component.canvas.presenter.AiCanvasSwitchPresenter) r0
            boolean r0 = r0.i
            if (r0 != 0) goto L81
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "commandHandleStateObserver: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " make visible"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "AiCanvasSwitchPresenter"
            X.C1200500hEj.LIZIZ(r0, r1)
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.search.ai.commonbiz.component.canvas.presenter.AiCanvasSwitchPresenter r0 = (com.ss.android.ugc.aweme.search.ai.commonbiz.component.canvas.presenter.AiCanvasSwitchPresenter) r0
            r0.X()
            java.lang.Object r1 = r4.l0
            com.ss.android.ugc.aweme.search.ai.commonbiz.component.canvas.presenter.AiCanvasSwitchPresenter r1 = (com.ss.android.ugc.aweme.search.ai.commonbiz.component.canvas.presenter.AiCanvasSwitchPresenter) r1
            java.lang.String r0 = r1.V()
            r1.Z(r0)
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.search.ai.commonbiz.component.canvas.presenter.AiCanvasSwitchPresenter r0 = (com.ss.android.ugc.aweme.search.ai.commonbiz.component.canvas.presenter.AiCanvasSwitchPresenter) r0
            r0.i = r2
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.getQuery()
            r0.visible()
        L81:
            return
        L82:
            r3 = 0
            if (r5 == 0) goto L86
            goto L32
        L86:
            r1 = 0
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS256S0100000_26.onChanged$33(Y.AObserverS256S0100000_26, java.lang.Object):void");
    }

    public static final void onChanged$43(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        String str;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        AiCardClientDataHolder aiCardClientDataHolder = (AiCardClientDataHolder) pair.getFirst();
        C960420azV c960420azV = (C960420azV) pair.getSecond();
        MixCommandInterceptor mixCommandInterceptor = (MixCommandInterceptor) aObserverS256S0100000_26.l0;
        if (mixCommandInterceptor.LIZJ.a == aiCardClientDataHolder.a && !mixCommandInterceptor.LJIJ) {
            boolean z = true;
            mixCommandInterceptor.LJIJ = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("renderFinish: parentSearchId=");
            C1207510hQ2 c1207510hQ2 = aiCardClientDataHolder.g;
            if (c1207510hQ2 != null) {
                str = c1207510hQ2.LIZIZ;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(", token=");
            sb.append(aiCardClientDataHolder.a);
            sb.append(", isStreamSuccess=");
            sb.append(c960420azV.LIZIZ);
            sb.append(", isInterrupted=");
            sb.append(c960420azV.LIZ);
            C1200500hEj.LIZIZ("MixCommandInterceptor", StringBuilderCache.release(sb));
            MixCommandInterceptor mixCommandInterceptor2 = (MixCommandInterceptor) aObserverS256S0100000_26.l0;
            FeedStructModel feedStructModel = mixCommandInterceptor2.LIZJ.k;
            if (feedStructModel != null) {
                InterfaceC1208950hSM interfaceC1208950hSM = mixCommandInterceptor2.LJI;
                String strLJII = mixCommandInterceptor2.LJII();
                if (strLJII == null) {
                    strLJII = "";
                }
                if (!c960420azV.LIZIZ || c960420azV.LIZ) {
                    z = false;
                }
                interfaceC1208950hSM.LJLL(strLJII, feedStructModel, z);
            }
            MixCommandInterceptor mixCommandInterceptor3 = (MixCommandInterceptor) aObserverS256S0100000_26.l0;
            if (!mixCommandInterceptor3.LJIIJJI) {
                mixCommandInterceptor3.LJIIIIZZ();
            }
            ((MixCommandInterceptor) aObserverS256S0100000_26.l0).LJIIIZ();
        }
    }

    public static final void onChanged$45(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        String str;
        AiStreamState value = (AiStreamState) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        int i = C1205090hM8.LIZ[value.ordinal()];
        if (i != 1 && i != 2) {
            return;
        }
        MixCommandInterceptor mixCommandInterceptor = (MixCommandInterceptor) aObserverS256S0100000_26.l0;
        if (mixCommandInterceptor.LJIJ) {
            return;
        }
        mixCommandInterceptor.LJIJ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderFinish: parentSearchId=");
        C1207510hQ2 c1207510hQ2 = ((MixCommandInterceptor) aObserverS256S0100000_26.l0).LIZJ.g;
        if (c1207510hQ2 != null) {
            str = c1207510hQ2.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", token=");
        sb.append(((MixCommandInterceptor) aObserverS256S0100000_26.l0).LIZJ.a);
        sb.append(", state=");
        sb.append(value);
        C1200500hEj.LIZIZ("MixCommandInterceptor", StringBuilderCache.release(sb));
        MixCommandInterceptor mixCommandInterceptor2 = (MixCommandInterceptor) aObserverS256S0100000_26.l0;
        FeedStructModel feedStructModel = mixCommandInterceptor2.LIZJ.k;
        if (feedStructModel != null) {
            InterfaceC1208950hSM interfaceC1208950hSM = mixCommandInterceptor2.LJI;
            String strLJII = mixCommandInterceptor2.LJII();
            if (strLJII == null) {
                strLJII = "";
            }
            interfaceC1208950hSM.LJLL(strLJII, feedStructModel, false);
        }
        MixCommandInterceptor mixCommandInterceptor3 = (MixCommandInterceptor) aObserverS256S0100000_26.l0;
        if (!mixCommandInterceptor3.LJIIJJI) {
            mixCommandInterceptor3.LJIIIIZZ();
        }
        ((MixCommandInterceptor) aObserverS256S0100000_26.l0).LJIIIZ();
    }

    public static final void onChanged$67(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        int iZ80;
        C1175010gZc c1175010gZc = (C1175010gZc) aObserverS256S0100000_26.l0;
        GuideIconInfo guideIconInfo = (GuideIconInfo) obj;
        c1175010gZc.getClass();
        if (guideIconInfo != null && guideIconInfo.getIconList() != null) {
            for (IconInfo iconInfo : guideIconInfo.getIconList()) {
                iconInfo.setFromCommodityCenter(true);
                String tabType = iconInfo.getTabType();
                if (tabType != null && c1175010gZc.j != null && c1175010gZc.getActivity() != null) {
                    c1175010gZc.getActivity();
                    ECTabFeedManager eCTabFeedManagerLIZ = C0YNH.LIZ(c1175010gZc.vV());
                    if (eCTabFeedManagerLIZ != null && (iZ80 = eCTabFeedManagerLIZ.z80(tabType)) != -1) {
                        String keyword = c1175010gZc.c.getSearchResultParam().getKeyword();
                        try {
                            Set<Integer> set = ECTabGuideHelper.LIZ;
                            ECTabGuideHelper.LIZLLL(iconInfo, keyword, c1175010gZc.j.getTabAt(iZ80), c1175010gZc.getActivity(), c1175010gZc.vV());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ecs85", "stabgu", "java/lang/Exception", ProfileManager.VERSION);
                            TabGuideMobHelper.LIZ.getClass();
                            TabGuideMobHelper.LIZIZ(iconInfo, keyword, "others");
                        }
                    }
                }
            }
        }
    }

    public static final void onChanged$72(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        ViewGroup viewGroup;
        int childCount;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        C1047503wU c1047503wU;
        ViewParent parent = null;
        if (((Boolean) obj).booleanValue()) {
            C1182900gmL c1182900gmL = (C1182900gmL) aObserverS256S0100000_26.l0;
            C1047503wU c1047503wU2 = c1182900gmL.a;
            if (c1047503wU2 == null) {
                Context context = c1182900gmL.getFragment().getContext();
                if (context != null) {
                    c1047503wU = new C1047503wU(context);
                } else {
                    c1047503wU = null;
                }
                c1182900gmL.a = c1047503wU;
            } else {
                ViewExtensionsKt.LJIIIIZZ(c1047503wU2);
            }
            C1047503wU c1047503wU3 = c1182900gmL.a;
            if (c1047503wU3 != null && c1047503wU3.getParent() != null) {
                C1047503wU c1047503wU4 = c1182900gmL.a;
                if (c1047503wU4 != null) {
                    parent = c1047503wU4.getParent();
                }
                if ((parent instanceof ViewGroup) && (viewGroup3 = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, c1182900gmL.a);
                }
            }
            if (((ViewGroup) c1182900gmL.getQuery().viewNullable()) != null && r0.getChildCount() - 1 >= 0 && (viewGroup2 = (ViewGroup) c1182900gmL.getQuery().viewNullable()) != null) {
                viewGroup2.addView(c1182900gmL.a, childCount, new FrameLayout.LayoutParams(-1, -1));
                return;
            }
            return;
        }
        C1182900gmL c1182900gmL2 = (C1182900gmL) aObserverS256S0100000_26.l0;
        C1047503wU c1047503wU5 = c1182900gmL2.a;
        if (c1047503wU5 != null) {
            ViewExtensionsKt.makeGone(c1047503wU5);
        }
        C1047503wU c1047503wU6 = c1182900gmL2.a;
        if (c1047503wU6 == null) {
            return;
        }
        ViewParent parent2 = c1047503wU6.getParent();
        if (!(parent2 instanceof ViewGroup) || (viewGroup = (ViewGroup) parent2) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1182900gmL2.a);
    }

    public static final void onChanged$77(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        String value;
        InputMode value2;
        NextLiveData<Unit> nextLiveData;
        InterfaceC1202820hIT interfaceC1202820hIT;
        InterfaceC1202820hIT interfaceC1202820hIT2;
        NextLiveData<Boolean> nextLiveData2;
        C1202650hIC c1202650hICZ;
        NextLiveData<Boolean> nextLiveData3;
        NextLiveData<Unit> nextLiveData4;
        NextLiveData<InputMode> nextLiveData5;
        NextLiveData<String> nextLiveData6;
        String str = (String) obj;
        if (str != null && str.length() != 0) {
            C1202900hIb c1202900hIb = (C1202900hIb) aObserverS256S0100000_26.l0;
            View view = c1202900hIb.k;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, c1202900hIb.f3065m);
            }
            View view2 = c1202900hIb.k;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            C1202650hIC c1202650hICZ2 = c1202900hIb.Z();
            if (c1202650hICZ2 == null || (nextLiveData6 = c1202650hICZ2.d) == null || (value = nextLiveData6.getValue()) == null) {
                value = "";
            }
            c1202900hIb.i = value;
            C1201820hGr c1201820hGrA0 = c1202900hIb.a0();
            if (c1201820hGrA0 != null && (nextLiveData5 = c1201820hGrA0.h) != null) {
                value2 = nextLiveData5.getValue();
            } else {
                value2 = null;
            }
            c1202900hIb.j = value2;
            C1201820hGr c1201820hGrA02 = c1202900hIb.a0();
            if (c1201820hGrA02 != null) {
                c1201820hGrA02.Yk1(InputMode.MANUAL, false);
            }
            C1202650hIC c1202650hICZ3 = c1202900hIb.Z();
            if (c1202650hICZ3 != null && (nextLiveData4 = c1202650hICZ3.q) != null) {
                nextLiveData4.setValue(Unit.INSTANCE);
            }
            C1202650hIC c1202650hICZ4 = c1202900hIb.Z();
            if (c1202650hICZ4 != null && (nextLiveData2 = c1202650hICZ4.g) != null && Intrinsics.areEqual(nextLiveData2.getValue(), Boolean.TRUE) && (c1202650hICZ = c1202900hIb.Z()) != null && (nextLiveData3 = c1202650hICZ.g) != null) {
                nextLiveData3.setValue(Boolean.FALSE);
            }
            C1202650hIC c1202650hICZ5 = c1202900hIb.Z();
            if (c1202650hICZ5 != null && (interfaceC1202820hIT2 = c1202650hICZ5.a) != null) {
                interfaceC1202820hIT2.setText(str);
            }
            Button button = c1202900hIb.l;
            if (button != null) {
                button.setBackgroundResource(R.drawable.__res_0x7f080fa6);
            }
            C1202650hIC c1202650hICZ6 = c1202900hIb.Z();
            if (c1202650hICZ6 != null && (interfaceC1202820hIT = c1202650hICZ6.a) != null) {
                interfaceC1202820hIT.LLII();
            }
            C1202650hIC c1202650hICZ7 = ((C1202900hIb) aObserverS256S0100000_26.l0).Z();
            if (c1202650hICZ7 != null && (nextLiveData = c1202650hICZ7.f3063t) != null) {
                nextLiveData.setValue(Unit.INSTANCE);
            }
        }
    }

    public static final void onChanged$95(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        VisualResultState value;
        com.bytedance.ies.sdk.widgets.NextLiveData<VisualResultState> nextLiveDataZk1;
        ((Number) obj).intValue();
        VisualSearchResultPanelFragment visualSearchResultPanelFragment = (VisualSearchResultPanelFragment) aObserverS256S0100000_26.l0;
        if (visualSearchResultPanelFragment.g) {
            visualSearchResultPanelFragment.g = false;
            return;
        }
        VisualSearchViewModel visualSearchViewModel = visualSearchResultPanelFragment.f;
        if (visualSearchViewModel != null && (nextLiveDataZk1 = visualSearchViewModel.Zk1()) != null) {
            value = nextLiveDataZk1.getValue();
        } else {
            value = null;
        }
        if (value == VisualResultState.TEXT_SEARCH) {
            VisualSearchViewModel visualSearchViewModel2 = ((VisualSearchResultPanelFragment) aObserverS256S0100000_26.l0).f;
            if (visualSearchViewModel2 != null) {
                visualSearchViewModel2.dl1(null);
            }
            VisualSearchResultViewModel visualSearchResultViewModel = ((VisualSearchResultPanelFragment) aObserverS256S0100000_26.l0).e;
            if (visualSearchResultViewModel != null) {
                visualSearchResultViewModel.r = null;
            }
        }
        InterfaceC1190580gyj interfaceC1190580gyj = (InterfaceC1190580gyj) ((VisualSearchResultPanelFragment) aObserverS256S0100000_26.l0).h.getValue();
        if (interfaceC1190580gyj == null) {
            return;
        }
        interfaceC1190580gyj.LJIIIIZZ(new SearchData("", null, new NextLiveData(Boolean.FALSE), new NextLiveData(Boolean.FALSE), 0, null, null, null, null, System.currentTimeMillis(), System.currentTimeMillis(), null, QueryContentType.TEXT, false, false, false, false, null, false, 0, null, null, false, null, C867790XuI.LIZ(), null, null, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$22(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        C1175810gau c1175810gau = (C1175810gau) aObserverS256S0100000_26.l0;
        C883510YeY c883510YeY = (C883510YeY) obj;
        int i = C1175810gau.P0;
        c1175810gau.getClass();
        if (c883510YeY.LIZIZ) {
            InterfaceC897950Z4k interfaceC897950Z4k = (InterfaceC897950Z4k) c1175810gau.g.g;
            if (interfaceC897950Z4k instanceof TabSearchModuleFeedFragment) {
                if (c1175810gau.W != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new C1172690gVs("update_search_from", "switch_column_type"));
                    arrayList.add(new C1172690gVs("update_double_column_mode", Integer.valueOf(c883510YeY.LIZ)));
                    c1175810gau.P.getClass();
                    MultiColumnViewModel.cl1();
                    arrayList.add(new C1172690gVs("update_double_column_mode_scene", ""));
                    C1172670gVq c1172670gVq = c1175810gau.W;
                    String tab = C1175810gau.zV((TabSearchModuleFeedFragment) interfaceC897950Z4k);
                    c1172670gVq.getClass();
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[添加actionList] tab: ");
                    sb.append(tab);
                    sb.append(", actionList: ");
                    StringBuilder sb2 = new StringBuilder("[");
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C1172690gVs c1172690gVs = (C1172690gVs) it.next();
                        sb2.append("{");
                        sb2.append(c1172690gVs.LIZ);
                        sb2.append(" : ");
                        sb2.append(c1172690gVs.LIZIZ);
                        sb2.append("}, ");
                    }
                    sb2.append("]");
                    String string = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    sb.append(string);
                    C1181130gjU.LIZ("SearchResultParamManager", StringBuilderCache.release(sb));
                    c1172670gVq.Yk1(new C1172680gVr(tab, arrayList));
                } else {
                    SearchResultParam searchResultParamUT = interfaceC897950Z4k.UT();
                    if (searchResultParamUT != null) {
                        searchResultParamUT.setDoubleColumnMode(c883510YeY.LIZ);
                        c1175810gau.P.getClass();
                        MultiColumnViewModel.cl1();
                        searchResultParamUT.setDoubleColumnModeScene("");
                        searchResultParamUT.setSearchFrom("switch_column_type");
                        searchResultParamUT.setEnterMethod("switch_column_type");
                    } else {
                        return;
                    }
                }
                c1175810gau.P.jl1(c1175810gau.d.getKeyword());
                C874120YAt c874120YAt = ((C0ZHI) interfaceC897950Z4k).c;
                if (c874120YAt != null) {
                    IModule iModuleLIZ = c874120YAt.LIZ("network");
                    if (iModuleLIZ instanceof C0Z4H) {
                        SearchFilterViewHelper searchFilterViewHelper = c1175810gau.G;
                        if (searchFilterViewHelper != null) {
                            searchFilterViewHelper.LJIILIIL();
                            c1175810gau.G.LJ().LJIIJJI(true);
                        }
                        HashMap map = new HashMap();
                        if (c883510YeY.LIZLLL) {
                            map.put("search_source", "back_to_single_column");
                        } else {
                            map.put("search_source", "switch_column_type");
                        }
                        C0Z4H c0z4h = (C0Z4H) iModuleLIZ;
                        if (c0z4h.LLJJIJIL() || c0z4h.isRefreshing()) {
                            c0z4h.cancelAll();
                        }
                        C1172030gUo c1172030gUo = new C1172030gUo(SearchRequestTrigger.SWITCH_COLUMN_TYPE);
                        c1172030gUo.LJ((String) map.get("search_source"));
                        c0z4h.LJJLIIIJL(c1172030gUo.LIZIZ(), map);
                    }
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$25(Y.AObserverS256S0100000_26 r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS256S0100000_26.onChanged$25(Y.AObserverS256S0100000_26, java.lang.Object):void");
    }

    public static final void onChanged$41(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        Object obj2;
        String str5;
        String str6;
        int i;
        boolean zContains;
        List<String> list;
        C1202310hHe c1202310hHe = (C1202310hHe) obj;
        if (c1202310hHe != null) {
            final SearchAIInputEditBar searchAIInputEditBar = (SearchAIInputEditBar) aObserverS256S0100000_26.l0;
            searchAIInputEditBar.getClass();
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "SearchAIInputEditBar_switchQueryToAcrosticPoemMode_handler");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0hHo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    searchAIInputEditBar.LJIILLIIL();
                }
            }, 150L);
            searchAIInputEditBar.LJIJJ(new ALambdaS857S0100000_26(searchAIInputEditBar, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
            if (c1202310hHe.LIZ()) {
                searchAIInputEditBar.LIZLLL();
                searchAIInputEditBar.LJJII();
            } else if (Intrinsics.areEqual(c1202310hHe.LIZIZ, "entrance")) {
                String str7 = c1202310hHe.LJII;
                if (str7 != null) {
                    searchAIInputEditBar.LJJIIZ.setText(str7);
                }
                List<C0CVW> listSubList = c1202310hHe.LJIIIIZZ;
                if (listSubList != null) {
                    SearchAiViewModel searchAiViewModelLJIIJ = searchAIInputEditBar.LJIIJ();
                    if (searchAiViewModelLJIIJ != null) {
                        searchAiViewModelLJIIJ.el1(InputMode.MANUAL, false);
                    }
                    Keva keva = C03UJ.LIZ;
                    if (keva != null && (i = keva.getInt("key_searchaibase_keyboardheight", 0)) > 0 && listSubList.size() >= 4) {
                        int screenHeight = UIUtils.getScreenHeight(searchAIInputEditBar.LJI);
                        int statusBarHeight = UIUtils.getStatusBarHeight(searchAIInputEditBar.LJI);
                        if (((((screenHeight - statusBarHeight) - i) - searchAIInputEditBar.LJIJI.getHeight()) - ((int) C938603ev.LIZ(44))) - (((int) C938603ev.LIZ(64)) * listSubList.size()) < ((int) C938603ev.LIZ(34))) {
                            listSubList = listSubList.subList(0, listSubList.size() - 1);
                        }
                    }
                    searchAIInputEditBar.LJJIIJZLJL.setAdapter(new NewUserSecondPageAdapter(searchAIInputEditBar.LJI, c1202310hHe, listSubList, new ALambdaS602S0200000_26(c1202310hHe, searchAIInputEditBar, 5)));
                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler2, "SearchAIInputEditBar_newUserSecondPageShow_screenHeight");
                    transmitHandler2.postDelayed(new Runnable() { // from class: X.0hHd
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            searchAIInputEditBar.LJFF.setVisibility(0);
                            searchAIInputEditBar.LJ.setVisibility(0);
                        }
                    }, 200L);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("btm", "a1128.b91781.c536179");
                    C1202330hHg c1202330hHg = c1202310hHe.LJIIIZ;
                    String str8 = "";
                    if (c1202330hHg == null || (str = c1202330hHg.LIZ) == null) {
                        str = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_group_id", str);
                    C1202330hHg c1202330hHg2 = c1202310hHe.LJIIIZ;
                    if (c1202330hHg2 == null || (str2 = c1202330hHg2.LIZIZ) == null) {
                        str2 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("impr_id", str2);
                    C1202330hHg c1202330hHg3 = c1202310hHe.LJIIIZ;
                    if (c1202330hHg3 == null || (str3 = c1202330hHg3.LIZJ) == null) {
                        str3 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("log_pb", str3);
                    C1202330hHg c1202330hHg4 = c1202310hHe.LJIIIZ;
                    if (c1202330hHg4 == null || (str4 = c1202330hHg4.LIZLLL) == null) {
                        str4 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("search_position", str4);
                    C1202330hHg c1202330hHg5 = c1202310hHe.LJIIIZ;
                    if (c1202330hHg5 == null || (obj2 = c1202330hHg5.LJ) == null) {
                        obj2 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("words_num", obj2);
                    C1202330hHg c1202330hHg6 = c1202310hHe.LJIIIZ;
                    if (c1202330hHg6 == null || (str5 = c1202330hHg6.LJFF) == null) {
                        str5 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("words_source", str5);
                    C1202330hHg c1202330hHg7 = c1202310hHe.LJIIIZ;
                    if (c1202330hHg7 != null && (str6 = c1202330hHg7.LJI) != null) {
                        str8 = str6;
                    }
                    eventMapBuilderNewBuilder.appendParam("trending_name", str8);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiSearchNewUserSecondPageEvent", "com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiSearchNewUserSecondPageEvent", "mobRSecondPageShow", "(Lcom/ss/android/ugc/aweme/search/component/ui/data/SearchAiAcrosticPoemInfo;)V", "0");
                }
            }
            String str9 = c1202310hHe.LJFF;
            if (str9 != null) {
                searchAIInputEditBar.LJIILL.setText(str9);
                SearchEditText searchEditText = searchAIInputEditBar.LJIILL;
                String str10 = c1202310hHe.LJFF;
                Intrinsics.checkNotNull(str10);
                searchEditText.setSelection(str10.length());
            }
            List<String> list2 = c1202310hHe.LJ;
            if (list2 != null) {
                zContains = list2.contains("voice_input");
            } else {
                zContains = false;
            }
            if (zContains && (list = c1202310hHe.LJ) != null && list.contains("image_input")) {
                searchAIInputEditBar.LJIILJJIL.setVisibility(4);
            }
            List<String> list3 = c1202310hHe.LJ;
            if (list3 != null && list3.contains("image_input")) {
                searchAIInputEditBar.LJIIL.setVisibility(8);
            }
            List<String> list4 = c1202310hHe.LJ;
            if (list4 != null && list4.contains("voice_input")) {
                searchAIInputEditBar.LJIIJJI.setVisibility(4);
            }
        }
    }

    public static final void onChanged$42(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        boolean z;
        InterfaceC1202680hIF interfaceC1202680hIFYk1;
        InterfaceC1202430hHq interfaceC1202430hHqLJIIIIZZ;
        InterfaceC1202680hIF interfaceC1202680hIFYk12;
        InterfaceC1202430hHq interfaceC1202430hHqLJIIIIZZ2;
        InterfaceC1202680hIF interfaceC1202680hIFYk13;
        InterfaceC1202430hHq interfaceC1202430hHqLJIIIIZZ3;
        String string;
        InterfaceC1202680hIF interfaceC1202680hIFYk14;
        InterfaceC1202430hHq interfaceC1202430hHqLJIIIIZZ4;
        FrameLayout.LayoutParams layoutParams;
        String str = (String) obj;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            final SearchAIInputEditBar searchAIInputEditBar = (SearchAIInputEditBar) aObserverS256S0100000_26.l0;
            TimonTransmit.android_view_View_postDelayed(searchAIInputEditBar.LJIILL, new Runnable() { // from class: X.0hHn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    searchAIInputEditBar.LJIILLIIL();
                }
            }, 200L);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchAIInputEditBar.LIZIZ, searchAIInputEditBar.LJJJJI);
            searchAIInputEditBar.LIZIZ.setVisibility(0);
            Editable text = searchAIInputEditBar.LJIILL.getText();
            if (text == null || (string = text.toString()) == null) {
                string = "";
            }
            searchAIInputEditBar.LJJJJIZL = string;
            searchAIInputEditBar.LJIJJ(new ALambdaS857S0100000_26(searchAIInputEditBar, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
            searchAIInputEditBar.LJIILL.setText(str);
            searchAIInputEditBar.LJIILL.setSelection(str.length());
            searchAIInputEditBar.LJIIIIZZ.setBackgroundResource(R.drawable.__res_0x7f080fa6);
            ViewGroup.LayoutParams layoutParams2 = searchAIInputEditBar.LJIJI.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.leftMargin = searchAIInputEditBar.LJI.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0709d6) + ((int) C938603ev.LIZ(40));
            }
            searchAIInputEditBar.LJIJI.requestLayout();
            searchAIInputEditBar.LJIJ.addView(searchAIInputEditBar.LJI());
            searchAIInputEditBar.LIZLLL();
            if (SearchAiInputHotZoneExperiment.LIZ() && searchAIInputEditBar.LJIIIZ.getVisibility() == 8) {
                searchAIInputEditBar.LJIIIZ.setVisibility(4);
                searchAIInputEditBar.LJJIIZI = false;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchAIInputEditBar.LJI(), new ACListenerS40S0100000_2(searchAIInputEditBar, 3664));
            SearchAiViewModel searchAiViewModelLJIIJ = searchAIInputEditBar.LJIIJ();
            if (searchAiViewModelLJIIJ != null && (interfaceC1202680hIFYk14 = searchAiViewModelLJIIJ.Yk1()) != null && (interfaceC1202430hHqLJIIIIZZ4 = interfaceC1202680hIFYk14.LJIIIIZZ(null)) != null) {
                interfaceC1202430hHqLJIIIIZZ4.c7();
                return;
            }
            return;
        }
        if (!C099T.LIZ()) {
            return;
        }
        SearchAiViewModel searchAiViewModelLJIIJ2 = ((SearchAIInputEditBar) aObserverS256S0100000_26.l0).LJIIJ();
        if (searchAiViewModelLJIIJ2 != null && (interfaceC1202680hIFYk13 = searchAiViewModelLJIIJ2.Yk1()) != null && (interfaceC1202430hHqLJIIIIZZ3 = interfaceC1202680hIFYk13.LJIIIIZZ(null)) != null) {
            interfaceC1202430hHqLJIIIIZZ3.u();
        }
        SearchAIInputEditBar searchAIInputEditBar2 = (SearchAIInputEditBar) aObserverS256S0100000_26.l0;
        if (searchAIInputEditBar2.LJJI(searchAIInputEditBar2.LJJJJIZL)) {
            SearchAiViewModel searchAiViewModelLJIIJ3 = ((SearchAIInputEditBar) aObserverS256S0100000_26.l0).LJIIJ();
            if (searchAiViewModelLJIIJ3 == null || (interfaceC1202680hIFYk12 = searchAiViewModelLJIIJ3.Yk1()) == null || (interfaceC1202430hHqLJIIIIZZ2 = interfaceC1202680hIFYk12.LJIIIIZZ(null)) == null) {
                return;
            }
            interfaceC1202430hHqLJIIIIZZ2.LLLLII();
            return;
        }
        SearchAiViewModel searchAiViewModelLJIIJ4 = ((SearchAIInputEditBar) aObserverS256S0100000_26.l0).LJIIJ();
        if (searchAiViewModelLJIIJ4 == null || (interfaceC1202680hIFYk1 = searchAiViewModelLJIIJ4.Yk1()) == null || (interfaceC1202430hHqLJIIIIZZ = interfaceC1202680hIFYk1.LJIIIIZZ(null)) == null) {
            return;
        }
        interfaceC1202430hHqLJIIIIZZ.LLLLLZIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$63(Y.AObserverS256S0100000_26 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS256S0100000_26.onChanged$63(Y.AObserverS256S0100000_26, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$16(Y.AObserverS256S0100000_26 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS256S0100000_26.onChanged$16(Y.AObserverS256S0100000_26, java.lang.Object):void");
    }

    public static final void onChanged$5(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        DmtDefaultView dmtDefaultView;
        KeyEvent.Callback callbackInflate;
        ESCommonListAdapter eSCommonListAdapter;
        ESCommonListAdapter eSCommonListAdapter2;
        ESCommonListAdapter eSCommonListAdapter3;
        LoadStatus loadStatus = (LoadStatus) obj;
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        DmtDefaultView dmtDefaultView2 = null;
        switch (C1182410glY.LIZ[loadStatus.ordinal()]) {
            case 1:
                ECAiSearchResultListPresenter eCAiSearchResultListPresenter = (ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0;
                eCAiSearchResultListPresenter.p = false;
                eCAiSearchResultListPresenter.LLJL();
                DmtTextLoadingLayout dmtTextLoadingLayout = ((ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0).i;
                if (dmtTextLoadingLayout != null) {
                    dmtTextLoadingLayout.setBoxViewBackground(null);
                }
                DmtTextLoadingLayout dmtTextLoadingLayout2 = ((ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0).i;
                if (dmtTextLoadingLayout2 != null) {
                    dmtTextLoadingLayout2.setVisibility(0);
                }
                ESCommonList eSCommonList = ((ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0).c;
                if (eSCommonList != null) {
                    eSCommonList.setVisibility(4);
                }
                ECAiSearchResultListPresenter eCAiSearchResultListPresenter2 = (ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0;
                try {
                    ViewStub viewStub = eCAiSearchResultListPresenter2.j;
                    if (viewStub != null) {
                        viewStub.setVisibility(8);
                    }
                    ViewStub viewStub2 = eCAiSearchResultListPresenter2.k;
                    if (viewStub2 != null) {
                        viewStub2.setVisibility(8);
                    }
                    ViewStub viewStub3 = eCAiSearchResultListPresenter2.l;
                    if (viewStub3 != null) {
                        viewStub3.setVisibility(8);
                    }
                    DmtDefaultView dmtDefaultView3 = eCAiSearchResultListPresenter2.n;
                    if (dmtDefaultView3 != null) {
                        dmtDefaultView3.setVisibility(8);
                    }
                    objCreateFailure3 = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure3);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter$setLoadStatusObserver$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure3 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure3);
                }
                Result.m1865boximpl(objCreateFailure3);
                return;
            case 2:
                DmtTextLoadingLayout dmtTextLoadingLayout3 = ((ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0).i;
                if (dmtTextLoadingLayout3 != null) {
                    dmtTextLoadingLayout3.setVisibility(4);
                }
                RecyclerView recyclerView = ((ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0).d;
                if (recyclerView != null) {
                    recyclerView.setVisibility(0);
                }
                ECAiSearchResultListPresenter eCAiSearchResultListPresenter3 = (ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0;
                try {
                    ViewStub viewStub4 = eCAiSearchResultListPresenter3.j;
                    if (viewStub4 != null) {
                        viewStub4.setVisibility(8);
                    }
                    ViewStub viewStub5 = eCAiSearchResultListPresenter3.k;
                    if (viewStub5 != null) {
                        viewStub5.setVisibility(8);
                    }
                    ViewStub viewStub6 = eCAiSearchResultListPresenter3.l;
                    if (viewStub6 != null) {
                        viewStub6.setVisibility(8);
                    }
                    DmtDefaultView dmtDefaultView4 = eCAiSearchResultListPresenter3.n;
                    if (dmtDefaultView4 != null) {
                        dmtDefaultView4.setVisibility(8);
                    }
                    objCreateFailure2 = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter$setLoadStatusObserver$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                Result.m1865boximpl(objCreateFailure2);
                return;
            case 3:
                DmtTextLoadingLayout dmtTextLoadingLayout4 = ((ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0).i;
                if (dmtTextLoadingLayout4 != null) {
                    dmtTextLoadingLayout4.setVisibility(4);
                }
                ECAiSearchResultListPresenter eCAiSearchResultListPresenter4 = (ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0;
                try {
                    ViewStub viewStub7 = eCAiSearchResultListPresenter4.k;
                    if (viewStub7 != null) {
                        viewStub7.setVisibility(8);
                    }
                    ViewStub viewStub8 = eCAiSearchResultListPresenter4.l;
                    if (viewStub8 != null) {
                        viewStub8.setVisibility(8);
                    }
                    eCAiSearchResultListPresenter4.LLJLILLLLZIIL();
                    DmtDefaultView dmtDefaultView5 = eCAiSearchResultListPresenter4.n;
                    if (dmtDefaultView5 != null) {
                        dmtDefaultView5.setVisibility(8);
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter$setLoadStatusObserver$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th3);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
                return;
            case 4:
                DmtTextLoadingLayout dmtTextLoadingLayout5 = ((ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0).i;
                if (dmtTextLoadingLayout5 != null) {
                    dmtTextLoadingLayout5.setVisibility(4);
                }
                try {
                    ViewStub viewStub9 = ((ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0).j;
                    if (viewStub9 != null) {
                        viewStub9.setVisibility(8);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter$setLoadStatusObserver$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th4));
                }
                ((ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0).LLJLLL();
                return;
            case 5:
                ESCommonList eSCommonList2 = ((ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0).c;
                if (eSCommonList2 == null || (eSCommonListAdapter3 = eSCommonList2.b) == null) {
                    return;
                }
                eSCommonListAdapter3.showLoadMoreLoading();
                return;
            case 6:
                ESCommonList eSCommonList3 = ((ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0).c;
                if (eSCommonList3 == null || (eSCommonListAdapter2 = eSCommonList3.b) == null) {
                    return;
                }
                eSCommonListAdapter2.showLoadMoreError();
                return;
            case 7:
                ESCommonList eSCommonList4 = ((ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0).c;
                if (eSCommonList4 == null) {
                    return;
                }
                eSCommonList4.LJII();
                return;
            case 8:
                ESCommonList eSCommonList5 = ((ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0).c;
                if (eSCommonList5 == null || (eSCommonListAdapter = eSCommonList5.b) == null) {
                    return;
                }
                eSCommonListAdapter.resetLoadMoreState();
                return;
            case 9:
                final ECAiSearchResultListPresenter eCAiSearchResultListPresenter5 = (ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0;
                final Context context = eCAiSearchResultListPresenter5.getFragment().getContext();
                if (context == null) {
                    return;
                }
                DebounceOnClickListener debounceOnClickListener = new DebounceOnClickListener() { // from class: X.0gla
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view) {
                        Context context2 = context;
                        final ECAiSearchResultListPresenter eCAiSearchResultListPresenter6 = eCAiSearchResultListPresenter5;
                        AccountProxyService.showLogin(context2, "search_ecommerce", "click_search_ecommerce_button", null, new AccountProxyService.OnLoginCallback() { // from class: X.0glb
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultCancelled(Bundle bundle) {
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                                if (AccountProxyService.userService().isLogin()) {
                                    C1183260gmv c1183260gmv = eCAiSearchResultListPresenter6.b;
                                    if (c1183260gmv == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                        c1183260gmv = null;
                                    }
                                    c1183260gmv.al1(RefreshTrigger.RefreshOthers);
                                }
                            }
                        });
                    }
                };
                DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(UGFileUtilsKt.getContext());
                builder.LIZLLL(R.drawable.__res_0x7f081a6b);
                builder.title(R.string.__res_0x7f11b4a0);
                builder.desc(R.string.__res_0x7f11b4a1);
                builder.LIZ.LJIJJLI = SearchStatusName.NEED_LOGIN.getType();
                builder.button(ButtonStyle.SOLID, R.string.__res_0x7f11b49f, debounceOnClickListener);
                DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
                try {
                    if (eCAiSearchResultListPresenter5.n == null) {
                        ViewStub viewStub10 = eCAiSearchResultListPresenter5.f8545m;
                        if (viewStub10 != null) {
                            callbackInflate = viewStub10.inflate();
                        } else {
                            callbackInflate = null;
                        }
                        if (callbackInflate instanceof DmtDefaultView) {
                            dmtDefaultView2 = (DmtDefaultView) callbackInflate;
                        }
                        eCAiSearchResultListPresenter5.n = dmtDefaultView2;
                    }
                    DmtDefaultView dmtDefaultView6 = eCAiSearchResultListPresenter5.n;
                    if (dmtDefaultView6 != null) {
                        dmtDefaultView6.setStatus(dmtDefaultStatusBuild);
                    }
                    if (dmtDefaultView == null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    dmtDefaultView = eCAiSearchResultListPresenter5.n;
                    if (dmtDefaultView != null) {
                        dmtDefaultView.setVisibility(0);
                    }
                }
            case 10:
                ((ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0).LLJL();
                ((ECAiSearchResultListPresenter) aObserverS256S0100000_26.l0).LLJLIL();
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0117, code lost:
    
        r1 = new X.C1174860gZN();
        r1.LJ("client_cannot_generate_tab");
        r1.LIZLLL();
        r0 = r3.LIZLLL(r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$66(Y.AObserverS256S0100000_26 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS256S0100000_26.onChanged$66(Y.AObserverS256S0100000_26, java.lang.Object):void");
    }

    public static final void onChanged$70(AObserverS256S0100000_26 aObserverS256S0100000_26, Object obj) {
        ESCommonListAdapter eSCommonListAdapter;
        Object objCreateFailure;
        View viewInflate;
        ECSearchEmptyView eCSearchEmptyView;
        SearchClickLinkConfig searchClickLinkConfig;
        GlobalDoodleConfig globalDoodleConfig;
        InterfaceC1175240gZz interfaceC1175240gZzLJII;
        GlobalDoodleConfig globalDoodleConfig2;
        Object objCreateFailure2;
        View viewInflate2;
        SearchNoResultView searchNoResultView;
        String enterFrom;
        InterfaceC1175240gZz interfaceC1175240gZzLJII2;
        C08NC vHProducer;
        RecyclerView.RecycledViewPool recycledViewPool;
        RecyclerView innerView;
        InterfaceC1181990gks interfaceC1181990gksLLJLILLLLZIIL;
        InterfaceC1178390gf4 interfaceC1178390gf4LJIIIZ;
        InterfaceC1175240gZz interfaceC1175240gZzLJII3;
        DmtDefaultView dmtDefaultView;
        View viewInflate3;
        ESCommonListAdapter eSCommonListAdapter2;
        ESCommonListAdapter eSCommonListAdapter3;
        ViewTreeObserver viewTreeObserver;
        InterfaceC1175240gZz interfaceC1175240gZzLJII4;
        InterfaceC1175240gZz interfaceC1175240gZzLJII5;
        LoadStatus loadStatus = (LoadStatus) obj;
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        C1181120gjT.LIZLLL("ECSearchRequest", "loadStatus liveData received: " + loadStatus);
        SearchResultParam searchResultParam = null;
        DmtDefaultView dmtDefaultView2 = null;
        C1182040gkx c1182040gkx = null;
        String keyword = null;
        String keyword2 = null;
        switch (C1182400glX.LIZ[loadStatus.ordinal()]) {
            case 1:
                C1187770guC.LIZIZ(((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).getFragment()).d = 1;
                ECSearchResultListPresenter eCSearchResultListPresenter = (ECSearchResultListPresenter) aObserverS256S0100000_26.l0;
                eCSearchResultListPresenter.x2 = false;
                eCSearchResultListPresenter.H2 = false;
                C1180050ghk c1180050ghkLIZ = C1180040ghj.LIZ(eCSearchResultListPresenter.getFragment());
                if (c1180050ghkLIZ != null) {
                    c1180050ghkLIZ.c = false;
                    ((ArrayList) c1180050ghkLIZ.b).clear();
                }
                InterfaceC1181990gks interfaceC1181990gksLLJLILLLLZIIL2 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).LLJLILLLLZIIL();
                if (interfaceC1181990gksLLJLILLLLZIIL2 != null && (interfaceC1175240gZzLJII3 = interfaceC1181990gksLLJLILLLLZIIL2.LJII()) != null) {
                    interfaceC1175240gZzLJII3.Sc(((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).V, true);
                }
                InterfaceC1181990gks interfaceC1181990gksLLJLILLLLZIIL3 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).LLJLILLLLZIIL();
                if (interfaceC1181990gksLLJLILLLLZIIL3 != null && interfaceC1181990gksLLJLILLLLZIIL3.LJIILIIL()) {
                    ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).LLL();
                    SkeletonCroppedImageView skeletonCroppedImageView = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).A;
                    if (skeletonCroppedImageView != null) {
                        skeletonCroppedImageView.setVisibility(0);
                    }
                } else {
                    DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).z;
                    if (doubleBallSwipeRefreshLayout == null || !doubleBallSwipeRefreshLayout.isRefreshing()) {
                        C1182040gkx c1182040gkx2 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).d;
                        if (c1182040gkx2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            c1182040gkx2 = null;
                        }
                        List<SearchAggregateCommodity> items = c1182040gkx2.getItems();
                        if (items != null && !items.isEmpty()) {
                            ECSearchResultListPresenter eCSearchResultListPresenter2 = (ECSearchResultListPresenter) aObserverS256S0100000_26.l0;
                            DmtTextLoadingLayout dmtTextLoadingLayout = eCSearchResultListPresenter2.f;
                            if (dmtTextLoadingLayout != null) {
                                dmtTextLoadingLayout.setBoxViewBackground(eCSearchResultListPresenter2.f12059m);
                            }
                        } else {
                            DmtTextLoadingLayout dmtTextLoadingLayout2 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).f;
                            if (dmtTextLoadingLayout2 != null) {
                                dmtTextLoadingLayout2.setBoxViewBackground(null);
                            }
                        }
                        DmtTextLoadingLayout dmtTextLoadingLayout3 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).f;
                        if (dmtTextLoadingLayout3 != null) {
                            dmtTextLoadingLayout3.setVisibility(0);
                        }
                    }
                }
                ECSearchResultListPresenter eCSearchResultListPresenter3 = (ECSearchResultListPresenter) aObserverS256S0100000_26.l0;
                try {
                    ViewStub viewStub = eCSearchResultListPresenter3.g;
                    if (viewStub != null) {
                        viewStub.setVisibility(8);
                    }
                    ViewStub viewStub2 = eCSearchResultListPresenter3.f12055J;
                    if (viewStub2 != null) {
                        viewStub2.setVisibility(8);
                    }
                    ViewStub viewStub3 = eCSearchResultListPresenter3.K;
                    if (viewStub3 != null) {
                        viewStub3.setVisibility(8);
                    }
                    DmtDefaultView dmtDefaultView3 = eCSearchResultListPresenter3.M;
                    if (dmtDefaultView3 != null) {
                        dmtDefaultView3.setVisibility(8);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.res.ECSearchResultListPresenter$setLoadStatusObserver$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                ECSearchResultListPresenter eCSearchResultListPresenter4 = (ECSearchResultListPresenter) aObserverS256S0100000_26.l0;
                C1182040gkx c1182040gkx3 = eCSearchResultListPresenter4.d;
                if (c1182040gkx3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c1182040gkx3 = null;
                }
                if (!c1182040gkx3.cl1() && c1182040gkx3.c.getValue() != RefreshTrigger.SearchPullRefresh && !C014H.LIZLLL() && (interfaceC1181990gksLLJLILLLLZIIL = eCSearchResultListPresenter4.LLJLILLLLZIIL()) != null && (interfaceC1178390gf4LJIIIZ = interfaceC1181990gksLLJLILLLLZIIL.LJIIIZ()) != null) {
                    interfaceC1178390gf4LJIIIZ.LIZJ(eCSearchResultListPresenter4.V);
                }
                eCSearchResultListPresenter4.a.L.closeKiwiMode(null, null);
                ESCommonList eSCommonList = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).C2;
                if (eSCommonList != null) {
                    vHProducer = eSCommonList.getVHProducer();
                } else {
                    vHProducer = null;
                }
                ESCommonList eSCommonList2 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).C2;
                if (eSCommonList2 != null && (innerView = eSCommonList2.getInnerView()) != null) {
                    recycledViewPool = innerView.getRecycledViewPool();
                } else {
                    recycledViewPool = null;
                }
                C21050086j.LIZIZ(vHProducer, recycledViewPool, ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).V);
                C1182040gkx c1182040gkx4 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).d;
                if (c1182040gkx4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    c1182040gkx = c1182040gkx4;
                }
                if (!c1182040gkx.cl1()) {
                    ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).f12060t = 1;
                    return;
                } else {
                    ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).f12060t = 4;
                    return;
                }
            case 2:
                SearchFluencyMonitor searchFluencyMonitorLIZ = C890840YqN.LIZ(((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).getFragment());
                if (searchFluencyMonitorLIZ != null) {
                    searchFluencyMonitorLIZ.el1();
                }
                ECSearchResultListPresenter eCSearchResultListPresenter5 = (ECSearchResultListPresenter) aObserverS256S0100000_26.l0;
                eCSearchResultListPresenter5.u1 = true;
                ECSearchABSkeletonDiagramView eCSearchABSkeletonDiagramView = eCSearchResultListPresenter5.H;
                if (eCSearchABSkeletonDiagramView != null) {
                    eCSearchABSkeletonDiagramView.setVisibility(8);
                }
                DmtTextLoadingLayout dmtTextLoadingLayout4 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).f;
                if (dmtTextLoadingLayout4 != null) {
                    dmtTextLoadingLayout4.setVisibility(4);
                }
                DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).z;
                if (doubleBallSwipeRefreshLayout2 != null) {
                    doubleBallSwipeRefreshLayout2.setRefreshing(false);
                }
                RecyclerView recyclerView = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).b;
                if (recyclerView != null) {
                    recyclerView.setVisibility(0);
                }
                ECSearchResultListPresenter eCSearchResultListPresenter6 = (ECSearchResultListPresenter) aObserverS256S0100000_26.l0;
                try {
                    ViewStub viewStub4 = eCSearchResultListPresenter6.g;
                    if (viewStub4 != null) {
                        viewStub4.setVisibility(8);
                    }
                    ViewStub viewStub5 = eCSearchResultListPresenter6.f12055J;
                    if (viewStub5 != null) {
                        viewStub5.setVisibility(8);
                    }
                    ViewStub viewStub6 = eCSearchResultListPresenter6.K;
                    if (viewStub6 != null) {
                        viewStub6.setVisibility(8);
                    }
                    DmtDefaultView dmtDefaultView4 = eCSearchResultListPresenter6.M;
                    if (dmtDefaultView4 != null) {
                        dmtDefaultView4.setVisibility(8);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.com.res.ECSearchResultListPresenter$setLoadStatusObserver$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                InterfaceC1181990gks interfaceC1181990gksLLJLILLLLZIIL4 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).LLJLILLLLZIIL();
                if (interfaceC1181990gksLLJLILLLLZIIL4 != null && (interfaceC1175240gZzLJII5 = interfaceC1181990gksLLJLILLLLZIIL4.LJII()) != null) {
                    interfaceC1175240gZzLJII5.Sc(((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).V, false);
                }
                InterfaceC1181990gks interfaceC1181990gksLLJLILLLLZIIL5 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).LLJLILLLLZIIL();
                if (interfaceC1181990gksLLJLILLLLZIIL5 != null && (interfaceC1175240gZzLJII4 = interfaceC1181990gksLLJLILLLLZIIL5.LJII()) != null) {
                    interfaceC1175240gZzLJII4.Te(1);
                }
                RecyclerView recyclerView2 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).b;
                if (recyclerView2 == null || (viewTreeObserver = recyclerView2.getViewTreeObserver()) == null) {
                    return;
                }
                final ECSearchResultListPresenter eCSearchResultListPresenter7 = (ECSearchResultListPresenter) aObserverS256S0100000_26.l0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0glg
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        String enterFromSecond;
                        ViewTreeObserver viewTreeObserver2;
                        int paddingTop;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        List<View> children;
                        int size;
                        int measuredHeight;
                        List<View> children2;
                        View view;
                        List<View> children3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
                        List<View> children4;
                        AppBarLayout appBarLayout;
                        boolean z;
                        Context context = eCSearchResultListPresenter7.getFragment().getContext();
                        if (context == null) {
                            return;
                        }
                        List<String> list = C3177014y.LIZ;
                        ABManager aBManager = ABManager.getInstance();
                        List<String> list2 = C3177014y.LIZ;
                        List<String> list3 = (List) aBManager.getValueSafely(true, "search_commodity_saas_alien_scene", 31744, List.class, list2);
                        if (list3 != null) {
                            list2 = list3;
                        }
                        C1182040gkx c1182040gkx5 = eCSearchResultListPresenter7.d;
                        View view2 = null;
                        if (c1182040gkx5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            c1182040gkx5 = null;
                        }
                        ECSearchParam eCSearchParam = c1182040gkx5.d;
                        if (eCSearchParam == null || (enterFromSecond = eCSearchParam.getEnterFromSecond()) == null) {
                            enterFromSecond = "";
                        }
                        if (list2.contains(enterFromSecond) && (appBarLayout = eCSearchResultListPresenter7.F) != null) {
                            EcommerceService.LIZ.getClass();
                            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                            if (ecommerceServiceLIZIZ != null && ecommerceServiceLIZIZ.LJJIIZ(context) && ABManager.getInstance().getIntValue(true, "search_commodity_saas_gs_hide", 31744, 0) == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            appBarLayout.setExpanded(!z);
                        }
                        C1182040gkx c1182040gkx6 = eCSearchResultListPresenter7.d;
                        if (c1182040gkx6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            c1182040gkx6 = null;
                        }
                        List<RenderLine> value = c1182040gkx6.g.getValue();
                        if (value != null) {
                            ECSearchResultListPresenter eCSearchResultListPresenter8 = eCSearchResultListPresenter7;
                            RecyclerView recyclerView3 = eCSearchResultListPresenter8.b;
                            if (recyclerView3 != null) {
                                paddingTop = recyclerView3.getPaddingTop();
                            } else {
                                paddingTop = 0;
                            }
                            RecyclerView recyclerView4 = eCSearchResultListPresenter8.b;
                            if (recyclerView4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView4, 0)) != null && (children = DitoUIUtils.INSTANCE.getChildren(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && (!children.isEmpty())) {
                                RecyclerView recyclerView5 = eCSearchResultListPresenter8.b;
                                if (recyclerView5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView5, 0)) != null && (children4 = DitoUIUtils.INSTANCE.getChildren(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2)) != null) {
                                    view2 = children4.get(0);
                                }
                                int i = 0;
                                for (Object obj2 : value) {
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    RenderLine renderLine = (RenderLine) obj2;
                                    if (view2 != null && (children3 = DitoUIUtils.INSTANCE.getChildren(view2)) != null) {
                                        size = children3.size();
                                    } else {
                                        size = 0;
                                    }
                                    if (Intrinsics.areEqual(renderLine.getEnableShow(), Boolean.FALSE) && i < size) {
                                        if (view2 != null && (children2 = DitoUIUtils.INSTANCE.getChildren(view2)) != null && (view = children2.get(i)) != null) {
                                            measuredHeight = view.getMeasuredHeight();
                                        } else {
                                            measuredHeight = 0;
                                        }
                                        paddingTop += measuredHeight;
                                    }
                                    i = i2;
                                }
                            }
                            float f = FilterSelectStatusViewModel.l;
                            FilterSelectStatusViewModel filterSelectStatusViewModelLIZ = C1182640glv.LIZ(eCSearchResultListPresenter8.getFragment());
                            if (filterSelectStatusViewModelLIZ != null) {
                                filterSelectStatusViewModelLIZ.f = value;
                            }
                            RecyclerView recyclerView6 = eCSearchResultListPresenter8.b;
                            if (recyclerView6 != null) {
                                recyclerView6.smoothScrollBy(0, paddingTop);
                            }
                        }
                        RecyclerView recyclerView7 = eCSearchResultListPresenter7.b;
                        if (recyclerView7 != null && (viewTreeObserver2 = recyclerView7.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                    }
                });
                return;
            case 3:
                SearchFluencyMonitor searchFluencyMonitorLIZ2 = C890840YqN.LIZ(((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).getFragment());
                if (searchFluencyMonitorLIZ2 != null) {
                    searchFluencyMonitorLIZ2.el1();
                }
                ECSearchResultListPresenter eCSearchResultListPresenter8 = (ECSearchResultListPresenter) aObserverS256S0100000_26.l0;
                eCSearchResultListPresenter8.u1 = false;
                ECSearchABSkeletonDiagramView eCSearchABSkeletonDiagramView2 = eCSearchResultListPresenter8.H;
                if (eCSearchABSkeletonDiagramView2 != null) {
                    eCSearchABSkeletonDiagramView2.setVisibility(8);
                }
                DmtTextLoadingLayout dmtTextLoadingLayout5 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).f;
                if (dmtTextLoadingLayout5 != null) {
                    dmtTextLoadingLayout5.setVisibility(4);
                }
                DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout3 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).z;
                if (doubleBallSwipeRefreshLayout3 != null) {
                    doubleBallSwipeRefreshLayout3.setRefreshing(false);
                }
                ECSearchResultListPresenter eCSearchResultListPresenter9 = (ECSearchResultListPresenter) aObserverS256S0100000_26.l0;
                try {
                    ViewStub viewStub7 = eCSearchResultListPresenter9.f12055J;
                    if (viewStub7 != null) {
                        viewStub7.setVisibility(8);
                    }
                    ViewStub viewStub8 = eCSearchResultListPresenter9.K;
                    if (viewStub8 != null) {
                        viewStub8.setVisibility(8);
                    }
                    eCSearchResultListPresenter9.LLLII();
                    DmtDefaultView dmtDefaultView5 = eCSearchResultListPresenter9.M;
                    if (dmtDefaultView5 != null) {
                        dmtDefaultView5.setVisibility(8);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.sea.com.res.ECSearchResultListPresenter$setLoadStatusObserver$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th3));
                }
                InterfaceC1181990gks interfaceC1181990gksLLJLILLLLZIIL6 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).LLJLILLLLZIIL();
                if (interfaceC1181990gksLLJLILLLLZIIL6 != null && (interfaceC1175240gZzLJII2 = interfaceC1181990gksLLJLILLLLZIIL6.LJII()) != null) {
                    interfaceC1175240gZzLJII2.Sc(((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).V, false);
                }
                C1187770guC.LIZIZ(((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).getFragment()).Zk1(false);
                ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).a.I.setValue(Boolean.TRUE);
                return;
            case 4:
                SearchFluencyMonitor searchFluencyMonitorLIZ3 = C890840YqN.LIZ(((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).getFragment());
                if (searchFluencyMonitorLIZ3 != null) {
                    searchFluencyMonitorLIZ3.el1();
                }
                ECSearchResultListPresenter eCSearchResultListPresenter10 = (ECSearchResultListPresenter) aObserverS256S0100000_26.l0;
                eCSearchResultListPresenter10.u1 = false;
                ECSearchABSkeletonDiagramView eCSearchABSkeletonDiagramView3 = eCSearchResultListPresenter10.H;
                if (eCSearchABSkeletonDiagramView3 != null) {
                    eCSearchABSkeletonDiagramView3.setVisibility(8);
                }
                DmtTextLoadingLayout dmtTextLoadingLayout6 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).f;
                if (dmtTextLoadingLayout6 != null) {
                    dmtTextLoadingLayout6.setVisibility(4);
                }
                try {
                    ViewStub viewStub9 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).g;
                    if (viewStub9 != null) {
                        viewStub9.setVisibility(8);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.sea.com.res.ECSearchResultListPresenter$setLoadStatusObserver$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th4));
                }
                ECSearchResultListPresenter eCSearchResultListPresenter11 = (ECSearchResultListPresenter) aObserverS256S0100000_26.l0;
                eCSearchResultListPresenter11.getClass();
                C1187770guC.LIZIZ(eCSearchResultListPresenter11.getFragment()).Zk1(false);
                C1182040gkx c1182040gkx5 = eCSearchResultListPresenter11.d;
                if (c1182040gkx5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c1182040gkx5 = null;
                }
                SearchCommodityAggregateResponse searchCommodityAggregateResponse = c1182040gkx5.q;
                C1182040gkx c1182040gkx6 = eCSearchResultListPresenter11.d;
                if (c1182040gkx6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c1182040gkx6 = null;
                }
                ECSearchParam eCSearchParam = c1182040gkx6.d;
                if (searchCommodityAggregateResponse != null && (globalDoodleConfig2 = searchCommodityAggregateResponse.getGlobalDoodleConfig()) != null && globalDoodleConfig2.noResultConfig != null) {
                    try {
                        ViewStub viewStub10 = eCSearchResultListPresenter11.f12055J;
                        if (viewStub10 != null) {
                            viewInflate2 = viewStub10.inflate();
                        } else {
                            viewInflate2 = null;
                        }
                        if ((viewInflate2 instanceof SearchNoResultView) && (searchNoResultView = (SearchNoResultView) viewInflate2) != null) {
                            GlobalDoodleConfig globalDoodleConfig3 = searchCommodityAggregateResponse.getGlobalDoodleConfig();
                            Intrinsics.checkNotNull(globalDoodleConfig3);
                            SearchClickLinkConfig noResultConfig = globalDoodleConfig3.noResultConfig;
                            Intrinsics.checkNotNullExpressionValue(noResultConfig, "noResultConfig");
                            if (eCSearchParam == null) {
                                enterFrom = null;
                            } else {
                                enterFrom = eCSearchParam.getEnterFrom();
                            }
                            String strLIZIZ = C1171180gTR.LIZIZ(0);
                            if (eCSearchParam != null) {
                                keyword = eCSearchParam.getKeyword();
                            }
                            searchNoResultView.LIZIZ(noResultConfig, enterFrom, strLIZIZ, keyword, 16);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.ecs7", "snoemp", "java/lang/Exception", ProfileManager.VERSION);
                        try {
                            ViewStub viewStub11 = eCSearchResultListPresenter11.f12055J;
                            if (viewStub11 != null) {
                                viewStub11.setVisibility(0);
                            }
                            objCreateFailure2 = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th5) {
                            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.sea.com.res.ecs7", "snoemp", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th5);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        Result.m1865boximpl(objCreateFailure2);
                    }
                } else {
                    try {
                        ViewStub viewStub12 = eCSearchResultListPresenter11.K;
                        if (viewStub12 != null) {
                            viewInflate = viewStub12.inflate();
                        } else {
                            viewInflate = null;
                        }
                        if ((viewInflate instanceof ECSearchEmptyView) && (eCSearchEmptyView = (ECSearchEmptyView) viewInflate) != null) {
                            eCSearchEmptyView.E1(eCSearchResultListPresenter11.Z, eCSearchResultListPresenter11.a.HV());
                            eCSearchEmptyView.I1();
                            if (searchCommodityAggregateResponse != null && (globalDoodleConfig = searchCommodityAggregateResponse.getGlobalDoodleConfig()) != null) {
                                searchClickLinkConfig = globalDoodleConfig.feedbackConfig;
                            } else {
                                searchClickLinkConfig = null;
                            }
                            if (eCSearchParam != null) {
                                keyword2 = eCSearchParam.getKeyword();
                            }
                            eCSearchEmptyView.D1(searchClickLinkConfig, keyword2, eCSearchResultListPresenter11.V);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.res.ecs7", "snoemp", "java/lang/Exception", ProfileManager.VERSION);
                        try {
                            ViewStub viewStub13 = eCSearchResultListPresenter11.K;
                            if (viewStub13 != null) {
                                viewStub13.setVisibility(0);
                            }
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th6) {
                            CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.sea.com.res.ecs7", "snoemp", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th6);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1865boximpl(objCreateFailure);
                    }
                }
                InterfaceC1181990gks interfaceC1181990gksLLJLILLLLZIIL7 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).LLJLILLLLZIIL();
                if (interfaceC1181990gksLLJLILLLLZIIL7 != null && (interfaceC1175240gZzLJII = interfaceC1181990gksLLJLILLLLZIIL7.LJII()) != null) {
                    interfaceC1175240gZzLJII.Sc(((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).V, false);
                }
                C1187770guC.LIZIZ(((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).getFragment()).Zk1(false);
                ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).a.I.setValue(Boolean.TRUE);
                return;
            case 5:
                ESCommonList eSCommonList3 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).C2;
                if (eSCommonList3 == null || (eSCommonListAdapter3 = eSCommonList3.b) == null) {
                    return;
                }
                eSCommonListAdapter3.showLoadMoreLoading();
                return;
            case 6:
                ESCommonList eSCommonList4 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).C2;
                if (eSCommonList4 != null && (eSCommonListAdapter = eSCommonList4.b) != null) {
                    eSCommonListAdapter.showLoadMoreError();
                }
                C1182520glj c1182520glj = C1182520glj.LIZ;
                C1182040gkx c1182040gkx7 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).d;
                if (c1182040gkx7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c1182040gkx7 = null;
                }
                ECSearchParam eCSearchParam2 = c1182040gkx7.d;
                if (eCSearchParam2 != null) {
                    searchResultParam = eCSearchParam2.getSearchResultParam();
                }
                c1182520glj.LIZ(1, searchResultParam);
                return;
            case 7:
                ESCommonList eSCommonList5 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).C2;
                if (eSCommonList5 == null) {
                    return;
                }
                eSCommonList5.LJII();
                return;
            case 8:
                ESCommonList eSCommonList6 = ((ECSearchResultListPresenter) aObserverS256S0100000_26.l0).C2;
                if (eSCommonList6 == null || (eSCommonListAdapter2 = eSCommonList6.b) == null) {
                    return;
                }
                eSCommonListAdapter2.resetLoadMoreState();
                return;
            case 9:
                final ECSearchResultListPresenter eCSearchResultListPresenter12 = (ECSearchResultListPresenter) aObserverS256S0100000_26.l0;
                final Context context = eCSearchResultListPresenter12.getFragment().getContext();
                if (context == null) {
                    return;
                }
                DebounceOnClickListener debounceOnClickListener = new DebounceOnClickListener() { // from class: X.0glZ
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view) {
                        Context context2 = context;
                        final ECSearchResultListPresenter eCSearchResultListPresenter13 = eCSearchResultListPresenter12;
                        AccountProxyService.showLogin(context2, "search_ecommerce", "click_search_ecommerce_button", null, new AccountProxyService.OnLoginCallback() { // from class: X.0ZBC
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultCancelled(Bundle bundle) {
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                                if (AccountProxyService.userService().isLogin()) {
                                    C1182040gkx c1182040gkx8 = eCSearchResultListPresenter13.d;
                                    if (c1182040gkx8 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                        c1182040gkx8 = null;
                                    }
                                    c1182040gkx8.el1(RefreshTrigger.RefreshOthers);
                                }
                            }
                        });
                    }
                };
                DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
                builder.LIZLLL(R.drawable.__res_0x7f081a6b);
                builder.title(R.string.__res_0x7f11b4a0);
                builder.desc(R.string.__res_0x7f11b4a1);
                builder.LIZ.LJIJJLI = SearchStatusName.NEED_LOGIN.getType();
                builder.button(ButtonStyle.SOLID, R.string.__res_0x7f11b49f, debounceOnClickListener);
                DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
                try {
                    if (eCSearchResultListPresenter12.M == null) {
                        ViewStub viewStub14 = eCSearchResultListPresenter12.L;
                        if (viewStub14 != null) {
                            viewInflate3 = viewStub14.inflate();
                        } else {
                            viewInflate3 = null;
                        }
                        if (viewInflate3 instanceof DmtDefaultView) {
                            dmtDefaultView2 = (DmtDefaultView) viewInflate3;
                        }
                        eCSearchResultListPresenter12.M = dmtDefaultView2;
                    }
                    DmtDefaultView dmtDefaultView6 = eCSearchResultListPresenter12.M;
                    if (dmtDefaultView6 != null) {
                        dmtDefaultView6.setStatus(dmtDefaultStatusBuild);
                    }
                    if (dmtDefaultView == null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    DmtDefaultView dmtDefaultView7 = eCSearchResultListPresenter12.M;
                    if (dmtDefaultView7 != null) {
                        dmtDefaultView7.setVisibility(0);
                    }
                }
            default:
                return;
        }
    }
}
