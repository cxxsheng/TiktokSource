package X;

import android.webkit.WebResourceResponse;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0pqg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531550pqg {
    public static final /* synthetic */ int LIZ = 0;

    public static WebResourceResponse LIZIZ(String str) {
        boolean z;
        if (str != null) {
            try {
                File file = new File(str);
                if (file.exists() && !file.isDirectory()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    file = null;
                }
                if (file != null) {
                    return LIZJ(new FileInputStream(file), LIZ(str));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.hy.res2.ut.OfflineUtil", "lolocdis3res1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return null;
            }
        }
        Result.m1866constructorimpl(null);
        return null;
    }

    public static String LIZ(String str) {
        if (StringsKt__StringsJVMKt.endsWith$default(str, ".js", false, 2, null)) {
            return "application/x-javascript";
        }
        if (StringsKt__StringsJVMKt.endsWith$default(str, ".json", false, 2, null)) {
            return "application/json";
        }
        if (StringsKt__StringsJVMKt.endsWith$default(str, ".css", false, 2, null)) {
            return "text/css";
        }
        if (StringsKt__StringsJVMKt.endsWith$default(str, ".html", false, 2, null)) {
            return "text/html";
        }
        if (StringsKt__StringsJVMKt.endsWith$default(str, ".ico", false, 2, null)) {
            return "image/x-icon";
        }
        if (!StringsKt__StringsJVMKt.endsWith$default(str, ".jpeg", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(str, ".jpg", false, 2, null)) {
            if (StringsKt__StringsJVMKt.endsWith$default(str, ".png", false, 2, null)) {
                return "image/png";
            }
            if (StringsKt__StringsJVMKt.endsWith$default(str, ".gif", false, 2, null)) {
                return "image/gif";
            }
            if (StringsKt__StringsJVMKt.endsWith$default(str, ".woff", false, 2, null)) {
                return "font/woff";
            }
            if (StringsKt__StringsJVMKt.endsWith$default(str, ".svg", false, 2, null)) {
                return "image/svg+xml";
            }
            if (StringsKt__StringsJVMKt.endsWith$default(str, ".ttf", false, 2, null)) {
                return "font/ttf";
            }
            return "";
        }
        return "image/jpeg";
    }

    public static WebResourceResponse LIZJ(InputStream inputStream, String str) {
        if (inputStream != null) {
            try {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Origin", "*");
                if (Intrinsics.areEqual("font/ttf", str)) {
                    return new WebResourceResponse(str, "", CameraPositionSearchWaitTime.DEFAULT, "OK", map, inputStream);
                }
                WebResourceResponse webResourceResponse = new WebResourceResponse(str, "", inputStream);
                webResourceResponse.setResponseHeaders(map);
                return webResourceResponse;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.hy.res2.ut.OfflineUtil", "lolocres1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }
}
