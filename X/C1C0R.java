package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1C0R, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C0R {
    public final JSONObject LIZ;
    public final String LIZIZ;

    public /* synthetic */ C1C0R() {
        throw null;
    }

    public final long LIZ() {
        JSONObject jSONObjectOptJSONObject = this.LIZ.optJSONObject("common_config");
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject.optLong("limit_second");
        }
        return 0L;
    }

    public final JSONObject LIZIZ() {
        String strOptString;
        try {
            return JSONObjectProtectorUtils.getJSONObject(this.LIZ, "redirect_rules");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.sc.co.red28", "red1ruljobj", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("redirectRuleJsonObj get failed, geckoVersion: ");
            sb.append(this.LIZIZ);
            sb.append(", settingVersion: ");
            JSONObject jSONObjectOptJSONObject = this.LIZ.optJSONObject("common_config");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("config_version");
            } else {
                strOptString = null;
            }
            if (strOptString == null) {
                strOptString = "";
            }
            sb.append(strOptString);
            C937270aOA.LIZIZ("RedirectRuleSpec", StringBuilderCache.release(sb), null);
            return null;
        }
    }

    public C1C0R(JSONObject raw, String str) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        this.LIZ = raw;
        this.LIZIZ = str;
    }
}
