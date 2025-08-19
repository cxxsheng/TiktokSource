package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12VP, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12VP {
    public static C19807512Va LIZ(String str) {
        boolean z;
        AppLinkEventConfig appLinkEventConfigLIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && !Intrinsics.areEqual("null", str)) {
            JSONObject jSONObject = new JSONObject(str);
            try {
                C12VK c12vkLIZ = C12VJ.LIZ(JSONObjectProtectorUtils.getJSONObject(jSONObject, "applink_model"));
                C12VQ c12vqLIZ = C12VN.LIZ(JSONObjectProtectorUtils.getJSONObject(jSONObject, "applink_event_config"));
                if (c12vqLIZ != null) {
                    appLinkEventConfigLIZ = c12vqLIZ.LIZ();
                } else {
                    appLinkEventConfigLIZ = null;
                }
                long jLJ = C19809412Vt.LJ(jSONObject, "applink_time");
                if (c12vkLIZ == null || appLinkEventConfigLIZ == null) {
                    return null;
                }
                C19807512Va c19807512Va = new C19807512Va(c12vkLIZ, appLinkEventConfigLIZ);
                c19807512Va.LJFF = jLJ;
                return c19807512Va;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.mo.NativeAppLinkModel$Companion", "fstr", "java/lang/Exception", ProfileManager.VERSION);
                C12W7.LIZIZ("NativeAppLinkModel fromJson", e);
            }
        }
        return null;
    }
}
