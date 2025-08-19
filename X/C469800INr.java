package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0INr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469800INr {
    public static String LIZ(Bundle bundle) {
        try {
            JSONObject jSONObject = new JSONObject();
            int[] intArray = bundle.getIntArray("aes_boost_lite_owner_id");
            if (intArray != null && intArray.length > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i : intArray) {
                    jSONArray.put(i);
                }
                jSONObject.put("aes_boost_lite_owner_id", jSONArray);
            } else {
                jSONObject.put("aes_boost_lite_owner_id", (Object) null);
            }
            jSONObject.put("aes_boost_lite_max_width", bundle.getInt("aes_boost_lite_max_width", 0));
            jSONObject.put("aes_boost_lite_max_height", bundle.getInt("aes_boost_lite_max_height", 0));
            jSONObject.put("aes_boost_lite_contrast", bundle.getFloat("aes_boost_lite_contrast", 0.0f));
            jSONObject.put("aes_boost_lite_mid_point", bundle.getFloat("aes_boost_lite_mid_point", 0.0f));
            jSONObject.put("aes_boost_lite_bright", bundle.getFloat("aes_boost_lite_bright", 0.0f));
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.AesBoostLiteKeys", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
