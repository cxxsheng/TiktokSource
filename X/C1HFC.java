package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.1HFC, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1HFC extends C1HF8 {
    public String LIZIZ;

    public abstract void LIZIZ(String str, JSONObject jSONObject);

    public final void LIZ(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            C1280480jJj.LIZIZ(jSONObject, "tag", "ttlive_sdk");
            C1280480jJj.LIZIZ(jSONObject2, "aid", this.LIZIZ);
            C1280480jJj.LIZ(jSONObject2, MiPushMessage.KEY_EXTRA, jSONObject);
            LIZIZ(str, jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.im.AbsHybridMonitorStatusService", "mostaanddu", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
