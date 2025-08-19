package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aBC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929230aBC {
    public static JSONObject LIZ;

    @JvmStatic
    public static final boolean LIZIZ(Aweme aweme) {
        if (aweme == null || !aweme.isLive() || aweme.getLiveRoom() == null) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!LIZIZ(aweme) || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isEnterRoom()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZLLL(String str) {
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, "common_card")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ(String str) {
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, "coupon_card")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJFF(String str) {
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, "product_card")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final String LIZ(String couponId, String openUrl) throws JSONException {
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("product_id", couponId);
        jSONObject.put("pop_goods_detail", 1);
        jSONObject.put("should_not_show_panel", 1);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ecom_group_type", "live");
        jSONObject2.put("ecom_entrance_form", "feed_live_card");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("outer_and_entrance_info_params", jSONObject2);
        jSONObject.put("tracker_params", jSONObject3);
        String string = Uri.parse(openUrl).buildUpon().appendQueryParameter("pop_type", "ecom_list_panel").appendQueryParameter("ecom_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
