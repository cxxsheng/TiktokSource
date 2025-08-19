package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.model.RewardInfo;
import com.ss.android.ugc.aweme.specact.f2.AdRewardResponse;
import com.ss.android.ugc.aweme.specact.f2.GrantAdRewardResponse;
import com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService;
import com.ss.android.ugc.aweme.specact.f2.KproPopupRequestManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.ICoinService;
import com.ss.android.ugc.campaign.host.CoinServiceImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* renamed from: X.1GSA, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GSA extends AbstractC2336521GRj {
    public static boolean d;
    public static boolean e;
    public static boolean f;
    public static Integer g;
    public static RewardInfo h;
    public static int i;
    public static String j = "";
    public static String k = "";

    public final Activity LIZLLL() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity == null) {
                XBridgeMethodHelper xBridgeMethodHelper = XBridgeMethodHelper.INSTANCE;
                Context context = (Context) provideContext(Context.class);
                xBridgeMethodHelper.getClass();
                return XBridgeMethodHelper.LIZ(context);
            }
            return topActivity;
        }
        return currentActivity;
    }

    public static RewardInfo LIZJ(AdRewardResponse adRewardResponse) {
        Integer numLIZ;
        int iIntValue;
        C1GPZ c1gpzLJJLIIIJLJLI = adRewardResponse.LJJLIIIJLJLI();
        String strLIZIZ = null;
        if (c1gpzLJJLIIIJLJLI != null) {
            numLIZ = c1gpzLJJLIIIJLJLI.LIZ();
        } else {
            numLIZ = null;
        }
        if ((numLIZ instanceof Integer) && numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        C1GPZ c1gpzLJJLIIIJLJLI2 = adRewardResponse.LJJLIIIJLJLI();
        if (c1gpzLJJLIIIJLJLI2 != null) {
            strLIZIZ = c1gpzLJJLIIIJLJLI2.LIZIZ();
        }
        String strValueOf = String.valueOf(strLIZIZ);
        String json = GsonProtectorUtils.toJson(new Gson(), adRewardResponse.LJJLIIIJLJLI());
        json.toString();
        return new RewardInfo(iIntValue, strValueOf, json, null, null, null);
    }

    public final void LJI(String str, String str2) {
        String string;
        String extra;
        JsonObject goldFeature;
        JsonElement jsonElement;
        CampaignLogger.INSTANCE.i("OpenCoinRewardAdAgain", O.C("status=", str, " extra=", str2));
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("status", str);
        c793650Uy0.LJFF(MiPushMessage.KEY_EXTRA, str2);
        Intrinsics.checkNotNull(c793650Uy0);
        ICoinService iCoinServiceLJIIIZ = CoinServiceImpl.LJIIIZ();
        if (iCoinServiceLJIIIZ == null || (goldFeature = iCoinServiceLJIIIZ.getGoldFeature()) == null || (jsonElement = goldFeature.get("biz_version")) == null || (string = jsonElement.toString()) == null) {
            string = "";
        }
        String strOptString = null;
        try {
            RewardInfo rewardInfo = h;
            if (rewardInfo != null && (extra = rewardInfo.getExtra()) != null && extra.length() != 0) {
                strOptString = new JSONObject(extra).optString("task_id", "");
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.cam.hos.br.ope24", "aveandtaidp", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (string.length() != 0) {
            c793650Uy0.LIZLLL("biz_version", string);
        }
        if (strOptString != null && strOptString.length() != 0) {
            c793650Uy0.LIZLLL("task_id", strOptString);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("open_coin_reward_ad_again", c793650Uy0.LIZ, "com.ss.android.ugc.campaign.host.bridge.OpenCoinRewardAdAgain", "com.ss.android.ugc.campaign.host.bridge.OpenCoinRewardAdAgain", "mob", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void LJFF(final CompletionBlock completionBlock, final IRewardedAdSdkService iRewardedAdSdkService, final InterfaceC2336531GRk interfaceC2336531GRk) {
        Integer num;
        int iIntValue = 0;
        if (interfaceC2336531GRk.getRewardInfo() != null) {
            Map<String, Object> rewardInfo = interfaceC2336531GRk.getRewardInfo();
            Intrinsics.checkNotNull(rewardInfo);
            if (!rewardInfo.isEmpty()) {
                CampaignLogger.INSTANCE.i("OpenCoinRewardAdAgain", "前端入参rewardInfo不为空");
                LJI("jsb_reward_not_null", "");
                Map<String, Object> rewardInfo2 = interfaceC2336531GRk.getRewardInfo();
                Intrinsics.checkNotNull(rewardInfo2);
                Object obj = rewardInfo2.get("gold_count");
                if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                    iIntValue = num.intValue();
                }
                Map<String, Object> rewardInfo3 = interfaceC2336531GRk.getRewardInfo();
                Intrinsics.checkNotNull(rewardInfo3);
                h = new RewardInfo(iIntValue, String.valueOf(rewardInfo3.get("gold_count_unit")), String.valueOf(interfaceC2336531GRk.getRewardInfo()), null, null, null);
                return;
            }
        }
        CampaignLogger.INSTANCE.i("OpenCoinRewardAdAgain", "前端入参rewardInfo为空");
        LJI("jsb_reward_null", "");
        KproPopupRequestManager.LIZ().requestAdReward(interfaceC2336531GRk.getReqFrom(), false, new InterfaceC1108810eqq() { // from class: X.1GSG
            @Override // X.InterfaceC1108810eqq
            public final void onError(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("请求第一个激励广告失败 error=");
                sb.append(error);
                sb.append('}');
                campaignLogger.i("OpenCoinRewardAdAgain", StringBuilderCache.release(sb));
                this.LIZ.LJI("request_first_reward_failure", error);
                this.LIZ.LJIIJ(completionBlock, iRewardedAdSdkService, interfaceC2336531GRk);
            }

            @Override // X.InterfaceC1108810eqq
            public final void onSuccess(Object response) {
                Intrinsics.checkNotNullParameter(response, "response");
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("请求第一个激励广告成功 response=");
                sb.append(response);
                campaignLogger.i("OpenCoinRewardAdAgain", StringBuilderCache.release(sb));
                this.LIZ.LJI("request_first_reward_success", "");
                this.LIZ.getClass();
                C1GSA.h = C1GSA.LIZJ((AdRewardResponse) response);
                this.LIZ.LJIIJ(completionBlock, iRewardedAdSdkService, interfaceC2336531GRk);
            }
        });
    }

    public final void LJIIJ(final CompletionBlock completionBlock, IRewardedAdSdkService iRewardedAdSdkService, InterfaceC2336531GRk interfaceC2336531GRk) {
        boolean z;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("OpenCoinRewardAdAgain", "尝试显示第一个激励广告");
        if (!d) {
            campaignLogger.i("OpenCoinRewardAdAgain", "激励sdk未加载，不显示广告");
            return;
        }
        if (h == null) {
            z = true;
        } else {
            z = false;
        }
        LJI("try_to_show_ad", String.valueOf(z));
        Activity activityLIZLLL = LIZLLL();
        if (activityLIZLLL == null) {
            getClass();
            LJIIIIZZ(completionBlock, 4, 0, "", 0, 0);
            campaignLogger.i("OpenCoinRewardAdAgain", "activity is null");
            return;
        }
        iRewardedAdSdkService.showPreloadedRewardVideoAd(activityLIZLLL, interfaceC2336531GRk.getAdFrom(), interfaceC2336531GRk.getCreatorId(), h, interfaceC2336531GRk.toJSON(), new InterfaceC21457118rO() { // from class: X.1GSC
            @Override // X.InterfaceC21457118rO
            public final void LIZIZ(int i2, int i3) {
            }

            @Override // X.InterfaceC21457118rO
            public final void onSuccess() {
                CampaignLogger.INSTANCE.i("OpenCoinRewardAdAgain", "第一个激励广告展示成功");
                this.LIZ.LJI("on_show_ad_success", "");
            }

            @Override // X.InterfaceC21457118rO
            public final void onClose() {
                if (!C1GSA.e && C1GSA.i != 0) {
                    CampaignLogger.INSTANCE.i("OpenCoinRewardAdAgain", "已发完奖，回调前端，退出广告");
                    this.LIZ.LJI("on_show_ad_close", "finished");
                    C1GSA c1gsa = this.LIZ;
                    CompletionBlock<InterfaceC2336541GRl> completionBlock2 = completionBlock;
                    int i2 = C1GSA.i;
                    c1gsa.getClass();
                    C1GSA.LJIIIIZZ(completionBlock2, 0, 0, "", 0, i2);
                    return;
                }
                if (!C1GSA.e) {
                    CampaignLogger.INSTANCE.i("OpenCoinRewardAdAgain", "not complete and ad close");
                    this.LIZ.LJI("no_reward_ad_close", "");
                    C1GSA c1gsa2 = this.LIZ;
                    CompletionBlock<InterfaceC2336541GRl> completionBlock3 = completionBlock;
                    c1gsa2.getClass();
                    C1GSA.LJIIIIZZ(completionBlock3, 3, 0, "", 0, 0);
                    return;
                }
                C1GSA.f = true;
                CampaignLogger.INSTANCE.i("OpenCoinRewardAdAgain", "等待发奖结束");
                this.LIZ.LJI("on_show_ad_close", "granting reward");
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "OpenCoinRewardAdAgain$try2ShowAd$1_onClose");
                final C1GSA c1gsa3 = this.LIZ;
                final CompletionBlock<InterfaceC2336541GRl> completionBlock4 = completionBlock;
                transmitHandler.postDelayed(new Runnable() { // from class: X.1GSH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (C1GSA.e) {
                            C1GSA.f = false;
                            CampaignLogger.INSTANCE.i("OpenCoinRewardAdAgain", "发奖超时，回调前端");
                            c1gsa3.LJI("grant_reward_overtime", "");
                            C1GSA c1gsa4 = c1gsa3;
                            CompletionBlock<InterfaceC2336541GRl> completionBlock5 = completionBlock4;
                            c1gsa4.getClass();
                            C1GSA.LJIIIIZZ(completionBlock5, 2, -1, "", 0, 0);
                        }
                    }
                }, 1000L);
            }

            @Override // X.InterfaceC21457118rO
            public final void LIZ(C12CW params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C1GSA.g = null;
                if (Intrinsics.areEqual(params.LIZLLL, "live_not_available")) {
                    C1GSA.g = 1001;
                    this.LIZ.LJI("ad_plugin_not_ready", "");
                    CampaignLogger.INSTANCE.i("OpenCoinRewardAdAgain", "激励广告插件不可用");
                }
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onComplete ");
                sb.append(params);
                sb.append('}');
                campaignLogger2.i("OpenCoinRewardAdAgain", StringBuilderCache.release(sb));
                this.LIZ.LJI("on_show_ad_complete", params.toString());
                int i2 = params.LIZJ;
                C1GSA.i = i2;
                if (i2 == 1) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("第一次看完激励广告，ug发奖，errCode：");
                    sb2.append(C1GSA.g);
                    campaignLogger2.i("OpenCoinRewardAdAgain", StringBuilderCache.release(sb2));
                    this.LIZ.LJ(C1GSA.h, "incentive_ad_from", null, completionBlock, C1GSA.g);
                }
            }

            @Override // X.InterfaceC21457118rO
            public final void onError(int i2, String str, JSONObject jSONObject) {
                int iIntValue;
                Integer num;
                CampaignLogger.INSTANCE.i("OpenCoinRewardAdAgain", "第一个激励广告显示失败");
                C1GSA c1gsa = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("code=");
                sb.append(i2);
                sb.append(" msg=");
                sb.append(str);
                sb.append(" extra=");
                sb.append(jSONObject);
                c1gsa.LJI("on_show_ad_error", StringBuilderCache.release(sb));
                C1GSA c1gsa2 = this.LIZ;
                CompletionBlock<InterfaceC2336541GRl> completionBlock2 = completionBlock;
                Comparable comparableOptString = null;
                if (jSONObject != null) {
                    comparableOptString = jSONObject.optString("business_code");
                }
                if ((comparableOptString instanceof Integer) && (num = (Integer) comparableOptString) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                c1gsa2.getClass();
                C1GSA.LJIIIIZZ(completionBlock2, 1, i2, str, iIntValue, 0);
            }
        }, new C18PI() { // from class: X.1GSB
            @Override // X.C18PI
            public final void LIZIZ(int i2, C18PJ callback, RewardInfo rewardInfo) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.LIZ.LJI("on_post_reward", String.valueOf(false));
                this.LIZ.LJ(rewardInfo, "re_incentive_ad_from", callback, completionBlock, C1GSA.g);
            }

            @Override // X.C18PI
            public final void LIZ(int i2, final C18PH callback, RewardInfo rewardInfo) {
                boolean z2;
                JSONObject jSONObject;
                String str;
                Intrinsics.checkNotNullParameter(callback, "callback");
                C1GSA c1gsa = this.LIZ;
                boolean z3 = false;
                if (rewardInfo == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c1gsa.LJI("on_get_next_reward", String.valueOf(z2));
                if (rewardInfo == null) {
                    callback.onError(-1, "firstRewardInfo == null");
                    return;
                }
                final C1GSA c1gsa2 = this.LIZ;
                c1gsa2.getClass();
                if (rewardInfo.getExtra() == null) {
                    z3 = true;
                }
                c1gsa2.LJI("try_to_get_next_reward", String.valueOf(z3));
                try {
                    String extra = rewardInfo.getExtra();
                    if (extra == null) {
                        extra = "{}";
                    }
                    jSONObject = new JSONObject(extra);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.cam.hos.br.ope24", "renexrewi", "java/lang/Exception", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                }
                if (i2 == 0) {
                    str = "incentive_ad_from";
                } else {
                    str = "re_incentive_ad_from";
                }
                String strOptString = jSONObject.optString(str);
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("请求再得广告 times=");
                sb.append(i2);
                sb.append(" reqFrom=");
                sb.append(strOptString);
                campaignLogger2.i("OpenCoinRewardAdAgain", StringBuilderCache.release(sb));
                IKproPopupRequestService iKproPopupRequestServiceLIZ = KproPopupRequestManager.LIZ();
                Intrinsics.checkNotNull(strOptString);
                iKproPopupRequestServiceLIZ.requestAdReward(strOptString, true, new InterfaceC1108810eqq() { // from class: X.1GSF
                    @Override // X.InterfaceC1108810eqq
                    public final void onError(String error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        CampaignLogger.INSTANCE.i("OpenCoinRewardAdAgain", "获取下个再得广告失败");
                        c1gsa2.LJI("get_next_reward_failure", "");
                        callback.onError(1, error);
                    }

                    @Override // X.InterfaceC1108810eqq
                    public final void onSuccess(Object response) {
                        AdRewardResponse adRewardResponse;
                        C1GPZ c1gpzLJJLIIIJLJLI;
                        Intrinsics.checkNotNullParameter(response, "response");
                        CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("获取下个再得广告成功 ");
                        sb2.append(response);
                        campaignLogger3.i("OpenCoinRewardAdAgain", StringBuilderCache.release(sb2));
                        c1gsa2.LJI("get_next_reward_success", "");
                        if ((response instanceof AdRewardResponse) && (adRewardResponse = (AdRewardResponse) response) != null && (c1gpzLJJLIIIJLJLI = adRewardResponse.LJJLIIIJLJLI()) != null && Intrinsics.areEqual(c1gpzLJJLIIIJLJLI.LIZJ(), Boolean.TRUE)) {
                            C18PQ c18pq = callback;
                            c1gsa2.getClass();
                            c18pq.onSuccess(C1GSA.LIZJ((AdRewardResponse) response));
                        } else {
                            C18PQ c18pq2 = callback;
                            String json = GsonProtectorUtils.toJson(new Gson(), response);
                            json.toString();
                            c18pq2.onError(1, json);
                        }
                    }
                });
            }
        }, false, false);
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        final InterfaceC2336531GRk params = (InterfaceC2336531GRk) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        e = false;
        f = false;
        d = false;
        h = null;
        k = "";
        j = "";
        i = 0;
        g = null;
        LJI("start", "");
        Activity activityLIZLLL = LIZLLL();
        if (!NetworkUtils.isNetworkAvailable(activityLIZLLL)) {
            CampaignLogger.INSTANCE.e("OpenCoinRewardAdAgain", "network not available.");
            LJI("network_error", "");
            if (activityLIZLLL != null) {
                DmtToast.makeNeutralToast(activityLIZLLL, "网络错误，请稍后再试").show();
            }
            getClass();
            LJIIIIZZ(callback, 2, 0, "", 0, 0);
            return;
        }
        final IRewardedAdSdkService iRewardedAdSdkServiceLIZ = RewardedAdSdkService.LIZ();
        try {
            j = params.getReqFrom();
            k = params.getToken();
            Intrinsics.checkNotNull(iRewardedAdSdkServiceLIZ);
            LJFF(callback, iRewardedAdSdkServiceLIZ, params);
            if (activityLIZLLL == null) {
                getClass();
                LJIIIIZZ(callback, 4, 0, "", 0, 0);
                CampaignLogger.INSTANCE.i("OpenCoinRewardAdAgain", "activity is null");
                return;
            }
            iRewardedAdSdkServiceLIZ.preloadRewardVideoAd(activityLIZLLL, params.getAdFrom(), params.getCreatorId(), h, params.toJSON(), new InterfaceC21456618rJ() { // from class: X.1GSD
                @Override // X.InterfaceC21456618rJ
                public final void onSuccess() {
                    CampaignLogger.INSTANCE.i("OpenCoinRewardAdAgain", "加载激励sdk成功");
                    this.LIZ.LJI("load_reward_sdk_success", "");
                    C1GSA.d = true;
                    C1GSA c1gsa = this.LIZ;
                    IRewardedAdSdkService iRewardedAdSdkService = iRewardedAdSdkServiceLIZ;
                    Intrinsics.checkNotNull(iRewardedAdSdkService);
                    c1gsa.LJIIJ(callback, iRewardedAdSdkService, params);
                }

                @Override // X.InterfaceC21456618rJ
                public final void onError(int i2, String str, JSONObject jSONObject) {
                    int iIntValue;
                    Integer num;
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("加载激励sdk失败 code=");
                    sb.append(i2);
                    sb.append(" msg=");
                    sb.append(str);
                    sb.append(" extra=");
                    sb.append(jSONObject);
                    campaignLogger.i("OpenCoinRewardAdAgain", StringBuilderCache.release(sb));
                    C1GSA c1gsa = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("code=");
                    sb2.append(i2);
                    sb2.append(" msg=");
                    sb2.append(str);
                    sb2.append(" extra=");
                    sb2.append(jSONObject);
                    c1gsa.LJI("load_reward_sdk_failure", StringBuilderCache.release(sb2));
                    C1GSA c1gsa2 = this.LIZ;
                    CompletionBlock<InterfaceC2336541GRl> completionBlock = callback;
                    Comparable comparableOptString = null;
                    if (jSONObject != null) {
                        comparableOptString = jSONObject.optString("business_code");
                    }
                    if ((comparableOptString instanceof Integer) && (num = (Integer) comparableOptString) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    c1gsa2.getClass();
                    C1GSA.LJIIIIZZ(completionBlock, 1, i2, str, iIntValue, 0);
                }
            }, false);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.cam.hos.br.ope24", "h", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle: ");
            sb.append(e2);
            campaignLogger.e("OpenCoinRewardAdAgain", StringBuilderCache.release(sb));
            LJI("load_reward_sdk_exception", e2.toString());
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, e2.toString(), null, 4, null);
        }
    }

    public final void LJ(final RewardInfo rewardInfo, String str, final C18PJ c18pj, final CompletionBlock completionBlock, Integer num) {
        JSONObject jSONObject;
        String strOptString;
        String strOptString2;
        boolean z = true;
        e = true;
        if (rewardInfo == null) {
            LJI("try_to_grant_reward_with_null_reward", "");
            strOptString = j;
            strOptString2 = k;
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("使用前端入参发奖 reqFrom=");
            sb.append(strOptString);
            sb.append(" token=");
            sb.append(strOptString2);
            campaignLogger.i("OpenCoinRewardAdAgain", StringBuilderCache.release(sb));
        } else {
            if (rewardInfo.getExtra() != null) {
                z = false;
            }
            LJI("try_to_grant_reward_with_reward", String.valueOf(z));
            try {
                String extra = rewardInfo.getExtra();
                if (extra == null) {
                    extra = "{}";
                }
                jSONObject = new JSONObject(extra);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.cam.hos.br.ope24", "gra9rew", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            strOptString = jSONObject.optString(str);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            strOptString2 = jSONObject.optString("token");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        }
        KproPopupRequestManager.LIZ().grantAdReward(strOptString, strOptString2, num, new InterfaceC1108810eqq() { // from class: X.1GSE
            @Override // X.InterfaceC1108810eqq
            public final void onError(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("发奖 onError =");
                sb2.append(error);
                campaignLogger2.i("OpenCoinRewardAdAgain", StringBuilderCache.release(sb2));
                this.LJI("grant_reward_error", error);
                C18PQ c18pq = c18pj;
                if (c18pq != null) {
                    c18pq.onError(2, error);
                }
                C1GSA.e = false;
                if (C1GSA.f) {
                    C1GSA.f = false;
                    campaignLogger2.i("OpenCoinRewardAdAgain", "发奖失败，回调前端");
                    C1GSA c1gsa = this;
                    CompletionBlock<InterfaceC2336541GRl> completionBlock2 = completionBlock;
                    c1gsa.getClass();
                    C1GSA.LJIIIIZZ(completionBlock2, 1, 0, "", 0, 0);
                    return;
                }
                Activity activityLIZLLL = this.LIZLLL();
                if (activityLIZLLL == null) {
                    return;
                }
                DmtToast.makeNeutralToast(activityLIZLLL, "网络错误，请稍后再试").show();
            }

            @Override // X.InterfaceC1108810eqq
            public final void onSuccess(Object response) {
                String strLIZIZ;
                String strLIZIZ2;
                C19899912mo c19899912moLIZ;
                C19899912mo c19899912moLIZ2;
                Intrinsics.checkNotNullParameter(response, "response");
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("发奖 onSuccess response=");
                sb2.append(response);
                campaignLogger2.i("OpenCoinRewardAdAgain", StringBuilderCache.release(sb2));
                GrantAdRewardResponse grantAdRewardResponse = (GrantAdRewardResponse) response;
                C1GSA c1gsa = this;
                C19909412oL c19909412oLLJJLIIIJLJLI = grantAdRewardResponse.LJJLIIIJLJLI();
                String strLIZ = null;
                if (c19909412oLLJJLIIIJLJLI != null) {
                    strLIZIZ = c19909412oLLJJLIIIJLJLI.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                if (!TextUtils.isEmpty(strLIZIZ)) {
                    c1gsa.LJI("grant_reward_failure", "");
                    Activity activityLIZLLL = c1gsa.LIZLLL();
                    if (activityLIZLLL != null) {
                        C19909412oL c19909412oLLJJLIIIJLJLI2 = grantAdRewardResponse.LJJLIIIJLJLI();
                        if (c19909412oLLJJLIIIJLJLI2 != null) {
                            strLIZ = c19909412oLLJJLIIIJLJLI2.LIZIZ();
                        }
                        DmtToast.makeNeutralToast(activityLIZLLL, strLIZ).show();
                    }
                } else {
                    c1gsa.LJI("grant_reward_success", "");
                    Activity activityLIZLLL2 = c1gsa.LIZLLL();
                    if (activityLIZLLL2 != null) {
                        C1106260emj c1106260emj = new C1106260emj();
                        StringBuilder sb3 = StringBuilderCache.get();
                        C19909412oL c19909412oLLJJLIIIJLJLI3 = grantAdRewardResponse.LJJLIIIJLJLI();
                        if (c19909412oLLJJLIIIJLJLI3 != null && (c19899912moLIZ2 = c19909412oLLJJLIIIJLJLI3.LIZ()) != null) {
                            strLIZIZ2 = c19899912moLIZ2.LIZIZ();
                        } else {
                            strLIZIZ2 = null;
                        }
                        sb3.append(strLIZIZ2);
                        C19909412oL c19909412oLLJJLIIIJLJLI4 = grantAdRewardResponse.LJJLIIIJLJLI();
                        if (c19909412oLLJJLIIIJLJLI4 != null && (c19899912moLIZ = c19909412oLLJJLIIIJLJLI4.LIZ()) != null) {
                            strLIZ = c19899912moLIZ.LIZ();
                        }
                        sb3.append(strLIZ);
                        c1106260emj.LIZ = StringBuilderCache.release(sb3);
                        c1106260emj.LIZ(activityLIZLLL2);
                    }
                }
                C18PQ c18pq = c18pj;
                if (c18pq != null) {
                    RewardInfo rewardInfo2 = rewardInfo;
                    if (rewardInfo2 == null) {
                        rewardInfo2 = new RewardInfo(0, null, null, null, null, null);
                    }
                    c18pq.onSuccess(rewardInfo2);
                }
                C1GSA.e = false;
                if (C1GSA.f) {
                    C1GSA.f = false;
                    campaignLogger2.i("OpenCoinRewardAdAgain", "发奖成功，回调前端");
                    C1GSA c1gsa2 = this;
                    CompletionBlock<InterfaceC2336541GRl> completionBlock2 = completionBlock;
                    int i2 = C1GSA.i;
                    c1gsa2.getClass();
                    C1GSA.LJIIIIZZ(completionBlock2, 0, 0, "", 0, i2);
                }
            }
        });
    }

    public static void LJIIIIZZ(CompletionBlock completionBlock, int i2, int i3, String str, int i4, int i5) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("回调前端 code=");
        sb.append(i2);
        sb.append(" subCode=");
        sb.append(i3);
        sb.append(" error=");
        sb.append(str);
        sb.append(" businessCode=");
        sb.append(i4);
        sb.append(" adAgainFinishedTimes=");
        sb.append(i5);
        campaignLogger.i("OpenCoinRewardAdAgain", StringBuilderCache.release(sb));
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC2336541GRl.class));
        InterfaceC2336541GRl interfaceC2336541GRl = (InterfaceC2336541GRl) xBaseModelCreateXModel;
        interfaceC2336541GRl.setCode(Integer.valueOf(i2));
        interfaceC2336541GRl.setSubCode(Integer.valueOf(i3));
        interfaceC2336541GRl.setErrorMsg(str);
        interfaceC2336541GRl.setBusinessCode(Integer.valueOf(i4));
        interfaceC2336541GRl.setAdAgainFinishedTimes(Integer.valueOf(i5));
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }
}
