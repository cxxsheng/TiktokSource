package X;

import android.content.Context;
import android.os.Build;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qBT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1544440qBT {
    @JvmStatic
    public static C0W9Z LIZ(C1543710qAI c1543710qAI) {
        return new C0W9Z(c1543710qAI.LIZ, c1543710qAI.LIZIZ, c1543710qAI.LIZJ, c1543710qAI.LIZLLL);
    }

    @JvmStatic
    public static void LIZIZ(Context context) throws JSONException {
        String versionName;
        String updateVersion;
        if (C1544450qBU.LIZ.compareAndSet(false, true)) {
            C0W9R c0w9r = C0W9R.LJI;
            if (c0w9r.LIZJ == null) {
                c0w9r.LIZJ = context.getApplicationContext();
            }
            c0w9r.LIZ();
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                JSONObject jSONObjectPutOpt = new JSONObject().putOpt("sdk_aid", 8433).putOpt("sdk_version", "0.3.11").putOpt("sdk_name", "security_ad");
                IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
                String str = "";
                if (iHostContextDepend == null || (versionName = iHostContextDepend.getVersionName()) == null) {
                    versionName = "";
                }
                JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt(Constants.EXTRA_KEY_APP_VERSION, versionName);
                IHostContextDepend iHostContextDepend2 = C1544500qBZ.LIZLLL;
                if (iHostContextDepend2 != null && (updateVersion = iHostContextDepend2.getUpdateVersion()) != null) {
                    str = updateVersion;
                }
                iAppLogDepend.onEventV3Json("sdk_session_launch", jSONObjectPutOpt2.putOpt("update_version_code", str).putOpt("os_version", String.valueOf(Build.VERSION.SDK_INT)));
            }
        }
    }
}
