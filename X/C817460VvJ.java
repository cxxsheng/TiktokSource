package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VvJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817460VvJ {
    public static boolean LIZLLL() {
        boolean booleanValue = true;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("teen_time_lock_monitor", true);
            return booleanValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com58.tee9.set1.tee52", "isena", "java/lang/Exception", ProfileManager.VERSION);
            return booleanValue;
        }
    }

    public static JSONObject LIZIZ(HashMap map) throws JSONException {
        if (map != null && !map.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            return jSONObject;
        }
        return null;
    }

    public static void LIZJ(int i) throws JSONException {
        if (LIZLLL()) {
            JSONObject jSONObjectPut = new JSONObject().put("anti_addiction_show", i);
            Intrinsics.checkNotNull(jSONObjectPut);
            LIZ(jSONObjectPut);
            ApmAgent.monitorEvent("teen_compliance_page_event", jSONObjectPut, null, LIZIZ(null));
        }
    }

    @JvmStatic
    public static final void LJFF(int i) {
        if (LIZLLL() && ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            JSONObject jSONObjectPut = new JSONObject().put("lock_page_show", i);
            Intrinsics.checkNotNull(jSONObjectPut);
            LIZ(jSONObjectPut);
            ApmAgent.monitorEvent("teen_compliance_page_event", jSONObjectPut, null, LIZIZ(null));
        }
    }

    public static void LIZ(JSONObject jSONObject) throws JSONException {
        jSONObject.put("is_login", AccountProxyService.userService().isLogin());
        jSONObject.put("is_teen_mode", ComplianceServiceProvider.teenModeService().isTeenModeON());
        jSONObject.put("is_U14", ComplianceServiceProvider.teenModeService().isU14());
        Boolean cache = C818910Vxe.LIZ.LJI().getCache();
        Intrinsics.checkNotNullExpressionValue(cache, "getCache(...)");
        jSONObject.put("is_fore_teen", cache.booleanValue());
        int i = C817190Vus.LIZ[ComplianceServiceProvider.parentalService().getRole().ordinal()];
        if (i != 1) {
            if (i != 2) {
                jSONObject.put("parent_platform_role", "none");
            } else {
                jSONObject.put("parent_platform_role", "child");
            }
        } else {
            jSONObject.put("parent_platform_role", "parent");
        }
        jSONObject.put("time_limit", TimeLockRuler.getLockTimeInMin());
    }

    @JvmStatic
    public static final void LJ(int i, int i2) {
        if (LIZLLL() && ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            JSONObject jSONObjectPut = new JSONObject().put("lock_page_close", i);
            jSONObjectPut.put("un_lock_result", i2);
            Intrinsics.checkNotNull(jSONObjectPut);
            LIZ(jSONObjectPut);
            ApmAgent.monitorEvent("teen_compliance_page_event", jSONObjectPut, null, LIZIZ(null));
        }
    }
}
