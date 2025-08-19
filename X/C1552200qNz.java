package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.AdInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qNz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552200qNz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String refer, AdInfo adInfo, boolean z, boolean z2, boolean z3) throws JSONException {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(refer, "refer");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tag", "landing_ad");
        jSONObject.put("refer", refer);
        JSONObject jSONObject2 = new JSONObject();
        Long lValueOf2 = null;
        if (adInfo != null) {
            lValueOf = Long.valueOf(adInfo.getAdId());
        } else {
            lValueOf = null;
        }
        jSONObject2.put("ad_id", lValueOf);
        if (adInfo != null) {
            lValueOf2 = Long.valueOf(adInfo.getAdvId());
        }
        jSONObject2.put("adv_id", lValueOf2);
        jSONObject2.put("is_retry", z);
        jSONObject2.put("is_from_cache", z2);
        jSONObject2.put("is_success", z3);
        jSONObject.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        jSONObject.put("is_ad_event", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("upload_third_appinfo", jSONObject, "com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.MobHelper", "com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.MobHelper", "mob", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/bullet/bridge/ad/upload_third_app_info/AdInfo;ZZZ)V", "0");
    }
}
