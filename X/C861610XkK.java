package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdEcomSceneIdExperiment;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0XkK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861610XkK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Bundle bundle, AwemeRawAd awemeRawAd) {
        SearchData searchAdData;
        String ecomSceneId;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (SearchAdEcomSceneIdExperiment.LIZ() && awemeRawAd != null && (searchAdData = awemeRawAd.getSearchAdData()) != null && (ecomSceneId = searchAdData.getEcomSceneId()) != null) {
            try {
                String string = bundle.getString("ecom_live_params");
                if (string == null || (jSONObject = FormatExtensionKtKt.toJSONObject(string)) == null) {
                    jSONObject = new JSONObject();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("ecom_scene_id", ecomSceneId);
                jSONObject.put("multi_room_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                bundle.putString("ecom_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.SearchAdEcomSceneIdSupplement", "processEcomSceneId", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }
}
