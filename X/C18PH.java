package X;

import com.GlobalProxyLancet;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import com.ss.android.ugc.aweme.rewarded_ad.model.RewardInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18PH, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18PH implements C18PQ {
    public final /* synthetic */ INextRewardListener.IRewardInfoCallback LIZ;
    public final /* synthetic */ C18PG LIZIZ;
    public final /* synthetic */ INextRewardListener.RequestParams LIZJ;

    @Override // X.C18PQ
    public final void onSuccess(RewardInfo rewardInfo) {
        String strOptString;
        JSONObject jSONObjectLIZ;
        Intrinsics.checkNotNullParameter(rewardInfo, "rewardInfo");
        this.LIZIZ.LIZJ.put(Integer.valueOf(this.LIZJ.getRewardedTimes()), rewardInfo);
        INextRewardListener.IRewardInfoCallback iRewardInfoCallback = this.LIZ;
        INextRewardListener.ResultParams resultParams = new INextRewardListener.ResultParams();
        C18PG c18pg = this.LIZIZ;
        INextRewardListener.RequestParams requestParams = this.LIZJ;
        resultParams.setHasNextReward(true);
        RewardInfo rewardInfo2 = c18pg.LIZ;
        if (rewardInfo2 != null && (jSONObjectLIZ = rewardInfo2.LIZ()) != null) {
            strOptString = jSONObjectLIZ.optString("task_key");
        } else {
            strOptString = null;
        }
        resultParams.LJIIIIZZ = strOptString;
        JSONObject jSONObject = new JSONObject();
        ExtensionsKt.safePut(jSONObject, "amount", Integer.valueOf(rewardInfo.getAmount()));
        ExtensionsKt.safePut(jSONObject, "amount_type", rewardInfo.getAmountType());
        ExtensionsKt.safePut(jSONObject, MiPushMessage.KEY_TITLE, rewardInfo.LIZIZ());
        ExtensionsKt.putAll(jSONObject, rewardInfo.LIZ());
        resultParams.setExtraRewardInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        resultParams.LJFF = rewardInfo.getExtra();
        resultParams.LIZJ = rewardInfo.getAmount();
        resultParams.LIZLLL = rewardInfo.getAmountType();
        resultParams.setRewardedTimes(requestParams.getRewardedTimes());
        iRewardInfoCallback.onSuccess(resultParams);
    }

    @Override // X.C18PQ
    public final void onError(int i, String str) {
        this.LIZ.onError(String.valueOf(i), str);
    }

    public C18PH(INextRewardListener.IRewardInfoCallback iRewardInfoCallback, C18PG c18pg, INextRewardListener.RequestParams requestParams) {
        this.LIZ = iRewardInfoCallback;
        this.LIZIZ = c18pg;
        this.LIZJ = requestParams;
    }
}
