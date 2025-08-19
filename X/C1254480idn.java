package X;

import Y.AComparatorS80S0000000_27;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRuleList;
import com.ss.android.ugc.route_monitor.utils.Logger;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0idn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254480idn {
    public static C1254470idm LIZ(String str, JSONObject jSONObject) {
        try {
            C1254470idm c1254470idm = new C1254470idm();
            c1254470idm.LIZ = jSONObject.optInt("status");
            String strOptString = jSONObject.optString("rule_list", "");
            if (strOptString != null && strOptString.length() != 0) {
                JSONArray jSONArray = new JSONArray(strOptString);
                ControlRuleList controlRuleList = c1254470idm.LIZIZ;
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    if (jSONObject2 != null) {
                        ControlRule.Companion.getClass();
                        ControlRule controlRuleLIZIZ = C1254500idp.LIZIZ(str, jSONObject2);
                        if (controlRuleLIZIZ != null) {
                            controlRuleList.add(controlRuleLIZIZ);
                        }
                    }
                }
                if (controlRuleList.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(controlRuleList, new AComparatorS80S0000000_27(26));
                }
            }
            return c1254470idm;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.be.CertRuleStatusData$Companion", "parseFromJsonString$route_monitor_release", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.LIZ(th);
            return null;
        }
    }
}
