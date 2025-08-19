package X;

import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Idu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475430Idu {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "this.toJSON().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("rule_id", this.LIZ).put("rule_name", this.LIZIZ).put("rule_version", this.LIZJ).put("rule", this.LIZLLL);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n           …tegyConstants.RULE, rule)");
        return jSONObjectPut;
    }

    public C475430Idu(String ruleId, String ruleName, String ruleVersion, String rule) {
        Intrinsics.checkNotNullParameter(ruleId, "ruleId");
        Intrinsics.checkNotNullParameter(ruleName, "ruleName");
        Intrinsics.checkNotNullParameter(ruleVersion, "ruleVersion");
        Intrinsics.checkNotNullParameter(rule, "rule");
        this.LIZ = ruleId;
        this.LIZIZ = ruleName;
        this.LIZJ = ruleVersion;
        this.LIZLLL = rule;
    }
}
