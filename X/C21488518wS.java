package X;

import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18wS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21488518wS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(AdDetailFeedRewardModel adDetailFeedRewardModel, String str, JSONObject jSONObject) throws JSONException {
        IAdEventDepend iAdEventDepend = (IAdEventDepend) BDASdkServiceManager.Companion.getService(IAdEventDepend.class, null);
        if (iAdEventDepend != null) {
            jSONObject.putOpt("params_for_special", "unify_ad_sdk");
            jSONObject.putOpt("ad_from", adDetailFeedRewardModel.getAdFrom());
            jSONObject.putOpt("creator_id", adDetailFeedRewardModel.getCreatorId());
            jSONObject.putOpt("reward_type", Integer.valueOf(adDetailFeedRewardModel.getRewardType()));
            iAdEventDepend.onEventV3(str, jSONObject);
        }
    }

    public static void LIZIZ(AdDetailFeedRewardModel adDetailFeedRewardModel, int i, String str, String str2, long j, String str3, int i2, int i3, int i4, int i5) throws JSONException {
        int i6;
        Intrinsics.checkNotNullParameter(adDetailFeedRewardModel, "<this>");
        JSONObject jSONObject = new JSONObject();
        if (i > 0) {
            i6 = 1;
        } else {
            i6 = 0;
        }
        jSONObject.putOpt("is_success", Integer.valueOf(i6));
        jSONObject.putOpt("request_ad_count", Integer.valueOf(adDetailFeedRewardModel.getAdCount()));
        jSONObject.putOpt("send_ad_count", Integer.valueOf(i));
        jSONObject.putOpt("pre_send_count", Integer.valueOf(i4));
        jSONObject.putOpt(Scene.SCENE_SERVICE, str);
        jSONObject.putOpt("pull_type", Integer.valueOf(i5));
        jSONObject.putOpt("req_id", str2);
        jSONObject.putOpt("duration", Long.valueOf(j));
        jSONObject.putOpt("error_code", Integer.valueOf(i2));
        jSONObject.putOpt("error_msg", str3);
        jSONObject.putOpt("http_code", Integer.valueOf(i3));
        LIZ(adDetailFeedRewardModel, "bdar_draw_ad_request", jSONObject);
    }
}
