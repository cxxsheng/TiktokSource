package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HXY, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HXY extends BaseJson {
    public int a;
    public Map<String, Integer> b;
    public Integer c;
    public Map<String, Integer> d;

    public final String toString() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJJ());
    }

    public C0HXY() {
        this.a = -1;
        this.b = new HashMap();
        this.c = -1;
        this.d = new HashMap();
    }

    public final JSONObject LJJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "device_trans_dialog_status", this.a);
        add(jSONObject, "device_time_lock_dialog_status", this.c.intValue());
        add(jSONObject, "app_trans_dialog_status", C635002Sz.LIZIZ(this.b));
        add(jSONObject, "app_time_lock_dialog_status", C635002Sz.LIZIZ(this.d));
        return jSONObject;
    }

    public C0HXY(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.a = jSONObject.optInt("device_trans_dialog_status", -1);
            this.c = Integer.valueOf(jSONObject.optInt("device_time_lock_dialog_status", -1));
            this.b = C635002Sz.LIZ(jSONObject.optJSONObject("app_trans_dialog_status"));
            this.d = C635002Sz.LIZ(jSONObject.optJSONObject("app_time_lock_dialog_status"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.set1.act.ActivityJumpDialogStatus", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            this.a = -1;
            this.b = new HashMap();
            this.c = -1;
            this.d = new HashMap();
        }
    }
}
