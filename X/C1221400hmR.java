package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0hmR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1221400hmR {
    public String LIZ;
    public JSONObject LIZIZ;

    public final String LIZIZ() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 0);
            jSONObject.put("__callback_id", this.LIZ);
            jSONObject.put("__params", this.LIZIZ);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fee63.we.Java2jsMsg", "tjstr", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LIZ(Object obj, String str) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new JSONObject();
            }
            try {
                this.LIZIZ.putOpt(str, obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fee63.we.Java2jsMsg", "pupar", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
