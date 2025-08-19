package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11WT, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11WT {
    public String LIZ;
    public JSONObject LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;

    public C11WT(String str) {
        this.LIZIZ = new JSONObject();
        this.LIZLLL = 0;
        this.LJ = 15;
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("biz_type");
                this.LIZ = strOptString;
                if (!TextUtils.isEmpty(strOptString) && jSONObject.optJSONObject(this.LIZ) != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(this.LIZ);
                    this.LIZIZ = jSONObjectOptJSONObject;
                    this.LIZLLL = jSONObjectOptJSONObject.optInt("appstore_permit", 0);
                    this.LIZJ = this.LIZIZ.optInt("download_uniform", 0);
                    this.LIZIZ.optString(Constants.PACKAGE_NAME);
                    this.LJ = this.LIZIZ.optInt("market_online_status", 15);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.api.mo.ComplianceDataItem", "parseComplianceData", "org/json/JSONException", ProfileManager.VERSION);
                C11XO.LIZJ().monitorException(false, false, e, "parseComplianceData");
            }
        }
    }
}
