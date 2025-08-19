package X;

import O.O;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.05mg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1496305mg {
    @JvmStatic
    public static final void LIZ(String str, String str2, String str3, String exception) {
        String strC;
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (str != null && str.length() > 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                Uri uri = Uri.parse(str);
                new StringBuilder();
                strC = O.C(uri.getHost(), uri.getPath());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.imo4", "gmsc", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                strC = str;
            }
            jSONObject.put("url", strC);
            jSONObject.put("source", str2);
            jSONObject.put("schema", str);
            jSONObject.put("routeWay", str3);
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, exception);
            C1866710yZG.LJI("im_open_schema", jSONObject);
        }
    }
}
