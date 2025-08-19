package X;

import X.C0JX0;
import X.C431110Goc;
import X.C681840Qi3;
import Y.AActionS405S0200000_2;
import Y.ADListenerS722S0100000_42;
import Y.AFunctionS476S0100000_44;
import Y.AObjectS203S0200000_42;
import Y.AObjectS313S0100000_22;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.business.AnnieBusinessUtil;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.live.base.event.EndRoomReasonEvent;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.push.LiveCommonPushMessage;
import com.bytedance.android.live.base.model.push.LivePushInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayerPhoneStateReceiver;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livehostapi.business.depend.livepreview.OpenLiveTakePageParams;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.chatroom.model.SimpleMediaInfo;
import com.bytedance.android.livesdk.end.EcomWindowRankGuideCardData;
import com.bytedance.android.livesdk.end.EndingPageGuideCardInfo;
import com.bytedance.android.livesdk.end.EndingPageShopCardInfo;
import com.bytedance.android.livesdk.end.LiveEndPageData;
import com.bytedance.android.livesdk.end.WindowCardType;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ILiveFeedParamService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.shopping.api.HookSchemaResult;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.apm.ApmAgent;
import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.bytedance.aweme.smart_client_api.SmartClientPackageBuffer;
import com.bytedance.aweme.smart_client_api.SmartClientPackageExtraParam;
import com.bytedance.aweme.smart_client_api.SmartClientTaskResultCallback;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.xelement.api.IXSyncResourceLoader;
import com.bytedance.ies.xelement.video.pro.LynxVideoUI;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.precisefuse.BusinessTokenType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonArray;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.portrait.api.PortraitType;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.download.api.AdDownloadServiceProvider;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.api.ICJApiService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.bullet.api.ICommonBehaviorService;
import com.ss.android.ugc.aweme.cert.CertServiceImpl;
import com.ss.android.ugc.aweme.cjpay.CJApiServiceImpl;
import com.ss.android.ugc.aweme.cjpay.hostimpl.container.CJLiveDummyActivity;
import com.ss.android.ugc.aweme.comment.CommentWatermarkServiceImpl;
import com.ss.android.ugc.aweme.comment.services.WatermarkVersion;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.AntiAddictionServiceImpl;
import com.ss.android.ugc.aweme.crossplatform.SkinHelper;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.AwemeIdDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.experiment.LiveInitOptNewAB;
import com.ss.android.ugc.aweme.feed.LiveFeedParamService;
import com.ss.android.ugc.aweme.feed.feature.SingleFeatureCenter;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.callbacks.ISimpleCallback;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.live.ILiveInnerService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveDummyActivity;
import com.ss.android.ugc.aweme.live.LiveDummyHybridTransparentActivity;
import com.ss.android.ugc.aweme.live.LiveDummyHybridTransparentWithoutAnimationActivity;
import com.ss.android.ugc.aweme.live.LiveDummyHybridWithoutAnimationActivity;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.LivePlayActivity;
import com.ss.android.ugc.aweme.live.LiveTabRecomCacheService;
import com.ss.android.ugc.aweme.live.livehostimpl.innerpush.InnerPushManager;
import com.ss.android.ugc.aweme.live.livehostimpl.settings.LiveSchemaSqrRouteSettings;
import com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager;
import com.ss.android.ugc.aweme.live.util.PermissionUtils;
import com.ss.android.ugc.aweme.live.util.ai.AppLogListenerUtil;
import com.ss.android.ugc.aweme.live.util.ai.LiveFeatureUtil;
import com.ss.android.ugc.aweme.live.util.ai.LiveLogLogicFeatureProviderUtil;
import com.ss.android.ugc.aweme.live.util.ai.PTYFeatureProducerUtil;
import com.ss.android.ugc.aweme.live.util.ai.QrCodeUtils;
import com.ss.android.ugc.aweme.live.util.ai.ShuffleSequenceUtil;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.ml.api.SmartOHRService;
import com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.album.AlbumMaxImageSize;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.IQrCodeService;
import com.ss.android.ugc.aweme.services.external.ui.LiveParams;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.ReshootConfig;
import com.ss.android.ugc.aweme.setting.VRGyroStatusExperiment;
import com.ss.android.ugc.aweme.setting.services.ISettingService;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS10S0002000_38;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsKt;
import m.l.lynx.svs.api.ILynxService;
import m.l.lynx.svs.impl.LynxServiceImpl;
import m.l.lynx.svs.lynx.CommonLynxBehaviorService;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18B4, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18B4 extends C952840anH {
    public final String a;

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void configForeNoticeResult(boolean z) {
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final String getCurrentXtabChannel() {
        return "";
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final IMiddlewareHostAction.ILiveFeedFeatureProducer getFeedFeatureProducer() {
        return new IMiddlewareHostAction.ILiveFeedFeatureProducer() { // from class: X.04Gk
            @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction.ILiveFeedFeatureProducer
            public final String LIZIZ(String str, String str2) {
                C19948612uf c19948612ufLJIIL;
                if (str == null || str2 == null || (c19948612ufLJIIL = C595102Dq.LIZ().LJIIL(str)) == null) {
                    return null;
                }
                return c19948612ufLJIIL.LJIIIZ(str2, null);
            }

            @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction.ILiveFeedFeatureProducer
            public final Number LIZJ(String str, String str2) {
                C19948612uf c19948612ufLJIIL;
                if (str == null || str2 == null || (c19948612ufLJIIL = C595102Dq.LIZ().LJIIL(str)) == null) {
                    return null;
                }
                return c19948612ufLJIIL.LJIIIIZZ(str2, null);
            }

            @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction.ILiveFeedFeatureProducer
            public final Object getFeature(String str, String str2, JSONObject jSONObject) {
                C19948612uf c19948612ufLJIIL;
                if (str == null || str2 == null || (c19948612ufLJIIL = C595102Dq.LIZ().LJIIL(str)) == null) {
                    return null;
                }
                return c19948612ufLJIIL.LJFF(str2, jSONObject);
            }

            @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction.ILiveFeedFeatureProducer
            public final JSONObject LIZ(String str, String str2, JSONObject jSONObject) {
                C19948612uf c19948612ufLJIIL;
                if (str == null || str2 == null) {
                    return null;
                }
                if (jSONObject != null) {
                    C19948612uf c19948612ufLJIIL2 = C595102Dq.LIZ().LJIIL(str);
                    if (c19948612ufLJIIL2 == null) {
                        return null;
                    }
                    return c19948612ufLJIIL2.LJ(str2, jSONObject);
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "#", false, 2, (Object) null)) {
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str2, "#", 0, false, 6, (Object) null);
                    String strSubstring = str2.substring(0, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String strSubstring2 = str2.substring(iIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    Pair pair = TuplesKt.to(strSubstring, new JSONObject(StringsKt__IndentKt.trimIndent(strSubstring2)));
                    if (pair == null || (c19948612ufLJIIL = C595102Dq.LIZ().LJIIL(str)) == null) {
                        return null;
                    }
                    return c19948612ufLJIIL.LJ((String) pair.getFirst(), (JSONObject) pair.getSecond());
                }
                return null;
            }
        };
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void initSmartOHRServiceHolder() {
        InterfaceC912630ZkQ interfaceC912630ZkQ = C13B2.LIZ;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final Boolean isMultiTabAvailable() {
        return Boolean.TRUE;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void startSmartOHRServiceHolder() {
        InterfaceC912630ZkQ interfaceC912630ZkQ = C13B2.LIZ;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void stopSmartOHRServiceHolder() {
        InterfaceC912630ZkQ interfaceC912630ZkQ = C13B2.LIZ;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void checkAndInitSmartOHRServiceHolder() {
        InterfaceC912630ZkQ interfaceC912630ZkQ = C13B2.LIZ;
        SmartOHRService smartOHRService = C1212510hY6.LIZ;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void checkForUpdate() {
        LiveHostOuterService.LJ().LJJIJLIJ();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final int getVrGyroExperimentValue() {
        return VRGyroStatusExperiment.INSTANCE.getVrGyroStatus();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final boolean isLightMode() {
        return SkinHelper.isWhite();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final boolean isSideBarPageInMain() {
        return HomeSideBarServiceProxy.INSTANCE.isLeftSideBarPageInMain();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void registerLynxPhotoSearchResult() {
        ISearchService.CC.getOrDefault().i();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void unregisterFeatureProducer() {
        PTYFeatureProducerUtil.INSTANCE.unregisterFeatureProducer();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void dismissInvitePanel() {
        InterfaceC2251081Cwx familiarInviteService = RelationService.INSTANCE.getFamiliarInviteService();
        if (familiarInviteService != null) {
            familiarInviteService.dismissInvitePanel();
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final Map<String, Float> getLastHarResult() {
        SmartHARService.Companion.getClass();
        return C135L.LIZ.getLastResult();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final int getLastHarStatus() {
        SmartHARService.Companion.getClass();
        return C135L.LIZ.getLastStatus();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final ILiveFeedParamService getLiveFeedParamService() {
        LiveOuterService.LLLLLLIL().getLiveFeedParamService();
        return LiveFeedParamService.LIZ;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final boolean getMuteStatus() {
        return MuteModeServiceImpl.LJJ().LIZIZ();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final ConcurrentHashMap<String, String> getPortraits() {
        PortraitCenterService.LJIIJ.getClass();
        return C19929112rW.LIZ().LJ();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void initLynxHelium() {
        if (!LynxServiceImpl.LIZLLL().LIZ()) {
            initLynxEnv();
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final boolean isHarServiceEnable() {
        SmartHARService.Companion.getClass();
        return C135L.LIZ.enable();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final boolean isInTimingClosed() {
        IAntiAddictionService iAntiAddictionServiceLIZIZ = AntiAddictionServiceImpl.LIZIZ();
        if (iAntiAddictionServiceLIZIZ != null) {
            return iAntiAddictionServiceLIZIZ.LJJIIJZLJL();
        }
        return false;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final boolean isLiveInPluginMode() {
        if (!AppContextManager.INSTANCE.isPreinstall() && !LiveFlavorUtils.isDylite) {
            return false;
        }
        return true;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final boolean isPersonalRecommendOn() {
        return ComplianceServiceProvider.businessService().isPersonalRecommendOn();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void unregisterHarServiceObserver() {
        C18B7 c18b7 = C18B7.LIZ;
        C18B7.LIZIZ = null;
        SmartHARService.Companion.getClass();
        C135L.LIZ.removePredictListener(c18b7);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void unregisterOHRServiceObserver() {
        InterfaceC912630ZkQ interfaceC912630ZkQ = C13B2.LIZ;
        C13B2.LIZIZ.LJIIIIZZ(C13B2.LIZJ);
    }

    static {
        if ((LiveInitOptNewAB.LIZIZ().LIZLLL() & 16) <= 0) {
            new SimpleDateFormat("MM-dd HH:mm", Locale.CHINA);
        }
    }

    public static boolean LJFF() {
        if (LiveOuterService.LLLLLLIL() != null) {
            LiveOuterService.LLLLLLIL().getIndependentTaskManager();
            IndependentTaskManager independentTaskManager = IndependentTaskManager.LIZ;
            LiveOuterService.LLLLLLIL().getIndependentTaskManager();
            if (independentTaskManager.isMultiTaskOpen()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final boolean canCreatePublicGroup() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null) {
            return false;
        }
        if (!curUser.getCanCreatePublicGroup() && !curUser.getOnlyCreateServiceGroup()) {
            return false;
        }
        return true;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final Map<String, Object> getBizComponentFetchers() {
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null) {
            return iEShoppingService.getBizComponentFetchers();
        }
        return null;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final C0ZNX getColorWeakModelEffectInfo() {
        EffectInfo colorEffectSettings;
        ISettingService iSettingServiceLIZ = SettingServiceImpl.LIZ();
        if (iSettingServiceLIZ != null && (colorEffectSettings = iSettingServiceLIZ.getColorEffectSettings()) != null) {
            return new C0ZNX(colorEffectSettings.LIZJ, colorEffectSettings.LIZLLL, colorEffectSettings.LJ);
        }
        return null;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final ConcurrentHashMap<String, String> getCommonClientPortraits() {
        PortraitCenterService.LJIIJ.getClass();
        C19929112rW.LIZ().getClass();
        return C19932612s5.LIZ().LJ();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final List getCommonLynxBehaviorList() {
        ICommonBehaviorService iCommonBehaviorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommonBehaviorService.class, false);
        if (serviceFromMap != null) {
            iCommonBehaviorServiceLIZ = (ICommonBehaviorService) serviceFromMap;
        } else {
            iCommonBehaviorServiceLIZ = CommonLynxBehaviorService.LIZ();
        }
        if (iCommonBehaviorServiceLIZ != null) {
            return iCommonBehaviorServiceLIZ.getBehaviorList();
        }
        return null;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final JSONObject getLiveFeaturesFromSingleFeatureCenterService() {
        ShuffleSequenceUtil shuffleSequenceUtil = ShuffleSequenceUtil.LIZ;
        ICommonFeedService iCommonFeedServiceLJJJ = CommonFeedServiceImpl.LJJJ();
        if (iCommonFeedServiceLJJJ == null) {
            return null;
        }
        iCommonFeedServiceLJJJ.LJIIJJI();
        return SingleFeatureCenter.LIZ.LIZIZ("live_api", null);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final Long getLiveTabInstallTime() {
        if (LiveTabRecomCacheService.LJ() != null) {
            return Long.valueOf(LiveTabRecomCacheService.LJ().LIZLLL());
        }
        return super.getLiveTabInstallTime();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final Long getLiveTabNearbyTime() {
        if (LiveTabRecomCacheService.LJ() != null) {
            return Long.valueOf(LiveTabRecomCacheService.LJ().LIZ());
        }
        return super.getLiveTabNearbyTime();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final long getMainFragmentCreateTimestamp() {
        if (LiveHostOuterService.LJ() != null) {
            return LiveOuterService.LLLLLLIL().LJLJL();
        }
        return 0L;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final ConcurrentHashMap<String, String> getServerPortraits() {
        PortraitCenterService.LJIIJ.getClass();
        C19929112rW.LIZ().getClass();
        return C19930712rm.LIZ().LJ();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void portraitCenterServiceSetup() {
        PortraitCenterService.LJIIJ.getClass();
        PortraitCenterService portraitCenterServiceLIZ = C19929112rW.LIZ();
        Application applicationLIZ = C442650HHg.LIZ();
        portraitCenterServiceLIZ.getClass();
        if (!portraitCenterServiceLIZ.LIZIZ) {
            portraitCenterServiceLIZ.LIZIZ = true;
            if (applicationLIZ != null) {
                applicationLIZ.getApplicationContext();
            }
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final boolean triggerHarPredict() {
        SmartHARService.Companion.getClass();
        return C135L.LIZ.triggerSmartHarPredict(String.valueOf(AppContextManager.INSTANCE.getAppId()));
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final List getECLynxBehaviorList() {
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
        if (iEShoppingService != null) {
            List<?> behaviorList = iEShoppingService.getBehaviorList();
            if (behaviorList != null && iCommerceServiceCreateICommerceServicebyMonsterPlugin != null) {
                iCommerceServiceCreateICommerceServicebyMonsterPlugin.addMediaWrapperView(behaviorList);
            }
            return behaviorList;
        }
        ArrayList arrayList = new ArrayList();
        if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null) {
            iCommerceServiceCreateICommerceServicebyMonsterPlugin.addMediaWrapperView(arrayList);
        }
        return arrayList;
    }

    public C18B4() {
        ArrayList arrayList = new ArrayList();
        String value = new SettingKey<String>() { // from class: X.0r0j
        }.getValue();
        if (!value.isEmpty()) {
            arrayList.add(value);
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                } else {
                    sb.append((CharSequence) "|");
                }
            }
        }
        this.a = sb.toString();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void finishLivePlayActivity() {
        Activity[] activityStack = ActivityStack.getActivityStack();
        Class livePlayActivity = ((ILiveInnerService) C937420aOP.LIZIZ(ILiveInnerService.class)).getLivePlayActivity();
        for (Activity activity : activityStack) {
            if (livePlayActivity.isInstance(activity)) {
                if (activity instanceof FragmentActivity) {
                    for (ActivityResultCaller activityResultCaller : ((FragmentActivity) activity).getSupportFragmentManager().getFragments()) {
                        if (activityResultCaller instanceof InterfaceC275220Ajl) {
                            ((InterfaceC275220Ajl) activityResultCaller).getRealAction().notifyToolbarWidgetClearData();
                        }
                    }
                }
                activity.finish();
            }
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void initLynxEnv() {
        if (AppContextManager.INSTANCE.isDouyinLite()) {
            if (ServiceManager.get() == null) {
                return;
            }
            Context applicationContext = C1621630sBy.LJI().getApplicationContext();
            if ((applicationContext instanceof Application) && LynxServiceImpl.LIZLLL() != null) {
                LynxServiceImpl.LIZLLL().LIZIZ((Application) applicationContext, new ILynxService.OnLynxInitialized() { // from class: X.0OAq
                    @Override // m.l.lynx.svs.api.ILynxService.OnLynxInitialized
                    public final void onSuccess() throws JSONException {
                        String string;
                        JSONObject jSONObject = new JSONObject();
                        try {
                            ClassLoader classLoader = C619290OAq.class.getClassLoader();
                            jSONObject.put("lynx_initialized", LynxServiceImpl.LIZLLL().LIZ() ? 1 : 0);
                            if (classLoader != null) {
                                string = classLoader.getClass().toString();
                            } else {
                                string = "null";
                            }
                            jSONObject.put("class_loader", string);
                            jSONObject.put("status", "0");
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.LiveHostAction$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        ApmAgent.monitorEvent("ttlive_lynx_initial_all", jSONObject, new JSONObject(), new JSONObject());
                    }

                    @Override // m.l.lynx.svs.api.ILynxService.OnLynxInitialized
                    public final void onFailed(Throwable th) throws JSONException {
                        String string;
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            ClassLoader classLoader = C619290OAq.class.getClassLoader();
                            jSONObject.put("lynx_initialized", LynxServiceImpl.LIZLLL().LIZ() ? 1 : 0);
                            String message = "null";
                            if (classLoader == null) {
                                string = "null";
                            } else {
                                string = classLoader.getClass().toString();
                            }
                            jSONObject.put("class_loader", string);
                            jSONObject.put("status", ProfileManager.VERSION);
                            if (th != null) {
                                message = th.getMessage();
                            }
                            jSONObject2.put("err_msg", message);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.LiveHostAction$1", "ofai", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        ApmAgent.monitorEvent("ttlive_lynx_initial_all", jSONObject, new JSONObject(), jSONObject2);
                    }
                });
                return;
            } else {
                if (LiveHostOuterService.LJ() != null) {
                    LiveHostOuterService.LJ().LJJLIIIJJIZ();
                    return;
                }
                return;
            }
        }
        LiveHostOuterService.LJ().LJJLIIIJJIZ();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void beginDoFrameBoost(String str) {
        LiveHostOuterService.LJ().beginDoFrameBoost(str);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void endDoFrameBoost(String str) {
        LiveHostOuterService.LJ().endDoFrameBoost(str);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void handleEndRoomReasonEvent(EndRoomReasonEvent endRoomReasonEvent) {
        if (endRoomReasonEvent != null) {
            EventBusWrapper.post(endRoomReasonEvent);
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void initJato(Context context) {
        LiveHostOuterService.LJ().LJJJIL();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void preloadClass(String str) {
        LiveHostOuterService.LJ().preloadClass(str);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final boolean registerFeatureProducer(C13DO c13do) {
        return PTYFeatureProducerUtil.INSTANCE.registerFeatureProducer(c13do);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void removeLogLogicFeatureProvider(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void requestBlockGc(int i) {
        LiveHostOuterService.LJ().requestBlockGc(i);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void requestBlockJitCompile(boolean z) {
        LiveHostOuterService.LJ().requestBlockJitCompile(z);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void requestBlockJitGc(boolean z) {
        LiveHostOuterService.LJ().LJJJJI();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void setDexImageEnable(boolean z) {
        LiveHostOuterService.LJ().setDexImageEnable(z);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void showInnerPush(int i) {
        InnerPushManager.LIZ(i, null, null);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void showLiveCommonInnerPush(LivePushInfo livePushInfo) {
        InnerPushManager.LIZJ(livePushInfo);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void startBlockGc(String str) {
        LiveHostOuterService.LJ().startBlockGc(str);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void startDexImageCollect(String str) {
        LiveHostOuterService.LJ().startDexImageCollect(str);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void stopBlockGc(String str) {
        LiveHostOuterService.LJ().stopBlockGc(str);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void unregisterPublicGroupCreatePageCallback(C18BG c18bg) {
        Object obj = c18bg.LIZ;
        if (obj != null) {
            EventBusWrapper.unregister(obj);
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final Object addMuteStatusChangeListener(final InterfaceC952910anO interfaceC952910anO) {
        IMuteModeChangeListener iMuteModeChangeListener = new IMuteModeChangeListener() { // from class: X.18B9
            @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
            public final void onMuteModeHearVoiceStatusChanged(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
            public final void onMuteModeStatusChanged(int i) {
                InterfaceC952910anO interfaceC952910anO2 = interfaceC952910anO;
                boolean z = true;
                if (i != 1) {
                    z = false;
                }
                interfaceC952910anO2.LIZ(z);
            }
        };
        MuteModeServiceImpl.LJJ().addMuteStatusChangeListener(iMuteModeChangeListener);
        return iMuteModeChangeListener;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void clearLiveBannerTag(String str) {
        if (!TextUtils.isEmpty(str)) {
            C1259590im2.LIZJ(str, BusinessTokenType.LIVE_RESOURCE, 150, JsonNull.INSTANCE);
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final boolean containsPortraitKey(String str) {
        PortraitCenterService.LJIIJ.getClass();
        return C19929112rW.LIZ().LIZ(str, PortraitType.ALL);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final String generateSession(HashMap<String, String> map) {
        return PoiServiceImpl.LLJJJJLIIL().generateSession(map);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void handleFeedKickOut(long j) {
        EventBusWrapper.post(new C0ZTU(j));
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final int mostUsedHand(boolean z) {
        C962250b2S c962250b2SMostUsedHand = C13B2.LIZIZ.mostUsedHand(z);
        if (c962250b2SMostUsedHand != null) {
            return c962250b2SMostUsedHand.LIZ();
        }
        return 0;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void notifyAppEnterBackgroundFromLive(boolean z) {
        if (z) {
            EventBusWrapper.post(new Object() { // from class: X.0xlC
            });
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final JSONObject queryBusinessInfo(String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        return SmartClientManager.INSTANCE.queryBusinessInfo(businessName);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void registerPublicGroupCreatePageCallback(final C18BG c18bg) {
        EventBusWrapper.register(new Object(c18bg) { // from class: X.18BF
            public final C18BG LIZ;

            {
                Intrinsics.checkNotNullParameter(c18bg, "callback");
                this.LIZ = c18bg;
                c18bg.LIZ = this;
            }

            @Subscribe
            public final void onPublicGroupCreatePanelCloseEvent(C801902xy event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ.LIZJ();
            }

            @Subscribe
            public final void onPublicGroupCreateResultEvent(C403220Fkj event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.LIZ) {
                    this.LIZ.LIZIZ();
                } else {
                    this.LIZ.LIZ();
                }
            }
        });
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void setDebugWebSocketUrl(String socketUrl) {
        Intrinsics.checkNotNullParameter(socketUrl, "socketUrl");
        SmartClientManager.INSTANCE.setDebugWebSocketUrl(socketUrl);
    }

    public static Activity LJIIJJI(Context context) {
        while (context != null) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public final boolean LJ(String str) {
        if (!TextUtils.equals(str, "e_commerce_live") && !TextUtils.equals(str, "risk_live_take")) {
            return false;
        }
        return true;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void addLiveFeatureInterceptor(C18BX interceptor) {
        LiveFeatureUtil liveFeatureUtil = LiveFeatureUtil.LIZ;
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        LiveFeatureUtil.LIZIZ = interceptor;
        if (!LiveFeatureUtil.LIZJ) {
            LiveFeatureUtil.LIZJ = true;
            ((CopyOnWriteArrayList) C1105300elB.LIZ.LIZIZ).add(liveFeatureUtil);
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final ConcurrentHashMap<String, String> getGroupPortraits(String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        PortraitCenterService.LJIIJ.getClass();
        return C19929112rW.LIZ().LIZIZ(groupName);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final int getInstalledVersion(String packageName) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null) {
            numValueOf = Integer.valueOf(iPluginServiceCreateIPluginServicebyMonsterPlugin.getInstalledVersion(packageName));
        } else {
            numValueOf = null;
        }
        return numValueOf.intValue();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final int getInstalledVersionInCurrentProcess(String packageName) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null) {
            numValueOf = Integer.valueOf(iPluginServiceCreateIPluginServicebyMonsterPlugin.getInstalledVersionInCurrentProcess(packageName));
        } else {
            numValueOf = null;
        }
        return numValueOf.intValue();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final String getLiveDownloadSpeed(String str) {
        C880403Pj.c.getClass();
        String str2 = (String) ((LinkedHashMap) C880403Pj.d).get(str);
        if (str2 == null) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return str2;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final String getNativeItem(String str) {
        try {
            return C807920Vfv.LIZ.LIZ(str, "");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv15", "gnatit", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final String getPortrait(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        PortraitCenterService.LJIIJ.getClass();
        return C19929112rW.LIZ().LIZJ(name);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final int getTabPosition(String str) {
        if (LiveOuterService.LLLLLLIL() != null) {
            return LiveOuterService.LLLLLLIL().getTabPosition(str);
        }
        return -1;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final boolean isLivePushPreloadInTask(C1238990iEo c1238990iEo) {
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            C1EWF.LIZIZ(4, "LivePushLandPreload", "service isLivePushPreloadInTask is called");
            return iLiveOuterServiceLLLLLLIL.isLivePushPreloadInTask(c1238990iEo);
        }
        return false;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void registerHarServiceObserver(InterfaceC912410Zk4 interfaceC912410Zk4) {
        C18B7 c18b7 = C18B7.LIZ;
        if (interfaceC912410Zk4 != null) {
            C18B7.LIZIZ = interfaceC912410Zk4;
            SmartHARService.Companion.getClass();
            C135L.LIZ.addPredictListener(c18b7);
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final boolean registerOHRServiceObserver(InterfaceC912630ZkQ callback) {
        InterfaceC912630ZkQ interfaceC912630ZkQ = C13B2.LIZ;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C13B2.LIZ = callback;
        C13B2.LIZIZ.LIZLLL(C13B2.LIZJ);
        return true;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void registerSmartClientFeatureProducer(InterfaceC300990BkE producer) {
        if (LiveOuterService.LLLLLLIL() != null) {
            LiveOuterService.LLLLLLIL().getLiveSmartClientManager();
            C0BE4 c0be4 = C0BE4.LIZ;
            Intrinsics.checkNotNullParameter(producer, "producer");
            ((ArrayList) C0BE4.LIZLLL).add(producer);
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void removeLiveFeatureInterceptor(C18BX interceptor) {
        LiveFeatureUtil liveFeatureUtil = LiveFeatureUtil.LIZ;
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((CopyOnWriteArrayList) C1105300elB.LIZ.LIZIZ).remove(liveFeatureUtil);
        LiveFeatureUtil.LIZJ = false;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void removeMuteStatusChangeListener(Object obj) {
        if (obj != null && (obj instanceof IMuteModeChangeListener)) {
            MuteModeServiceImpl.LJJ().removeMuteStatusChangeListener((IMuteModeChangeListener) obj);
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void removeSequenceItemProvider(InterfaceC917830Zso provider) {
        ShuffleSequenceUtil shuffleSequenceUtil = ShuffleSequenceUtil.LIZ;
        Intrinsics.checkNotNullParameter(provider, "provider");
        ((HashSet) ShuffleSequenceUtil.LIZJ.getValue()).remove(provider);
    }

    public static void LJI(Context context) {
        if (context == null) {
            return;
        }
        C0ZVU c0zvuLJIIJ = C936980aNh.LJIIJ();
        String string = context.getString(R.string.__res_0x7f11538b);
        if (c0zvuLJIIJ != null) {
            ((InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class)).i("[LiveVerifyFullTracer]", "cert toast use server!");
            string = (String) c0zvuLJIIJ.LIZ(new C914630Zne("live_anchor_guide_use_new_cert_tips", string, string, String.class, true));
        }
        DmtToast.makeNeutralToast(context, string).show();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void addCommonEventListener(List<String> typeList) {
        C202446143d c202446143d = C202446143d.a;
        Intrinsics.checkNotNullParameter(typeList, "typeList");
        for (String str : typeList) {
            MLCommonService.Companion.getClass();
            C03W1.LIZ.addCommonEventListener(str, c202446143d);
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void addLogLogicFeatureProviders(Map<String, InterfaceC952880anL> providersMap) {
        Intrinsics.checkNotNullParameter(providersMap, "providersMap");
        for (Map.Entry<String, InterfaceC952880anL> entry : providersMap.entrySet()) {
            LiveLogLogicFeatureProviderUtil.LIZ(entry.getKey(), entry.getValue());
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void addShuffleSequenceProvider(InterfaceC970603k5 callback) {
        C897803Wb c897803WbLJ;
        ShuffleSequenceUtil shuffleSequenceUtil = ShuffleSequenceUtil.LIZ;
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((HashSet) ShuffleSequenceUtil.LIZIZ.getValue()).add(callback);
        ICommonFeedService iCommonFeedServiceLJJJ = CommonFeedServiceImpl.LJJJ();
        if (iCommonFeedServiceLJJJ != null && (c897803WbLJ = iCommonFeedServiceLJJJ.LJ()) != null) {
            c897803WbLJ.addFeatureSequenceProvider(shuffleSequenceUtil);
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void removeCommonEventListener(List<String> typeList) {
        C202446143d c202446143d = C202446143d.a;
        Intrinsics.checkNotNullParameter(typeList, "typeList");
        for (String str : typeList) {
            MLCommonService.Companion.getClass();
            C03W1.LIZ.removeCommonEventListener(str, c202446143d);
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void removeShuffleSequenceProvider(InterfaceC970603k5 callback) {
        C897803Wb c897803WbLJ;
        ShuffleSequenceUtil shuffleSequenceUtil = ShuffleSequenceUtil.LIZ;
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((HashSet) ShuffleSequenceUtil.LIZIZ.getValue()).remove(callback);
        ICommonFeedService iCommonFeedServiceLJJJ = CommonFeedServiceImpl.LJJJ();
        if (iCommonFeedServiceLJJJ != null && (c897803WbLJ = iCommonFeedServiceLJJJ.LJ()) != null) {
            c897803WbLJ.removeFeatureSequenceProvider(shuffleSequenceUtil);
        }
    }

    public static JSONObject LJIIIIZZ(C1835810xlQ c1835810xlQ) {
        long jOptInt;
        String strOptString;
        JSONObject jSONObject = new JSONObject();
        int i = c1835810xlQ.LIZ;
        if (i != 0) {
            jOptInt = i;
            strOptString = c1835810xlQ.LIZJ;
        } else {
            jOptInt = c1835810xlQ.LIZIZ;
            strOptString = c1835810xlQ.LIZJ;
            long j = c1835810xlQ.LIZLLL;
            if (j != 0) {
                strOptString = c1835810xlQ.LJ;
                jOptInt = j;
            }
            String str = c1835810xlQ.LJ;
            if (str != null && !str.isEmpty()) {
                try {
                    JSONObject jSONObject2 = new JSONObject(c1835810xlQ.LJ);
                    if (jSONObject2.has("status_code") && jSONObject2.optInt("status_code") != 0) {
                        jOptInt = jSONObject2.optInt("status_code");
                        if (jSONObject2.has("status_msg")) {
                            strOptString = jSONObject2.optString("status_msg");
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv15", "res5imer", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        try {
            jSONObject.put("code", 1);
            jSONObject.put("status_code", jOptInt);
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, strOptString);
            return jSONObject;
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv15", "res5imer", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return jSONObject;
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void addLivePortraitChangeListener(InterfaceC952810anE interfaceC952810anE) {
        Intrinsics.checkNotNullParameter(null, "listener");
        C1355270lGM.LIZ.add(null);
        InterfaceC997203oN interfaceC997203oN = new InterfaceC997203oN() { // from class: X.12rq
            @Override // X.InterfaceC997203oN
            public final boolean LIZ(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                throw null;
            }

            @Override // X.InterfaceC997203oN
            public final void LIZIZ(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                throw null;
            }
        };
        PortraitCenterService.LJIIJ.getClass();
        PortraitCenterService portraitCenterServiceLIZ = C19929112rW.LIZ();
        portraitCenterServiceLIZ.getClass();
        portraitCenterServiceLIZ.LJFF.writeLock().lock();
        try {
            if (!portraitCenterServiceLIZ.LJ.contains(interfaceC997203oN)) {
                portraitCenterServiceLIZ.LJ.add(interfaceC997203oN);
            }
            portraitCenterServiceLIZ.LJFF.writeLock().unlock();
            C1355270lGM.LIZIZ.put(null, interfaceC997203oN);
        } catch (Throwable th) {
            portraitCenterServiceLIZ.LJFF.writeLock().unlock();
            throw th;
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void removeLivePortraitChangeListener(InterfaceC952810anE interfaceC952810anE) {
        Intrinsics.checkNotNullParameter(null, "listener");
        ConcurrentHashMap<InterfaceC952810anE, InterfaceC997203oN> concurrentHashMap = C1355270lGM.LIZIZ;
        concurrentHashMap.containsKey(null);
        PortraitCenterService.LJIIJ.getClass();
        PortraitCenterService portraitCenterServiceLIZ = C19929112rW.LIZ();
        InterfaceC997203oN interfaceC997203oN = concurrentHashMap.get(null);
        portraitCenterServiceLIZ.getClass();
        if (interfaceC997203oN != null) {
            portraitCenterServiceLIZ.LJFF.writeLock().lock();
            try {
                if (portraitCenterServiceLIZ.LJ.contains(interfaceC997203oN)) {
                    portraitCenterServiceLIZ.LJ.remove(interfaceC997203oN);
                }
            } finally {
                portraitCenterServiceLIZ.LJFF.writeLock().unlock();
            }
        }
        C1355270lGM.LIZ.remove((Object) null);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void removeAppLogLiveListener(InterfaceC595302Ds listener) {
        boolean zRemove;
        int iIntValue;
        int iIntValue2;
        AppLogListenerUtil listener2 = AppLogListenerUtil.a;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (AppLogListenerUtil.LIZJ().containsKey(listener)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : AppLogListenerUtil.LIZJ().entrySet()) {
                Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                Object value = ((Map.Entry) obj).getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                for (Object obj2 : (Iterable) value) {
                    Integer num = (Integer) linkedHashMap.get(obj2);
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    linkedHashMap.put(obj2, Integer.valueOf(iIntValue2 + 1));
                }
            }
            Set set = (Set) AppLogListenerUtil.LIZJ().get(listener);
            if (set != null) {
                for (Object obj3 : set) {
                    Integer num2 = (Integer) linkedHashMap.get(obj3);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    linkedHashMap.put(obj3, Integer.valueOf(iIntValue - 1));
                }
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (((Number) entry.getValue()).intValue() <= 0) {
                    AppLogListenerUtil.c.remove(entry.getKey());
                }
            }
            AppLogListenerUtil.LIZJ().remove(listener);
            if (AppLogListenerUtil.LIZJ().isEmpty()) {
                C594802Dn c594802DnLIZ = C595102Dq.LIZ();
                c594802DnLIZ.getClass();
                Intrinsics.checkNotNullParameter(listener2, "listener");
                synchronized (c594802DnLIZ.d) {
                    zRemove = c594802DnLIZ.d.remove(listener2);
                }
                if (zRemove) {
                    c594802DnLIZ.LJIILIIL();
                    return;
                }
                return;
            }
            C595102Dq.LIZ().LJIIJ(listener2);
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void addLogLogicFeatureProvider(String str, InterfaceC952880anL interfaceC952880anL) {
        LiveLogLogicFeatureProviderUtil.LIZ(str, interfaceC952880anL);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void showLiveCommonInnerPush(LiveCommonPushMessage liveCommonPushMessage, C0B8Z c0b8z) {
        InnerPushManager.LIZIZ(liveCommonPushMessage, c0b8z);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void bulletHandleSchema(Context context, Uri uri) {
        LiveHostOuterService.LJ().bulletHandleSchema(context, uri);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void markLocalCommand(Context context, String str) {
        ShareProxyService.extService().markLocalCommand(context, str);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public void onPitayaAppLogEvent(String str, JSONObject jSONObject) {
        C18B6.LIZ.onAppLogEvent(str, jSONObject);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void startVBoost(int i, int i2) {
        LiveHostOuterService.LJ().startVBoost(i, i2);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void stopDexImageCollect(String str, boolean z) {
        LiveHostOuterService.LJ().stopDexImageCollect(str, z);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void businessInHomeSideBar(String str, InterfaceC952900anN interfaceC952900anN) {
        HomeSideBarServiceProxy.INSTANCE.businessInHomeSideBar(str, new AObjectS313S0100000_22(interfaceC952900anN, 5));
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final List createHostDefinedLynxBehavior(Context context, Object obj) {
        LinkedList linkedList = new LinkedList();
        final IXSyncResourceLoader iXSyncResourceLoader = (IXSyncResourceLoader) obj;
        linkedList.add(new Behavior() { // from class: X.0qGR
            {
                super("x-video-pro");
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                LynxVideoUI lynxVideoUI = new LynxVideoUI(lynxContext);
                lynxVideoUI.setResourceLoader(iXSyncResourceLoader);
                lynxVideoUI.setEngineFactory(new IVideoEngineFactory() { // from class: X.15WQ
                    @Override // com.ss.android.videoshop.api.IVideoEngineFactory
                    public final TTVideoEngine newVideoEngine(Context context2, int i, PlayEntity playEntity, IVideoContext iVideoContext) {
                        TTVideoEngine tTVideoEngine = new TTVideoEngine(context2, i);
                        tTVideoEngine.setIntOption(BalanceExecutionNormalLow.ID, 1);
                        tTVideoEngine.setIntOption(21, 1);
                        return tTVideoEngine;
                    }
                });
                return lynxVideoUI;
            }
        });
        return linkedList;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final int getLastHarRangeMostStatus(int i, boolean z) {
        SmartHARService.Companion.getClass();
        return C135L.LIZ.getLastRangeMostStatus(i, z);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final List<Integer> getLastHarRangeStatus(int i, boolean z) {
        SmartHARService.Companion.getClass();
        return C135L.LIZ.getLastRangeStatus(i, z);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void putWatermarkInView(LifecycleOwner lifecycleOwner, View view) {
        CommentWatermarkServiceImpl.LIZIZ().LIZ(WatermarkVersion.texture_watermark, lifecycleOwner, view);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void registerEcAnnieLifeCallback(String uuid, CommonLifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        C781000Udb.LIZ.put(uuid, lifecycle);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void removeAudioModeChangedListener(AudioManager audioManager, Object obj) {
        IComplianceBusinessService iComplianceBusinessServiceLIZ;
        if ((obj instanceof C18BI) && (iComplianceBusinessServiceLIZ = ComplianceBusinessServiceImpl.LIZ()) != null) {
            iComplianceBusinessServiceLIZ.removeOnModeChangedListener(audioManager, (C18BI) obj);
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final Object addAudioModeChangedListener(AudioManager audioManager, final InterfaceC453780Hk5 interfaceC453780Hk5) {
        IComplianceBusinessService iComplianceBusinessServiceLIZ = ComplianceBusinessServiceImpl.LIZ();
        if (iComplianceBusinessServiceLIZ != null) {
            C18BI c18bi = new C18BI() { // from class: X.0Hk4
                @Override // X.C18BI
                public final void onModeChanged(int i) {
                    C453760Hk3 c453760Hk3 = (C453760Hk3) interfaceC453780Hk5;
                    WeakReference<ILivePlatformPlayerPhoneStateReceiver.OnPhoneStateListener> weakReference = c453760Hk3.LIZJ;
                    if (weakReference != null && weakReference.get() != null) {
                        c453760Hk3.LIZJ.get().onModeChanged(i);
                    }
                }
            };
            iComplianceBusinessServiceLIZ.addAudioModeChangedListener(audioManager, c18bi);
            return c18bi;
        }
        return null;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final int concatVideo(String[] strArr, String str) {
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null) {
            return -1;
        }
        return iExternalService.publishService().concatVideo(strArr, str);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void configGroupPortraits(String groupName, List<String> nameList) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(nameList, "nameList");
        PortraitCenterService.LJIIJ.getClass();
        PortraitCenterService portraitCenterServiceLIZ = C19929112rW.LIZ();
        portraitCenterServiceLIZ.getClass();
        portraitCenterServiceLIZ.LJI.put(groupName, nameList);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final Object createRoomParamsProducer(String str, Object obj) {
        if (LiveOuterService.LLLLLLIL() != null) {
            return LiveOuterService.LLLLLLIL().createRoomParamsProducer(str, obj);
        }
        return null;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final List<Object> ecBehaviorAdd(Context context, String str) {
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null) {
            return iEShoppingService.ecBehaviorAdd(context, str);
        }
        return new LinkedList();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void gotoAwemeDetailList(String str, Context context) {
        if (str != null && str.startsWith("aweme://aweme/detaillist")) {
            SmartRouter.buildRoute(context, str).open();
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final boolean isGranted(Context context, String... permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (context != null) {
            return EzPermission.isAllGranted(context, (String[]) Arrays.copyOf(permissions, permissions.length));
        }
        return false;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void registerLivePushPreloadTaskListener(C1238990iEo c1238990iEo, InterfaceC952790anC interfaceC952790anC) {
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            C1EWF.LIZIZ(4, "LivePushLandPreload", "registerLivePushPreloadTaskListener is called");
            iLiveOuterServiceLLLLLLIL.registerLivePushPreloadTaskListener(c1238990iEo, interfaceC952790anC);
        } else {
            if (interfaceC952790anC == null) {
                return;
            }
            ((C14O1) interfaceC952790anC).LIZ(null);
        }
    }

    public static String LIZIZ(Bundle bundle, String str) {
        C1B0H c1b0h = new C1B0H(str);
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj != null) {
                c1b0h.LIZIZ(str2, obj.toString());
            }
        }
        return c1b0h.LIZJ();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void addAppLogLiveListener(InterfaceC595302Ds listener, Set<String> eventSets) {
        AppLogListenerUtil appLogListenerUtil = AppLogListenerUtil.a;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(eventSets, "eventSets");
        if (!eventSets.isEmpty()) {
            AppLogListenerUtil.LIZJ().put(listener, eventSets);
            AppLogListenerUtil.c.addAll(eventSets);
            C595102Dq.LIZ().LJIIJ(appLogListenerUtil);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0Zsn] */
    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final boolean addSequenceItemProvider(final String itemName, InterfaceC917830Zso provider) {
        ICommonFeedService iCommonFeedServiceLJJJ;
        ShuffleSequenceUtil shuffleSequenceUtil = ShuffleSequenceUtil.LIZ;
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (ShuffleSequenceUtil.LIZLLL && (iCommonFeedServiceLJJJ = CommonFeedServiceImpl.LJJJ()) != null) {
            ((HashSet) ShuffleSequenceUtil.LIZJ.getValue()).add(provider);
            iCommonFeedServiceLJJJ.LIZ().LIZ(itemName, new C036U() { // from class: X.0Zsn
                @Override // X.C036U
                public final Object LIZ(Object obj, Object obj2) {
                    return obj2 != null ? obj2 : obj;
                }

                /* JADX WARN: Removed duplicated region for block: B:52:0x00cf  */
                @Override // X.C036U
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r12, java.lang.String r13) {
                    /*
                        Method dump skipped, instructions count: 377
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C917820Zsn.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):java.lang.Object");
                }
            });
            return true;
        }
        return false;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final Boolean checkSubSchemeSecurity(Context context, String str) {
        if (((Boolean) LiveSchemaSqrRouteSettings.LIZ.getValue()).booleanValue()) {
            SecurityServiceImpl.LJIIIIZZ().LIZLLL();
            return Boolean.valueOf(C1236000i9z.LIZ.LJI(context, str));
        }
        return Boolean.TRUE;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void openDetailFeed(Context context, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (context != null) {
            DetailFeedParam detailFeedParam = new DetailFeedParam();
            detailFeedParam.setAid(params.get("to_aid"));
            detailFeedParam.setIds(params.get("aids"));
            DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
            detailFeedRouterBuildRoute.dataExtension(AwemeIdDataExtension.class, null);
            detailFeedRouterBuildRoute.feedParam(detailFeedParam);
            detailFeedRouterBuildRoute.open();
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void openFeedBack(String str, Context context) {
        Intent intent = new Intent();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://aweme.snssdk.com/falcon/rn_main_web/feedback/?hide_nav_bar=1");
        sb.append("&enter_from=");
        sb.append(str);
        intent.setData(Uri.parse(StringBuilderCache.release(sb)));
        intent.putExtra("hide_nav_bar", true);
        AppBaseUtils.LIZJ(context, intent);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void reportLiveBanner(String str, List<String> list) {
        if (!TextUtils.isEmpty(str) && list != null) {
            JsonArray jsonArray = new JsonArray();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                jsonArray.add(it.next());
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.add("banners", jsonArray);
            C1259590im2.LIZJ(str, BusinessTokenType.LIVE_RESOURCE, 100, jsonObject);
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void openLiveTakePage(final Context context, OpenLiveTakePageParams openLiveTakePageParams) {
        Context applicationContext;
        if (context == null) {
            return;
        }
        final Activity activityLIZ = C1295704vQ.LIZ(context);
        if (activityLIZ == null && (activityLIZ = AppMonitor.INSTANCE.getCurrentActivity()) == null && ((applicationContext = AppContextManager.INSTANCE.getApplicationContext()) == null || (activityLIZ = C1295704vQ.LIZ(applicationContext)) == null)) {
            return;
        }
        LiveParams liveParams = new LiveParams(openLiveTakePageParams.LIZ, openLiveTakePageParams.LIZIZ, openLiveTakePageParams.LJFF, "new_scheme");
        liveParams.setDisablePreFetch(openLiveTakePageParams.LJI);
        String str = openLiveTakePageParams.LJ;
        if (TextUtils.isEmpty(str)) {
            str = "direct_shoot";
        }
        final RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.shootWay(str);
        builder.previousPage(openLiveTakePageParams.LIZLLL);
        builder.translationType(3);
        builder.defaultTab(2);
        builder.liveParams(liveParams);
        builder.enableInitCameraEarly(openLiveTakePageParams.LJII);
        builder.clearDialogShowNeeded(liveParams.getClearDialogShowNeed());
        builder.reshootConfig(new ReshootConfig(true, Boolean.TRUE));
        Hive.INSTANCE.loadServiceByUser(IExternalService.class, "LiveHostAction.jumpToLive", new Function2() { // from class: X.0Jf0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                final C18B4 c18b4 = this.a;
                final Activity activity = activityLIZ;
                final RecordConfig.Builder builder2 = builder;
                final Context context2 = context;
                final IExternalService iExternalService = (IExternalService) obj;
                c18b4.getClass();
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LiveHostAction_lambda$openLiveTakePage$8");
                transmitHandler.post(new Runnable() { // from class: X.0Jf1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C18B4 c18b42 = c18b4;
                        IExternalService iExternalService2 = iExternalService;
                        Activity activity2 = activity;
                        RecordConfig.Builder builder3 = builder2;
                        Context context3 = context2;
                        c18b42.getClass();
                        iExternalService2.asyncService(activity2, "Live", new C2321421Fn7(activity2, builder3, context3));
                    }
                });
                StringBuilder sb = StringBuilderCache.get();
                sb.append("openLiveTakePage ");
                sb.append((String) obj2);
                C1EWF.LIZIZ(3, "LiveHostAction", StringBuilderCache.release(sb));
                return null;
            }
        });
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final LiveEndPageData getDynamicComponent(boolean z, EndingPageGuideCardInfo endingPageGuideCardInfo) {
        boolean zBooleanValue;
        ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin;
        InterfaceC1028730clg<EcomWindowRankGuideCardData> liveEndWindowRankCardService;
        ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin2;
        InterfaceC1028730clg<EndingPageShopCardInfo> shopLiveEndCardService;
        if (endingPageGuideCardInfo == null) {
            return null;
        }
        if (!z && endingPageGuideCardInfo.getCardType().longValue() == WindowCardType.SHOP_CARD.getType() && endingPageGuideCardInfo.getShopCardInfo() != null && (iCommerceServiceCreateICommerceServicebyMonsterPlugin2 = CommerceService.createICommerceServicebyMonsterPlugin(false)) != null && (shopLiveEndCardService = iCommerceServiceCreateICommerceServicebyMonsterPlugin2.getShopLiveEndCardService(endingPageGuideCardInfo.getShopCardInfo())) != null) {
            return shopLiveEndCardService.LIZ(endingPageGuideCardInfo.getShopCardInfo());
        }
        if (TTLiveService.getLiveService() != null) {
            zBooleanValue = ((Boolean) TTLiveService.getLiveService().getLiveSettingValue("live_end_page_window_card_new_type", Boolean.TRUE)).booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (z || endingPageGuideCardInfo.getCardType().longValue() != WindowCardType.WINDOW_RANK.getType() || endingPageGuideCardInfo.getWindowRankData() == null || !zBooleanValue || (iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false)) == null || (liveEndWindowRankCardService = iCommerceServiceCreateICommerceServicebyMonsterPlugin.getLiveEndWindowRankCardService(endingPageGuideCardInfo.getWindowRankData())) == null) {
            return null;
        }
        return liveEndWindowRankCardService.LIZ(endingPageGuideCardInfo.getWindowRankData());
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IHostActionForSaas
    public final void openUserProfilePage(String str, Map<String, String> map) {
        String strRelease = "aweme://user/profile/";
        if (UserIdCompat.CC.isValidUid(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://user/profile/");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        C1B0H c1b0h = new C1B0H(strRelease);
        c1b0h.LIZIZ("scene_id", "1037");
        if (map != null) {
            for (String str2 : map.keySet()) {
                c1b0h.LIZIZ(str2, map.get(str2));
            }
        }
        if (map != null && map.get("enter_from") != null) {
            c1b0h.LIZIZ("previous_page", map.get("previous_page"));
        } else {
            c1b0h.LIZIZ("previous_page", "live");
            c1b0h.LIZIZ("extra_previous_page", "live");
            c1b0h.LIZIZ("enter_from", "live");
        }
        if (LJFF() && LiveHostOuterService.LJ() != null && LiveHostOuterService.LJ().getTopActivity() != null) {
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJIIJJI(LiveHostOuterService.LJ().getTopActivity(), c1b0h.LIZJ());
            return;
        }
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJIIIZ(c1b0h.LIZJ());
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void searchIMFriend(String str, List<IBaseUser> list) {
        List<IMUser> listLJJIFFI = IMProxy.get().getContactService().LJJIFFI(IMProxy.get().getContactService().LJJLIIJ("LiveHostAction-searchIMFriend"), str);
        if (list != null) {
            for (IMUser iMUser : listLJJIFFI) {
                com.bytedance.android.live.base.model.user.User user = new com.bytedance.android.live.base.model.user.User();
                user.setIdStr(iMUser.getUid());
                user.setDisplayId(iMUser.getUniqueId());
                user.setSecUid(iMUser.getSecUid());
                user.setSearchType(iMUser.getSearchType());
                user.setNickName(iMUser.getNickName());
                if (iMUser.getAvatarThumb() != null && iMUser.getAvatarThumb().getUrlList() != null && iMUser.getAvatarThumb().getUrlList().size() > 0) {
                    user.setAvatarUrl(iMUser.getAvatarThumb().getUrlList().get(0));
                }
                list.add(user);
            }
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void showInnerPush(int i, LiveCommonPushMessage liveCommonPushMessage, C0B8Z c0b8z) {
        InnerPushManager.LIZ(i, liveCommonPushMessage, c0b8z);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final boolean handleSchema(Context context, String str, Bundle bundle) {
        return LIZJ(context, bundle, str);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void openLiveBrowser(final String str, final Bundle bundle, final Context context) {
        CertServiceImpl.LJII().LJI(context, str, new InterfaceC807610VfQ() { // from class: X.15ji
            @Override // X.InterfaceC807610VfQ
            public final void callback(Object obj) {
                Uri uri;
                Class cls;
                Activity activityLJIIJJI;
                C18B4 c18b4 = this.LIZ;
                Context context2 = context;
                Bundle bundle2 = bundle;
                String str2 = str;
                c18b4.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    if (C18B4.LJFF() && (activityLJIIJJI = C18B4.LJIIJJI(context2)) != null) {
                        context2 = activityLJIIJJI;
                    }
                    try {
                        uri = Uri.parse(bundle2.getString("origin_scheme"));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv15", "safghysc", "java/lang/Exception", ProfileManager.VERSION);
                        uri = null;
                    }
                    boolean zShouldEnableTransparentBackground = AnnieHelper.shouldEnableTransparentBackground(uri);
                    boolean zShouldDisableOpenAnimate = AnnieHelper.shouldDisableOpenAnimate(uri);
                    if (zShouldEnableTransparentBackground) {
                        if (zShouldDisableOpenAnimate) {
                            cls = LiveDummyHybridTransparentWithoutAnimationActivity.class;
                        } else {
                            cls = LiveDummyHybridTransparentActivity.class;
                        }
                    } else if (zShouldDisableOpenAnimate) {
                        cls = LiveDummyHybridWithoutAnimationActivity.class;
                    } else {
                        cls = LiveDummyActivity.class;
                    }
                    Intent intent = new Intent(context2, (Class<?>) cls);
                    bundle2.putString("url", str2);
                    bundle2.putBoolean("enable_transparent_background", zShouldEnableTransparentBackground);
                    bundle2.putBoolean("disable_open_animate", zShouldDisableOpenAnimate);
                    bundle2.putBoolean("show_progress", false);
                    intent.putExtra("intent_type", 1);
                    intent.putExtras(bundle2);
                    if (!(context2 instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    C18B4.LJII(intent.getIntExtra("request_code", 0), context2, intent);
                }
            }
        });
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void setGlobalMuteExternal(boolean z, boolean z2, String str) {
        MuteModeServiceImpl.LJJ().LJIIJJI(z, str, null, Boolean.valueOf(z2));
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void startDexImageCollect(String str, long j, boolean z) {
        LiveHostOuterService.LJ().startDexImageCollect(str, j, z);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void showStickyToast(Context context, String str, int i) {
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (((context instanceof Activity) && validTopActivity != null && context != validTopActivity) || (validTopActivity = ActivityStack.getPreviousActivity()) != null) {
            context = validTopActivity;
        }
        DmtToast.makeNeutralToast(context, str, i).show();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void createGroupConversationForFans(List<Long> list, String str, final InterfaceC20645315jk interfaceC20645315jk) {
        Function2<? super IMConversation, ? super C1835810xlQ, Unit> function2 = new Function2() { // from class: X.15jj
            /* JADX WARN: Removed duplicated region for block: B:7:0x0035 A[Catch: JSONException -> 0x0039, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0039, blocks: (B:4:0x0011, B:6:0x0015, B:7:0x0035), top: B:13:0x0011 }] */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) throws org.json.JSONException {
                /*
                    r7 = this;
                    X.18B4 r0 = r7.a
                    X.15jk r6 = r2
                    com.ss.android.ugc.aweme.im.service.model.IMConversation r8 = (com.ss.android.ugc.aweme.im.service.model.IMConversation) r8
                    X.0xlQ r9 = (X.C1835810xlQ) r9
                    r0.getClass()
                    org.json.JSONObject r5 = X.C18B4.LJIIIIZZ(r9)
                    if (r8 == 0) goto L35
                    int r0 = r9.LIZ     // Catch: org.json.JSONException -> L39
                    if (r0 != 0) goto L35
                    java.lang.String r1 = "status_code"
                    r0 = 0
                    r5.put(r1, r0)     // Catch: org.json.JSONException -> L39
                    java.lang.String r1 = "conversation_id"
                    java.lang.String r0 = r8.getConversationId()     // Catch: org.json.JSONException -> L39
                    r5.put(r1, r0)     // Catch: org.json.JSONException -> L39
                    java.lang.String r2 = "conversation_short_id"
                    long r0 = r8.getConversationShortId()     // Catch: org.json.JSONException -> L39
                    java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: org.json.JSONException -> L39
                    r5.put(r2, r0)     // Catch: org.json.JSONException -> L39
                    r6.onSuccess(r5)     // Catch: org.json.JSONException -> L39
                    goto L4b
                L35:
                    r6.onFailure(r5)     // Catch: org.json.JSONException -> L39
                    goto L4b
                L39:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.l.liv3.liv15"
                    java.lang.String r2 = "lam11grcon3fofan2"
                    java.lang.String r1 = "org/json/JSONException"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                    r6.onFailure(r5)
                L4b:
                    r0 = 0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20645215jj.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
        CreateGroupParams createGroupParams = new CreateGroupParams();
        createGroupParams.addUserIdList(list);
        createGroupParams.getExtParams().put("group_entry_limit", str);
        createGroupParams.setCallbackForOut(function2);
        createGroupParams.setGroupCreateType(2);
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getGroupService().LJIIIZ(createGroupParams);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void enterRoom(Context context, Bundle bundle, Room room) {
        String string = bundle.getString("enter_method", "");
        String string2 = bundle.getString("enter_from_merge", "");
        String string3 = bundle.getString("request_id", "");
        C923160a1P c923160a1P = new C923160a1P(context, room);
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = string2;
        abstractC922680a0d.LJFF = string;
        abstractC922680a0d.LJI = string3;
        abstractC922680a0d.LJII = bundle;
        LiveOuterService.LLLLLLIL().LJJLIL();
        C620150ODy.LIZ.LIZJ(c923160a1P);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void notifyECHalfPageStart(Uri uri, View view, Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        if (uri == null || view == null) {
            C781000Udb.LIZ.clear();
            if (uri == null) {
                return;
            }
        }
        String queryParameter = uri.getQueryParameter("ec_register_lynx_lifecycle");
        ConcurrentHashMap<String, CommonLifecycle> concurrentHashMap = C781000Udb.LIZ;
        CommonLifecycle commonLifecycle = (CommonLifecycle) TypeIntrinsics.asMutableMap(concurrentHashMap).remove(queryParameter);
        concurrentHashMap.clear();
        if (commonLifecycle != null) {
            commonLifecycle.onLoadStart(view, zBooleanValue);
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void onVsCollectStateChange(long j, long j2, boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("eventName", "collect_vs");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_collected", z);
            jSONObject2.put("episode_id", j);
            jSONObject2.put("season_id", j2);
            jSONObject.put("data", jSONObject2);
            MainServiceImpl.createIMainServicebyMonsterPlugin(false).notifyRnAndH5(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv15", "ovscol1sta1cha", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void startLive(Context context, long j, Bundle bundle) {
        if (bundle != null) {
            if (bundle.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", -1L) < 0) {
                bundle.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
            }
            bundle.putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "type_inner");
        }
        ((ILiveInnerService) C937420aOP.LIZIZ(ILiveInnerService.class)).getLivePlayService().getClass();
        LivePlayActivity.L4(j, bundle, context);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void gotoXtabChannel(String str, Context context, Map<String, String> map) {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        StringBuilder sb = new StringBuilder("aweme://land_tab?tabid=");
        sb.append(str);
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append("&");
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
            }
        }
        SmartRouter.buildRoute(context, sb.toString()).open();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final Uri handleLiveLynxPopupPrefetch(Context context, Uri uri, String str) {
        String string;
        HookSchemaResult hookSchemaResultHookLiveSchema;
        if (!ABManager.getInstance().getBooleanValue(true, "open_native_prefetch", 31744, false)) {
            return uri;
        }
        if (uri == null) {
            string = null;
        } else {
            string = uri.toString();
        }
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && string != null && (hookSchemaResultHookLiveSchema = iEShoppingService.hookLiveSchema(string)) != null) {
            string = hookSchemaResultHookLiveSchema.getNewSchema();
        }
        if (iEShoppingService != null && string != null && iEShoppingService.checkNeedPrefetch(string, true) && TTLiveService.getLiveService() != null && TTLiveService.getLiveService() != null) {
            try {
                String strLynxPrefetch = iEShoppingService.lynxPrefetch(string, TTLiveService.getLiveService().getCommonProps(context, string, Boolean.FALSE, str));
                if (TextUtils.isEmpty(strLynxPrefetch)) {
                    return uri;
                }
                return Uri.parse(strLynxPrefetch);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv15", "hlivlypoppre3", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return uri;
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void openLiveLynx(String str, Bundle bundle, Context context) {
        Class cls;
        Activity activityLJIIJJI;
        Uri uri = null;
        try {
            uri = Uri.parse(bundle.getString("origin_scheme"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv15", "safghysc", "java/lang/Exception", ProfileManager.VERSION);
        }
        boolean zShouldEnableTransparentBackground = AnnieHelper.shouldEnableTransparentBackground(uri);
        boolean zShouldDisableOpenAnimate = AnnieHelper.shouldDisableOpenAnimate(uri);
        if (zShouldEnableTransparentBackground) {
            if (zShouldDisableOpenAnimate) {
                cls = LiveDummyHybridTransparentWithoutAnimationActivity.class;
            } else {
                cls = LiveDummyHybridTransparentActivity.class;
            }
        } else if (zShouldDisableOpenAnimate) {
            cls = LiveDummyHybridWithoutAnimationActivity.class;
        } else {
            cls = LiveDummyActivity.class;
        }
        if (uri != null) {
            try {
                if (TextUtils.equals(uri.getQueryParameter("is_cj_biz"), ProfileManager.VERSION)) {
                    try {
                        ICJApiService iCJApiServiceLJIIJ = CJApiServiceImpl.LJIIJ();
                        if (iCJApiServiceLJIIJ != null) {
                            if (iCJApiServiceLJIIJ.LJFF() != null) {
                                cls = CJLiveDummyActivity.class;
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.liv15", "gcjhyac", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.l.liv3.liv15", "gotbizhyac", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (LJFF() && (activityLJIIJJI = LJIIJJI(context)) != null) {
            context = activityLJIIJJI;
        }
        Intent intent = new Intent(context, (Class<?>) cls);
        bundle.putString("url", str);
        bundle.putBoolean("enable_transparent_background", zShouldEnableTransparentBackground);
        bundle.putBoolean("disable_open_animate", zShouldDisableOpenAnimate);
        intent.putExtra("intent_type", 4);
        intent.putExtras(bundle);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        LJII(0, context, intent);
    }

    public static void LJII(int i, Context context, Intent intent) {
        boolean zContains;
        if (intent.getExtras() != null) {
            if (ABManager.getInstance().getBooleanValue(true, "open_native_prefetch", 31744, false)) {
                IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                if (intent.getExtras() != null && iEShoppingService != null) {
                    int intExtra = intent.getIntExtra("intent_type", 0);
                    if (intExtra == 1) {
                        ILiveService liveService = TTLiveService.getLiveService();
                        if (liveService != null) {
                            String webOriginSchema = liveService.getWebOriginSchema(intent);
                            HookSchemaResult hookSchemaResultHookLiveSchema = iEShoppingService.hookLiveSchema(webOriginSchema);
                            if (hookSchemaResultHookLiveSchema != null) {
                                if (hookSchemaResultHookLiveSchema.getEditParams() != null) {
                                    liveService.addPrefetchInfoToWeb(intent, hookSchemaResultHookLiveSchema.getEditParams());
                                }
                                webOriginSchema = liveService.getWebOriginSchema(intent);
                            }
                            if (webOriginSchema != null && iEShoppingService.checkNeedPrefetch(webOriginSchema, false)) {
                                liveService.addPrefetchInfoToWeb(intent, iEShoppingService.webPrefetch(webOriginSchema, new JSONObject()));
                            }
                        }
                    } else if (intExtra == 4) {
                        String string = intent.getExtras().getString("origin_scheme");
                        HookSchemaResult hookSchemaResultHookLiveSchema2 = iEShoppingService.hookLiveSchema(string);
                        if (hookSchemaResultHookLiveSchema2 != null) {
                            string = hookSchemaResultHookLiveSchema2.getNewSchema();
                            Bundle extras = intent.getExtras();
                            extras.putString("origin_scheme", string);
                            intent.putExtras(extras);
                        }
                        if (iEShoppingService.checkNeedPrefetch(string, false)) {
                            String string2 = intent.getExtras().getString("url");
                            if (TTLiveService.getLiveService() != null && TTLiveService.getLiveService() != null) {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject = TTLiveService.getLiveService().getCommonProps(context, string, Boolean.FALSE, string2);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv15", "hlypre3", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                String strLynxPrefetch = iEShoppingService.lynxPrefetch(string, jSONObject);
                                Bundle extras2 = intent.getExtras();
                                extras2.putString("origin_scheme", strLynxPrefetch);
                                intent.putExtras(extras2);
                            }
                        }
                    }
                }
            }
            zContains = intent.getExtras().toString().contains("android_reuse_activity=1");
        } else {
            zContains = false;
        }
        ComponentName component = intent.getComponent();
        if (zContains && C207500kI.LIZ() && (context instanceof LiveDummyActivity) && component != null && component.getClassName().equals(LiveDummyActivity.class.getName())) {
            Lazy lazy = ServiceCache.LIZ;
            ILiveSDKService iLiveSDKService = (ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false);
            HashMap map = new HashMap();
            map.put("android_page_type", 1);
            if (iLiveSDKService.getLiveService() != null) {
                iLiveSDKService.getLiveService().addParamsToFEGlobalProps(map);
            }
            ((LiveDummyActivity) context).handleOpenNewPage(intent);
            return;
        }
        if (i != 0 && (context instanceof Activity)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) context, intent, i);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0203, code lost:
    
        if (r14.startsWith("aweme://") != false) goto L103;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(final android.content.Context r15, android.os.Bundle r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 1090
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18B4.LIZJ(android.content.Context, android.os.Bundle, java.lang.String):boolean");
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void requestPermissions(Activity activity, InterfaceC952820anF interfaceC952820anF, Cert cert, String... strArr) {
        PermissionUtils.LIZ(activity, interfaceC952820anF, cert, strArr);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final Observable<JSONObject> doActionWithToken(final String str, final String str2, final String str3, final JSONObject jSONObject) {
        return Observable.create(new ObservableOnSubscribe() { // from class: X.0fpo
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter observableEmitter) {
                C18B4 c18b4 = this.LIZ;
                String str4 = str;
                String str5 = str2;
                String str6 = str3;
                JSONObject jSONObject2 = jSONObject;
                c18b4.getClass();
                LuckyDogSDK.doActionWithToken(str4, str5, str6, jSONObject2, new IDoActionRequestCallback() { // from class: X.0fpn
                    @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback
                    public final void onSuccess(JSONObject jSONObject3) {
                        observableEmitter.onNext(jSONObject3);
                        observableEmitter.onComplete();
                    }

                    @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback
                    public final void onFailed(int i, String str7) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("code=");
                        sb.append(i);
                        sb.append(" msg=");
                        sb.append(str7);
                        observableEmitter.onError(new Exception(StringBuilderCache.release(sb)));
                    }
                });
            }
        });
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final List<String> scanQrCode(Bitmap bitmap, boolean z, boolean z2, boolean z3) {
        Lazy lazy = QrCodeUtils.LIZ;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        IQrCodeService iQrCodeService = (IQrCodeService) QrCodeUtils.LIZ.getValue();
        if (iQrCodeService != null) {
            return iQrCodeService.scanPicture(bitmap, z, z2, z3);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.18BB] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.18BA] */
    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final DialogFragment startGroupManagerFragment(String str, String str2, final IMiddlewareHostAction.IMFansGroupManagerCallback iMFansGroupManagerCallback, final IMiddlewareHostAction.IMFansGroupManagerClickCallback iMFansGroupManagerClickCallback) {
        return ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getGroupService().LJJIJIL(str, str2, new Callback() { // from class: X.18BA
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                IMiddlewareHostAction.IMFansGroupManagerCallback iMFansGroupManagerCallback2 = iMFansGroupManagerCallback;
                if (iMFansGroupManagerCallback2 != null) {
                    iMFansGroupManagerCallback2.onBackPressed(obj);
                }
            }
        }, new Callback() { // from class: X.18BB
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                IMiddlewareHostAction.IMFansGroupManagerClickCallback iMFansGroupManagerClickCallback2 = iMFansGroupManagerClickCallback;
                if (iMFansGroupManagerClickCallback2 != null) {
                    iMFansGroupManagerClickCallback2.onLeftTitleClick(obj);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0mnU] */
    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void sendLiveMatrixInvitation(String str, String str2, String str3, final IMiddlewareHostAction.LiveMatrixInviteCallback liveMatrixInviteCallback) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendLiveMatrixInvitation toke = ");
        sb.append(str3);
        sb.append("msg = ");
        sb.append(str2);
        C1EWF.LIZIZ(6, "zbd-matrix", StringBuilderCache.release(sb));
        IMProxy.get().getMessageService().LJIIL(str, str2, str3, new ISimpleCallback() { // from class: X.0mnU
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.ISimpleCallback
            public final void callback(Object obj) {
                liveMatrixInviteCallback.onResult(((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void startChat(final Context context, final String str, final int i, final InterfaceC20645315jk interfaceC20645315jk) {
        if (str != null && !str.isEmpty()) {
            final JSONObject jSONObject = new JSONObject();
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getGroupService().LIZLLL(Long.parseLong(str), str, new Function1<Boolean, Unit>() { // from class: X.0LJl
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Boolean bool) throws JSONException {
                    Boolean bool2 = bool;
                    try {
                        if (i == 1 && !bool2.booleanValue()) {
                            jSONObject.put("code", 1);
                            jSONObject.put("status_code", -1);
                            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, context.getString(R.string.__res_0x7f11527c));
                            interfaceC20645315jk.onSuccess(jSONObject);
                            return null;
                        }
                        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                        c0lkr.LIZLLL = str;
                        iIMServiceCreateIIMServicebyMonsterPlugin.getConversationService().LJIILL(context, c0lkr.LIZ(), null);
                        jSONObject.put("code", 1);
                        jSONObject.put("status_code", 0);
                        interfaceC20645315jk.onSuccess(jSONObject);
                        return null;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.LiveHostAction$3", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return null;
                    }
                }
            });
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void openGroupChat(final Context context, final String str, final boolean z, final C18BH c18bh) throws NumberFormatException {
        if (str == null) {
            c18bh.onFailure("conversationId is null");
            return;
        }
        try {
            long j = Long.parseLong(str);
            final IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            if (iIMServiceCreateIIMServicebyMonsterPlugin == null) {
                c18bh.onFailure("IIMService is null");
            } else {
                iIMServiceCreateIIMServicebyMonsterPlugin.getGroupService().LIZLLL(j, str, new Function1() { // from class: X.19KD
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        C18BH c18bh2 = c18bh;
                        boolean z2 = z;
                        String str2 = str;
                        IIMService iIMService = iIMServiceCreateIIMServicebyMonsterPlugin;
                        Context context2 = context;
                        if (!((Boolean) obj).booleanValue()) {
                            c18bh2.onFailure("you are not in the conversation");
                            return null;
                        }
                        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra();
                        businessExtra.setNeedHalfScreen(z2);
                        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                        c0lkr.LIZLLL = str2;
                        c0lkr.LJIIIIZZ = businessExtra;
                        iIMService.getConversationService().LJIILL(context2, c0lkr.LIZ(), null);
                        c18bh2.onSuccess();
                        return null;
                    }
                });
            }
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv15", "opgrcha3", "java/lang/NumberFormatException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversationId");
            sb.append(str);
            sb.append(" is not number");
            c18bh.onFailure(StringBuilderCache.release(sb));
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final boolean runPackageByBusinessName(String businessName, String str, C917870Zss extParam, final InterfaceC952890anM resultCallback) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(extParam, "extParam");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        String str2 = extParam.LIZ;
        List<C20034513Ki> list = extParam.LIZIZ;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (C20034513Ki c20034513Ki : list) {
                arrayList.add(new SmartClientPackageBuffer(c20034513Ki.LIZ, c20034513Ki.LIZIZ, c20034513Ki.LIZJ, c20034513Ki.LIZLLL, c20034513Ki.LJ));
            }
        }
        SmartClientPackageExtraParam smartClientPackageExtraParam = new SmartClientPackageExtraParam(str2, arrayList, extParam.LIZJ);
        SmartClientManager smartClientManager = SmartClientManager.INSTANCE;
        smartClientManager.runPackageByBusinessName(businessName, str, smartClientPackageExtraParam, new SmartClientTaskResultCallback() { // from class: X.13Kh
            @Override // com.bytedance.aweme.smart_client_api.SmartClientTaskResultCallback
            public final void onTaskResult(String str3, int i, String str4, List<SmartClientPackageBuffer> list2, JSONObject jSONObject) {
                InterfaceC952890anM interfaceC952890anM = resultCallback;
                ArrayList arrayList2 = new ArrayList();
                if (list2 != null) {
                    for (SmartClientPackageBuffer smartClientPackageBuffer : list2) {
                        arrayList2.add(new C20034513Ki(smartClientPackageBuffer.getBytes(), smartClientPackageBuffer.getDirectBuffer(), smartClientPackageBuffer.getSize(), smartClientPackageBuffer.getReadonly(), smartClientPackageBuffer.getDescriptionJson()));
                    }
                }
                interfaceC952890anM.LIZ(i, str4, jSONObject);
            }
        });
        return smartClientManager.getInitSmartClient();
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final Boolean showLitePage(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle) {
        Object objCreateFailure;
        HashMap<String, String> mapWebPrefetch;
        boolean zBooleanValue = false;
        int i = bundle.getInt("intent_type", 0);
        bundle.remove("intent_type");
        if (i == 1) {
            if (TTLiveService.getLiveService() != null) {
                IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                HookSchemaResult hookSchemaResultHookLiveSchema = iEShoppingService.hookLiveSchema(uri.toString());
                if (hookSchemaResultHookLiveSchema != null && hookSchemaResultHookLiveSchema.getEditParams() != null) {
                    final Uri.Builder builderBuildUpon = uri.buildUpon();
                    HashMap<String, String> editParams = hookSchemaResultHookLiveSchema.getEditParams();
                    Objects.requireNonNull(builderBuildUpon);
                    editParams.forEach(new BiConsumer() { // from class: X.18B8
                        @Override // java.util.function.BiConsumer
                        public final void accept(Object obj, Object obj2) {
                            builderBuildUpon.appendQueryParameter((String) obj, (String) obj2);
                        }
                    });
                    uri = builderBuildUpon.build();
                }
                if (uri != null && iEShoppingService.checkNeedPrefetch(uri.toString(), false) && (mapWebPrefetch = iEShoppingService.webPrefetch(uri.toString(), new JSONObject())) != null) {
                    final Uri.Builder builderBuildUpon2 = uri.buildUpon();
                    Objects.requireNonNull(builderBuildUpon2);
                    mapWebPrefetch.forEach(new BiConsumer() { // from class: X.18B8
                        @Override // java.util.function.BiConsumer
                        public final void accept(Object obj, Object obj2) {
                            builderBuildUpon2.appendQueryParameter((String) obj, (String) obj2);
                        }
                    });
                    uri = builderBuildUpon2.build();
                }
            }
        } else if (AnnieConfigSettingKeys.ENABLE_EC_PREFETCH.LIZ().booleanValue() && i == 4) {
            String string = uri.toString();
            IEShoppingService iEShoppingService2 = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
            HookSchemaResult hookSchemaResultHookLiveSchema2 = iEShoppingService2.hookLiveSchema(string);
            if (hookSchemaResultHookLiveSchema2 != null) {
                string = hookSchemaResultHookLiveSchema2.getNewSchema();
                bundle.putString("origin_scheme", string);
            }
            if (!iEShoppingService2.checkNeedPrefetch(string, false)) {
                uri = Uri.parse(string);
            } else {
                String queryParameter = uri.getQueryParameter("url");
                if (TTLiveService.getLiveService() != null && TTLiveService.getLiveService() != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject = TTLiveService.getLiveService().getCommonProps(context, string, Boolean.FALSE, queryParameter);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv15", "handleShoppingPrefetch", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    String strLynxPrefetch = iEShoppingService2.lynxPrefetch(string, jSONObject);
                    bundle.putString("origin_scheme", strLynxPrefetch);
                    uri = Uri.parse(strLynxPrefetch);
                } else {
                    uri = Uri.parse(string);
                }
            }
        }
        if (uri.toString().contains("ec_register_lynx_lifecycle")) {
            commonLifecycle = C781000Udb.LIZ(uri.toString());
        }
        bundle.putString("anniex_vid", this.a);
        Annie.LIZ.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Uri uriLJIILIIL = Annie.LJIILIIL(uri);
        C1538790q2M c1538790q2M = new C1538790q2M(commonLifecycle);
        try {
            AnnieBusinessUtil.INSTANCE.initBulletSDK(context, uriLJIILIIL, "fullscreen");
            objCreateFailure = Boolean.valueOf(((InterfaceC1483320oat) Annie.LJIIIZ(InterfaceC1483320oat.class, "host")).LJLJI(context, uriLJIILIIL, c1538790q2M, Annie.LJII(bundle)));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.ann5", "slitfuscrfr", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
        } else {
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                try {
                    Annie.LIZIZ(thM1869exceptionOrNullimpl, c1538790q2M);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.ann.ann5", "slitfuscrfr", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0029  */
    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleSchemaWithCallback(android.content.Context r16, java.lang.String r17, org.json.JSONObject r18, X.InterfaceC952800anD r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18B4.handleSchemaWithCallback(android.content.Context, java.lang.String, org.json.JSONObject, X.0anD):boolean");
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void openFansGroupManagePage(Context context, String str, boolean z, float f, boolean z2) {
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null) {
            iIMServiceCreateIIMServicebyMonsterPlugin.getGroupService().LJJJIL(context, str, z, f, z2);
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void showInvitePanel(Context context, IRoom iRoom, String str, String value, String value2) {
        InterfaceC2251081Cwx familiarInviteService = RelationService.INSTANCE.getFamiliarInviteService();
        InvitePanelConfig invitePanelConfig = new InvitePanelConfig();
        invitePanelConfig.LIZLLL((Room) ModelUtilsKt.LIZ(Room.class, iRoom));
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        invitePanelConfig.LIZLLL = str;
        Intrinsics.checkNotNullParameter(value, "value");
        invitePanelConfig.LJJ = value;
        invitePanelConfig.LIZIZ().put("enter_from", value);
        invitePanelConfig.LJJI = "voice_live";
        invitePanelConfig.LIZIZ().put("live_type", "voice_live");
        Intrinsics.checkNotNullParameter(value2, "value");
        invitePanelConfig.LJJIFFI = value2;
        invitePanelConfig.LIZIZ().put("function_type", value2);
        if (familiarInviteService != null) {
            familiarInviteService.LJIILL(invitePanelConfig, context);
        }
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void addGroupMemberListForFans(String str, String str2, Long l, Long l2, int i, InterfaceC20645315jk interfaceC20645315jk) {
        AObjectS203S0200000_42 aObjectS203S0200000_42 = new AObjectS203S0200000_42(this, interfaceC20645315jk, 3);
        AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(str);
        addGroupMemberParams.LJII = aObjectS203S0200000_42;
        addGroupMemberParams.LJII("LiveHostAction");
        addGroupMemberParams.LJI("group_live_add_member_for_fans");
        addGroupMemberParams.LIZ(C1836420xmP.LIZ(i, l.longValue(), null));
        addGroupMemberParams.LIZIZ(l2);
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getGroupService().LJIIIIZZ(addGroupMemberParams);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void openMultiSelectPhotoLibraryForMultiLink(Activity activity, int i, int i2, int i3, String str, String str2) {
        C681840Qi3 c681840Qi3 = new C681840Qi3(42);
        c681840Qi3.LIZLLL = str;
        c681840Qi3.LIZJ = str2;
        c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_MULTI_PHOTO);
        c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_NUMBER);
        c681840Qi3.LJFF(0, i2);
        c681840Qi3.LJ(3);
        c681840Qi3.LJIIL(C1621630sBy.LJJIII(R.string.__res_0x7f1153aa));
        IExternalService.Companion.getOrDefault().albumService().startChooseMediaActivityForResult(activity, c681840Qi3.LIZLLL(), i);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final void checkoutNotification(final Context context, String str, String str2, final boolean z, final int i, String str3, final InterfaceC940090aSi<Boolean> interfaceC940090aSi) {
        DmtDialog dmtDialogCreate;
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: X.15Ff
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                boolean z2 = z;
                Context context2 = context;
                InterfaceC940090aSi interfaceC940090aSi2 = interfaceC940090aSi;
                int i3 = i;
                if (z2) {
                    try {
                        C0HDD.LIZLLL(context2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.not7", "lambda$showNotificationDialogInLive$9", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, new Intent("android.settings.SETTINGS"));
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("push_pre_permission_auth", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.utils.NotificationsHelper", "com.ss.android.ugc.aweme.utils.NotificationsHelper", "lambda$showNotificationDialogInLive$9", "(ZLandroid/content/Context;Lcom/bytedance/android/live/base/api/callback/Callback;ILandroid/content/DialogInterface;I)V", ProfileManager.VERSION);
                }
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                if (interfaceC940090aSi2 != null) {
                    interfaceC940090aSi2.invoke(Boolean.TRUE);
                }
                if (z2) {
                    C15IU.LJIIIZ(i3);
                }
            }
        };
        DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: X.15Fb
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                boolean z2 = z;
                int i3 = i;
                dialogInterface.dismiss();
                if (z2) {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("push_pre_permission_deny", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.utils.NotificationsHelper", "com.ss.android.ugc.aweme.utils.NotificationsHelper", "lambda$showNotificationDialogInLive$10", "(ZILandroid/content/DialogInterface;I)V", ProfileManager.VERSION);
                    EventBusWrapper.post(new C20530615Fd());
                    C15IU.LJIIIZ(i3);
                }
            }
        };
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        if (z) {
            builder.setIcon(R.drawable.__res_0x7f080eca);
            builder.setTitle(str);
            builder.setMessage(str2);
            builder.setPositiveButton(str3, onClickListener, true);
            builder.setNegativeButton(R.string.__res_0x7f110eb4, onClickListener2, true);
            dmtDialogCreate = builder.create();
        } else {
            builder.setIcon(0);
            builder.setTitle(str);
            builder.setMessage(str2);
            builder.setPositiveButton(str3, onClickListener, true);
            builder.setNegativeButton(R.string.__res_0x7f110eb4, onClickListener2, true);
            dmtDialogCreate = builder.create();
        }
        Dialog dialogShowDmtDialog = dmtDialogCreate.showDmtDialog();
        dialogShowDmtDialog.setCanceledOnTouchOutside(false);
        dialogShowDmtDialog.setCancelable(false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogShowDmtDialog, new ADListenerS722S0100000_42(20));
        C15IU.LIZ = true;
        TrackerAttributionWrapper.mobClickHelperOnEventV3("push_pre_permission_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.utils.NotificationsHelper", "com.ss.android.ugc.aweme.utils.NotificationsHelper", "showNotificationDialogInLive", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;Lcom/bytedance/android/live/base/api/callback/Callback;Lcom/ss/android/ugc/aweme/utils/NotificationsHelper$OnCancelListener;)Landroid/app/Dialog;", ProfileManager.VERSION);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogShowDmtDialog);
    }

    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public final void webViewDownload(Activity activity, WebView webView, String str, String str2, String str3, String str4, long j, boolean z) {
        AdDownloadServiceProvider.getIMPL().LIZJ(activity, str, str2, str4, new JSONObject(), !z);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0God] */
    @Override // X.C952840anH, com.bytedance.android.livehostapi.platform.IHostAction
    public final Single<List<SimpleMediaInfo>> selectMedia(final Activity activity, final String str, final int i, final int i2, final int i3, final String str2, final int i4, final ArrayList<String> arrayList, final boolean z) {
        ?? r4 = new Object() { // from class: X.0God
        };
        if (!(activity instanceof FragmentActivity)) {
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        return Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.live.livehostimpl.SelectMediaDelegate$selectMedia$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<List<MediaModel>> emitter) {
                final AlbumSelectState albumSelectState;
                final String strRelease;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                objectRef.element = (T) new C431110Goc(new ALambdaS890S0100000_6(emitter, (SingleEmitter<List<MediaModel>>) 694));
                if (Intrinsics.areEqual(str, "image")) {
                    albumSelectState = AlbumSelectState.ONLY_MULTI_PHOTO;
                } else if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
                    albumSelectState = AlbumSelectState.ONLY_MULTI_VIDEO;
                } else if (Intrinsics.areEqual(str, "mutex")) {
                    albumSelectState = AlbumSelectState.VIDEO_OR_PHOTOS_MUTEX;
                } else {
                    albumSelectState = AlbumSelectState.DEFAULT;
                }
                double d = i2 / 1024.0d;
                if (d % 1.0d == 0.0d) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("请选择小于");
                    sb.append((int) d);
                    sb.append(" MB的图片 ");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = String.format("请选择小于%.1f MB的图片 ", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(strRelease, "format(...)");
                }
                if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
                    final int i5 = i2;
                    final int i6 = i3;
                    final String str3 = str2;
                    final ArrayList<String> arrayList2 = arrayList;
                    final boolean z2 = z;
                    final int i7 = i;
                    final int i8 = i4;
                    Creation creation = CreationDslKt.creation(new Function1<Creation, Unit>() { // from class: com.ss.android.ugc.aweme.live.livehostimpl.SelectMediaDelegate$selectMedia$1$creation$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Creation creation2) {
                            Creation creation3 = creation2;
                            Intrinsics.checkNotNullParameter(creation3, "$this$creation");
                            final int i9 = i5;
                            final String str4 = strRelease;
                            final int i10 = i6;
                            final String str5 = str3;
                            final ArrayList<String> arrayList3 = arrayList2;
                            final boolean z3 = z2;
                            final AlbumSelectState albumSelectState2 = albumSelectState;
                            creation3.setAlbum(CreationDslKt.album(new Function1<AlbumComposerCompat, Unit>() { // from class: com.ss.android.ugc.aweme.live.livehostimpl.SelectMediaDelegate$selectMedia$1$creation$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(AlbumComposerCompat albumComposerCompat) {
                                    AlbumComposerCompat album = albumComposerCompat;
                                    Intrinsics.checkNotNullParameter(album, "$this$album");
                                    album.setChooseScene(50);
                                    album.setItemIconMode(com.ss.android.ugc.aweme.services.composer.feature.album.AlbumItemIconMode.MODE_ICON_NUMBER);
                                    album.setColumnCount(3);
                                    album.setAlbumMaxImageSize(new AlbumMaxImageSize(i9, str4));
                                    album.setMinDuration(1000L);
                                    album.setMaxDuration(Long.valueOf(i10));
                                    album.setHintText(str5);
                                    album.setPreSelectMediaPaths(arrayList3);
                                    album.setPreSelectReally(Boolean.valueOf(z3));
                                    album.setRequestCode(114514);
                                    album.setOutState(albumSelectState2);
                                    return Unit.INSTANCE;
                                }
                            }));
                            creation3.setBizData(CreationDslKt.bizData(AFLambdaS362S0000000_9.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)));
                            creation3.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS10S0002000_38(i7, i8, 5)));
                            return Unit.INSTANCE;
                        }
                    });
                    FragmentTransaction fragmentTransactionBeginTransaction = ((FragmentActivity) activity).getSupportFragmentManager().beginTransaction();
                    C431110Goc c431110Goc = objectRef.element;
                    Intrinsics.checkNotNull(c431110Goc);
                    fragmentTransactionBeginTransaction.add(c431110Goc, "ProxyFragment");
                    fragmentTransactionBeginTransaction.commitNow();
                    IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
                    C431110Goc c431110Goc2 = objectRef.element;
                    Intrinsics.checkNotNull(c431110Goc2);
                    AlbumComposer album = creation.getAlbum();
                    Intrinsics.checkNotNull(album);
                    iComposerServiceComposerService.startAlbum(c431110Goc2, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
                    return;
                }
                C681840Qi3 c681840Qi3 = new C681840Qi3(50);
                c681840Qi3.LJIILL(0, i);
                c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_NUMBER);
                c681840Qi3.LJ(3);
                c681840Qi3.LJIJI(i2, strRelease);
                c681840Qi3.LJII(1000L, i3);
                c681840Qi3.LJJIIZI(0, i4);
                c681840Qi3.LJIIL(str2);
                c681840Qi3.LJJIIJ(albumSelectState);
                c681840Qi3.LJJI(arrayList, z);
                Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
                FragmentTransaction fragmentTransactionBeginTransaction2 = ((FragmentActivity) activity).getSupportFragmentManager().beginTransaction();
                C431110Goc c431110Goc3 = objectRef.element;
                Intrinsics.checkNotNull(c431110Goc3);
                fragmentTransactionBeginTransaction2.add(c431110Goc3, "ProxyFragment");
                fragmentTransactionBeginTransaction2.commitNow();
                C0JX0 c0jx0AlbumService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService();
                C431110Goc c431110Goc4 = objectRef.element;
                Intrinsics.checkNotNull(c431110Goc4);
                c0jx0AlbumService.startChooseMediaActivityForResult(c431110Goc4, bundleLIZLLL, 114514);
            }
        }).observeOn(Schedulers.io()).map(new AFunctionS476S0100000_44(new ALambdaS928S0100000_44((C431120God) r4, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 6)).doFinally(new AActionS405S0200000_2(objectRef, activity, 2));
    }
}
