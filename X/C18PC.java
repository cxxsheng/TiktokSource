package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.ss.android.ugc.aweme.pangolin.listener.PangolinRewardVideoAdRewardAgainListener;
import com.ss.android.ugc.aweme.pangolin.listener.PangolinRewardVideoAdShowListener;
import com.ss.android.ugc.aweme.rewarded_ad.model.RewardInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.18PC, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18PC extends C18PE implements TTRewardVideoAd.RewardAdPlayAgainController {
    public final PangolinRewardVideoAdShowListener LIZ;
    public final PangolinRewardVideoAdRewardAgainListener LIZIZ;
    public int LIZJ;
    public final Map<Integer, RewardInfo> LIZLLL;

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
    public final void onAdClose() {
        PangolinRewardVideoAdShowListener pangolinRewardVideoAdShowListener = this.LIZ;
        if (pangolinRewardVideoAdShowListener != null) {
            pangolinRewardVideoAdShowListener.onClose();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
    public final void onAdShow() {
        PangolinRewardVideoAdShowListener pangolinRewardVideoAdShowListener;
        int i = this.LIZJ + 1;
        this.LIZJ = i;
        if (i == 1 && (pangolinRewardVideoAdShowListener = this.LIZ) != null) {
            pangolinRewardVideoAdShowListener.onSuccess();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdPlayAgainController
    public final void getPlayAgainCondition(int i, final TTRewardVideoAd.RewardAdPlayAgainController.Callback callback) {
        final int i2 = this.LIZJ + 1;
        PangolinRewardVideoAdRewardAgainListener pangolinRewardVideoAdRewardAgainListener = this.LIZIZ;
        if (pangolinRewardVideoAdRewardAgainListener != null) {
            pangolinRewardVideoAdRewardAgainListener.getNextRewardInfo((RewardInfo) ((LinkedHashMap) this.LIZLLL).get(1), i2, new PangolinRewardVideoAdRewardAgainListener.Callback() { // from class: X.18PA
                @Override // com.ss.android.ugc.aweme.pangolin.listener.PangolinRewardVideoAdRewardAgainListener.Callback
                public final void onSuccess(final RewardInfo rewardInfo) {
                    if (rewardInfo == null) {
                        return;
                    }
                    final C18PC c18pc = this;
                    final int i3 = i2;
                    final TTRewardVideoAd.RewardAdPlayAgainController.Callback callback2 = callback;
                    Runnable runnable = new Runnable() { // from class: X.18P9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c18pc.LIZLLL.put(Integer.valueOf(i3), rewardInfo);
                            TTRewardVideoAd.RewardAdPlayAgainController.Callback callback3 = callback2;
                            if (callback3 != null) {
                                C18PC c18pc2 = c18pc;
                                RewardInfo rewardInfo2 = rewardInfo;
                                c18pc2.getClass();
                                Bundle bundle = new Bundle();
                                bundle.putBoolean("play_again_allow", true);
                                bundle.putString("play_again_reward_amount", String.valueOf(rewardInfo2.getAmount()));
                                bundle.putString("play_again_reward_name", rewardInfo2.getAmountType());
                                callback3.onConditionReturn(bundle);
                            }
                        }
                    };
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ExtensionsKt_runOnUiThread");
                    transmitHandler.post(runnable);
                }

                @Override // com.ss.android.ugc.aweme.pangolin.listener.PangolinRewardVideoAdRewardAgainListener.Callback
                public final void onError(int i3, String str) {
                    final TTRewardVideoAd.RewardAdPlayAgainController.Callback callback2 = callback;
                    Runnable runnable = new Runnable() { // from class: X.18PB
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TTRewardVideoAd.RewardAdPlayAgainController.Callback callback3 = callback2;
                            if (callback3 != null) {
                                callback3.onConditionReturn(new Bundle());
                            }
                        }
                    };
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ExtensionsKt_runOnUiThread");
                    transmitHandler.post(runnable);
                }
            });
        }
    }

    public C18PC(RewardInfo rewardInfo, PangolinRewardVideoAdShowListener pangolinRewardVideoAdShowListener, PangolinRewardVideoAdRewardAgainListener pangolinRewardVideoAdRewardAgainListener) {
        this.LIZ = pangolinRewardVideoAdShowListener;
        this.LIZIZ = pangolinRewardVideoAdRewardAgainListener;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZLLL = linkedHashMap;
        if (rewardInfo != null) {
            linkedHashMap.put(1, rewardInfo);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
    public final void onRewardArrived(boolean z, int i, Bundle bundle) {
        PangolinRewardVideoAdRewardAgainListener pangolinRewardVideoAdRewardAgainListener;
        if (!z) {
            return;
        }
        PangolinRewardVideoAdShowListener pangolinRewardVideoAdShowListener = this.LIZ;
        if (pangolinRewardVideoAdShowListener != null) {
            pangolinRewardVideoAdShowListener.onReward(this.LIZJ);
        }
        int i2 = this.LIZJ;
        if (i2 == 1) {
            return;
        }
        RewardInfo rewardInfo = (RewardInfo) ((LinkedHashMap) this.LIZLLL).get(Integer.valueOf(i2));
        if (rewardInfo != null && (pangolinRewardVideoAdRewardAgainListener = this.LIZIZ) != null) {
            pangolinRewardVideoAdRewardAgainListener.postReward(rewardInfo, this.LIZJ, new PangolinRewardVideoAdRewardAgainListener.Callback() { // from class: X.18PD
                @Override // com.ss.android.ugc.aweme.pangolin.listener.PangolinRewardVideoAdRewardAgainListener.Callback
                public final void onError(int i3, String str) {
                }

                @Override // com.ss.android.ugc.aweme.pangolin.listener.PangolinRewardVideoAdRewardAgainListener.Callback
                public final void onSuccess(RewardInfo rewardInfo2) {
                }
            });
        }
    }
}
