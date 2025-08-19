package X;

import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.0QG2, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QG2 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, long j, long j2, String str) {
        Object obj;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("eventName", "live_gift_effect_message_receive");
            jSONObject.put("msgID", i);
            jSONObject.put("arg1", j);
            jSONObject.put("arg2", j2);
            jSONObject.put("arg3", str);
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.dut.EffectMessageHelper", "senmstly", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj) && obj != null) {
            ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).sendEventToAllJsBridges("H5_webcastNotification", obj);
        }
    }
}
