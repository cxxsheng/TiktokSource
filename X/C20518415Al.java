package X;

import Y.AFunctionS235S0000000_30;
import Y.AObjectS11S2200000_19;
import Y.AObjectS179S0100000_42;
import Y.AObjectS203S0200000_42;
import Y.AObjectS299S0100000_8;
import Y.AObjectS331S0100000_42;
import Y.AObjectS744S0100000_25;
import Y.AObjectS829S0100000_42;
import Y.AObserverS258S0100000_28;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.moreliveentrance.LiveTabForceRefreshStyle;
import com.bytedance.android.live.base.model.multisearch.MultiSearchParams;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.base.model.video.SoloKtvPublishModel;
import com.bytedance.android.live.browser.jsbridge.base.CheckDesktopGuideCanShowResultModel;
import com.bytedance.android.live.browser.jsbridge.base.UgRequestShowDesktopGuideResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService;
import com.bytedance.android.livehostapi.business.depend.rerank.ILiveReRankService;
import com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livehostapi.business.multitask.IIndependentTaskManager;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsClient;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsListener;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.monitor.PluginMonitorEntrance;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.api.NitaThreadMode;
import com.bytedance.nita.exception.NitaViewNotFindException;
import com.bytedance.nita.view.NitaViewFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.zoin.zstd.ZstdInputStream;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.LiveFragmentLifecycleAdDelegate;
import com.ss.android.ugc.aweme.ab.TabLiveDataLiveInitUnbindOpt;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.model.LiveHashTagCallbackAdapter;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.user.UserMaskScene;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.feed.long_press_panel.ILongPressPanelService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceLogParams;
import com.ss.android.ugc.aweme.feed.service.LongPressPanelServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hotspot.list.LiveHotSpotListDialog;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import com.ss.android.ugc.aweme.live.ILiveFragmentLifecycleAdDelegate;
import com.ss.android.ugc.aweme.live.ILiveHostOuterService;
import com.ss.android.ugc.aweme.live.ILiveInnerService;
import com.ss.android.ugc.aweme.live.LiveDummyActivity;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.XRtcUtils;
import com.ss.android.ugc.aweme.live.hostbusiness.HostTemplateProviderHelper;
import com.ss.android.ugc.aweme.live.hostbusiness.SmoothEnterCache;
import com.ss.android.ugc.aweme.live.livehostimpl.LiveHostEmoji;
import com.ss.android.ugc.aweme.live.livehostimpl.awemetools.ImageTemplateHelper;
import com.ss.android.ugc.aweme.live.livehostimpl.im.IMServiceWrapper;
import com.ss.android.ugc.aweme.live.livehostimpl.im.LiveIMManager;
import com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager;
import com.ss.android.ugc.aweme.live.util.LiveMsManagerImpl;
import com.ss.android.ugc.aweme.live.util.LiveNitaViewManager;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.marketing.impl.ECWidgetServiceImpl;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.paas_adapter.IRoomControllerConfig;
import com.ss.android.ugc.aweme.paas_adapter.RoomControllerConfigDefault;
import com.ss.android.ugc.aweme.pad_api.business.feed.ContinuePlayService;
import com.ss.android.ugc.aweme.pad_impl.device_connect.ContinuePlayToastServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiOpenPageServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.services.PoiSearchService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rank.api.service.IReRankOuterService;
import com.ss.android.ugc.aweme.rank.impl.service.ReRankOuterService;
import com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdHostService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.IVisualSearchService;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.services.external.ui.EditConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig;
import com.ss.android.ugc.aweme.services.external.ui.VideoMedia;
import com.ss.android.ugc.aweme.services.external.ui.VideoPublishConfig;
import com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService;
import com.ss.android.ugc.aweme.services.imagetemplate.TemplateEditConfig;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.setting.serverpush.pushsettings.PushSettingService;
import com.ss.android.ugc.aweme.setting.services.IPushSettingService;
import com.ss.android.ugc.aweme.share.ILiveShareService;
import com.ss.android.ugc.aweme.share.LiveShareService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.sticker.IStickerViewService;
import com.ss.android.ugc.aweme.sticker.data.LiveNoticeStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.xtab.newtab.service.LiveChannelServiceImpl;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.vcd.Vcd;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.ss.ugc.aweme.live.LiveModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Action;
import io.reactivex.subjects.PublishSubject;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import m.l.lynx.svs.impl.LynxServiceImpl;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15Al, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20518415Al extends C20518515Am {
    public static final DateFormat e = new SimpleDateFormat("MM-dd HH:mm", Locale.CHINA);
    public C15B6 a;
    public C20519215At b;
    public IMServiceWrapper c;
    public C1093300eRp d;

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final boolean isPadSplit() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void onNetworkQualityChanged(int i, String str) {
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void unregisterCallStatusListener(InterfaceC20519615Ax interfaceC20519615Ax) {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final InterfaceC279630Aqs getLiveFeedCacheHelper() {
        return new InterfaceC279630Aqs() { // from class: X.15BG
        };
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final InterfaceC1619006Fl getLiveMultiTabDepend() {
        return new InterfaceC1619006Fl() { // from class: X.15BH
        };
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean hasPadContinus() {
        return MultiDeviceLogParams.LIZIZ;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final BaseStatefulMethod<C1121590fBS, CheckDesktopGuideCanShowResultModel> getCanShowMethod() {
        return new C1121600fBT();
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final InterfaceC631680OjL getMsManager() {
        return new LiveMsManagerImpl();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final BaseStatefulMethod<C1121580fBR, UgRequestShowDesktopGuideResultModel> getRequestShowMethod() {
        return new C1121570fBQ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean getTabliveUnbindLiveInitOpt() {
        return TabLiveDataLiveInitUnbindOpt.LIZ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean isHotsoonR() {
        return AppContextManager.INSTANCE.isHotsoon();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final boolean isTTWebView() {
        return TTWebSdk.isTTWebView();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final boolean isUserAgreePrivacyPolicy() {
        return PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final void resetPoiMemoryPoiDetailData() {
        PoiServiceImpl.LLJJJJLIIL().resetPoiMemoryPoiDetailData();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void aquireCellularUISwitch() {
        EventBusWrapper.post(new Object() { // from class: X.15BL
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final Boolean checkStartInAvCallFloatWindow() {
        return Boolean.valueOf(XRtcUtils.LIZ());
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final Boolean checkWatchInAvCallFloatWindow() {
        return Boolean.valueOf(XRtcUtils.LIZIZ());
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void fetchLivePkFansGroupList() {
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getGroupService().LJJIII();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void forceStopLiveMixRoom() {
        EventBusWrapper.post(new C405740Fon());
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final String getDesktopParams() {
        LiveOuterService.LLLLLLIL().LLIIIJ();
        return C921650Zyy.LIZ.LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0eRp] */
    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final IHostBusiness.IFeedShareServiceForLive getFeedShareServiceForLive() {
        if (this.d == null) {
            this.d = new IHostBusiness.IFeedShareServiceForLive() { // from class: X.0eRp
                /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
                @Override // com.bytedance.android.livehostapi.business.IHostBusiness.IFeedShareServiceForLive
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final int getFeedShareIconPosition(com.bytedance.android.livesdkapi.depend.model.live.Room r8) {
                    /*
                        r7 = this;
                        com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService r5 = com.ss.android.ugc.aweme.feedliveshare.impl.FlsExpServiceImpl.LJIIJ()
                        r0 = 0
                        boolean r6 = r5.LJI(r0)
                        if (r8 == 0) goto L54
                        com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData r0 = r8.paidLiveData
                        if (r0 == 0) goto L18
                        int r0 = r0.paidType
                        long r3 = (long) r0
                        r1 = 1
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 == 0) goto L54
                    L18:
                        boolean r0 = r8.isOfficialChannelRoom
                        if (r0 != 0) goto L54
                        long r3 = r8.getLiveRoomMode()
                        r1 = 5
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 == 0) goto L54
                        com.bytedance.android.live.base.model.user.User r0 = r8.getOwner()
                        int r0 = r0.getSecret()
                        r2 = 1
                        if (r0 == r2) goto L54
                        java.lang.String r1 = r8.getOwnerUserIdString()
                        com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.get()
                        com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = r0.userService()
                        com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
                        java.lang.String r0 = r0.getUid()
                        boolean r0 = r1.equals(r0)
                        if (r0 != 0) goto L54
                    L4b:
                        if (r6 == 0) goto L56
                        if (r2 == 0) goto L56
                        r5.LJIIIIZZ()
                        r0 = 3
                        return r0
                    L54:
                        r2 = 0
                        goto L4b
                    L56:
                        r0 = -1
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1093300eRp.getFeedShareIconPosition(com.bytedance.android.livesdkapi.depend.model.live.Room):int");
                }

                @Override // com.bytedance.android.livehostapi.business.IHostBusiness.IFeedShareServiceForLive
                public final void openFeedShare(Context context, String str, long j, Boolean bool, final InterfaceC1093320eRr interfaceC1093320eRr) {
                    C19273510Lq c19273510Lq = new C19273510Lq();
                    c19273510Lq.LIZ = "live_room";
                    c19273510Lq.LIZIZ = "live_trans_layer";
                    c19273510Lq.LJ = "live_detail";
                    C14K2 c14k2 = new C14K2();
                    c14k2.LIZJ = str;
                    c14k2.LJIIZILJ = new C14K7() { // from class: X.0eRq
                        @Override // X.C14K7
                        public final void LIZ(Boolean bool2) {
                            InterfaceC1093320eRr interfaceC1093320eRr2 = interfaceC1093320eRr;
                            if (interfaceC1093320eRr2 != null) {
                                bool2.booleanValue();
                                interfaceC1093320eRr2.LIZ();
                            }
                        }
                    };
                    c14k2.LIZIZ = c19273510Lq;
                    c14k2.LIZLLL = 101;
                    c14k2.LJIIIIZZ = true;
                    c14k2.LJIIIZ = bool.booleanValue();
                    c14k2.LJIIJ = j;
                    C14BS.LIZIZ.LJIIJJI().LIZJ(context, c14k2);
                }
            };
        }
        return this.d;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final InterfaceC1862307Ba getLiveLargeFontService() {
        return new C955200ar5(LargeFontModeService.LIZ());
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final InterfaceC278830Apa getLiveMinimizeService() {
        return ((ILiveInnerService) C937420aOP.LIZIZ(ILiveInnerService.class)).getMinimizeService();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final String getLivePoiId() {
        return PoiServiceImpl.LLJJJJLIIL().getLivePoiId();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final String getLivePoiName() {
        return PoiServiceImpl.LLJJJJLIIL().getLivePoiName();
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final Pair<Integer, String> getLivePushOpenType() {
        return LiveOuterService.LLLLLLIL().getLivePushOpenType();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final ILiveRecommendToFriendsService getLiveRecommendToFiendsService() {
        return LiveOuterService.LLLLLLIL().getLiveRecommendToFiendsService();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final Room getNextFeedRoom() {
        InterfaceC8381039c interfaceC8381039c = C8380039b.LIZ;
        if (interfaceC8381039c != null) {
            return interfaceC8381039c.LJJ();
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final boolean hasCellularPermission() {
        if (C855730Xaq.LIZJ.LIZ(0, "key_switch_net_permission_r") != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean hasLiveHistoryPermission() {
        if (C855730Xaq.LIZJ.LIZ(0, "key_view_live_history_permission") != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean hasPermissionLimite() {
        if (C855730Xaq.LIZJ.LIZ(0, "key_shown_switch_net_notice_counts_r") < 4) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final void hideStickerView() {
        IStickerViewService iStickerViewService = (IStickerViewService) ServiceManagerExt.getOrNull(IStickerViewService.class);
        if (iStickerViewService != null) {
            iStickerViewService.hideStickerView();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean ignoreECWidgetFrequency() {
        return ECWidgetServiceImpl.LJFF().LIZIZ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean isAppInGuestMode() {
        return ComplianceServiceProvider.businessService().isGuestMode();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean isDeepCleanDowngrade() {
        return FileCacheManagerServiceImpl.LJIIJ().isDeepCleanDowngrade();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final boolean isEnablePersonalRecommend() {
        return ComplianceServiceProvider.businessService().isPersonalRecommendOn();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean isEnableShowTeenageTip() {
        return LiveHostOuterService.LJ().isEnableShowTeenageTip();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final void releaseStickerView() {
        IStickerViewService iStickerViewService = (IStickerViewService) ServiceManagerExt.getOrNull(IStickerViewService.class);
        if (iStickerViewService != null) {
            iStickerViewService.release();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final Boolean canShowPushPermissionGuide() {
        return Boolean.valueOf(!C0HDD.LIZJ(AppContextManager.INSTANCE.getApplicationContext()));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final boolean checkLynxPlugin() {
        if (AppContextManager.INSTANCE.isDouyinLite()) {
            return LynxServiceImpl.LIZLLL().isPluginLoaded();
        }
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void finishAllActivities() {
        Activity[] activityArrLIZ = ActivityUtil.INSTANCE.LIZ();
        if (activityArrLIZ != null) {
            for (Activity activity : activityArrLIZ) {
                if (activity != null) {
                    activity.finish();
                    activity.overridePendingTransition(0, 0);
                }
            }
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final String getCurrentBcmChain() {
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            return iSearchBusinessServiceLIZIZ.getCurrentBcmChain();
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final InterfaceC1579120r5P getHostIMService() {
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin;
        if (this.c == null && (iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false)) != null && iIMServiceCreateIIMServicebyMonsterPlugin.getConsultMsgService() != null) {
            this.c = new IMServiceWrapper(iIMServiceCreateIIMServicebyMonsterPlugin.getConsultMsgService(), iIMServiceCreateIIMServicebyMonsterPlugin);
        }
        return this.c;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final List<String> getHostRejectControllerBusinessTypes() {
        IRoomControllerConfig iRoomControllerConfigLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRoomControllerConfig.class, false);
        if (serviceFromMap != null) {
            iRoomControllerConfigLIZIZ = (IRoomControllerConfig) serviceFromMap;
        } else {
            iRoomControllerConfigLIZIZ = RoomControllerConfigDefault.LIZIZ();
        }
        return iRoomControllerConfigLIZIZ.LIZ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final IIndependentTaskManager getIndependentTaskManager() {
        if (LiveOuterService.LLLLLLIL() != null) {
            LiveOuterService.LLLLLLIL().getIndependentTaskManager();
            return IndependentTaskManager.LIZ;
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final C15BT getLiveRoomFragmentAdDelegate() {
        ILiveFragmentLifecycleAdDelegate liveFragmentLifecycleAdDelegate;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILiveFragmentLifecycleAdDelegate.class, false);
        if (serviceFromMap != null) {
            liveFragmentLifecycleAdDelegate = (ILiveFragmentLifecycleAdDelegate) serviceFromMap;
        } else {
            liveFragmentLifecycleAdDelegate = new LiveFragmentLifecycleAdDelegate();
        }
        return liveFragmentLifecycleAdDelegate.getLiveRoomFragmentAdDelegate();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final InterfaceC281350Ate getLiveSmartClientManager() {
        if (LiveOuterService.LLLLLLIL() != null) {
            LiveOuterService.LLLLLLIL().getLiveSmartClientManager();
            return C0BE4.LIZ;
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final String getNeedPersonalRecommend() {
        if (AccountProxyService.userService().isLogin()) {
            return C807920Vfv.LIZ.LIZ("need_personal_recommend", ProfileManager.VERSION);
        }
        return "0";
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final ILiveReRankService getReRankWebcastService() {
        IReRankOuterService iReRankOuterServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IReRankOuterService.class, false);
        if (serviceFromMap != null) {
            iReRankOuterServiceLIZJ = (IReRankOuterService) serviceFromMap;
        } else {
            iReRankOuterServiceLIZJ = ReRankOuterService.LIZJ();
        }
        iReRankOuterServiceLIZJ.LIZ();
        return new ILiveReRankService() { // from class: X.13Gm
            @Override // com.bytedance.android.livehostapi.business.depend.rerank.ILiveReRankService
            public final IWebcastReRankDelegate getDelegate() {
                return C20024413Gl.LIZ;
            }

            @Override // com.bytedance.android.livehostapi.business.depend.rerank.ILiveReRankService
            public final String getRecentItems() {
                return UniversalFeedRankService.LJI().getRecentItems();
            }

            @Override // com.bytedance.android.livehostapi.business.depend.rerank.ILiveReRankService
            public final void updateLastServerSideParam(String str) {
                UniversalFeedRankService.LJI().updateLastServerSideParam(str);
            }

            @Override // com.bytedance.android.livehostapi.business.depend.rerank.ILiveReRankService
            public final void updateUserSideParam(String str) {
                UniversalFeedRankService.LJI().updateUserSideParam(str);
            }
        };
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final List<BaseEmoji> getRecommendEmojiList() {
        return LiveHostEmoji.parseFromHost(EmojiServiceProxy.get().LJJIIZ(AppContextManager.INSTANCE.getApplicationContext()));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean getSceneNetPredict() {
        C2020107oy c2020107oy = C14LS.LIZIZ.get();
        if (c2020107oy != null && (System.currentTimeMillis() - c2020107oy.LIZ) / 1000 < c2020107oy.LIZLLL) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final Observable<List<String>> getStickerCategoryList() {
        IStickerViewService iStickerViewService = (IStickerViewService) ServiceManagerExt.getOrNull(IStickerViewService.class);
        if (iStickerViewService != null) {
            return iStickerViewService.getStickerCategoryList();
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean hasPadDevice() {
        ContinuePlayService continuePlayServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ContinuePlayService.class, false);
        if (serviceFromMap != null) {
            continuePlayServiceLJFF = (ContinuePlayService) serviceFromMap;
        } else {
            continuePlayServiceLJFF = ContinuePlayToastServiceImpl.LJFF();
        }
        if (continuePlayServiceLJFF == null) {
            return false;
        }
        return continuePlayServiceLJFF.hasPadDevice();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean isDouyinPreInstall() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!appContextManager.getChannel().equals("preinstall") && !appContextManager.isPreinstall()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean isHitStickerRefactorExperiment() {
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null) {
            return false;
        }
        return iExternalService.abTestService().enableStickerRefactor();
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final boolean isInAvCallFloatWindow() {
        ILiveHostOuterService iLiveHostOuterService = (ILiveHostOuterService) XRtcUtils.LIZ.getValue();
        if (iLiveHostOuterService != null && iLiveHostOuterService.LJJLI()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean isLivePushOpen() {
        IPushSettingService iPushSettingServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPushSettingService.class, false);
        if (serviceFromMap != null) {
            iPushSettingServiceLIZ = (IPushSettingService) serviceFromMap;
        } else {
            iPushSettingServiceLIZ = PushSettingService.LIZ();
        }
        return iPushSettingServiceLIZ.isLivePushOpen();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean isSearchScreenshotBubbleMobOpen() {
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            return iSearchBusinessServiceLIZIZ.isSearchScreenshotBubbleMobOpen();
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final boolean isShowStickerView() {
        IStickerViewService iStickerViewService = (IStickerViewService) ServiceManagerExt.getOrNull(IStickerViewService.class);
        if (iStickerViewService != null) {
            return iStickerViewService.isShowStickerView();
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void updateLivePushOpen() {
        IPushSettingService iPushSettingServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPushSettingService.class, false);
        if (serviceFromMap != null) {
            iPushSettingServiceLIZ = (IPushSettingService) serviceFromMap;
        } else {
            iPushSettingServiceLIZ = PushSettingService.LIZ();
        }
        iPushSettingServiceLIZ.updateLivePushOpen();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean usingVideoRecordFragment() {
        IABTestService iABTestServiceAbTestService;
        IExternalService orDefault = IExternalService.Companion.getOrDefault();
        if (orDefault == null || (iABTestServiceAbTestService = orDefault.abTestService()) == null) {
            return false;
        }
        return Boolean.TRUE.equals(Boolean.valueOf(iABTestServiceAbTestService.enableVideoRecordFragment()));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final boolean videoIsPublishable() {
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null) {
            return false;
        }
        return iExternalService.publishService().isPublishable();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final String getBcmChainInfo() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        try {
            BcmRawChain bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder((PageFinder) null, 20, true);
            if (bcmChainByFinder == null || bcmChainByFinder.getList() == null || bcmChainByFinder.getList().size() <= 0) {
                return "";
            }
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(bcmChainByFinder.toJSON());
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv20", "gbccha6i", "java/lang/Exception", ProfileManager.VERSION);
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final Pair<Disposable, Observable<Map<String, Object>>> startScanPadDevice() {
        final ContinuePlayService continuePlayServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ContinuePlayService.class, false);
        if (serviceFromMap != null) {
            continuePlayServiceLJFF = (ContinuePlayService) serviceFromMap;
        } else {
            continuePlayServiceLJFF = ContinuePlayToastServiceImpl.LJFF();
        }
        if (continuePlayServiceLJFF != null) {
            final PublishSubject publishSubjectCreate = PublishSubject.create();
            final AObjectS179S0100000_42 aObjectS179S0100000_42 = new AObjectS179S0100000_42(publishSubjectCreate, 97);
            final LiveData<C20520415Bf> liveDataLIZJ = continuePlayServiceLJFF.LIZJ();
            if (liveDataLIZJ != null) {
                liveDataLIZJ.observeForever(aObjectS179S0100000_42);
            }
            Disposable disposableLIZ = Disposables.LIZ(new Action() { // from class: X.15Bb
                @Override // io.reactivex.functions.Action
                public final void run() {
                    PublishSubject publishSubject = publishSubjectCreate;
                    ContinuePlayService continuePlayService = continuePlayServiceLJFF;
                    LiveData liveData = liveDataLIZJ;
                    Observer observer = aObjectS179S0100000_42;
                    publishSubject.onComplete();
                    if (continuePlayService != null && liveData != null) {
                        liveData.removeObserver(observer);
                    }
                }
            });
            continuePlayServiceLJFF.LIZIZ();
            return new Pair<>(disposableLIZ, publishSubjectCreate);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void unregisterPushPermissionGuideTrigger() {
        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        if (iPushApiCreateIPushApibyMonsterPlugin != null) {
            iPushApiCreateIPushApibyMonsterPlugin.unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_LIVE_FOLLOW);
        }
        IPushApi iPushApiCreateIPushApibyMonsterPlugin2 = PushService.createIPushApibyMonsterPlugin(false);
        if (iPushApiCreateIPushApibyMonsterPlugin2 != null) {
            iPushApiCreateIPushApibyMonsterPlugin2.unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_LIVE_COMMENT);
        }
        IPushApi iPushApiCreateIPushApibyMonsterPlugin3 = PushService.createIPushApibyMonsterPlugin(false);
        if (iPushApiCreateIPushApibyMonsterPlugin3 != null) {
            iPushApiCreateIPushApibyMonsterPlugin3.unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_RED_ENVELOPE_CLOSE);
        }
        IPushApi iPushApiCreateIPushApibyMonsterPlugin4 = PushService.createIPushApibyMonsterPlugin(false);
        if (iPushApiCreateIPushApibyMonsterPlugin4 != null) {
            iPushApiCreateIPushApibyMonsterPlugin4.unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_LOTTERY_CLOSE);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final Boolean checkPadSplitEnterRoomRepeat(int i) {
        return Boolean.FALSE;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void monitorPluginInvoke(String str) {
        PluginMonitorEntrance.LIZ(str);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void preloadTemplateResource(String str) {
        ImageTemplateHelper.LIZ(str);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void addAnchorToPublishVideo(JsonObject jsonObject) {
        LiveHostOuterService.LJ().LJJLIIIJILLIZJL(jsonObject);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void addTopicToPublish(JsonObject jsonObject) {
        LiveHostOuterService.LJ().addTopicToPublish(jsonObject);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean isUserMaskV2Style(int i) {
        return C1316770kGG.LIZIZ.isUserMaskV2Style(i);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void loadLynxSoLib(View view) {
        LiveOuterService.LLLLLLIL().loadLynxSoLib(view);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void callRemoveRoom(String str) {
        EventBusWrapper.post(new C318750CUs(str));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void notifyNewRoomFragment(int i) {
        EventBusWrapper.post(new C405000Fnb(i));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void onDislikeRoom(long j) {
        EventBusWrapper.post(new C2008307n4(j));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void postDeleteReportRoomEvent(String str) {
        ILiveInnerService iLiveInnerService = (ILiveInnerService) C937420aOP.LIZIZ(ILiveInnerService.class);
        if (iLiveInnerService != null) {
            iLiveInnerService.postReportLiveFeedEvent(str);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void registerCallStatusListener(final InterfaceC20519615Ax interfaceC20519615Ax) {
        XrtcProxyServiceImpl.LJJIJ().LJJ(new InterfaceC1837770xoa() { // from class: X.15Aw
            @Override // X.InterfaceC1837770xoa
            public final void LIZ() {
                interfaceC20519615Ax.LIZ();
            }

            @Override // X.InterfaceC1837770xoa
            public final void onCallEnd() {
                interfaceC20519615Ax.onCallEnd();
            }

            @Override // X.InterfaceC1837770xoa
            public final void LIZIZ(boolean z) {
                interfaceC20519615Ax.LIZIZ();
            }

            @Override // X.InterfaceC1837770xoa
            public final void LIZJ(boolean z) {
                interfaceC20519615Ax.LIZJ();
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void registerLoginOrLogoutListener(final C15BY c15by) {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.15BZ
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "LiveHostBusiness";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                c15by.LLJLLL(i);
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void registerTeenModeStatusListener(final C15B8 c15b8) {
        ComplianceServiceProvider.teenModeService().addTeenModeStatusListener(new TeenModeStatusListener() { // from class: X.15Ay
            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onReceiveServerStatus(boolean z) {
                c15b8.onReceiveServerStatus(z);
            }

            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onTeenModeStatusChange(boolean z) {
                c15b8.LIZ();
            }
        }, false);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void removePrivacyAgreeListener(C14NK c14nk) {
        ILiveInnerService iLiveInnerService = (ILiveInnerService) C937420aOP.LIZIZ(ILiveInnerService.class);
        if (iLiveInnerService != null) {
            iLiveInnerService.removePrivacyAgreeListener(c14nk);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void sendExitGuideButtonEvent(boolean z) {
        EventBusWrapper.post(new C775700UOf(z));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void sendExitGuideSimilarEvent(final boolean z) {
        EventBusWrapper.post(new Object(z) { // from class: X.01Iw
            public final boolean LIZ;

            public final Object[] LIZ() {
                return new Object[]{Boolean.valueOf(this.LIZ)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C353901Iw) {
                    return CheckNpe.checkEqual(((C353901Iw) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("ExitGuideSimilarRequestEvent:%s", LIZ());
            }

            {
                this.LIZ = z;
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final boolean addPrivacyAgreeListener(C14NK c14nk) {
        ILiveInnerService iLiveInnerService = (ILiveInnerService) C937420aOP.LIZIZ(ILiveInnerService.class);
        if (iLiveInnerService != null) {
            return iLiveInnerService.addPrivacyAgreeListener(c14nk);
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void broadcastPerfDowngrade(boolean z) {
        if (z) {
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMessageService().LJJ();
        } else {
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMessageService().LJIILJJIL();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void cancelVideoPublish(String str) {
        IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault().publishService();
        if (iAVPublishServicePublishService != null) {
            iAVPublishServicePublishService.cancelAndRemovePublish(str, false);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean checkIfAppWidgetInstalled(String str) {
        AppWidgetKey enumIfPresent = AppWidgetKey.getEnumIfPresent(str);
        if (enumIfPresent == null) {
            return false;
        }
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZIZ().getClass();
        return InstallStatusUtil.LJIIIIZZ(enumIfPresent);
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final String getBtmIdByWidget(String str) {
        str.getClass();
        if (!str.equals("livesdk_live_drawer_widget")) {
            if (!str.equals("livesdk_live_end_recommend_widget")) {
                return "";
            }
            return "a1128.b178569.c044935.d4540568";
        }
        return "a1128.b606918.c0.d0";
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final Observable<List<Sticker>> getCategoryStickerList(String str) {
        IStickerViewService iStickerViewService = (IStickerViewService) ServiceManagerExt.getOrNull(IStickerViewService.class);
        if (iStickerViewService != null) {
            return iStickerViewService.getCategoryStickerList(str).map(new AFunctionS235S0000000_30(3));
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void openEditAndPublishPage(C0KK3 c0kk3) {
        try {
            C500270Jcs.LIZ(c0kk3);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv20", "openEditAndPublishPage", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveHighlightMarkUtil", "publish error");
            c0kk3.LJIIJJI.LIZ(1);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void removeStickerFilter(C15B6 c15b6) {
        IStickerViewService iStickerViewService;
        C15B6 c15b62 = this.a;
        if (c15b62 != null && c15b62 == c15b6 && (iStickerViewService = (IStickerViewService) ServiceManagerExt.getOrNull(IStickerViewService.class)) != null) {
            iStickerViewService.removeStickerFilter(this.b);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void setLinkMicFloatWindowState(boolean z) {
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null && iExternalService.interactFloatWindowService() != null) {
            iExternalService.interactFloatWindowService().setLinkMicFloatWindowState(z);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void setOnStickerGameStateChangeListener(C15BQ c15bq) {
        IStickerViewService iStickerViewService = (IStickerViewService) ServiceManagerExt.getOrNull(IStickerViewService.class);
        if (iStickerViewService != null) {
            iStickerViewService.setOnGameStateChangeListener(new C0JXB() { // from class: X.15BA
            });
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void setPixelLoopLiveStickerPresenterProcessor(C15BV c15bv) {
        IStickerViewService iStickerViewService = (IStickerViewService) ServiceManagerExt.getOrNull(IStickerViewService.class);
        if (iStickerViewService != null) {
            iStickerViewService.setPixelLoopLiveStickerPresenterProcessor(new C0JXG() { // from class: X.15BB
            });
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final void setStickerMobHelper(C15BP c15bp) {
        IStickerViewService iStickerViewService = (IStickerViewService) ServiceManagerExt.getOrNull(IStickerViewService.class);
        if (iStickerViewService != null) {
            iStickerViewService.setStickerMobHelper(new C0JXF() { // from class: X.15BC
            });
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void tryToLocate(Cert cert) {
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (companion.isLocationEnabled()) {
            companion.getINSTANCE().tryToLocate(cert, null);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final String createJumpSourceBtmToken(String str) {
        try {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(btmSDK.getCurrentResumedPage());
            if (pageFinderVia != null && !TextUtils.isEmpty(str)) {
                return btmSDK.createJumpSourceBtmToken(str, pageFinderVia, null);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv20", "cjusobtmtok", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e2);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final JSONObject getTTWebViewPerfTiming(WebView webView) throws JSONException {
        if (TTWebSdk.isTTWebView()) {
            try {
                TTWebViewExtension tTWebViewExtension = new TTWebViewExtension(webView);
                JSONObject jSONObject = new JSONObject(tTWebViewExtension.getPerformanceTiming());
                jSONObject.put("ttwebview_new_metrics", tTWebViewExtension.getPerformanceMetrics("{}"));
                return jSONObject;
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv20", "gttwevper2tim", "org/json/JSONException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean hasLiveAppWidgetAdded(Context context) {
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey = AppWidgetKey.LIVE_SMALL_APP_WIDGET;
        installStatusUtilLIZIZ.getClass();
        if (!InstallStatusUtil.LJIIIIZZ(appWidgetKey)) {
            InstallStatusUtil installStatusUtilLIZIZ2 = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey2 = AppWidgetKey.LIVE_MEDIUM_APP_WIDGET;
            installStatusUtilLIZIZ2.getClass();
            if (!InstallStatusUtil.LJIIIIZZ(appWidgetKey2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean isFollowWidgetInstalledFromOtherApp(Function1<Boolean, Unit> function1) {
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey = AppWidgetKey.LIVE_SMALL_APP_WIDGET;
        installStatusUtilLIZIZ.getClass();
        if (!InstallStatusUtil.LJIIIZ(appWidgetKey, function1)) {
            InstallStatusUtil installStatusUtilLIZIZ2 = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey2 = AppWidgetKey.LIVE_MEDIUM_APP_WIDGET;
            installStatusUtilLIZIZ2.getClass();
            if (!InstallStatusUtil.LJIIIZ(appWidgetKey2, function1)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void registerPushPermissionGuideTrigger(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C15C2.LIZ = new WeakReference<>(fragment);
        C15C2.LIZIZ(PermissionScene.SCENE_AFTER_LIVE_FOLLOW);
        C15C2.LIZIZ(PermissionScene.SCENE_AFTER_LOTTERY_CLOSE);
        C15C2.LIZIZ(PermissionScene.SCENE_AFTER_RED_ENVELOPE_CLOSE);
        C15C2.LIZIZ(PermissionScene.SCENE_AFTER_LIVE_COMMENT);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.15At] */
    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void setStickerFilter(final C15B6 c15b6) {
        C20519215At c20519215At;
        IStickerViewService iStickerViewService = (IStickerViewService) ServiceManagerExt.getOrNull(IStickerViewService.class);
        C15B6 c15b62 = this.a;
        if (c15b62 == null || c15b62 != c15b6) {
            this.a = c15b6;
            if (iStickerViewService != null && (c20519215At = this.b) != null) {
                iStickerViewService.removeStickerFilter(c20519215At);
            }
            this.b = new C0JXK() { // from class: X.15At
                @Override // X.C0JXK
                public final boolean LLLJ(Effect effect, String str) {
                    return c15b6.LLLJ(effect, str);
                }
            };
        }
        if (iStickerViewService != null) {
            iStickerViewService.setStickerFilter(this.b);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean finishVideoRecordPage(Activity activity) {
        IExternalService.Companion companion;
        IExternalService orDefault;
        IABTestService iABTestServiceAbTestService;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService;
        IRecordPageFragmentService iRecordPageFragmentServiceRecordPageFragmentService2;
        if (usingVideoRecordFragment() && (orDefault = (companion = IExternalService.Companion).getOrDefault()) != null && (iABTestServiceAbTestService = orDefault.abTestService()) != null) {
            Boolean bool = Boolean.TRUE;
            if (bool.equals(Boolean.valueOf(iABTestServiceAbTestService.enableVideoRecordFragment())) && (iRecordPageFragmentServiceRecordPageFragmentService = orDefault.recordPageFragmentService()) != null && bool.equals(Boolean.valueOf(iRecordPageFragmentServiceRecordPageFragmentService.isVideoRecordFragmentInStack()))) {
                IExternalService orDefault2 = companion.getOrDefault();
                if (orDefault2 == null || (iRecordPageFragmentServiceRecordPageFragmentService2 = orDefault2.recordPageFragmentService()) == null) {
                    return false;
                }
                iRecordPageFragmentServiceRecordPageFragmentService2.exitRecordFragment(false, true);
                return true;
            }
        }
        IExternalService orDefault3 = IExternalService.Companion.getOrDefault();
        if (orDefault3 == null || orDefault3.classnameService() == null || activity == null || !orDefault3.singleCreationService().isRecordPageCompat(activity)) {
            return false;
        }
        orDefault3.singleCreationService().finishVideoRecordNewActivityCompat(activity);
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void openHostFansList(com.bytedance.android.live.base.model.user.User user) {
        User userLIZLLL = C2251271CxG.LIZLLL(user);
        if (userLIZLLL != null) {
            String uid = userLIZLLL.getUid();
            String secUid = userLIZLLL.getSecUid();
            String requestId = userLIZLLL.getRequestId();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), "aweme://profile/following/relation");
            smartRouteBuildRoute.withParam("uid", uid);
            smartRouteBuildRoute.withParam("sec_uid", secUid);
            smartRouteBuildRoute.withParam("user_data", (Serializable) userLIZLLL);
            smartRouteBuildRoute.withParam("follow_relation_type", "follower_relation");
            smartRouteBuildRoute.withParam("request_id", requestId);
            smartRouteBuildRoute.withParam("type", 1);
            smartRouteBuildRoute.withParam("enter_from", "others_homepage");
            smartRouteBuildRoute.withParam("extra_previous_page", "others_homepage");
            smartRouteBuildRoute.open();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final ArrayList<JSONObject> parseIntent(Intent intent) throws JSONException {
        if (intent == null) {
            return null;
        }
        Object obj = intent.getExtras().get("key_choose_media_data");
        ArrayList<JSONObject> arrayList = new ArrayList<>();
        if (obj != null) {
            ArrayList arrayList2 = (ArrayList) obj;
            for (int i = 0; i < arrayList2.size(); i++) {
                MediaModel mediaModel = (MediaModel) arrayList2.get(i);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", mediaModel.getType());
                    jSONObject.put("fileName", mediaModel.getFileName());
                    jSONObject.put("uri", mediaModel.getFileLocalUriPath());
                    arrayList.add(jSONObject);
                    mediaModel.getType();
                    mediaModel.getRelativePath();
                    mediaModel.getFileName();
                    mediaModel.getFileLocalUriPath();
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv20", "paint2", "org/json/JSONException", ProfileManager.VERSION);
                    throw new RuntimeException(e2);
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final C15C1 getReminderStyle(C20538015Hz c20538015Hz) {
        C1316710kGA c1316710kGALJI;
        C15C3 c15c3;
        C15C3 c15c32;
        Video video;
        VideoUrlModel playAddr;
        List<String> urlList;
        String strAddCommonParams;
        int height;
        int width;
        int duration;
        UrlModel originCover;
        List<String> urlList2;
        RemindEvent remindEventLIZ = C20537915Hy.LIZ(c20538015Hz);
        C20804516Mm c20804516Mm = null;
        str = null;
        str = null;
        str = null;
        String str = null;
        c20804516Mm = null;
        c20804516Mm = null;
        c20804516Mm = null;
        c20804516Mm = null;
        if (remindEventLIZ == null || (c1316710kGALJI = ComplianceServiceProvider.antiAddictionService().LJI(remindEventLIZ)) == null) {
            return null;
        }
        String str2 = c1316710kGALJI.LIZIZ;
        String str3 = c1316710kGALJI.LIZJ;
        C1316730kGC c1316730kGC = c1316710kGALJI.LIZLLL;
        if (c1316730kGC != null) {
            c15c3 = new C15C3(c1316730kGC.LIZ, c1316730kGC.LIZIZ);
        } else {
            c15c3 = null;
        }
        C1316730kGC c1316730kGC2 = c1316710kGALJI.LJ;
        if (c1316730kGC2 != null) {
            c15c32 = new C15C3(c1316730kGC2.LIZ, c1316730kGC2.LIZIZ);
        } else {
            c15c32 = null;
        }
        C1318010kIG c1318010kIG = c1316710kGALJI.LJFF;
        if (c1318010kIG != null && (video = c1318010kIG.LIZ.getVideo()) != null && (playAddr = video.getPlayAddr()) != null && (urlList = playAddr.getUrlList()) != null && (strAddCommonParams = AppLog.addCommonParams(urlList.get(urlList.size() - 1), true)) != null) {
            String aid = c1318010kIG.LIZ.getAid();
            if (aid == null) {
                aid = "";
            }
            int i = c1318010kIG.LIZIZ;
            int i2 = c1318010kIG.LIZJ;
            String str4 = c1318010kIG.LJ;
            Video video2 = c1318010kIG.LIZ.getVideo();
            if (video2 != null) {
                height = video2.getHeight();
            } else {
                height = 0;
            }
            Video video3 = c1318010kIG.LIZ.getVideo();
            if (video3 != null) {
                width = video3.getWidth();
            } else {
                width = 0;
            }
            Video video4 = c1318010kIG.LIZ.getVideo();
            if (video4 != null && (originCover = video4.getOriginCover()) != null && (urlList2 = originCover.getUrlList()) != null && (!urlList2.isEmpty())) {
                str = urlList2.get(urlList2.size() - 1);
            }
            String str5 = str;
            Video video5 = c1318010kIG.LIZ.getVideo();
            if (video5 != null) {
                duration = video5.getDuration();
            } else {
                duration = 0;
            }
            c20804516Mm = new C20804516Mm(aid, strAddCommonParams, i, i2, str4, height, width, str5, duration);
        }
        return new C15C1(str2, str3, c15c3, c15c32, c20804516Mm, c1316710kGALJI.LJI, c1316710kGALJI);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void onUpdateHostIMProxy(InterfaceC20454714u6 inLiveMsgProxy) {
        Activity activity;
        String str;
        InterfaceC204916150d interfaceC204916150d;
        LiveIMManager.LIZIZ.getValue().LIZ();
        Intrinsics.checkNotNullParameter(inLiveMsgProxy, "inLiveMsgProxy");
        if (C20454614u5.b == null) {
            C20454614u5.b = inLiveMsgProxy;
            Iterator it = ((ArrayList) C20454614u5.c).iterator();
            while (it.hasNext()) {
                C204915150c c204915150c = (C204915150c) ((Reference) it.next()).get();
                if (c204915150c != null) {
                    if (c204915150c.c == null) {
                        Context context = c204915150c.getContext();
                        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                            C937600aOh c937600aOhLIZIZ = inLiveMsgProxy.LIZIZ(activity, c204915150c.b);
                            c204915150c.a = c937600aOhLIZIZ;
                            if (c937600aOhLIZIZ != null) {
                                c937600aOhLIZIZ.getView();
                            } else {
                                c937600aOhLIZIZ = null;
                            }
                            c204915150c.c = c937600aOhLIZIZ;
                            if (c937600aOhLIZIZ != null) {
                                c204915150c.addView(c937600aOhLIZIZ);
                                String str2 = c204915150c.d;
                                if (str2 != null && (str = c204915150c.e) != null && (interfaceC204916150d = c204915150c.a) != null) {
                                    interfaceC204916150d.LIZ(str2, str);
                                }
                                c204915150c.d = null;
                                c204915150c.e = null;
                            } else {
                                C1420730mxw.LIZ("on error!!  hybridView is null");
                            }
                        } else {
                            C1420730mxw.LIZ("on error!!  context not activity");
                        }
                    } else {
                        ((InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class)).w("TTLIVE_IM_INDUSTRY", "caution!! redundant update hybridview");
                    }
                }
            }
            ((ArrayList) C20454614u5.c).clear();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final void loadTemplate(String str, InterfaceC1259680imB interfaceC1259680imB) {
        HostTemplateProviderHelper.LIZ(str, interfaceC1259680imB);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void initLiveModuleIfNeeded(AppCompatActivity appCompatActivity, String str) {
        IStickerViewService iStickerViewService = (IStickerViewService) ServiceManagerExt.getOrNull(IStickerViewService.class);
        if (iStickerViewService != null) {
            iStickerViewService.initLiveModuleIfNeeded(appCompatActivity, str);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void onIMLiveRoomStatusChange(String str, int i) {
        EventBusWrapper.post(new C780302uU(UserIdCompat.CC.toAwemeUserId(str), i));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void openSoloKtvSharePanel(Activity activity, Bundle bundle) {
        if (LiveOuterService.LLLLLLIL() != null) {
            LiveOuterService.LLLLLLIL().openSoloKtvSharePanel(activity, bundle);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final Disposable queryAweme(long j, IMiddlewareHostBusiness.AwemeQueryCallBack awemeQueryCallBack) {
        InterfaceC1323160kQZ interfaceC1323160kQZLJ = C14BS.LIZIZ.LJ();
        if (interfaceC1323160kQZLJ != null) {
            return interfaceC1323160kQZLJ.queryAweme(j, awemeQueryCallBack);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final Disposable queryBatchAweme(List<Long> list, IMiddlewareHostBusiness.AwemeQueryCallBack awemeQueryCallBack) {
        InterfaceC1323160kQZ interfaceC1323160kQZLJ = C14BS.LIZIZ.LJ();
        if (interfaceC1323160kQZLJ != null) {
            return interfaceC1323160kQZLJ.queryBatchAweme(list, awemeQueryCallBack);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final void requestForShoppingAccess(Context context, String str) {
        ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
        if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null) {
            iCommerceServiceCreateICommerceServicebyMonsterPlugin.requestForShoppingAccess(context, str);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void requestPinWidget(Context context, String str) {
        AppWidgetKey enumIfPresent = AppWidgetKey.getEnumIfPresent(str);
        if (enumIfPresent != null) {
            C464620I3t.LIZ(context, null, enumIfPresent);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void setPixelLoopDataAndUpdateUI(List<Pair<String, Boolean>> list, int i) {
        IStickerViewService iStickerViewService = (IStickerViewService) ServiceManagerExt.getOrNull(IStickerViewService.class);
        if (iStickerViewService != null) {
            iStickerViewService.setPixelLoopDataAndUpdateUI(list, i);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void updateAppWidget(Context context, String str) {
        C464620I3t.LIZJ(context, null, AppWidgetKey.getEnumIfPresent(str));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final int concatVideo(String[] strArr, String str) {
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null) {
            return -1;
        }
        return iExternalService.publishService().concatVideo(strArr, str);
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final String createBtmId(String str, Object obj) {
        if (obj instanceof InterfaceC20520815Bj) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, Boolean.FALSE);
            btmItemBuilder.withBtmPage(obj);
            return btmSDK.createBtmId(btmItemBuilder.build());
        }
        return str;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final boolean hasCachedView(String nitaTag, int i) {
        Lazy lazy = LiveNitaViewManager.LIZ;
        Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
        Nita.INSTANCE.getClass();
        return Nita.LJIIJJI(i, null, nitaTag);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void markRemindEventShown(C20538015Hz c20538015Hz, C15C1 c15c1) {
        RemindEvent remindEventLIZ = C20537915Hy.LIZ(c20538015Hz);
        if (remindEventLIZ != null && c15c1 != null && c15c1.LJI != null) {
            ComplianceServiceProvider.antiAddictionService().LJJIJIIJIL(remindEventLIZ, (C1316710kGA) c15c1.LJI);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void openDefaultPermissionGuideDialog(Context context, String str) {
        PushService.createIPushApibyMonsterPlugin(false).tryLoadPushPermissionGuideDialog(C15ER.LIZ(str), PermissionType.PERMISSION_TYPE_FUNCTIONAL, new C15DR(context), null);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void registerAntiAddictionObserver(LifecycleOwner lifecycleOwner, InterfaceC1318170kIW interfaceC1318170kIW) {
        ComplianceServiceProvider.antiAddictionService().LJJIIZ().observe(lifecycleOwner, new AObserverS258S0100000_28(interfaceC1318170kIW, 18));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void registerBtmPage(Class<?> cls, String str) {
        str.getClass();
        if (str.equals("livesdk_drawer_feed_page")) {
            BtmSDK.INSTANCE.registerPageClass(cls, "a1128.b606918", true);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final Observable<HashMap<String, Object>> requestMultiSearchPageData(Context context, Map<String, String> map) {
        IVisualSearchService iVisualSearchServiceG = ISearchService.CC.getOrDefault().g();
        if (iVisualSearchServiceG != null) {
            return iVisualSearchServiceG.requestMultiSearchPageData(context, map);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void saveSmoothCover(long j, List<String> list) {
        if (list != null) {
            SmoothEnterCache.LIZ.LIZIZ(new C903160ZOl(j, System.currentTimeMillis(), list));
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void setSearchScrollPagingEnabled(Activity activity, boolean z) {
        AbstractC21647719h2 abstractC21647719h2Ql1;
        if ((activity instanceof FragmentActivity) && (abstractC21647719h2Ql1 = AbstractC21647719h2.Ql1((FragmentActivity) activity)) != null) {
            abstractC21647719h2Ql1.Ol1("LiveHostBusiness#setSearchScrollPagingEnabled", z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void changeAntiAddictionStatus(Boolean bool, Boolean bool2) {
        HashMap<String, Boolean> map;
        C1671020tTd c1671020tTd = (C1671020tTd) CommonFeedServiceImpl.LJJJ().LJIJJ().getValue();
        if (c1671020tTd == null || (map = c1671020tTd.LIZ) == null) {
            map = new HashMap<>();
        }
        map.put("live_room", bool);
        CommonFeedServiceImpl.LJJJ().LJJIIJZLJL(new C1671020tTd(bool.booleanValue(), bool2.booleanValue(), map));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void clearPreloadViews(String viewTag, Context context) {
        if (TextUtils.isEmpty(viewTag)) {
            Lazy lazy = LiveNitaViewManager.LIZ;
            Nita.INSTANCE.getClass();
            Nita.LIZLLL();
        } else {
            Lazy lazy2 = LiveNitaViewManager.LIZ;
            Intrinsics.checkNotNullParameter(viewTag, "viewTag");
            Nita.INSTANCE.getClass();
            Nita.LJ(context, viewTag);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final byte[] decompressWithZstd(byte[] bArr, byte[] bArr2) throws IOException {
        try {
            ZstdInputStream zstdInputStream = new ZstdInputStream(new ByteArrayInputStream(bArr));
            zstdInputStream.setDict(bArr2);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr3 = new byte[4096];
            while (true) {
                int i = zstdInputStream.read(bArr3);
                if (i == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    zstdInputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr3, 0, i);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv20", "dec3wzs", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void openAlbum(Activity activity, ArrayList<String> arrayList) {
        C681840Qi3 c681840Qi3 = new C681840Qi3(15);
        c681840Qi3.LJJIIJ(AlbumSelectState.DEFAULT);
        c681840Qi3.LJII(1000L, 480000L);
        c681840Qi3.LJFF(0, 9);
        if (arrayList != null && !arrayList.isEmpty()) {
            c681840Qi3.LJJI(arrayList, true);
        }
        IExternalService.Companion.getOrDefault().albumService().startChooseMediaActivityForResult(activity, c681840Qi3.LIZLLL(), 10111);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final void openLiveCommonVerifyActivity(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("request_code", 0);
        intent.setClass(context, LiveDummyActivity.class);
        intent.putExtra("intent_type", 3);
        if (intExtra != 0 && (context instanceof Activity)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) context, intent, intExtra);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void setBcmPageParams(View view, Map<String, String> map) {
        if (view == null) {
            return;
        }
        BcmParams bcmParams = new BcmParams();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                bcmParams.put(entry.getKey(), entry.getValue());
            }
        }
        BtmSDK.INSTANCE.setBcmPageParams(PageFinder.via(view), bcmParams, false);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void tryAddLiveAppWidget(Context context, boolean z) {
        if (context instanceof FragmentActivity) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_Landscape", z);
            bundle.putString("show_from", "");
            bundle.putInt("enter_from", 2);
            C464620I3t.LIZ(context, bundle, AppWidgetKey.LIVE_SMALL_APP_WIDGET);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final Map<String, Object> createReportParams(String str, Object obj) {
        PageFinder pageFinderVia;
        try {
            if (obj instanceof View) {
                pageFinderVia = PageFinder.via((View) obj);
            } else if (obj instanceof String) {
                pageFinderVia = PageFinder.via((String) obj);
            } else if (obj instanceof Fragment) {
                pageFinderVia = PageFinder.via((Fragment) obj);
            } else if (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) {
                Activity activity = ViewUtils.getActivity((ContextWrapper) obj);
                if (activity != null) {
                    pageFinderVia = PageFinder.via(activity);
                } else {
                    pageFinderVia = null;
                }
            } else {
                pageFinderVia = PageFinder.via(obj);
            }
            if (pageFinderVia != null && str != null) {
                return BtmSDK.INSTANCE.createReportParams(str, pageFinderVia);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv20", "crp", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e2);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final String getSourceBtmToken2Schema(View view, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("btm_params")) != null) {
            String strOptString = jSONObjectOptJSONObject.optString("btm");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("bcm");
            if (strOptString != null && !strOptString.isEmpty()) {
                BtmModel btmModel = new BtmModel();
                btmModel.setBtm(strOptString);
                btmModel.setUseTopPageWhenNotFindPage(true);
                btmModel.setPageFinder(PageFinder.via(view));
                btmModel.setBcm(BcmParams.fromJSON(jSONObjectOptJSONObject2));
                String strCreateJumpSourceBtmTokenForJSB = BtmSDK.INSTANCE.createJumpSourceBtmTokenForJSB(btmModel);
                if (strCreateJumpSourceBtmTokenForJSB != null && !strCreateJumpSourceBtmTokenForJSB.isEmpty()) {
                    return strCreateJumpSourceBtmTokenForJSB;
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final Map<String, String> obtainEventParams(Map<String, String> map, View view) {
        String str;
        if (!map.containsKey("btm") || view == null || (str = map.get("btm")) == null || str.isEmpty()) {
            return null;
        }
        Map<String, Object> mapCreateReportParams = BtmSDK.INSTANCE.createReportParams(str, PageFinder.via(view));
        HashMap map2 = new HashMap();
        for (String str2 : mapCreateReportParams.keySet()) {
            Object obj = mapCreateReportParams.get(str2);
            if (obj != null) {
                map2.put(str2, obj.toString());
            }
        }
        return map2;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void openMultiSearchPage(Context context, MultiSearchParams multiSearchParams) {
        if (context != null && multiSearchParams != null) {
            VisualSearchParams visualSearchParams = new VisualSearchParams();
            visualSearchParams.setPageType(multiSearchParams.LIZIZ);
            visualSearchParams.setEnterFrom(multiSearchParams.LIZJ);
            visualSearchParams.setOpenSearchPage(multiSearchParams.LIZLLL);
            visualSearchParams.setEnterFromSecond(multiSearchParams.LJ);
            visualSearchParams.setSearchFrom(multiSearchParams.LJFF);
            visualSearchParams.setShowBg(Integer.valueOf(multiSearchParams.LJI));
            visualSearchParams.setShowSelector(Integer.valueOf(multiSearchParams.LJII));
            visualSearchParams.setFederationInfo(multiSearchParams.LJIIIIZZ);
            visualSearchParams.setLogMap(multiSearchParams.LJIIIZ);
            if (ServiceManagerExt.getOrNull(ISearchService.class) != null) {
                ((ISearchService) ServiceManagerExt.getOrNull(ISearchService.class)).LLLLLJLJLL(context, visualSearchParams, multiSearchParams.LIZ);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.app.Activity[]] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void setVideoReshootClearListener(Context context, C15BN c15bn) {
        ?? LIZ;
        InterfaceC1420540mxd interfaceC1420540mxd = (InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class);
        if (!(context instanceof C0R6I) && (LIZ = ActivityUtil.INSTANCE.LIZ()) != 0 && LIZ.length > 0) {
            int length = LIZ.length;
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                context = LIZ[length];
                if (context instanceof C0R6I) {
                    interfaceC1420540mxd.i("GamePromote_LiveHostBusiness", "find IObtainVideoRecorder Activity by stack");
                    break;
                }
            }
        }
        if (context instanceof C0R6I) {
            C0R6J c0r6jI = ((C0R6I) context).i();
            if (c0r6jI != null) {
                c0r6jI.getClass();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("listener: ");
            sb.append((Object) null);
            sb.append(" or videoRecorder: ");
            sb.append(c0r6jI);
            sb.append(" is emtpy");
            interfaceC1420540mxd.i("GamePromote_LiveHostBusiness", StringBuilderCache.release(sb));
            return;
        }
        interfaceC1420540mxd.w("GamePromote_LiveHostBusiness", "not find IObtainVideoRecorder Activity by stack");
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void openTaobaoApp(Context context, String str, C15BK c15bk) {
        throw null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void showPaySuccessGuide(Activity activity, Fragment fragment, boolean z) {
        C1693260u3V.LIZIZ.LIZIZ(activity, fragment, z);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void ecOpenSchema(Context context, String str, Bundle bundle) {
        if (LiveOuterService.LLLLLLIL() != null) {
            LiveOuterService.LLLLLLIL().ecOpenSchema(context, str, bundle);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final Map<String, String> getEcomExtraLogParams(String str, Map<String, String> map, View view) {
        EcomBcmTracker.LIZJ.getClass();
        return EcomBcmTracker.LIZ().getExtraLogParamsForSendLogV3(str, map, view);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean preEnterRoomCheck(Context context, long j, Bundle bundle) {
        return LiveOuterService.LLLLLLIL().preEnterRoomCheck(context, j, bundle);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void quickPublishVideo(Context context, C15BO c15bo, C15BM c15bm) {
        if (IExternalService.Companion.getOrDefault().publishService() == null) {
        } else {
            throw null;
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void sendBackRoomCardEvent(boolean z, C925110a4Y c925110a4Y, boolean z2) {
        EventBusWrapper.post(new C925120a4Z(z, c925110a4Y, z2));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final void startLightPublishActivity(Context context, Intent intent, C15BF c15bf) {
        if (context == null) {
            return;
        }
        LiveHostOuterService.LJ().LJJJI(context, intent, new C15BD(c15bf));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void uploadAlogInternal(long j, long j2, String str) {
        LiveOuterService.LLLLLLIL().uploadAlogInternal(j, j2, str);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final int cachedViewCount(String nitaTag, int i, Context context) {
        Lazy lazy = LiveNitaViewManager.LIZ;
        Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
        Nita.INSTANCE.getClass();
        return Nita.LIZIZ(nitaTag, i, context);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final InterfaceC1297820jlh getAssignUiModeDelegate(AppCompatActivity appCompatActivity, int i, int i2) {
        if (LiveFlavorUtils.isDylite) {
            return new C458580Hrp(appCompatActivity, i, i2);
        }
        if (LiveFlavorUtils.isDouyinOnly) {
            return new C458610Hrs(appCompatActivity, i, i2);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final String getCurrentUserAddress(Object obj, String str, int i) {
        AddressResult address;
        IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
        if (iAddressService == null || (address = iAddressService.getAddress(obj, str, i)) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(address.toJSONObject(true, null, null));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final DialogFragment getPoiSearchModalDialog(Context context, C954330apg c954330apg, InterfaceC1448270ngM interfaceC1448270ngM) {
        return PoiSearchService.LJII().LIZLLL(new C298130Bfc(c954330apg.LIZ, new AObjectS331S0100000_42(interfaceC1448270ngM, 4), c954330apg.LIZIZ, c954330apg.LIZJ, "", c954330apg.LIZLLL));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void quickSaveVideoDraft(Context context, C15BO c15bo, C15B3 c15b3) {
        if (IExternalService.Companion.getOrDefault().draftService() == null) {
            return;
        }
        new Intent();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.15Bd] */
    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void shareGenCode(Context context, ShareParams shareParams, final InterfaceC20520315Be interfaceC20520315Be) {
        InterfaceC2251081Cwx familiarInviteService = RelationService.INSTANCE.getFamiliarInviteService();
        if (familiarInviteService == 0) {
            return;
        }
        familiarInviteService.LJI(context, shareParams.getExtras(), shareParams, new C14NT() { // from class: X.15Bd
            @Override // X.C14NT
            public final boolean LIZJ(ShareParams shareParams2) {
                return false;
            }

            @Override // X.C14NT
            public final void LIZ(Throwable th) {
                InterfaceC20520315Be interfaceC20520315Be2 = interfaceC20520315Be;
                if (interfaceC20520315Be2 != null) {
                    interfaceC20520315Be2.onShareFail();
                }
            }

            @Override // X.C14NT
            public final void onSuccess(String str, String str2) {
                InterfaceC20520315Be interfaceC20520315Be2 = interfaceC20520315Be;
                if (interfaceC20520315Be2 != null) {
                    interfaceC20520315Be2.LIZ(str, str2);
                }
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final void startLivePublishActivity(Context context, Intent intent, final InterfaceC950970akG interfaceC950970akG) {
        IExternalService iExternalService;
        if (context == null || (iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class)) == null) {
            return;
        }
        iExternalService.publishService().startLivePublishActivity(context, intent, new IAVPublishService.onLivePublishCallback() { // from class: X.15As
            @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService.onLivePublishCallback
            public final void onLivePublishCallback(JSONObject jSONObject) {
                interfaceC950970akG.LIZ(jSONObject);
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void tryAddLiveAppWidget(Context context, boolean z, String str) {
        if (context instanceof FragmentActivity) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_Landscape", z);
            bundle.putString("show_from", str);
            bundle.putInt("enter_from", 2);
            C464620I3t.LIZ(context, bundle, AppWidgetKey.LIVE_SMALL_APP_WIDGET);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void appendBcmInfo(Map<String, Object> map, String str, Map<String, String> map2) {
        HashMap map3 = new HashMap();
        if (str != null) {
            map3.put("location", str);
        }
        if (map2 != null) {
            map3.put("queryItems", map2);
        }
        map3.putAll(map);
        EcomBcmTracker.LIZJ.getClass();
        JSONObject bcmInfoForGlobalProps = EcomBcmTracker.LIZ().getBcmInfoForGlobalProps(map3);
        if (bcmInfoForGlobalProps != null) {
            map.put("bcm_info", BtmExtKt.toMap(bcmInfoForGlobalProps));
        }
        String bcmChainForGlobalProps = EcomBcmTracker.LIZ().getBcmChainForGlobalProps(map3);
        if (bcmChainForGlobalProps != null) {
            map.put("bcm_chain", bcmChainForGlobalProps);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final void checkImportVideo(Context context, C20521815Bt c20521815Bt, final C15B2 c15b2) {
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null) {
            return;
        }
        iExternalService.abilityService().infoService().importLegal(context, c20521815Bt.LIZJ, false, c20521815Bt.LIZLLL, 1000, new AObjectS829S0100000_42(c15b2, 0), new Function4() { // from class: X.15Au
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                c15b2.LIZIZ(((Integer) obj3).intValue(), (String) obj4);
                return null;
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final ILiveWsClient connectWebsocket(Context context, String url, ILiveWsListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return C14OW.LIZ(context, url, listener, null, 56);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void openNotifyEditPage(final Activity activity, final String str, final C1349140l6T c1349140l6T) {
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null || !iExternalService.abTestService().enableStickerRefactor()) {
            return;
        }
        iExternalService.asyncService("live", new SimpleServiceLoadCallback() { // from class: X.0l6S
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j) {
                UrlModel urlModel = new UrlModel();
                ImageModel imageModel = c1349140l6T.LIZ;
                if (imageModel == null) {
                    return;
                }
                urlModel.setHeight(Integer.valueOf(imageModel.height));
                urlModel.setWidth(Integer.valueOf(imageModel.width));
                urlModel.setUrlList(imageModel.mUrls);
                LiveNoticeStruct liveNoticeStruct = new LiveNoticeStruct();
                liveNoticeStruct.setLiveStartTime(c1349140l6T.LIZJ);
                liveNoticeStruct.setHasSubscribe(false);
                liveNoticeStruct.setCanSubscribe(true);
                LiveNoticeStruct.LiveNoticeStructExtra liveNoticeStructExtra = new LiveNoticeStruct.LiveNoticeStructExtra();
                liveNoticeStructExtra.setAvatar(imageModel.mUrls);
                liveNoticeStructExtra.setTitle(c1349140l6T.LIZIZ);
                liveNoticeStructExtra.setType(LiveNoticeStruct.TYPE_LIVE_NOTICE_STRUCT_AVATAR);
                liveNoticeStruct.setExtra(liveNoticeStructExtra);
                EditConfig.Builder builder = new EditConfig.Builder();
                builder.enterFrom(str);
                c1349140l6T.getClass();
                builder.shootWay("");
                asyncAVService.uiService().editService().startEditForLiveNotice(activity, builder.build(), urlModel, liveNoticeStruct);
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void setBcmParams(View view, String str, Long l) {
        if (view == null || (view.getContext() instanceof AnonymousClass1463)) {
            return;
        }
        BcmParams bcmParams = new BcmParams();
        if (str != null) {
            bcmParams.put("anchor_id", str);
        }
        if (l != null) {
            bcmParams.put("room_id", l);
        }
        BcmSDK.setPageParams(PageFinder.via(view), "page_show", bcmParams);
        BcmSDK bcmSDK = BcmSDK.LIZIZ;
        PageFinder pageFinderVia = PageFinder.via(view);
        bcmSDK.getClass();
        BcmSDK.LIZIZ(pageFinderVia, bcmParams, false);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final DialogFragment showHashTagDialog(Activity activity, String str, final C0B75 c0b75) {
        Challenge challenge;
        try {
            challenge = (Challenge) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), str, Challenge.class);
        } catch (JsonSyntaxException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv20", "shastagdi", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            CrashlyticsWrapper.catchException(e2);
            challenge = null;
        }
        if (challenge == null) {
            return null;
        }
        ChallengeDetailParam challengeDetailParamLJFF = IChallengeDetailService.CC.getInstance().LJFF(challenge);
        challengeDetailParamLJFF.setEnterFrom("live");
        challengeDetailParamLJFF.setCommerce(CommerceChallengeServiceImpl.LJJ().LJIILIIL(challenge));
        challengeDetailParamLJFF.setProcessId(UUID.randomUUID().toString());
        challengeDetailParamLJFF.setInDialog(true);
        return IChallengeDetailService.CC.getInstance().LJII((FragmentActivity) activity, challengeDetailParamLJFF, new LiveHashTagCallbackAdapter() { // from class: X.0BMu
            @Override // com.ss.android.ugc.aweme.challenge.model.LiveHashTagCallbackAdapter
            public final void onDismiss() {
                c0b75.getClass();
            }

            @Override // com.ss.android.ugc.aweme.challenge.model.LiveHashTagCallbackAdapter
            public final void onShow() {
                c0b75.getClass();
            }

            @Override // com.ss.android.ugc.aweme.challenge.model.LiveHashTagCallbackAdapter
            public final void LIZ() {
                C0B73 c0b73 = (C0B73) c0b75;
                c0b73.getClass();
                RxBus.LIZJ().LIZ(new LiveEvent(32));
                c0b73.LIZIZ.o.dismissAllowingStateLoss();
            }

            @Override // com.ss.android.ugc.aweme.challenge.model.LiveHashTagCallbackAdapter
            public final void LIZIZ(Room room) {
                C0B75 c0b752 = c0b75;
                C0B73 c0b73 = (C0B73) c0b752;
                c0b73.LIZ(room.getId(), room.autoCover, room.getOwnerUserIdString());
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void soloKtvVideoSaveDraft(Context context, SoloKtvPublishModel soloKtvPublishModel, final C15B3 c15b3) {
        IAVDraftService iAVDraftServiceDraftService = IExternalService.Companion.getOrDefault().draftService();
        if (iAVDraftServiceDraftService != null) {
            Intent intent = new Intent();
            intent.putExtra("shoot_way", soloKtvPublishModel.LIZIZ);
            iAVDraftServiceDraftService.saveDraftForLocalFile(soloKtvPublishModel.LIZ, intent, new IDraftSaveCallback() { // from class: X.15Ar
                @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                public final void onDraftSaveSuccess() {
                    C15B3 c15b32 = c15b3;
                    if (c15b32 != null) {
                        c15b32.onDraftSaveSuccess();
                    }
                }

                @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                public final void onDraftSaveFailed(String str) {
                    C15B3 c15b32 = c15b3;
                    if (c15b32 != null) {
                        c15b32.LIZ();
                    }
                }
            });
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("song_id", soloKtvPublishModel.LJFF.get("anchor_id"));
        eventMapBuilderNewBuilder.appendParam("song_name", soloKtvPublishModel.LJI);
        eventMapBuilderNewBuilder.appendParam("enter_from", soloKtvPublishModel.LJII);
        eventMapBuilderNewBuilder.appendParam("shoot_way", soloKtvPublishModel.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("record_type", soloKtvPublishModel.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("template_type", soloKtvPublishModel.LJIIIZ);
        eventMapBuilderNewBuilder.appendParam("mv_type", soloKtvPublishModel.LJIIJ);
        eventMapBuilderNewBuilder.appendParam("mv_id", soloKtvPublishModel.LJIIJJI);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("save_draft", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostBusiness", "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostBusiness", "soloKtvVideoSaveDraft", "(Landroid/content/Context;Lcom/bytedance/android/live/base/model/video/SoloKtvPublishModel;Lcom/bytedance/android/live/base/model/video/IDraftSaveListener;)V", "0");
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final boolean showLongPressPanel(Context context, C07MI liveLongPressPanelParams, Room room) {
        ILongPressPanelService iLongPressPanelServiceLJIIIIZZ;
        Intrinsics.checkNotNullParameter(liveLongPressPanelParams, "liveLongPressPanelParams");
        C1091310eOc c1091310eOc = new C1091310eOc();
        Iterator it = ((ArrayList) liveLongPressPanelParams.LIZ).iterator();
        while (it.hasNext()) {
            C07MJ c07mj = (C07MJ) it.next();
            C1092860eR7 c1092860eR7 = new C1092860eR7();
            c1092860eR7.LIZJ = c07mj.LIZJ;
            String string = c07mj.LIZ.toString();
            Intrinsics.checkNotNullParameter(string, "<set-?>");
            c1092860eR7.LIZ = string;
            c1092860eR7.LIZLLL = c07mj.LJ;
            c1092860eR7.LJ = c07mj.LJFF;
            c1092860eR7.LJFF = c07mj.LJI;
            c1092860eR7.LIZIZ = c07mj.LIZIZ;
            c1092860eR7.LJII = c07mj.LJIIIIZZ;
            c1092860eR7.LJI = c07mj.LJII;
            c1092860eR7.LJIIIZ = c07mj.LJIIJ;
            c1092860eR7.LJIIIIZZ = c07mj.LJIIIZ;
            ((ArrayList) c1091310eOc.LIZ).add(c1092860eR7);
        }
        c1091310eOc.LIZJ = liveLongPressPanelParams.LIZJ;
        c1091310eOc.LIZLLL = liveLongPressPanelParams.LIZLLL;
        c1091310eOc.LIZIZ = liveLongPressPanelParams.LIZIZ;
        c1091310eOc.LJ = liveLongPressPanelParams.LJ;
        c1091310eOc.LJFF = liveLongPressPanelParams.LJII;
        Aweme aweme = new Aweme();
        aweme.setLiveRoom(room);
        aweme.setAwemeType(101);
        if (liveLongPressPanelParams.LJFF == null) {
            liveLongPressPanelParams.LJFF = "live";
        }
        if (liveLongPressPanelParams.LJI == null) {
            liveLongPressPanelParams.LJI = "live";
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILongPressPanelService.class, false);
        if (serviceFromMap != null) {
            iLongPressPanelServiceLJIIIIZZ = (ILongPressPanelService) serviceFromMap;
        } else {
            iLongPressPanelServiceLJIIIIZZ = LongPressPanelServiceImpl.LJIIIIZZ();
        }
        return iLongPressPanelServiceLJIIIIZZ.LIZIZ(context, aweme, liveLongPressPanelParams.LJFF, liveLongPressPanelParams.LJI, c1091310eOc);
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void soloKtvVideoSilentPublish(Context context, SoloKtvPublishModel soloKtvPublishModel, InterfaceC20848416bP interfaceC20848416bP) throws JSONException, NumberFormatException {
        int i;
        IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault().publishService();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("song_id", soloKtvPublishModel.LJFF.get("anchor_id"));
            jSONObject.put("song_name", soloKtvPublishModel.LJI);
            jSONObject.put("record_type", soloKtvPublishModel.LJIIIIZZ);
            jSONObject.put("template_type", soloKtvPublishModel.LJIIIZ);
            jSONObject.put("mv_type", soloKtvPublishModel.LJIIJ);
            jSONObject.put("mv_id", soloKtvPublishModel.LJIIJJI);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv20", "solktvisil1pub", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (iAVPublishServicePublishService != null) {
            VideoPublishConfig.Builder builder = new VideoPublishConfig.Builder(soloKtvPublishModel.LIZ);
            builder.shootWay(soloKtvPublishModel.LIZIZ);
            builder.enterFrom(soloKtvPublishModel.LJII);
            builder.setActivityMobJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            builder.publishTitle(soloKtvPublishModel.LIZJ);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < soloKtvPublishModel.LIZLLL.size(); i2++) {
                AVChallenge aVChallenge = new AVChallenge();
                aVChallenge.challengeName = soloKtvPublishModel.LIZLLL.get(i2);
                arrayList.add(aVChallenge);
            }
            builder.challenges(arrayList);
            builder.silentPublish(true);
            builder.creationId(soloKtvPublishModel.LJ);
            CommerceModel commerceModel = new CommerceModel();
            Map<String, String> map = soloKtvPublishModel.LJFF;
            Anchor anchor = new Anchor();
            anchor.setId(map.get("anchor_id"));
            try {
                i = Integer.parseInt(map.get("anchor_type"));
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.l.liv3.liv20", "gsolktcom7mod", "java/lang/Exception", ProfileManager.VERSION);
                i = 0;
            }
            anchor.setType(i);
            anchor.setFrom("outer_add");
            commerceModel.setAnchor(anchor);
            builder.commerceModel(commerceModel);
            builder.observePublishId(new AObjectS203S0200000_42(interfaceC20848416bP, iAVPublishServicePublishService, 2));
            if (context instanceof FragmentActivity) {
                iAVPublishServicePublishService.quickPublish((FragmentActivity) context, builder.build());
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("song_id", soloKtvPublishModel.LJFF.get("anchor_id"));
        eventMapBuilderNewBuilder.appendParam("song_name", soloKtvPublishModel.LJI);
        eventMapBuilderNewBuilder.appendParam("enter_from", soloKtvPublishModel.LJII);
        eventMapBuilderNewBuilder.appendParam("shoot_way", soloKtvPublishModel.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("record_type", soloKtvPublishModel.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("template_type", soloKtvPublishModel.LJIIIZ);
        eventMapBuilderNewBuilder.appendParam("mv_type", soloKtvPublishModel.LJIIJ);
        eventMapBuilderNewBuilder.appendParam("mv_id", soloKtvPublishModel.LJIIJJI);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("publish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostBusiness", "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostBusiness", "soloKtvVideoSilentPublish", "(Landroid/content/Context;Lcom/bytedance/android/live/base/model/video/SoloKtvPublishModel;Lcom/bytedance/android/live/base/model/video/IPublishVideoProgressListener;)V", "0");
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final void publishVideo(final Context context, final C20521815Bt c20521815Bt, final C15B3 c15b3) {
        final int i;
        final String nickName;
        InterfaceC497700JWz interfaceC497700JWzCommerceService;
        CommerceModel commerceModelBuildCommerceModel;
        if (c20521815Bt != null && c20521815Bt.LIZ != null && context != null) {
            final LiveModel liveModel = new LiveModel();
            int i2 = c20521815Bt.LJIIJ;
            if (i2 != 2 && i2 != 3) {
                if (i2 == 4) {
                    liveModel.setLiveType(EnterInfiniBlockUtil.LIVE_HIGHLIGHT);
                } else {
                    liveModel.setLiveType("live_record");
                }
            } else {
                liveModel.setLiveType(EnterInfiniBlockUtil.LIVE_BACK_RECORD);
            }
            com.bytedance.android.live.base.model.user.User user = c20521815Bt.LIZ;
            if (user != null) {
                liveModel.setLiveAuthor(C2251271CxG.LIZLLL(user));
                liveModel.setAnchorId(String.valueOf(c20521815Bt.LIZ.getIdString()));
            }
            Room room = c20521815Bt.LJFF;
            if (room != null) {
                liveModel.setLiveTime(e.format(new Date(room.getCreateTime() * 1000)));
                liveModel.setLiveId(String.valueOf(c20521815Bt.LJFF.getId()));
            }
            int i3 = c20521815Bt.LJIIJJI;
            if (i3 != 1) {
                if (i3 != 2) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            liveModel.setPublishChannel(i);
            liveModel.setRecordStartTime(String.valueOf(c20521815Bt.LJII / 1000));
            liveModel.setRecordEndTime(String.valueOf(c20521815Bt.LJIIIIZZ / 1000));
            liveModel.setSelfVideo(c20521815Bt.LJI);
            ArrayList arrayList = new ArrayList();
            arrayList.add(Float.valueOf(c20521815Bt.LJ.left));
            arrayList.add(Float.valueOf(c20521815Bt.LJ.top));
            arrayList.add(Float.valueOf(c20521815Bt.LJ.right));
            arrayList.add(Float.valueOf(c20521815Bt.LJ.bottom));
            liveModel.setWatermarkLocation(arrayList);
            liveModel.setFilePath(c20521815Bt.LIZJ);
            com.bytedance.android.live.base.model.user.User user2 = c20521815Bt.LIZ;
            final String displayId = "";
            if (user2 == null || !c20521815Bt.LJIIIZ) {
                nickName = "";
            } else {
                nickName = user2.getNickName();
            }
            com.bytedance.android.live.base.model.user.User user3 = c20521815Bt.LIZ;
            if (user3 != null && c20521815Bt.LJIIIZ) {
                displayId = user3.getDisplayId();
            }
            liveModel.setDisplayId(displayId);
            liveModel.setNickname(nickName);
            liveModel.setPromotionId(c20521815Bt.LJIILIIL);
            liveModel.setTitle(c20521815Bt.LJIILJJIL);
            liveModel.setTrackExtras(c20521815Bt.LJIILL);
            liveModel.setPublicMissionParam(c20521815Bt.LJIILLIIL);
            liveModel.setFromPromoteLive(c20521815Bt.LJIIZILJ ? 1 : 0);
            IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
            if (iExternalService == null) {
                if (c15b3 != null) {
                    c15b3.LIZ();
                    return;
                }
                return;
            }
            IExternalService iExternalService2 = (IExternalService) com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt.getOrNull(IExternalService.class);
            final CommerceModel commerceModel = null;
            if (iExternalService2 != null && (interfaceC497700JWzCommerceService = iExternalService2.commerceService()) != null) {
                String str = c20521815Bt.LJIILLIIL;
                if (str != null && str.length() != 0) {
                    String liveMissionParmas = c20521815Bt.LJIILLIIL;
                    Intrinsics.checkNotNullParameter(liveMissionParmas, "liveMissionParmas");
                    try {
                        JSONObject jSONObject = new JSONObject(liveMissionParmas);
                        String strOptString = jSONObject.optString("nationalTask");
                        String strOptString2 = jSONObject.optString("avChallenge");
                        if (TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2)) {
                            commerceModelBuildCommerceModel = interfaceC497700JWzCommerceService.buildCommerceModel(liveMissionParmas, null);
                        } else {
                            commerceModelBuildCommerceModel = C757480Tgl.LIZ(strOptString, strOptString2);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.com115", "bucom7modfro5mispar23", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    if (!TextUtils.isEmpty(c20521815Bt.LJIIL)) {
                        String shoppingExtra = c20521815Bt.LJIIL;
                        Intrinsics.checkNotNullParameter(shoppingExtra, "shoppingExtra");
                        commerceModelBuildCommerceModel = interfaceC497700JWzCommerceService.buildCommerceModel(shoppingExtra, null);
                    }
                    commerceModel = commerceModelBuildCommerceModel;
                } else {
                    commerceModelBuildCommerceModel = null;
                    if (!TextUtils.isEmpty(c20521815Bt.LJIIL) && !Intrinsics.areEqual(c20521815Bt.LJIIL, "{}")) {
                        String shoppingExtra2 = c20521815Bt.LJIIL;
                        Intrinsics.checkNotNullParameter(shoppingExtra2, "shoppingExtra");
                        commerceModelBuildCommerceModel = interfaceC497700JWzCommerceService.buildCommerceModel(shoppingExtra2, null);
                    }
                    commerceModel = commerceModelBuildCommerceModel;
                }
            }
            int i4 = c20521815Bt.LIZIZ;
            if (i4 == 1) {
                iExternalService.asyncService("live", new SimpleServiceLoadCallback() { // from class: X.0l65
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onLoad(AsyncAVService asyncAVService, long j) {
                        String str2;
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("edit_publish_session_end_together", true);
                        bundle.putSerializable("live_publish_model", liveModel);
                        bundle.putBoolean("extra_enter_from_live", true);
                        bundle.putString("content_type", liveModel.getLiveType());
                        VideoMedia videoMedia = new VideoMedia(c20521815Bt.LIZJ);
                        videoMedia.setExtraBundle(bundle);
                        if (c20521815Bt.LJIIJ == 2) {
                            str2 = EnterInfiniBlockUtil.LIVE_BACK_RECORD;
                        } else {
                            User curUser = AccountProxyService.userService().getCurUser();
                            if (liveModel.getLiveAuthor() != null && TextUtils.equals(curUser.getUid(), liveModel.getLiveAuthor().getUid())) {
                                str2 = EnterInfiniBlockUtil.LIVE_ANCHOR_RECORD;
                            } else {
                                C20521815Bt c20521815Bt2 = c20521815Bt;
                                if (c20521815Bt2.LJIIJ == 3) {
                                    c20521815Bt2.getClass();
                                    str2 = EnterInfiniBlockUtil.LIVE_AUDIENCE_BACK_RECORD;
                                } else {
                                    c20521815Bt2.getClass();
                                    str2 = EnterInfiniBlockUtil.LIVE_AUDIENCE_RECORD;
                                }
                            }
                        }
                        if (i != 0) {
                            str2 = EnterInfiniBlockUtil.LIVE_MANAGER_LIVE_RECORD;
                        }
                        EditConfig.Builder builder = new EditConfig.Builder();
                        builder.mediaInfo(videoMedia);
                        builder.creationId(UUID.randomUUID().toString());
                        builder.shootWay(str2);
                        builder.nickname(nickName);
                        builder.usernumber(displayId);
                        builder.commerceModel(commerceModel);
                        asyncAVService.uiService().editService().startEdit(context, builder.build());
                    }
                });
                return;
            }
            if (i4 != 2) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("live_publish_model", (Serializable) liveModel);
            if (commerceModel != null) {
                intent.putExtra("EXTRA_PUBLISH_COMMERCE_MODEL", (Serializable) commerceModel);
            }
            if (c20521815Bt.LJIIJ == 2) {
                intent.putExtra("shoot_way", EnterInfiniBlockUtil.DRAFT_LIVE_BACK_RECORD);
            } else {
                User curUser = AccountProxyService.userService().getCurUser();
                if (liveModel.getLiveAuthor() != null && TextUtils.equals(curUser.getUid(), liveModel.getLiveAuthor().getUid())) {
                    intent.putExtra("shoot_way", EnterInfiniBlockUtil.LIVE_ANCHOR_RECORD);
                } else {
                    int i5 = c20521815Bt.LJIIJ;
                    if (i5 == 3) {
                        intent.putExtra("shoot_way", EnterInfiniBlockUtil.LIVE_AUDIENCE_BACK_RECORD);
                    } else if (i5 == 4) {
                        intent.putExtra("shoot_way", EnterInfiniBlockUtil.LIVE_HIGHLIGHT);
                    } else {
                        intent.putExtra("shoot_way", EnterInfiniBlockUtil.LIVE_AUDIENCE_RECORD);
                    }
                }
            }
            iExternalService.draftService().saveDraftForLocalFile(c20521815Bt.LIZJ, intent, new IDraftSaveCallback() { // from class: X.15Aq
                @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                public final void onDraftSaveSuccess() {
                    C15B3 c15b32 = c15b3;
                    if (c15b32 != null) {
                        c15b32.onDraftSaveSuccess();
                    }
                }

                @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                public final void onDraftSaveFailed(String str2) {
                    C15B3 c15b32 = c15b3;
                    if (c15b32 != null) {
                        c15b32.LIZ();
                    }
                }
            });
            return;
        }
        c15b3.LIZ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final void showPoiInfoDialogForAudience(Context context, String str, String str2, String str3) {
        PoiOpenPageServiceImpl.LJIIJJI().showPoiInfoDialogForAudience(context, str, str2, str3);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void pushAnnouncementCard(Context context, ShareParams shareParams, ArrayList<C1838850xqK> arrayList, String str) {
        IMProxy.get().getGroupService().LJJJJZ(context, shareParams, arrayList);
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void sendUrgeRequest(String str, List<String> list, String str2, Function1<String, Unit> function1) {
        if (LiveOuterService.LLLLLLIL() != null) {
            LiveOuterService.LLLLLLIL().sendUrgeRequest(str, list, str2, function1);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final void showManagePoiDialog(Context context, boolean z, long j, DialogInterface.OnDismissListener onDismissListener) {
        PoiOpenPageServiceImpl.LJIIJJI().showManagePoiDialog(context, z, j, onDismissListener);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final DialogFragment showRewardDetainmentDialog(Activity activity, String str, HashMap<String, String> map, Runnable runnable) {
        RewardedAdHostService.LJII().LJI();
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final ILiveWsClient connectWebsocket(Context context, String url, ILiveWsListener listener, Long l) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return C14OW.LIZ(context, url, listener, l, 48);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final C15BX createLiveV2UserMask(Context context, LifecycleOwner lifecycleOwner, final C15B7 c15b7, Object obj) {
        InterfaceC1321880kOV interfaceC1321880kOVLIZ = C1316770kGG.LIZIZ.LIZ(UserMaskScene.LIVE, context, lifecycleOwner, new C2160908Rw() { // from class: X.15Az
            @Override // X.C2160908Rw
            public final void LIZLLL() {
                c15b7.LIZ();
            }

            @Override // X.C2160908Rw
            public final void LJ(C1316760kGF c1316760kGF) {
                c15b7.LIZJ("manager_alert");
            }

            @Override // X.C2160908Rw
            public final void LIZIZ(C1316760kGF c1316760kGF) {
                c15b7.LIZ();
                c15b7.LIZJ("later");
            }

            @Override // X.C2160908Rw
            public final void LIZJ(C1316760kGF c1316760kGF, int i) {
                c15b7.LIZ();
            }
        }, obj);
        if (interfaceC1321880kOVLIZ != null) {
            return new C15B0(interfaceC1321880kOVLIZ);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void getFollowStatusFromIMDB(String str, String str2, String str3, Function1<Pair<Integer, Integer>, Void> function1) {
        IMProxy.get().getContactService().LJJJJZI(str, str2, str3, false, new AObjectS299S0100000_8((Function1) function1, 26));
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final IMiddlewareHostBusiness.AwemeVideoPlayFragment getLivePureVideoPlayFragment(Object obj, Context context, long j, int i) {
        InterfaceC1323160kQZ interfaceC1323160kQZLJ = C14BS.LIZIZ.LJ();
        if (interfaceC1323160kQZLJ != null && (obj instanceof Aweme)) {
            return interfaceC1323160kQZLJ.LIZ(context, (Aweme) obj, j, i);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final IMiddlewareHostBusiness.AwemeVideoPlayFragmentV2 getLivePureVideoPlayFragmentV2(Object obj, int i, Context context, long j) {
        InterfaceC1323160kQZ interfaceC1323160kQZLJ = C14BS.LIZIZ.LJ();
        if (interfaceC1323160kQZLJ != null && (obj instanceof Aweme)) {
            return interfaceC1323160kQZLJ.LIZIZ(context, (Aweme) obj, j, i);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView getLivePureVideoPlayerView(Context context, int i, int i2, long j) {
        InterfaceC1323160kQZ interfaceC1323160kQZLJ = C14BS.LIZIZ.LJ();
        if (interfaceC1323160kQZLJ != null) {
            return interfaceC1323160kQZLJ.getLivePureVideoPlayerView(context, i, i2, j);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void openLiveStickerRecordPage(final Context context, final Long l, final String str, final String str2) {
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null) {
            return;
        }
        iExternalService.asyncService("live", new SimpleServiceLoadCallback() { // from class: X.0kex
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j) {
                RecordConfig.Builder builder = new RecordConfig.Builder();
                builder.shootEnterFrom("live_page");
                builder.enterFrom(str);
                builder.enterMethod(str);
                builder.shootWay(str2);
                StickerVideoConfig stickerVideoConfig = new StickerVideoConfig();
                stickerVideoConfig.setLiveStickerTime(Long.valueOf(l.longValue() * 1000));
                builder.stickerVideoConfig(stickerVideoConfig);
                asyncAVService.uiService().recordService().startRecord(context, builder.build());
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void showVcdContentGrant(FragmentActivity fragmentActivity, String str, String str2, InterfaceC808780VhJ interfaceC808780VhJ) {
        Vcd.LIZ().LJIIIZ(4, new AObjectS11S2200000_19(fragmentActivity, str2, str, interfaceC808780VhJ, 1));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void showVcdRelationshipGrant(FragmentActivity fragmentActivity, String str, String str2, InterfaceC808780VhJ interfaceC808780VhJ) {
        Vcd.LIZ().LJIIIZ(4, new AObjectS11S2200000_19(fragmentActivity, str2, str, interfaceC808780VhJ, 0));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void reportAntiAddictionStayTime(Long l, String str, int i, C15C1 c15c1) {
        String aid;
        Object obj;
        C1318010kIG c1318010kIG;
        String str2 = str;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        if (c15c1 == null || (obj = c15c1.LJI) == null || !(obj instanceof C1316710kGA) || (c1318010kIG = ((C1316710kGA) obj).LJFF) == null) {
            aid = "";
        } else {
            str3 = c1318010kIG.LIZLLL;
            aid = c1318010kIG.LIZ.getAid();
        }
        CommonFeedServiceImpl.LJJJ().LJII(i, l.longValue(), str2, str3, aid);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void applyImageTemplateToLocal(String templateId, String originPath, Map<String, String> map, final C15B4 callback) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1EWF.LIZIZ(3, "ImageTemplateHelper", "applyImageTemplateToLocal");
        try {
            IExternalImageTemplateService iExternalImageTemplateServiceImageTemplateService = ((IExternalService) com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).imageTemplateService("");
            if (iExternalImageTemplateServiceImageTemplateService != null) {
                iExternalImageTemplateServiceImageTemplateService.applyTemplateToImageWithEditConfig(new TemplateEditConfig(templateId, originPath, 8000L, map), new IExternalImageTemplateService.TemplateTaskCallback() { // from class: X.15Ap
                    @Override // com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService.TemplateTaskCallback
                    public final void onComplete(String str, boolean z) {
                        if (z && str != null) {
                            callback.onLoadSuccess(str);
                        } else {
                            callback.onLoadFailed();
                        }
                    }
                });
                return;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.awe54.ima33", "app1imtemtloc", "java/lang/Exception", ProfileManager.VERSION);
            C1EWF.LIZ("ImageTemplateHelper", e2);
            callback.onLoadFailed();
        }
        callback.onLoadFailed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void shareInviteMsg(Context context, ShareParams shareParams, List<C1585380rFV> list, C15B5 c15b5) {
        C14NO live;
        InterfaceC2251081Cwx familiarInviteService = RelationService.INSTANCE.getFamiliarInviteService();
        if (familiarInviteService != null && list != null && !list.isEmpty()) {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            for (C1585380rFV c1585380rFV : list) {
                C2250901Cwf c2250901Cwf = new C2250901Cwf();
                c2250901Cwf.LIZJ = c1585380rFV.LIZ;
                copyOnWriteArrayList.add(c2250901Cwf);
            }
            ILiveShareService iLiveShareServiceCreateILiveShareServicebyMonsterPlugin = LiveShareService.createILiveShareServicebyMonsterPlugin(false);
            if (iLiveShareServiceCreateILiveShareServicebyMonsterPlugin != null) {
                live = iLiveShareServiceCreateILiveShareServicebyMonsterPlugin.parseLive(shareParams, context);
            } else {
                live = 0;
            }
            familiarInviteService.LJIIIZ(context, copyOnWriteArrayList, live.LIZ(), (SharePackage) live, new AObjectS331S0100000_42(c15b5, 5));
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void addUgDesktopListener(String str, String str2, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
        DesktopAppServiceImpl.LJIIZILJ().LJIILIIL(str, str2, new C1111130eua(this, str, str2, function03, function0, function02));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final Dialog getHotSpotDialog(Activity activity, boolean z, String str, String str2, InterfaceC1780406rP interfaceC1780406rP) {
        LiveHotSpotListDialog liveHotSpotListDialogLJJIJIL = LiveHostOuterService.LJ().LJJIJIL(activity, str, str2, z);
        if (liveHotSpotListDialogLJJIJIL instanceof InterfaceC1320260kLt) {
            liveHotSpotListDialogLJJIJIL.setLiveHotSpotCallback(new C1320250kLs(interfaceC1780406rP));
        }
        return liveHotSpotListDialogLJJIJIL;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final void showStickerView(AppCompatActivity appCompatActivity, FragmentManager fragmentManager, String str, FrameLayout frameLayout, InterfaceC701040RVb interfaceC701040RVb) {
        IStickerViewService iStickerViewService = (IStickerViewService) ServiceManagerExt.getOrNull(IStickerViewService.class);
        if (iStickerViewService != null) {
            iStickerViewService.showStickerView(appCompatActivity, fragmentManager, str, frameLayout, new C701060RVd(interfaceC701040RVb, str));
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void addPanelThreeDesktop(String str, String str2, String str3, String str4, String str5) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("guide_install_anchor_id", str5);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv20", "apanthr13des4", "org/json/JSONException", ProfileManager.VERSION);
        }
        DesktopRequestData desktopRequestData = new DesktopRequestData(str, str2, "none_guide", str3, str4, "", jSONObject);
        DesktopAppManager.INSTANCE.getClass();
        DesktopAppManager.LJIIZILJ(false, desktopRequestData);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final void addStickersWithModel(AppCompatActivity appCompatActivity, Sticker sticker, FrameLayout frameLayout, boolean z, boolean z2) {
        IStickerViewService iStickerViewService = (IStickerViewService) ServiceManagerExt.getOrNull(IStickerViewService.class);
        if (iStickerViewService != null && sticker != null && sticker.getEffect() != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(sticker.getEffect());
            iStickerViewService.addStickersWithModel(appCompatActivity, frameLayout, arrayList, z, z2, "livestreaming");
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void commitLiveLayouts(int i, Activity activity, final String nitaTag, LifecycleOwner lifeCycleOwner, final LayoutInflater layoutInflater) {
        try {
            Lazy lazy = LiveNitaViewManager.LIZ;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
            Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
            final FrameLayout frameLayout = new FrameLayout(activity);
            AbstractC1680290tia abstractC1680290tia = new AbstractC1680290tia() { // from class: X.0tVx
                @Override // X.AbstractC1680290tia, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // X.AbstractC1680290tia, com.bytedance.nita.api.INitaView
                public final NitaSchdulerType schdulerType() {
                    return NitaSchdulerType.AT_ONCE;
                }

                @Override // X.AbstractC1680280tiZ, com.bytedance.nita.api.INitaView
                public final NitaThreadMode threadMode() {
                    return NitaThreadMode.SINGLE;
                }

                @Override // com.bytedance.nita.api.INitaView
                public final String viewTag() {
                    return nitaTag;
                }

                @Override // X.AbstractC1680280tiZ, com.bytedance.nita.api.INitaView
                public final NitaViewFactory viewFactory() {
                    final LayoutInflater layoutInflater2 = layoutInflater;
                    if (layoutInflater2 == null) {
                        return C1300930jqi.LIZ;
                    }
                    return new NitaViewFactory() { // from class: X.0aJ5
                        @Override // com.bytedance.nita.view.NitaViewFactory
                        public final String name() {
                            String canonicalName = layoutInflater2.getClass().getCanonicalName();
                            if (canonicalName == null) {
                                return "ErrorNitaViewFactory";
                            }
                            return canonicalName;
                        }

                        @Override // com.bytedance.nita.view.NitaViewFactory
                        public final View inflate(Context context, ViewGroup parent, int i2) throws Throwable {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater2, i2, parent, false);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        }
                    };
                }

                @Override // X.AbstractC1680280tiZ, com.bytedance.nita.api.INitaView
                public final ViewGroup parent(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return frameLayout;
                }
            };
            abstractC1680290tia.b = activity;
            abstractC1680290tia.d = lifeCycleOwner;
            lifeCycleOwner.getLifecycle().addObserver(abstractC1680290tia);
            abstractC1680290tia.LIZIZ(i);
            abstractC1680290tia.LIZ();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv20", "com11livlay3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void commitPreloadLiveLayoutsWithoutActivity(int i, String nitaTag, int i2, Context context, int i3, LayoutInflater layoutInflater) {
        try {
            LiveNitaViewManager.LIZ(i, nitaTag, context, i3, layoutInflater);
            Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
            Nita.INSTANCE.preCreateView(nitaTag, i2, null);
        } catch (NitaViewNotFindException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv20", "com11prelivlay3witac", "com/bytedance/nita/exception/NitaViewNotFindException", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void canShowDesktopGuide(String str, String str2, String str3, String str4, String str5, Function2<Boolean, String, Unit> function2) {
        DesktopRequestData desktopRequestData = new DesktopRequestData(str, str2, str3, str4, "0", "", null);
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        AObjectS744S0100000_25 aObjectS744S0100000_25 = new AObjectS744S0100000_25(function2, 1);
        desktopAppManager.getClass();
        DesktopAppManager.LIZ(desktopRequestData, str5, true, null, aObjectS744S0100000_25);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void checkAndPreCreateViewAtOnce(int i, String nitaTag, int i2, Context context, int i3, LayoutInflater layoutInflater) {
        try {
            Lazy lazy = LiveNitaViewManager.LIZ;
            Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
            Nita nita = Nita.INSTANCE;
            if (!nita.hasNitaView(nitaTag)) {
                LiveNitaViewManager.LIZ(i, nitaTag, context, i3, layoutInflater);
            }
            nita.getClass();
            int iLIZIZ = Nita.LIZIZ(nitaTag, i, null);
            if (iLIZIZ < i2) {
                LiveNitaViewManager.LIZLLL(i2 - iLIZIZ, nitaTag);
            }
        } catch (NitaViewNotFindException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv20", "chandpre1cvatonc", "com/bytedance/nita/exception/NitaViewNotFindException", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void showUgLeaveDialog(String str, String str2, String str3, String str4, String str5, String str6) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("guide_install_anchor_id", str6);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv20", "suglea1di", "org/json/JSONException", ProfileManager.VERSION);
        }
        ECWidgetServiceImpl.LJFF().LIZ(true, new DesktopRequestData(str, str2, "", str4, str5, "", jSONObject));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    public final DialogFragment showVsTopicDialog(Activity activity, String str, int i, boolean z, int i2, final C0B75 c0b75) {
        ChallengeDetailParam challengeDetailParam = new ChallengeDetailParam();
        challengeDetailParam.setCid(str);
        challengeDetailParam.setChallengeType(i);
        challengeDetailParam.setEnterFrom("vs_player_detail");
        challengeDetailParam.setCommerce(z);
        challengeDetailParam.setProcessId(UUID.randomUUID().toString());
        challengeDetailParam.setInDialog(true);
        challengeDetailParam.setFormat(true);
        challengeDetailParam.setDialogHeightPx(Integer.valueOf(i2));
        return IChallengeDetailService.CC.getInstance().LJII((FragmentActivity) activity, challengeDetailParam, new LiveHashTagCallbackAdapter() { // from class: X.0BMv
            @Override // com.ss.android.ugc.aweme.challenge.model.LiveHashTagCallbackAdapter
            public final void onDismiss() {
                c0b75.getClass();
            }

            @Override // com.ss.android.ugc.aweme.challenge.model.LiveHashTagCallbackAdapter
            public final void onShow() {
                c0b75.getClass();
            }

            @Override // com.ss.android.ugc.aweme.challenge.model.LiveHashTagCallbackAdapter
            public final void LIZ() {
                C0B73 c0b73 = (C0B73) c0b75;
                c0b73.getClass();
                RxBus.LIZJ().LIZ(new LiveEvent(32));
                c0b73.LIZIZ.o.dismissAllowingStateLoss();
            }

            @Override // com.ss.android.ugc.aweme.challenge.model.LiveHashTagCallbackAdapter
            public final void LIZIZ(Room room) {
                C0B75 c0b752 = c0b75;
                C0B73 c0b73 = (C0B73) c0b752;
                c0b73.LIZ(room.getId(), room.autoCover, room.getOwnerUserIdString());
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final View tryGetLiveLayouts(int i, Activity activity, String str, ViewGroup viewGroup, Boolean bool, LayoutInflater layoutInflater) {
        try {
            Lazy lazy = LiveNitaViewManager.LIZ;
            return LiveNitaViewManager.LIZJ(i, activity, layoutInflater, viewGroup, str, bool.booleanValue());
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv20", "trglivlay3", "java/lang/Exception", ProfileManager.VERSION);
            if (layoutInflater != null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, i, viewGroup, bool.booleanValue());
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), i, viewGroup, bool.booleanValue());
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final DialogFragment loadLiveSharePanel(Context context, ShareParams shareParams, Boolean bool, Boolean bool2, int i, final InterfaceC20518715Ao interfaceC20518715Ao) {
        InterfaceC2251081Cwx familiarInviteService = RelationService.INSTANCE.getFamiliarInviteService();
        if (familiarInviteService == null) {
            return null;
        }
        InvitePanelConfig invitePanelConfig = new InvitePanelConfig();
        invitePanelConfig.LIZLLL((Room) ModelUtilsKt.LIZ(Room.class, shareParams.getRoom()));
        String strValueOf = String.valueOf(shareParams.getRoomId());
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        invitePanelConfig.LIZ = strValueOf;
        invitePanelConfig.LJIIIZ = Boolean.TRUE;
        invitePanelConfig.LJIIL = !bool.booleanValue();
        invitePanelConfig.LJIIJJI = bool2.booleanValue();
        invitePanelConfig.LJIILIIL = Integer.valueOf(i);
        invitePanelConfig.LJ = 1005;
        invitePanelConfig.LJIIZILJ = new InterfaceC20521715Bs() { // from class: X.15An
            @Override // X.InterfaceC20521715Bs
            public final void onDismiss() {
                InterfaceC20518715Ao interfaceC20518715Ao2 = interfaceC20518715Ao;
                if (interfaceC20518715Ao2 != null) {
                    interfaceC20518715Ao2.onDismiss();
                }
            }

            @Override // X.InterfaceC20521715Bs
            public final void onShow(Map<String, String> map) {
                InterfaceC20518715Ao interfaceC20518715Ao2 = interfaceC20518715Ao;
                if (interfaceC20518715Ao2 != null) {
                    interfaceC20518715Ao2.onShow();
                }
            }
        };
        invitePanelConfig.LJIILL = new C15B1(interfaceC20518715Ao);
        invitePanelConfig.LJIL = new C20519415Av(interfaceC20518715Ao);
        return familiarInviteService.LJIILLIIL(invitePanelConfig, context);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final void enterLiveChannel(Context context, Map<String, String> map, String str, Bundle bundle, boolean z, boolean z2, LiveTabForceRefreshStyle liveTabForceRefreshStyle) {
        LiveChannelServiceImpl.LIZIZ().enterLiveChannel(context, map, str, bundle, z, z2, liveTabForceRefreshStyle);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness, com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    public final View tryGetPreLoadLiveLayouts(int i, String str, Activity activity, ViewGroup viewGroup, Boolean bool, Boolean bool2, LayoutInflater layoutInflater) {
        try {
            Lazy lazy = LiveNitaViewManager.LIZ;
            View viewLIZIZ = LiveNitaViewManager.LIZIZ(i, activity, str, bool2.booleanValue());
            if (bool.booleanValue()) {
                if (viewLIZIZ.getParent() != null && (viewLIZIZ.getParent() instanceof ViewGroup)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) viewLIZIZ.getParent(), viewLIZIZ);
                }
                viewGroup.addView(viewLIZIZ);
                return viewLIZIZ;
            }
            return viewLIZIZ;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv20", "trgpre1lolivlay3", "java/lang/Exception", ProfileManager.VERSION);
            if (layoutInflater == null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), i, viewGroup, bool.booleanValue());
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, i, viewGroup, bool.booleanValue());
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostBusiness
    public final void showLiveDisLikePopView(Room room, Context context, String str, String str2, String str3, Long l, Long l2, String str4) {
        LiveOuterService.LLLLLLIL().showLiveDisLikePopView(room, context, str, str2, str3, l, l2, str4);
    }
}
