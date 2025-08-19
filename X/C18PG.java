package X;

import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import com.ss.android.ugc.aweme.rewarded_ad.model.RewardInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18PG, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18PG extends INextRewardListener {
    public static final /* synthetic */ int LIZLLL = 0;
    public final RewardInfo LIZ;
    public final C18PI LIZIZ;
    public final Map<Integer, RewardInfo> LIZJ;

    @Override // com.ss.android.excitingvideo.morereward.INextRewardListener
    public final C18P7 provideOneStageAbility() {
        return new C18P7() { // from class: X.18P6
            @Override // X.C18P7
            public final C0LSJ LIZIZ() {
                return new C0LSJ(1);
            }

            @Override // X.C18P7
            public final void LIZ(C18O6 preloadOneStageModel, INextRewardListener.RequestParams params, C18P5 callBack) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(preloadOneStageModel, "preloadOneStageModel");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callBack, "callBack");
                C1758450vke c1758450vke = preloadOneStageModel.LIZIZ;
                if (c1758450vke != null) {
                    numValueOf = Integer.valueOf(c1758450vke.LIZ);
                } else {
                    numValueOf = null;
                }
                INextRewardListener.ResultParams resultParams = preloadOneStageModel.LIZJ;
                RewardInfo rewardInfo = (RewardInfo) ((LinkedHashMap) this.LIZ.LIZJ).get(Integer.valueOf(params.getRewardedTimes()));
                if (resultParams != null && rewardInfo != null) {
                    if (numValueOf != null && numValueOf.intValue() > 0) {
                        JSONObject jSONObject = new JSONObject();
                        ExtensionsKt.safePut(jSONObject, "amount", numValueOf);
                        ExtensionsKt.safePut(jSONObject, "amount_type", rewardInfo.getAmountType());
                        ExtensionsKt.safePut(jSONObject, MiPushMessage.KEY_TITLE, rewardInfo.LIZIZ());
                        ExtensionsKt.putAll(jSONObject, rewardInfo.LIZ());
                        resultParams.setExtraRewardInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        resultParams.LIZJ = numValueOf.intValue();
                        callBack.onSuccess(resultParams);
                        return;
                    }
                    callBack.onSuccess(resultParams);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("some params is null: preGetResult = ");
                sb.append(resultParams);
                sb.append(", rewardInfo = ");
                sb.append(rewardInfo);
                callBack.onError(GeckoXAdapter.INVALID_BUCKET_ID, StringBuilderCache.release(sb));
            }
        };
    }

    @Override // com.ss.android.excitingvideo.morereward.INextRewardListener
    public final INextRewardListener.IRequestNextInspireCallback getNextInspireCallback(INextRewardListener.RequestParams requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        return new INextRewardListener.IRequestNextInspireCallback() { // from class: X.18PM
            @Override // com.ss.android.excitingvideo.morereward.INextRewardListener.IRequestNextInspireCallback
            public final void onError(int i, String str) {
            }

            @Override // com.ss.android.excitingvideo.morereward.INextRewardListener.IRequestNextInspireCallback
            public final void onSuccess(C1759260vlx requestNextSuccessParam) {
                Intrinsics.checkNotNullParameter(requestNextSuccessParam, "requestNextSuccessParam");
            }
        };
    }

    public C18PG(RewardInfo rewardInfo, C18PI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = rewardInfo;
        this.LIZIZ = listener;
        this.LIZJ = new LinkedHashMap();
    }

    @Override // com.ss.android.excitingvideo.morereward.INextRewardListener
    public final void requestNextRewardInfo(INextRewardListener.RequestParams requestParams, INextRewardListener.IRewardInfoCallback callback) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.LIZ(requestParams.getRewardedTimes(), new C18PH(callback, this, requestParams), this.LIZ);
    }
}
