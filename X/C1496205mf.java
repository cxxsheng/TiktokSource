package X;

import O.O;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.05mf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1496205mf {
    @JvmStatic
    public static final void LIZ(String str, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (str != null && str.length() > 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                Uri uri = Uri.parse(str);
                new StringBuilder();
                str = O.C(uri.getHost(), uri.getPath());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.not.api.ut.not60", "gmsc", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            jSONObject.put("url", str);
            jSONObject.put("source", source);
            C1866710yZG.LJI("im_open_schema", jSONObject);
        }
    }
}
