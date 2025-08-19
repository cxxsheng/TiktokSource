package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.01wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C540901wy {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, int i2, String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", str);
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("enter_from", str2);
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("previous_page", str3);
            jSONObject.put("height", i);
            jSONObject.put("width", i2);
            ApmAgent.monitorEvent("fall_feed_screen_switch_state", jSONObject, null, null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.mon.scr57", "domo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
