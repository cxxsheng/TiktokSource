package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.excitingvideo.model.reward.StandardNextRewardPanelInfo;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18PW, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18PW implements InterfaceC1149110ftq {
    public final /* synthetic */ INextRewardListener.IRewardInfoCallback LIZ;
    public final /* synthetic */ C18PX LIZIZ;
    public final /* synthetic */ INextRewardListener.RequestParams LIZJ;

    @Override // X.InterfaceC1149110ftq
    public final void onError(String str) {
        this.LIZ.onError(String.valueOf(-1), str);
    }

    @Override // X.InterfaceC1149110ftq
    public final void LIZ(C19761912Dm nextRewardPanelInfo, C19761912Dm nextRewardInfo) {
        Intrinsics.checkNotNullParameter(nextRewardPanelInfo, "nextRewardPanelInfo");
        Intrinsics.checkNotNullParameter(nextRewardInfo, "nextRewardInfo");
        this.LIZIZ.LIZIZ.put(Integer.valueOf(this.LIZJ.getRewardedTimes()), nextRewardInfo);
        INextRewardListener.IRewardInfoCallback iRewardInfoCallback = this.LIZ;
        INextRewardListener.ResultParams resultParams = new INextRewardListener.ResultParams();
        INextRewardListener.RequestParams requestParams = this.LIZJ;
        boolean z = true;
        resultParams.setHasNextReward(true);
        resultParams.setExtraRewardInfo(GsonUtilKt.toJsonString(nextRewardInfo));
        resultParams.LJFF = GsonUtilKt.toJsonString(nextRewardInfo);
        String jsonString = GsonUtilKt.toJsonString(nextRewardPanelInfo);
        StandardNextRewardPanelInfo standardNextRewardPanelInfo = null;
        if (jsonString != null) {
            if (jsonString.length() <= 0) {
                z = false;
            }
            if (Boolean.valueOf(z).booleanValue()) {
                standardNextRewardPanelInfo = (StandardNextRewardPanelInfo) GsonProtectorUtils.fromJson(GsonUtil.INSTANCE.getGson(), jsonString, StandardNextRewardPanelInfo.class);
            }
        }
        resultParams.setStandardNextRewardPanelInfo(standardNextRewardPanelInfo);
        resultParams.setRewardedTimes(requestParams.getRewardedTimes());
        iRewardInfoCallback.onSuccess(resultParams);
    }

    public C18PW(INextRewardListener.IRewardInfoCallback iRewardInfoCallback, C18PX c18px, INextRewardListener.RequestParams requestParams) {
        this.LIZ = iRewardInfoCallback;
        this.LIZIZ = c18px;
        this.LIZJ = requestParams;
    }
}
