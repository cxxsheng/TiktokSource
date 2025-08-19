package X;

import Y.AObjectS138S0000000_48;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareSubScene;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.model.LiveSaveVideoModel;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.model.LiveShareToDailyModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;

/* renamed from: X.0eS2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093430eS2 {
    public static ShareChannelModel LIZ(C20675215oZ c20675215oZ, String str) {
        Parcelable parcelableLIZIZ = c20675215oZ.LIZIZ();
        ShareParams shareParamsLIZIZ = ((C14NO) parcelableLIZIZ).LIZIZ();
        boolean zBooleanValue = ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS138S0000000_48(4))).booleanValue();
        if (ChannelKey.download.getValue().equals(str)) {
            if ((parcelableLIZIZ instanceof C14NO) && shareParamsLIZIZ != null && shareParamsLIZIZ.getShareSubScene() == ShareSubScene.LiveMatchMoment && TextUtils.isEmpty(shareParamsLIZIZ.getExtras().getString("MatchMomentPublishDataUrl"))) {
                return null;
            }
            return new LiveSaveVideoModel(c20675215oZ);
        }
        if (!ChannelKey.share_to_daily.getValue().equals(str) || zBooleanValue) {
            return null;
        }
        if ((parcelableLIZIZ instanceof C14NO) && shareParamsLIZIZ != null && shareParamsLIZIZ.getShareSubScene() == ShareSubScene.LiveMatchMoment && TextUtils.isEmpty(shareParamsLIZIZ.getExtras().getString("MatchPublishData"))) {
            return null;
        }
        return new LiveShareToDailyModel(c20675215oZ);
    }
}
