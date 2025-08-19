package X;

import com.bytedance.apm.internal.ApmDelegate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jVp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287980jVp {
    public static void LIZ(Object obj, boolean z) throws JSONException {
        String name;
        String str;
        if (obj instanceof String) {
            name = (String) obj;
        } else {
            name = obj.getClass().getName();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (obj instanceof InterfaceC1287990jVq) {
                jSONObject.put("label", ((InterfaceC1287990jVq) obj).LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.h.PageShowHelper", "onPageShowHideAction", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (z) {
            str = "page_show";
            ApmDelegate.getInstance().getApmInitConfig().getClass();
        } else {
            str = "page_hide";
        }
        C439480H5b.LIZJ(str, name, jSONObject);
    }
}
