package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.DialogStyle;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.RuleExtraData;
import com.ss.android.ugc.route_monitor.utils.Logger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0idv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254560idv {
    public static RuleExtraData LIZ(JSONObject jSONObject) {
        try {
            RuleExtraData ruleExtraData = new RuleExtraData();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dialogStyle");
            if (jSONObjectOptJSONObject != null) {
                DialogStyle.Companion.getClass();
                DialogStyle dialogStyleLIZ = C1255040ieh.LIZ(jSONObjectOptJSONObject);
                if (dialogStyleLIZ != null) {
                    ruleExtraData.dialogStyle = dialogStyleLIZ;
                }
            }
            String toastText = jSONObject.optString("toastText", ruleExtraData.getToastText());
            Intrinsics.checkExpressionValueIsNotNull(toastText, "toastText");
            if (toastText.length() > 0) {
                ruleExtraData.toastText = toastText;
                return ruleExtraData;
            }
            return ruleExtraData;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.be.RuleExtraData$Companion", "parseFromJson$route_monitor_release", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.LIZ(th);
            return null;
        }
    }
}
