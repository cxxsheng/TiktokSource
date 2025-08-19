package X;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.InputStream;
import java.util.HashMap;

/* renamed from: X.0pqh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1531560pqh implements InterfaceC1530200poV {
    public final boolean LIZ = true;

    public abstract void LIZ();

    public abstract void LIZJ();

    @Override // X.InterfaceC1530200poV
    public WebResourceResponse intercept(String str) {
        boolean zFind;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        LIZJ();
        if (!TextUtils.isEmpty("")) {
            try {
                zFind = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("").matcher(str).find();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.int11.bas37", "matur", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            zFind = false;
        }
        if (!zFind) {
            return null;
        }
        String strLIZIZ = LIZIZ(str);
        LIZ();
        return LIZLLL(null, strLIZIZ);
    }

    public String LIZIZ(String str) {
        if (str.endsWith(".js")) {
            return "application/x-javascript";
        }
        if (str.endsWith(".css")) {
            return "text/css";
        }
        if (str.endsWith(".html")) {
            return "text/html";
        }
        if (str.endsWith(".ico")) {
            return "image/x-icon";
        }
        if (!str.endsWith(".jpeg") && !str.endsWith(".jpg")) {
            if (str.endsWith(".png")) {
                return "image/png";
            }
            if (str.endsWith(".gif")) {
                return "image/gif";
            }
            if (str.endsWith(".woff")) {
                return "font/woff";
            }
            if (str.endsWith(".svg")) {
                return "image/svg+xml";
            }
            if (str.endsWith(".ttf")) {
                return "font/ttf";
            }
            return "";
        }
        return "image/jpeg";
    }

    public static WebResourceResponse LIZLLL(InputStream inputStream, String str) {
        if (inputStream != null) {
            try {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Origin", "*");
                if ("font/ttf".equals(str)) {
                    return new WebResourceResponse(str, "", CameraPositionSearchWaitTime.DEFAULT, "OK", map, inputStream);
                }
                WebResourceResponse webResourceResponse = new WebResourceResponse(str, "", inputStream);
                webResourceResponse.setResponseHeaders(map);
                return webResourceResponse;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.int11.bas37", "lolocres1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }
}
