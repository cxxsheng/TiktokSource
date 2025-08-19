package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.0B0H, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B0H {
    @JvmStatic
    public static final void LIZ(String str) {
        String queryParameter;
        if (str == null) {
            return;
        }
        try {
            Uri uri = Uri.parse(str);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                JSONObject jSONObject = new JSONObject();
                for (String str2 : queryParameterNames) {
                    if (str2 != null && (queryParameter = uri.getQueryParameter(str2)) != null) {
                        jSONObject.put(str2, queryParameter);
                    }
                }
                if (jSONObject.length() <= 0) {
                    return;
                }
                C1271880j5r c1271880j5rLIZIZ = C1271880j5r.LIZIZ();
                String path = uri.getPath();
                c1271880j5rLIZIZ.getClass();
                C1271880j5r.LJFF(path, jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.api.sec42", "paprorep", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
