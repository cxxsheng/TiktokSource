package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.commercialize.model.UnshowCidsInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aPl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C938260aPl implements InterfaceC938280aPn {
    public final Aweme LIZ;

    @Override // X.InterfaceC938280aPn
    public final String getKey() {
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZ);
        if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
            return "";
        }
        return creativeIdStr;
    }

    @Override // X.InterfaceC938280aPn
    public final JSONObject getInitData() throws JSONException {
        long jLongValue;
        String creativeIdStr;
        Long lValueOf;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        String logExtra;
        UnshowCidsInfo unshowCidsInfo;
        Long adId;
        Aweme aweme = this.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("aweme_id", aweme.getAid());
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (adId = awemeRawAdLIZIZ.getAdId()) != null) {
            jLongValue = adId.longValue();
        } else {
            jLongValue = 0;
        }
        jSONObject.put("ad_id", jLongValue);
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        JSONObject jSONObject2 = null;
        if (awemeRawAdLIZIZ2 != null) {
            creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        jSONObject.put("creative_id", creativeIdStr);
        jSONObject.put("pull_type", aweme.getPullType());
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null) {
            lValueOf = Long.valueOf(awemeRawAdLIZIZ3.traceMask);
        } else {
            lValueOf = null;
        }
        jSONObject.put("trace_mask", lValueOf);
        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ4 != null) {
            numValueOf = Integer.valueOf(awemeRawAdLIZIZ4.feedListType);
        } else {
            numValueOf = null;
        }
        jSONObject.put("feed_list_type", numValueOf);
        AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ5 != null) {
            numValueOf2 = Integer.valueOf(awemeRawAdLIZIZ5.getRit());
        } else {
            numValueOf2 = null;
        }
        jSONObject.put("rit", numValueOf2);
        AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ6 != null) {
            numValueOf3 = Integer.valueOf(awemeRawAdLIZIZ6.getAdSourceType());
        } else {
            numValueOf3 = null;
        }
        jSONObject.put("ad_source_type", numValueOf3);
        jSONObject.put("update_version_code", AppContextManager.INSTANCE.getUpdateVersionCode());
        jSONObject.put("aweme_type", aweme.getAwemeType());
        String requestId = aweme.getRequestId();
        if (requestId == null) {
            requestId = "";
        }
        jSONObject.put("request_id", requestId);
        jSONObject.put("local_creative_time", aweme.getLocalCreateTime());
        AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ7 != null) {
            numValueOf4 = Integer.valueOf(awemeRawAdLIZIZ7.getRit());
        } else {
            numValueOf4 = null;
        }
        jSONObject.put("rit", numValueOf4);
        AwemeRawAd awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ8 != null) {
            logExtra = awemeRawAdLIZIZ8.getLogExtra();
        } else {
            logExtra = null;
        }
        jSONObject.put("log_extra", logExtra);
        ExtraInfoModel extraInfoModel = aweme.getExtraInfoModel();
        if (extraInfoModel != null && (unshowCidsInfo = extraInfoModel.getUnshowCidsInfo()) != null) {
            jSONObject2 = unshowCidsInfo.toJSONObject();
        }
        jSONObject.put("server_side_info", jSONObject2);
        return jSONObject;
    }

    public C938260aPl(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
    }
}
