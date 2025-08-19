package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import com.ss.android.ugc.route_monitor.utils.Logger;
import org.json.JSONObject;

/* renamed from: X.0ids, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254530ids {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ControlRule controlRule, String str, int i) {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportControlRuleConditionOperationUnsupported() called with: rule = ");
        sb.append(controlRule.getRuleId());
        sb.append(", key = ");
        sb.append(str);
        sb.append(", operation = ");
        sb.append(i);
        logger.i("RouteOutControlReporter", StringBuilderCache.release(sb));
        LIZJ(controlRule, str, Integer.valueOf(i));
    }

    public static void LIZJ(ControlRule controlRule, String str, Integer num) {
        AbstractC1252760ib1 abstractC1252760ib1LIZ = C1250900iY1.LIZ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cert_id", controlRule.getCertId());
        jSONObject.put("rule_id", controlRule.getRuleId());
        jSONObject.put("key", str);
        if (num != null) {
            jSONObject.put("operation", num.intValue());
        }
        abstractC1252760ib1LIZ.LJJIII("ug_route_out_control_config_error", jSONObject);
    }

    public static void LIZIZ(ControlRule controlRule, String str, int i, Object obj) {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportControlRuleConditionValueUnsupported() called with: ruleId = ");
        sb.append(controlRule.getRuleId());
        sb.append(", key = ");
        sb.append(str);
        sb.append(", operation = ");
        sb.append(i);
        sb.append(", value = ");
        sb.append(obj);
        logger.i("RouteOutControlReporter", StringBuilderCache.release(sb));
        LIZJ(controlRule, str, Integer.valueOf(i));
    }
}
