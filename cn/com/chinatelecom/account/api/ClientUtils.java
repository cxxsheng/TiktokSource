package cn.com.chinatelecom.account.api;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import cn.com.chinatelecom.account.api.a.b;
import cn.com.chinatelecom.account.api.e.d;
import cn.com.chinatelecom.account.api.e.g;
import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.security.interfaces.RSAPublicKey;

/* loaded from: classes3.dex */
public final class ClientUtils {
    public static final String TAG = "ClientUtils";
    public static int sdkType = 0;

    public static String enrdata(String str, String str2) {
        try {
            return b.a(str, (RSAPublicKey) b.a(str2));
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static String getApiVersion() {
        return UPnP.VERSION;
    }

    public static String getCurrentNetworkType(Context context) {
        return g.f(context);
    }

    public static boolean getHealthy(Context context) {
        try {
            return d.d(context);
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getHealthy error ：");
            sb.append(th.getMessage());
            CtAuth.warn(str, StringBuilderCache.release(sb), th);
            return false;
        }
    }

    public static boolean getMacData() {
        try {
            return d.c();
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMacData error ：");
            sb.append(th.getMessage());
            CtAuth.warn(str, StringBuilderCache.release(sb), th);
            return false;
        }
    }

    public static String getMobileBrand() {
        return Build.BRAND;
    }

    public static String getModel() {
        return Build.MODEL;
    }

    public static boolean getNetSafe(Context context) {
        try {
            return d.c(context);
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getNetSafe error ：");
            sb.append(th.getMessage());
            CtAuth.warn(str, StringBuilderCache.release(sb), th);
            return false;
        }
    }

    public static String getOnlineType(Context context) {
        return g.g(context);
    }

    public static String getOperatorType(Context context) {
        return g.h(context);
    }

    public static String getOs() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getMobileBrand());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(getModel());
        sb.append("-A:");
        sb.append(Build.VERSION.RELEASE);
        return StringBuilderCache.release(sb);
    }

    public static String getPID() {
        String strSubstring = "";
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ThreadMethodProxy.currentThread().getId());
            sb.append("");
            sb.append(Process.myPid());
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease.length() <= 6) {
                return "ctacco";
            }
            strSubstring = strRelease.substring(0, 6);
            return strSubstring;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return strSubstring;
        }
    }

    public static int getSdkType() {
        return sdkType;
    }

    public static String getSdkVersion() {
        int i = sdkType;
        return i == 1 ? "SDK-HY-v3.8.12" : i == 2 ? "SDK-BIOM-v3.8.12" : "SDK-API-v3.8.12";
    }

    public static boolean getTimePass(Context context) {
        try {
            if (!d.b(context)) {
                if (!d.d()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getTimePass error ：");
            sb.append(th.getMessage());
            CtAuth.warn(str, StringBuilderCache.release(sb), th);
            return false;
        }
    }

    public static long getTp() {
        return System.currentTimeMillis();
    }

    public static boolean isJY() {
        return true;
    }

    public static boolean objChange(Object obj, String str) {
        try {
            return d.a(obj, str);
        } catch (Throwable th) {
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("objChange error ：");
            sb.append(th.getMessage());
            CtAuth.warn(str2, StringBuilderCache.release(sb), th);
            return false;
        }
    }

    public static void setSdkType(int i) {
        sdkType = i;
    }

    public static String strBuf() {
        try {
            return d.b().toString();
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("strBuf error ：");
            sb.append(th.getMessage());
            CtAuth.warn(str, StringBuilderCache.release(sb), th);
            return "";
        }
    }
}
