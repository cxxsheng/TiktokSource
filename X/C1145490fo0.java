package X;

import O.O;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fo0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145490fo0 extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1145490fo0(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openCoinRewardAd";
    }

    public static void LIZIZ(C1145490fo0 c1145490fo0, String str) {
        CampaignLogger.INSTANCE.i("openCoinRewardAd", O.C("status=", str, " extra=", ""));
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("status", str);
        c793650Uy0.LJFF(MiPushMessage.KEY_EXTRA, "");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("open_coin_reward_ad", c793650Uy0.LIZ, "com.ss.android.ugc.campaign.host.bridge.OpenCoinRewardAd", "com.ss.android.ugc.campaign.host.bridge.OpenCoinRewardAd", "mob", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        LIZIZ(this, "old_start");
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            CampaignLogger.INSTANCE.e("openCoinRewardAd", "network not available.");
            getClass();
            LIZJ(iReturn, 3, 0, "", "");
            LIZIZ(this, "old_network_error");
            return;
        }
        try {
            RewardedAdSdkService.LIZ().loadAndShowRewardedVideoAd(getContext(), params.optString("ad_from"), params.optString("creator_id"), params, new RewardedVideoAdListener() { // from class: X.0fo1
                @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
                public final void onSuccess() {
                    CampaignLogger.INSTANCE.i("openCoinRewardAd", "LoadAndShowRewardedVideoAd#onSuccess");
                    C1145490fo0.LIZIZ(this.LIZ, "old_load_reward_sdk_success");
                }

                @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
                public final void onComplete(int i, int i2, int i3) throws JSONException {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LoadAndShowRewardedVideoAd#onComplete. playTime:");
                    sb.append(i);
                    sb.append(", effectTime:");
                    sb.append(i2);
                    sb.append(", duration:");
                    sb.append(i3);
                    campaignLogger.i("openCoinRewardAd", StringBuilderCache.release(sb));
                    if (i >= i2) {
                        C1145490fo0 c1145490fo0 = this.LIZ;
                        InterfaceC537170KvI interfaceC537170KvI = iReturn;
                        c1145490fo0.getClass();
                        C1145490fo0.LIZJ(interfaceC537170KvI, 0, 0, "", "");
                        C1145490fo0.LIZIZ(this.LIZ, "old_coin_reward_completed");
                        return;
                    }
                    C1145490fo0 c1145490fo02 = this.LIZ;
                    InterfaceC537170KvI interfaceC537170KvI2 = iReturn;
                    c1145490fo02.getClass();
                    C1145490fo0.LIZJ(interfaceC537170KvI2, 2, 0, "", "");
                    C1145490fo0.LIZIZ(this.LIZ, "old_coin_reward_intercepted");
                }

                @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
                public final void onError(int i, String str, JSONObject jSONObject) throws JSONException {
                    String strOptString;
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LoadAndShowRewardedVideoAd#onError. errorCode:");
                    sb.append(i);
                    sb.append(", errorMsg:");
                    sb.append(str);
                    sb.append(", extra:");
                    sb.append(jSONObject);
                    campaignLogger.e("openCoinRewardAd", StringBuilderCache.release(sb));
                    C1145490fo0 c1145490fo0 = this.LIZ;
                    InterfaceC537170KvI interfaceC537170KvI = iReturn;
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString("business_code");
                    } else {
                        strOptString = null;
                    }
                    c1145490fo0.getClass();
                    C1145490fo0.LIZJ(interfaceC537170KvI, 1, i, str, strOptString);
                    C1145490fo0.LIZIZ(this.LIZ, "old_load_reward_sdk_failure");
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.hos.br.ope125", "h", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle: ");
            sb.append(e);
            campaignLogger.e("openCoinRewardAd", StringBuilderCache.release(sb));
            iReturn.onFailed(0, e.getMessage());
            LIZIZ(this, "old_load_reward_sdk_exception");
        }
    }

    public static void LIZJ(InterfaceC537170KvI interfaceC537170KvI, int i, int i2, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        jSONObject.put("sub_code", i2);
        jSONObject.put("error_msg", str);
        jSONObject.put("business_code", str2);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendJsCallback: ");
        sb.append(jSONObject);
        campaignLogger.i("openCoinRewardAd", StringBuilderCache.release(sb));
        interfaceC537170KvI.onSuccess(jSONObject);
    }
}
