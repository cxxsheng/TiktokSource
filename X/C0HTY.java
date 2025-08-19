package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0HTY, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HTY {
    public String LIZ;
    public Bundle LIZIZ;

    public final void LIZJ() {
        try {
            JSONObject jSONObject = new JSONObject();
            Bundle bundle = this.LIZIZ;
            if (bundle != null) {
                for (String str : bundle.keySet()) {
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put(str, this.LIZIZ.get(str));
                    }
                }
            }
            C0HTZ.onEvent(this.LIZ, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ac.sha.dat.tea1", "mo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LIZIZ(String str) {
        this.LIZ = str;
        LIZ("uc_login", "params_for_special");
    }

    public final void LIZ(Object obj, String str) {
        if (this.LIZIZ == null) {
            this.LIZIZ = new Bundle();
        }
        try {
            this.LIZIZ.putString(str, obj.toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ac.sha.dat.tea1", "appar", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
