package X;

import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* renamed from: X.0HXQ, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HXQ {
    public String LIZ = "";
    public int LIZIZ;

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZ;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return (iHashCode * 31) + this.LIZIZ;
    }

    public final JSONObject LIZJ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("method_name", this.LIZ);
            jSONObject.put("method_value", this.LIZIZ);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.be.Partner$Service$HwIntentHook", "tjstr", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return jSONObject;
        }
    }

    public static C0HXQ LIZIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C0HXQ c0hxq = new C0HXQ();
        String strOptString = jSONObject.optString("method_name");
        c0hxq.LIZ = strOptString;
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        c0hxq.LIZIZ = jSONObject.optInt("method_value");
        return c0hxq;
    }

    public final void LIZ(Intent intent) {
        if (intent != null && !TextUtils.isEmpty(this.LIZ)) {
            try {
                Method declaredMethod = Intent.class.getDeclaredMethod(this.LIZ, Integer.TYPE);
                declaredMethod.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, intent, new Object[]{Integer.valueOf(this.LIZIZ)});
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.be.Partner$Service$HwIntentHook", "hookIntent", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0HXQ)) {
            return false;
        }
        C0HXQ c0hxq = (C0HXQ) obj;
        String str = this.LIZ;
        if (str != null) {
            if (!str.equals(c0hxq.LIZ)) {
                return false;
            }
        } else if (c0hxq.LIZ != null) {
            return false;
        }
        if (this.LIZIZ == c0hxq.LIZIZ) {
            return true;
        }
        return false;
    }
}
