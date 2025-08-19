package com.bytedance.android.live.browser.schema.core;

import X.C1919380zwD;
import X.C2302791EyA;
import X.C2305221F4z;
import com.GlobalProxyLancet;
import com.bytedance.android.live.schema.api.WebcastRedirectReportInfo;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class RedirectRuleSettingsHandler {
    public final C2305221F4z LIZ;
    public final WebcastRedirectReportInfo LIZIZ;
    public final JSONObject LIZJ;
    public String LIZLLL;

    public final C1919380zwD LIZ(String key) {
        String strOptString;
        String string;
        Object objOpt;
        Intrinsics.checkNotNullParameter(key, "key");
        C2302791EyA c2302791EyA = this.LIZ.get(key);
        String str = "";
        C1919380zwD c1919380zwDLIZ = null;
        if (c2302791EyA != null) {
            JSONObject jSONObject = this.LIZJ;
            JSONObject jSONObjectLIZIZ = this.LIZ.LIZ.LIZIZ();
            if (jSONObjectLIZIZ == null || (objOpt = jSONObjectLIZIZ.opt(key)) == null || (string = objOpt.toString()) == null) {
                string = "";
            }
            jSONObject.put("setting_value", string);
            c1919380zwDLIZ = c2302791EyA.LIZ(new ALambdaS934S0100000_50(this, 39), this.LIZJ);
        }
        WebcastRedirectReportInfo webcastRedirectReportInfo = this.LIZIZ;
        webcastRedirectReportInfo.LIZ("rule_type", this.LIZLLL);
        JSONObject jSONObjectOptJSONObject = this.LIZ.LIZ.LIZ.optJSONObject("common_config");
        if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("config_version")) != null) {
            str = strOptString;
        }
        webcastRedirectReportInfo.LIZ("config_version", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZJ);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        webcastRedirectReportInfo.LIZJ().put("extra_env_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return c1919380zwDLIZ;
    }

    public RedirectRuleSettingsHandler(C2305221F4z settings, WebcastRedirectReportInfo reportInfo) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(reportInfo, "reportInfo");
        this.LIZ = settings;
        this.LIZIZ = reportInfo;
        this.LIZJ = new JSONObject();
        this.LIZLLL = GeckoXAdapter.INVALID_BUCKET_ID;
    }
}
