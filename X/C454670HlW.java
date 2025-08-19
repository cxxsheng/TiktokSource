package X;

import android.text.TextUtils;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HlW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454670HlW {
    public static InterfaceC454680HlX LIZ;

    public static InterfaceC454680HlX LIZ() {
        if (LIZ == null) {
            synchronized (C454670HlW.class) {
                if (LIZ == null) {
                    try {
                        LIZ = (InterfaceC454680HlX) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.sdk.account.adapter.bpea.AccountSdkBpeaAdapter").newInstance();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.ac.bp.BpeaManager", "gins1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        return LIZ;
    }

    public static Object LIZIZ(Object... objArr) {
        boolean z;
        if (!TextUtils.isEmpty("CookieManager") && !TextUtils.isEmpty("getCookie")) {
            if (LIZ() != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return LIZ().invokeDeviceInfoApi(null, "CookieManager", "getCookie", "bpea-account_request_api", objArr);
            }
            try {
                CookieManager cookieManager = CookieManager.getInstance();
                if (cookieManager != null) {
                    return cookieManager.getCookie((String) objArr[0]);
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.ac.bp.BpeaManager", "directInvoke", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            }
        }
        return null;
    }
}
