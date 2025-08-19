package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.CertRuleStatusMap;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0idt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254540idt {
    public static CertRuleStatusMap LIZ(JSONObject jSONObject) {
        try {
            CertRuleStatusMap certRuleStatusMap = new CertRuleStatusMap();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkExpressionValueIsNotNull(itKeys, "jsonObject.keys()");
            while (itKeys.hasNext()) {
                String certId = itKeys.next();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(certId);
                if (jSONObjectOptJSONObject != null) {
                    Intrinsics.checkExpressionValueIsNotNull(certId, "certId");
                    C1254470idm c1254470idmLIZ = C1254480idn.LIZ(certId, jSONObjectOptJSONObject);
                    if (c1254470idmLIZ != null) {
                        certRuleStatusMap.put(certId, c1254470idmLIZ);
                    }
                }
            }
            return certRuleStatusMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.be.CertRuleStatusMap$Companion", "parseFromJson$route_monitor_release", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.LIZ(th);
            return null;
        }
    }
}
