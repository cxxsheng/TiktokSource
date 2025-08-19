package X;

import android.webkit.WebResourceResponse;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.InputStream;
import java.util.HashMap;

/* renamed from: X.0pqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531570pqi {
    public static WebResourceResponse LIZ(InputStream inputStream, String str, String str2) {
        if (inputStream != null) {
            try {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Origin", "*");
                map.put("Content-Type", str);
                if ("font/ttf".equals(str)) {
                    return new WebResourceResponse(str, str2, CameraPositionSearchWaitTime.DEFAULT, "OK", map, inputStream);
                }
                WebResourceResponse webResourceResponse = new WebResourceResponse(str, str2, inputStream);
                webResourceResponse.setResponseHeaders(map);
                return webResourceResponse;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.falconx.ut.WebResourceUtils", "gres1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }
}
