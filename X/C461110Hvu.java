package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hvu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461110Hvu {
    public static void onDataUnionEvent(String str, String str2, String str3, DataUnionStrategy dataUnionStrategy) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("luckydog_token_key", str);
            jSONObject.put("luckydog_token_value", str2);
            jSONObject.put("luckydog_token_from", str3);
            jSONObject.put("luckydog_token_type", dataUnionStrategy.toString().toLowerCase());
            C461510HwY.LIZIZ("DataUnionEventUtils", "onDataUnionEvent() EventName = luckydog_get_token; params = " + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.tokenunion.dataunion.ut.DataUnionEventUtils", "onDataUnionEvent", "org/json/JSONException", ProfileManager.VERSION);
            C461510HwY.LIZ("DataUnionEventUtils", e.getMessage());
        }
        TokenUnionConfigManager.getInstance().onAppLogEvent("luckydog_get_token", jSONObject);
        try {
            jSONObject.put("time", new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").format(new Date()));
            StringBuilder sb = new StringBuilder();
            C461210Hw4 c461210Hw4 = C461220Hw5.LIZ;
            String string = C461170Hw0.LIZ(c461210Hw4.LIZ).LIZ.getString("token_detail", null);
            if (!TextUtils.isEmpty(string)) {
                sb.append(string);
                sb.append("\n");
            }
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            C461170Hw0.LIZ(c461210Hw4.LIZ).LIZ.edit().putString("token_detail", sb.toString()).apply();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.dataunion.ut.DataUnionEventUtils", "onDataUnionEvent", "java/lang/Throwable", ProfileManager.VERSION);
            C461510HwY.LIZ("DataUnionEventUtils", th.getMessage());
        }
    }
}
