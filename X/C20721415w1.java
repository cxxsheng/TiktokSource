package X;

import O.O;
import Y.AConsumerS110S0100000_23;
import Y.AConsumerS184S0000000_22;
import Y.AConsumerS91S0100000_3;
import Y.ADListenerS722S0100000_42;
import Y.AObjectS133S0000000_42;
import Y.AObjectS143S0000000_53;
import Y.ARunnableS147S0000000_10;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.commerce.DouPlusEntry;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.ad.feed.doushop.DouShopServiceImpl;
import com.ss.android.ugc.aweme.ad.feed.doushop.IDouShopService;
import com.ss.android.ugc.aweme.ad.feed.doushop.ILocalPromoteService;
import com.ss.android.ugc.aweme.ad.feed.localpromote.LocalPromoteImpl;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.RouterType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.global.config.settings.pojo.AdLandingPageConfig;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.hostbusiness.ILiveDouPlusApi;
import com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusDialog;
import com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusEcpService;
import com.ss.android.ugc.aweme.live.hostbusiness.LiveLocalAdsDialog;
import com.ss.android.ugc.aweme.live.model.DouPlusRenQiBaoUpdateSwitchResponse;
import com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdHostService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.share.LiveShareService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15w1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20721415w1 implements ILiveDouPlusService {
    public ILiveDouPlusApi a;

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final Disposable showVSDouPlusDialog(Context context, Map<String, String> map, Map<String, String> map2, InterfaceC20721915w6 interfaceC20721915w6) {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final String getDouPlusLiveEntryPath() {
        return C3178014z.LIZ();
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final void onLivePagePause() {
        C21400218iD.LIZ().reset();
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final boolean hasLiveAdDialogShowing() {
        ILiveAdOuterService iLiveAdOuterServiceLJIIL = LiveAdOuterService.LJIIL();
        if (iLiveAdOuterServiceLJIIL != null) {
            return iLiveAdOuterServiceLJIIL.hasLiveAdDialogShowing();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final void notifyAdxCoinTaskCompleted() {
        ILiveAdOuterService iLiveAdOuterServiceLJIIL = LiveAdOuterService.LJIIL();
        if (iLiveAdOuterServiceLJIIL != null) {
            iLiveAdOuterServiceLJIIL.LIZLLL();
        }
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final void onLiveEnd() {
        EventBusWrapper.post(new C19862012gh("live_end"));
    }

    public final void LIZJ() {
        if (this.a == null) {
            this.a = (ILiveDouPlusApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(ILiveDouPlusApi.class);
        }
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final int getDouPlusPreviewLogoResId() {
        if (LiveAdSupportService.LJIJ().LJIIJJI()) {
            return R.drawable.__res_0x7f084382;
        }
        return R.drawable.__res_0x7f084381;
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final InterfaceC1801606up getEcpService() {
        if (shouldBlockEcpLiveEntry()) {
            return null;
        }
        return LiveDouPlusEcpService.LIZ.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final String getLocalPromotionIdentity() {
        User curUser;
        if (AccountProxyService.userService().isLogin() && (curUser = AccountProxyService.userService().getCurUser()) != null && curUser.localAdsUserTag) {
            return ProfileManager.VERSION;
        }
        return "2";
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final boolean isLiveDouShopClickItemCheckEnabled() {
        IDouShopService iDouShopServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDouShopService.class, false);
        if (serviceFromMap != null) {
            iDouShopServiceLIZIZ = (IDouShopService) serviceFromMap;
        } else {
            iDouShopServiceLIZIZ = DouShopServiceImpl.LIZIZ();
        }
        if (iDouShopServiceLIZIZ == null) {
            return false;
        }
        return iDouShopServiceLIZIZ.LIZ();
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final boolean shouldBlockEcpLiveEntry() {
        return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS143S0000000_53(2))).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final boolean shouldShowLocalPromotion() {
        return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS133S0000000_42(4))).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final boolean isNeedDouPlusEntry() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(CommonAdDataBaseUtils.LJLJJI(null));
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final JSONObject getClientDouPlusPopupSettings() throws JSONException {
        int intValue;
        int intValue2;
        if (!CommonAdDataBaseUtils.LJLJJI(null)) {
            intValue = -1;
            intValue2 = -1;
        } else {
            try {
                intValue = SettingsManager.getInstance().getIntValue("douplus_live_bubble_delay_mins", 5);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.hos2.dou57", "gdouplu1livbubdel1min6", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                intValue = 5;
            }
            intValue2 = SettingsManager.getInstance().getIntValue("douplus_live_bubble_coupon_delay_mins", 5);
        }
        int intValue3 = SettingsManager.getInstance().getIntValue("douplus_live_bubble_coupon_interval_days", 14);
        String str = "试试DOU+提升直播人气";
        try {
            String stringValue = SettingsManager.getInstance().getStringValue("douplus_live_bubble_text", "试试DOU+提升直播人气");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            str = stringValue;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.hos2.dou54", "gdouplu1livbubte", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("douplus_live_bubble_delay_mins", Integer.valueOf(intValue));
            jSONObject.putOpt("douplus_live_bubble_text", str);
            jSONObject.putOpt("douplus_live_bubble_coupon_delay_mins", Integer.valueOf(intValue2));
            jSONObject.putOpt("douplus_live_bubble_coupon_interval_days", Integer.valueOf(intValue3));
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.liv64", "gclidouplu1popset1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final C1484910odS getEnterRoomClickTrackUrlList(long j) {
        ILiveAdOuterService iLiveAdOuterServiceLJIIL = LiveAdOuterService.LJIIL();
        if (iLiveAdOuterServiceLJIIL != null) {
            return iLiveAdOuterServiceLJIIL.getEnterRoomClickTrackUrlList(j);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final void fetchDouLiveCouponToast(InterfaceC1698806eF<String> interfaceC1698806eF) {
        LIZJ();
        this.a.douPlusCouponToast().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23(interfaceC1698806eF, 65), new AConsumerS184S0000000_22(11));
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final boolean getRenQiBaoSwitch(String str) throws ExecutionException, InterruptedException {
        LIZJ();
        boolean zLJJLIIIJLJLI = false;
        try {
            DouPlusRenQiBaoUpdateSwitchResponse douPlusRenQiBaoUpdateSwitchResponse = this.a.douPlusRenQiBaoUpdateSwitch(str).get();
            if (douPlusRenQiBaoUpdateSwitchResponse != null) {
                zLJJLIIIJLJLI = douPlusRenQiBaoUpdateSwitchResponse.LJJLIIIJLJLI();
                return zLJJLIIIJLJLI;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.liv64", "gren2qibaosw", "java/lang/Exception", ProfileManager.VERSION);
        }
        return zLJJLIIIJLJLI;
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final void showLocalPromotion(View view) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        textView.setText(R.string.__res_0x7f11543a);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(LiveShareService.createILiveShareServicebyMonsterPlugin(false).getPromotionDrawable(view.getContext()));
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final void showOrders(Context context, String str) {
        LiveHostOuterService.LJ().LJJJJL(context, str);
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final void tryAddBackThirdAppBtn(View view, Bundle bundle) {
        C21400218iD.LIZ().LIZIZ(view, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final void showDialogContent(Dialog dialog, boolean z) {
        if ((dialog instanceof LiveDouPlusDialog) && dialog.isShowing()) {
            ((LiveDouPlusDialog) dialog).showDialogContent(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final void adLiveOpenSuccess(String str, long j) {
        HashMap map = new HashMap(2);
        map.put("custom_page_open_duration", Long.valueOf(j));
        C1565020qif.LIZIZ(str, RouterType.LIVE, map);
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final int getDouPlusLogoResId(boolean z, boolean z2) {
        if (LiveAdSupportService.LJIJ().LJIIJJI()) {
            return R.drawable.__res_0x7f084325;
        }
        if (z && z2) {
            return R.drawable.__res_0x7f086949;
        }
        return R.drawable.__res_0x7f084324;
    }

    public static String LIZIZ(Room room, String str) {
        String adLandingPageLocalPromotionPrefix;
        String strValueOf;
        if (((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).enableBoe()) {
            adLandingPageLocalPromotionPrefix = "https://local-ads.bytedance.net";
        } else {
            adLandingPageLocalPromotionPrefix = "https://localads.chengzijianzhan.cn";
        }
        try {
            AdLandingPageConfig adLandingPageConfig = C01Z8.LIZIZ.LIZ.getAdLandingPageConfig();
            if (adLandingPageConfig != null && !TextUtils.isEmpty(adLandingPageConfig.getAdLandingPageLocalPromotionPrefix())) {
                adLandingPageLocalPromotionPrefix = adLandingPageConfig.getAdLandingPageLocalPromotionPrefix();
            }
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.liv64", "buildOldLocalPromoteUrl", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        new StringBuilder();
        Uri.Builder builderBuildUpon = Uri.parse(O.C(adLandingPageLocalPromotionPrefix, "/lamp/aweme/midway")).buildUpon();
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("type", "live").appendQueryParameter("disable_bounces", ProfileManager.VERSION).appendQueryParameter("should_full_screen", ProfileManager.VERSION).appendQueryParameter("hide_nav_bar", ProfileManager.VERSION).appendQueryParameter("is_entry", ProfileManager.VERSION);
        String secUid = "";
        if (room == null) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(room.getId());
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("roomid", strValueOf);
        if (room != null && room.author() != null) {
            secUid = room.author().getSecUid();
        }
        builderAppendQueryParameter2.appendQueryParameter("createuserid", secUid).appendQueryParameter("userid", str).appendQueryParameter("from", "live").appendQueryParameter("utm_source", "benditui-origin-entrance").appendQueryParameter("utm_medium", "douyin").appendQueryParameter("utm_campaign", "benditui-live-more");
        return builderBuildUpon.toString();
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final void douPlusMonitor(String str, int i, JSONObject jSONObject) {
        TerminalMonitor.monitorStatusRate(str, i, jSONObject);
    }

    public static LiveDouPlusDialog LJ(Context context, String str, final InterfaceC20721915w6 interfaceC20721915w6) {
        LiveDouPlusDialog liveDouPlusDialog = new LiveDouPlusDialog(context, str);
        liveDouPlusDialog.setFixWebView(true);
        liveDouPlusDialog.setIsOriginDialog(true);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(liveDouPlusDialog, new ADListenerS722S0100000_42(interfaceC20721915w6, 12));
        liveDouPlusDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.15w5
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                InterfaceC20721915w6 interfaceC20721915w62 = interfaceC20721915w6;
                if (interfaceC20721915w62 != null) {
                    interfaceC20721915w62.LIZ();
                }
            }
        });
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDouPlusDialog);
            return liveDouPlusDialog;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.liv64", "showLivePlusDialog", "java/lang/Exception", ProfileManager.VERSION);
            if (!Logger.debug()) {
                ExceptionMonitor.ensureNotReachHere("DouPlus showDouPlusDialog failed");
                return liveDouPlusDialog;
            }
            Logger.throwException(e);
            return liveDouPlusDialog;
        }
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final void sendThirdTrack(String str, C1484910odS c1484910odS, Long l, String str2) {
        C1570310qrC.LIZIZ.track(str, c1484910odS.LIZIZ(), l, str2);
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final void showDouPlusLiveEntry(final String str, final long j, final String str2, final InterfaceC1698806eF<DouPlusEntry> interfaceC1698806eF) {
        AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0i51
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                final String str3 = str;
                final long j2 = j;
                final String str4 = str2;
                final InterfaceC1698806eF interfaceC1698806eF2 = interfaceC1698806eF;
                CallScope callScope = (CallScope) obj;
                callScope.on(4, new ARunnableS147S0000000_10(11));
                callScope.on(6, new ARunnableS147S0000000_10(11));
                return callScope.onDefault(new Runnable() { // from class: X.0cNf
                    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        IAccountUserService iAccountUserServiceUserService;
                        String str5 = str3;
                        long j3 = j2;
                        String str6 = str4;
                        InterfaceC1698806eF showCallback = interfaceC1698806eF2;
                        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
                        CallScope callScope2 = new CallScope();
                        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
                        if (iAccountServiceLIZLLL != null) {
                            iAccountUserServiceUserService = iAccountServiceLIZLLL.userService();
                        } else {
                            iAccountUserServiceUserService = null;
                        }
                        Uri.Builder builderBuildUpon = Uri.parse(C3178014z.LIZ()).buildUpon();
                        builderBuildUpon.appendQueryParameter("sec_anchor_id", str5).appendQueryParameter("room_id", String.valueOf(j3)).appendQueryParameter("entrance_type", str6);
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope2.getHasMatched()) {
                            CallResult callResult = callScope2.getCallResult();
                            if (iAccountUserServiceUserService != null && iAccountUserServiceUserService.isLogin() && iAccountUserServiceUserService.getCurUser().isWithDouplusEntry()) {
                                showCallback.onChanged(new DouPlusEntry(true, builderBuildUpon.toString()));
                            }
                            callResult.value = Unit.INSTANCE;
                        }
                        callScope2.getCallResult();
                    }
                });
            }
        });
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final void getDouLiveIndicatorStatus(String str, long j, boolean z, InterfaceC1698806eF<C1698606eD> interfaceC1698806eF) {
        LIZJ();
        this.a.douPlusLiveIndicator(str, j, z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(interfaceC1698806eF, 639), new AConsumerS91S0100000_3(interfaceC1698806eF, 640));
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final void logEvent(boolean z, String str, String str2, Map<String, String> map) {
        if (z) {
            if (map != null) {
                map.put("is_ad_event", ProfileManager.VERSION);
            }
            FeedRawAdLogServiceImpl.LJLLI().onV1AdEvent(AppContextManager.INSTANCE.getApplicationContext(), str, str2, new JSONObject(map), "0", 0L);
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map, "com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusService", "com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusService", "logEvent", "(ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
        }
        RewardedAdHostService.LJII().LIZJ();
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final Dialog showLocalAdsDialog(Context context, final Map<String, String> map, String str, final InterfaceC20721915w6 interfaceC20721915w6) {
        LiveLocalAdsDialog liveLocalAdsDialog = new LiveLocalAdsDialog(context, str);
        liveLocalAdsDialog.setFixWebView(true);
        liveLocalAdsDialog.setIsOriginDialog(true);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        liveLocalAdsDialog.setPageStateCallback(new InterfaceC20308814Rv() { // from class: X.0n9Y
            @Override // X.InterfaceC20308814Rv
            public final void LIZ() {
                Map map2 = map;
                long j = jCurrentTimeMillis;
                if (map2 != null) {
                    HashMap map3 = new HashMap();
                    Object obj = map2.get("is_live");
                    Object obj2 = map2.get(Scene.SCENE_SERVICE);
                    Object obj3 = map2.get("live_type");
                    if (obj == null) {
                        obj = "0";
                    }
                    map3.put("is_live", obj);
                    if (obj2 == null) {
                        obj2 = "dou_plus";
                    }
                    map3.put(Scene.SCENE_SERVICE, obj2);
                    if (obj3 == null) {
                        obj3 = "video_live";
                    }
                    map3.put("live_type", obj3);
                    map3.put("duration", String.valueOf(System.currentTimeMillis() - j));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_performance_anchor_bhv_monitor", map3, "com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusService", "com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusService", "lambda$showLocalAdsDialog$1", "(Ljava/util/Map;J)V", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(liveLocalAdsDialog, new ADListenerS722S0100000_42(interfaceC20721915w6, 11));
        liveLocalAdsDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.15w4
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                InterfaceC20721915w6 interfaceC20721915w62 = interfaceC20721915w6;
                if (interfaceC20721915w62 != null) {
                    interfaceC20721915w62.LIZ();
                }
            }
        });
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveLocalAdsDialog);
            return liveLocalAdsDialog;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.liv64", "slocadsdi", "java/lang/Exception", ProfileManager.VERSION);
            if (!Logger.debug()) {
                ExceptionMonitor.ensureNotReachHere("DouPlus showDouPlusDialog failed");
                return liveLocalAdsDialog;
            }
            Logger.throwException(e);
            return liveLocalAdsDialog;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.app.Dialog showDouPlusDialog(android.content.Context r8, final java.util.Map<java.lang.String, java.lang.String> r9, java.lang.String r10, final X.InterfaceC20721915w6 r11) {
        /*
            r7 = this;
            java.lang.String r0 = X.C119E.LIZ
            java.lang.String r5 = "1"
            r3 = 1
            if (r9 == 0) goto L53
            java.lang.String r1 = "dou_plus_use_new_host"
            java.lang.Object r0 = r9.get(r1)
            if (r0 == 0) goto L53
            java.lang.Object r0 = r9.get(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.equals(r0, r5)
            if (r0 == 0) goto L53
            java.lang.String r6 = ""
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Throwable -> L32
            java.lang.String r0 = "douplus_live_entry_host"
            java.lang.String r1 = r1.getStringValue(r0, r6)     // Catch: java.lang.Throwable -> L32
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L32
            if (r0 != 0) goto L2e
            r1 = r6
        L2e:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L32
            goto L43
        L32:
            r4 = move-exception
            java.lang.String r2 = "gva"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "c.s.a.u.aw.l.hos2.dou34"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r0, r2, r1, r5)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L43:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r0 != 0) goto L4a
            r6 = r1
        L4a:
            java.lang.String r6 = (java.lang.String) r6
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L53
            goto L55
        L53:
            java.lang.String r6 = "https://aweme.snssdk.com"
        L55:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r6)
            r2.append(r10)
            java.lang.String r0 = "&click_icon_time="
            r2.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusDialog r4 = new com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusDialog
            r4.<init>(r8, r0)
            r4.setFixWebView(r3)
            r4.setIsOriginDialog(r3)
            long r1 = java.lang.System.currentTimeMillis()
            X.0n9Z r0 = new X.0n9Z
            r0.<init>()
            r4.setPageStateCallback(r0)
            Y.ADListenerS722S0100000_42 r1 = new Y.ADListenerS722S0100000_42
            r0 = 10
            r1.<init>(r11, r0)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(r4, r1)
            X.15w3 r0 = new X.15w3
            r0.<init>()
            r4.setOnShowListener(r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r4)     // Catch: java.lang.Exception -> L9c
            goto Lb6
        L9c:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "c.s.a.u.aw.l.hos2.liv64"
            java.lang.String r0 = "sdouplu1di"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
            boolean r0 = com.bytedance.common.utility.Logger.debug()
            if (r0 != 0) goto Lb2
            java.lang.String r0 = "DouPlus showDouPlusDialog failed"
            com.bytedance.article.common.monitor.stack.ExceptionMonitor.ensureNotReachHere(r0)
            return r4
        Lb2:
            com.bytedance.common.utility.Logger.throwException(r3)
            return r4
        Lb6:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20721415w1.showDouPlusDialog(android.content.Context, java.util.Map, java.lang.String, X.15w6):android.app.Dialog");
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
    public final Dialog onLocalPromotionClick(final View view, String str, boolean z, final InterfaceC20721915w6 interfaceC20721915w6) {
        String secUid;
        Object idString;
        String str2;
        ILocalPromoteService iLocalPromoteServiceLIZJ;
        if (!TextUtils.equals(((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2)).getText(), view.getResources().getString(R.string.__res_0x7f11543a))) {
            return null;
        }
        ILiveAdOuterService iLiveAdOuterServiceLJIIL = LiveAdOuterService.LJIIL();
        User curUser = AccountProxyService.userService().getCurUser();
        String secUid2 = "";
        if (curUser == null) {
            secUid = "";
        } else {
            secUid = curUser.getSecUid();
        }
        final Room roomLJII = iLiveAdOuterServiceLJIIL.LJII();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("local_ads_referer", str);
        eventMapBuilderNewBuilder.appendParam("local_ads_exposure_position", 1);
        eventMapBuilderNewBuilder.appendParam("local_ads_entrance_level", 2);
        eventMapBuilderNewBuilder.appendParam("local_ads_entrance_type", 1);
        eventMapBuilderNewBuilder.appendParam("local_ads_order_type", 1);
        eventMapBuilderNewBuilder.appendParam("local_ads_anchor_type", 4);
        eventMapBuilderNewBuilder.appendParam("local_identity", getLocalPromotionIdentity());
        StringBuilder sb = StringBuilderCache.get();
        long id = 0;
        if (roomLJII != null && roomLJII.author() != null) {
            idString = roomLJII.author().getIdString();
        } else {
            idString = 0L;
        }
        sb.append(idString);
        sb.append("_");
        if (roomLJII != null) {
            id = roomLJII.getId();
        }
        sb.append(id);
        eventMapBuilderNewBuilder.appendParam("basic_information", StringBuilderCache.release(sb));
        eventMapBuilderNewBuilder.appendParam("entrance_type", "benditui-live-more");
        if (z) {
            str2 = "true";
        } else {
            str2 = "false";
        }
        eventMapBuilderNewBuilder.appendParam("is_own", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("local_ads_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusService", "com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusService", "onLocalPromotionClick", "(Landroid/view/View;Ljava/lang/String;ZLcom/bytedance/android/livesdkapi/business/OnLiveDouPlusDialogListener;)Landroid/app/Dialog;", "0");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILocalPromoteService.class, false);
        if (serviceFromMap != null) {
            iLocalPromoteServiceLIZJ = (ILocalPromoteService) serviceFromMap;
        } else {
            iLocalPromoteServiceLIZJ = LocalPromoteImpl.LIZJ();
        }
        if (iLocalPromoteServiceLIZJ != null && iLocalPromoteServiceLIZJ.LIZ()) {
            if (roomLJII != null && roomLJII.author() != null) {
                secUid2 = roomLJII.author().getSecUid();
            }
            final String str3 = secUid;
            iLocalPromoteServiceLIZJ.LIZIZ(secUid2, "live", "", roomLJII.getIdStr(), new Function1() { // from class: X.15w2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    C20721415w1 c20721415w1 = this.a;
                    View view2 = view;
                    String str4 = str3;
                    Room room = roomLJII;
                    InterfaceC20721915w6 interfaceC20721915w62 = interfaceC20721915w6;
                    String str5 = (String) obj;
                    c20721415w1.getClass();
                    if (str5.isEmpty()) {
                        return C20721415w1.LJ(view2.getContext(), C20721415w1.LIZIZ(room, str4), interfaceC20721915w62);
                    }
                    return C20721415w1.LJ(view2.getContext(), str5, interfaceC20721915w62);
                }
            });
            return null;
        }
        return LJ(view.getContext(), LIZIZ(roomLJII, secUid), interfaceC20721915w6);
    }
}
