package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.RuleConditionBean;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.RuleExtraData;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0idp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254500idp {
    public static ControlRule LIZ(String str) {
        ControlRule controlRule = new ControlRule();
        controlRule.certId = str;
        controlRule.ruleId = "";
        controlRule.priority = 0;
        controlRule.action = 100;
        controlRule.strategyType = 0;
        controlRule.validCondition = null;
        controlRule.extraData = null;
        return controlRule;
    }

    public static ControlRule LIZIZ(String str, JSONObject jSONObject) {
        ArrayList arrayList;
        RuleExtraData ruleExtraDataLIZ;
        try {
            ControlRule controlRule = new ControlRule();
            controlRule.certId = str;
            String strOptString = jSONObject.optString("ruleId", "");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "jsonObject.optString(KEY_RULE_ID, \"\")");
            controlRule.ruleId = strOptString;
            controlRule.priority = jSONObject.optInt("priority", 0);
            controlRule.action = jSONObject.optInt("action", 0);
            controlRule.strategyType = jSONObject.optInt("strategyType", 0);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("validCondition");
            if (jSONArrayOptJSONArray != null) {
                arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        RuleConditionBean.Companion.getClass();
                        RuleConditionBean ruleConditionBeanLIZ = C02V6.LIZ(jSONObjectOptJSONObject);
                        if (ruleConditionBeanLIZ != null) {
                            arrayList.add(ruleConditionBeanLIZ);
                        }
                    }
                }
            } else {
                arrayList = null;
            }
            controlRule.validCondition = arrayList;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("extraData");
            if (jSONObjectOptJSONObject2 != null) {
                RuleExtraData.Companion.getClass();
                ruleExtraDataLIZ = C1254560idv.LIZ(jSONObjectOptJSONObject2);
            } else {
                ruleExtraDataLIZ = null;
            }
            controlRule.extraData = ruleExtraDataLIZ;
            return controlRule;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.be.ControlRule$Companion", "parseFromJson", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.LIZ(th);
            return null;
        }
    }
}
