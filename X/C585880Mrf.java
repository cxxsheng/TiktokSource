package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Mrf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C585880Mrf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Long l, String apiKey, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        if (Intrinsics.areEqual(apiKey, "homepage")) {
            str3 = "ies_ecommerce_client_homepage_request";
        } else if (Intrinsics.areEqual(apiKey, "favorite_feed")) {
            str3 = "ies_ecommerce_client_favorite_feed_request";
        } else {
            return;
        }
        if (str3 != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("EVENT_ORIGIN_FEATURE", "TEMAI");
            jSONObject.putOpt("status_type", 2);
            jSONObject.putOpt("error_code", "-998");
            jSONObject.putOpt("error_detail", str);
            jSONObject.putOpt("log_id", str2);
            jSONObject.putOpt("res_version", String.valueOf(l));
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str3, jSONObject, "com.bytedance.android.shopping.mall.homepage.tools.ECMallRequestEventUtil", "com.bytedance.android.shopping.mall.homepage.tools.ECMallRequestEventUtil", "reportMallDataError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "0");
        }
    }

    public static void LIZIZ(String str, String str2, long j, Long l, int i, Integer num, String str3) throws JSONException {
        String str4;
        if (str != null) {
            if (StringsKt__StringsJVMKt.endsWith$default(str, "commerce/bff/homepage", false, 2, null)) {
                str4 = "ies_ecommerce_client_homepage_request";
            } else if (StringsKt__StringsJVMKt.endsWith$default(str, "commerce/bff/homepage/favorite/feed", false, 2, null)) {
                str4 = "ies_ecommerce_client_favorite_feed_request";
            } else {
                return;
            }
            if (i == 200 && num != null && num.intValue() == 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("EVENT_ORIGIN_FEATURE", "TEMAI");
                jSONObject.putOpt("status_type", 0);
                jSONObject.putOpt("log_id", str3);
                jSONObject.putOpt("duration", Long.valueOf(j));
                jSONObject.putOpt("res_version", String.valueOf(l));
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str4, jSONObject, "com.bytedance.android.shopping.mall.homepage.tools.ECMallRequestEventUtil", "com.bytedance.android.shopping.mall.homepage.tools.ECMallRequestEventUtil", "reportMallRequestError", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;)V", "0");
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            if (i != 200) {
                jSONObject2.putOpt("status_type", 1);
                jSONObject2.putOpt("error_code", String.valueOf(i));
            } else {
                jSONObject2.putOpt("status_type", 1);
                jSONObject2.putOpt("error_code", String.valueOf(num));
            }
            jSONObject2.putOpt("EVENT_ORIGIN_FEATURE", "TEMAI");
            jSONObject2.putOpt("error_detail", str2);
            jSONObject2.putOpt("log_id", str3);
            jSONObject2.putOpt("duration", Long.valueOf(j));
            jSONObject2.putOpt("res_version", String.valueOf(l));
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str4, jSONObject2, "com.bytedance.android.shopping.mall.homepage.tools.ECMallRequestEventUtil", "com.bytedance.android.shopping.mall.homepage.tools.ECMallRequestEventUtil", "reportMallRequestError", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;)V", "0");
        }
    }
}
