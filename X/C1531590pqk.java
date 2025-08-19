package X;

import O.O;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.EventReport;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONException;

/* renamed from: X.0pqk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531590pqk {
    public final String LIZ;

    public final boolean LIZLLL() {
        boolean z;
        boolean z2;
        C0HRB c0hrbLJFF = C0HRB.LJFF();
        synchronized (c0hrbLJFF.LJFF) {
            z = true;
            Boolean bool = (Boolean) ((HashMap) c0hrbLJFF.LIZ).get(1);
            if (bool != null && !bool.booleanValue()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!c0hrbLJFF.LJ.get() || !z2) {
                z = false;
            }
        }
        return z;
    }

    public C1531590pqk(String str) {
        this.LIZ = str;
    }

    public final void LJ(String str) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.LIZ) && this.LIZ.equals(str)) {
                final String str2 = this.LIZ;
                if (LIZLLL()) {
                    C436690Gxc.LIZIZ().LIZ(new Runnable() { // from class: X.0HRC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            int i;
                            try {
                                String strLJII = C0HRB.LJFF().LJII();
                                if (!TextUtils.isEmpty(strLJII)) {
                                    new StringBuilder();
                                    String strC = O.C(strLJII, File.separator, "turing_latest_index_1");
                                    File file = new File(strC);
                                    if (file.exists()) {
                                        new StringBuilder();
                                        String strC2 = O.C(strC, "_temp");
                                        C0HPP.LIZLLL(new File(strC2));
                                        C0HRB.LJFF();
                                        File fileLJIIIIZZ = C0HRB.LJIIIIZZ(str2, strC2);
                                        if (fileLJIIIIZZ != null && fileLJIIIIZZ.exists()) {
                                            boolean zEquals = C0HPP.LJ(file).equals(C0HPP.LJ(fileLJIIIIZZ));
                                            if (!zEquals) {
                                                C0HPP.LIZLLL(new File(strC));
                                                C0HR9 c0hr9 = new C0HR9();
                                                c0hr9.LIZ = "captcha.zip";
                                                C0HRB.LJFF().LIZIZ(c0hr9);
                                                EventReport.LJIJJ(2, O.C("url=", str2));
                                            }
                                            C0HRB c0hrbLJFF = C0HRB.LJFF();
                                            synchronized (c0hrbLJFF.LJFF) {
                                                if (zEquals) {
                                                    i = 0;
                                                } else {
                                                    i = 3;
                                                }
                                                c0hrbLJFF.LJI = i;
                                                ((HashMap) c0hrbLJFF.LIZ).put(1, Boolean.valueOf(zEquals));
                                            }
                                            C0HPP.LIZLLL(new File(strC2));
                                            return;
                                        }
                                        return;
                                    }
                                    C0HRB.LJFF();
                                    C0HRB.LJIIIIZZ(str2, strC);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.bdt.ca.UrlInterceptor$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                EventReport.LJIJJ(4, O.C("url=", str2));
                            }
                        }
                    });
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.ca.UrlInterceptor", "lour", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final WebResourceResponse LIZJ(String str) {
        String path;
        String strLIZIZ;
        InputStream inputStreamLJIIIZ;
        try {
            if (TextUtils.isEmpty(str) || !LIZLLL()) {
                return null;
            }
            try {
                path = new URL(str).getPath();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.ca.UrlInterceptor", "gres2na", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (!TextUtils.isEmpty(path)) {
                int iLastIndexOf = path.lastIndexOf("/");
                if (iLastIndexOf >= 0) {
                    path = path.substring(iLastIndexOf + 1);
                }
            } else {
                path = null;
            }
            if (str.equals(this.LIZ)) {
                strLIZIZ = "text/html";
            } else {
                strLIZIZ = LIZIZ(path);
            }
            if (TextUtils.isEmpty(strLIZIZ) || (inputStreamLJIIIZ = C0HRB.LJFF().LJIIIZ(1, path)) == null) {
                return null;
            }
            WebResourceResponse webResourceResponseLIZ = LIZ(inputStreamLJIIIZ, strLIZIZ);
            Objects.toString(webResourceResponseLIZ);
            return webResourceResponseLIZ;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bdt.ca.UrlInterceptor", "int", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    public static String LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.endsWith(".js")) {
            return "application/javascript";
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

    public static WebResourceResponse LIZ(InputStream inputStream, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            HashMap map = new HashMap();
            map.put("Access-Control-Allow-Origin", "*");
            if ("font/ttf".equals(str)) {
                return new WebResourceResponse(str, "", CameraPositionSearchWaitTime.DEFAULT, "OK", map, inputStream);
            }
            WebResourceResponse webResourceResponse = new WebResourceResponse(str, "", inputStream);
            webResourceResponse.setResponseHeaders(map);
            return webResourceResponse;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.ca.UrlInterceptor", "buildLocalResponse", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
