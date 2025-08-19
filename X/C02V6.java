package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.RuleConditionBean;
import com.ss.android.ugc.route_monitor.utils.Logger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.02V6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02V6 {
    public static RuleConditionBean LIZ(JSONObject jSONObject) {
        try {
            RuleConditionBean ruleConditionBean = new RuleConditionBean();
            String strOptString = jSONObject.optString("key", "");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "optString(\"key\", \"\")");
            ruleConditionBean.key = strOptString;
            ruleConditionBean.operation = jSONObject.optInt("operation", 0);
            Object objOpt = jSONObject.opt("value");
            if (objOpt != null) {
                if (objOpt instanceof JSONArray) {
                    objOpt = C599902Fm.LIZIZ((JSONArray) objOpt);
                } else if (objOpt instanceof JSONObject) {
                    objOpt = C599902Fm.LIZJ((JSONObject) objOpt);
                } else if (objOpt instanceof Integer) {
                    objOpt = Long.valueOf(((Number) objOpt).intValue());
                }
            } else {
                objOpt = null;
            }
            ruleConditionBean.value = objOpt;
            return ruleConditionBean;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.be.RuleConditionBean$Companion", "parseFromJson$route_monitor_release", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.LIZ(th);
            return null;
        }
    }
}
