package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0IdA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474970IdA {
    public static C474980IdB LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new C474980IdB(0L, 0);
        }
        try {
            return new C474980IdB(jSONObject.optLong("checked_timestamp", 0L), jSONObject.optInt("checked_times", 0));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.sec26", "fjson", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("SecurityMgAdCheatCheck", e);
            return new C474980IdB(0L, 0);
        }
    }
}
