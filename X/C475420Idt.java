package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Idt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475420Idt {
    public static C475430Idu LIZ(JSONObject obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        try {
            String string = JSONObjectProtectorUtils.getString(obj, "rule_id");
            Intrinsics.checkNotNullExpressionValue(string, "obj.getString(StrategyConstants.RULE_ID)");
            String string2 = JSONObjectProtectorUtils.getString(obj, "rule_name");
            Intrinsics.checkNotNullExpressionValue(string2, "obj.getString(StrategyConstants.RULE_NAME)");
            String string3 = JSONObjectProtectorUtils.getString(obj, "rule_version");
            Intrinsics.checkNotNullExpressionValue(string3, "obj.getString(StrategyConstants.RULE_VERSION)");
            String string4 = JSONObjectProtectorUtils.getString(obj, "rule");
            Intrinsics.checkNotNullExpressionValue(string4, "obj.getString(StrategyConstants.RULE)");
            return new C475430Idu(string, string2, string3, string4);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bu.sec.fro5", "reafjsonob", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("FrodoRulesManager", e.getMessage());
            return null;
        }
    }
}
