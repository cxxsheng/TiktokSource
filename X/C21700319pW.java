package X;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.Trace;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.19pW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21700319pW {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL() {
        StringBuilder sb = new StringBuilder();
        for (String str : Build.SUPPORTED_ABIS) {
            sb.append(str);
            sb.append('#');
        }
        String lowerCase = sb.toString().toLowerCase(Locale.getDefault());
        if (TextUtils.isEmpty(lowerCase) || lowerCase.contains("x86") || !lowerCase.contains("arm")) {
            return false;
        }
        return true;
    }

    public static Method LIZIZ() {
        Method declaredMethod = null;
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                try {
                    Trace.beginSection("getAddAssetPathMethod1");
                    declaredMethod = AssetManager.class.getDeclaredMethod("addAssetPathAsSharedLibrary", String.class);
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.env3", "getAddAssetPathMethod", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                return declaredMethod;
            } finally {
            }
        }
        try {
            try {
                Trace.beginSection("getAddAssetPathMethod2");
                declaredMethod = AssetManager.class.getDeclaredMethod("addAssetPath", String.class);
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ly.we.uti.env3", "getAddAssetPathMethod", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            return declaredMethod;
        } finally {
        }
    }

    public static boolean LIZJ(Context context) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        String strLIZJ = TTWebContext.getInstance().getSdkSharedPrefs().LIZJ();
        if ((!Setting.LIZLLL().LIZJ("sdk_enable_background_download_ignore_wifitype", false) || (!TextUtils.isEmpty(strLIZJ) && new File(C21702719pu.LIZLLL(strLIZJ)).exists() && TTWebContext.LJIILL())) && ((networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"))) == null || networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() != 1)) {
            TTWebContext.getInstance();
            if (TTWebContext.LJIILIIL.get() == 0) {
                TTWebContext.getInstance().getSdkSharedPrefs().LJIILLIIL(EventType.DISABLED_BY_NO_WIFI);
                return false;
            }
        }
        TTWebContext.getInstance();
        AtomicInteger atomicInteger = TTWebContext.LJIILIIL;
        if (atomicInteger.get() > 0) {
            TTWebContext.getInstance();
            atomicInteger.getAndDecrement();
        } else {
            TTWebContext tTWebContext = TTWebContext.getInstance();
            tTWebContext.getClass();
            try {
                int iLJ = Setting.LIZLLL().LJ(0, "sdk_stable_times_for_app_start");
                if (iLJ > 0) {
                    if (tTWebContext.getSdkSharedPrefs().LIZIZ.getInt("start_time_by_version", 0) < iLJ) {
                        TTWebContext.getInstance().getSdkSharedPrefs().LJIILLIIL(EventType.DISABLED_BY_APP_NOT_STABLE);
                        return false;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.we.in.TTWebContext", "disableDownloadUntilStable", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error happened: ");
                sb.append(th);
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
        if ((Environment.getDataDirectory().getFreeSpace() / 1024) / 1024 > Setting.LIZLLL().LJ(150, "sdk_min_memory_size_needed")) {
            return true;
        }
        TTWebContext.getInstance().getSdkSharedPrefs().LJIILLIIL(EventType.DISABLED_BY_NO_MEMORY);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[hasDownloadEnv] disabled by memory limit: ");
        sb2.append((Environment.getDataDirectory().getFreeSpace() / 1024) / 1024);
        sb2.append("Mib < ");
        sb2.append(Setting.LIZLLL().LJ(150, "sdk_min_memory_size_needed"));
        sb2.append("Mib");
        C21704119q8.LIZIZ(StringBuilderCache.release(sb2));
        EventStatistics.LJI(EventType.DOWNLOAD_PROHIBITED_BY_MEMORY_LIMIT, Setting.LIZLLL().LJII("sdk_upto_so_versioncode"), false);
        return false;
    }

    public static boolean LIZ(Context context, String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            try {
                Trace.beginSection("addResource");
                Method methodLIZIZ = LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getAddAssetPathMethod m = ");
                sb.append(methodLIZIZ);
                C21704119q8.LIZLLL(StringBuilderCache.release(sb));
                if (methodLIZIZ != null) {
                    int iIntValue = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZIZ, context.getAssets(), new Object[]{str})).intValue();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("invoke ret = ");
                    sb2.append(iIntValue);
                    sb2.append(" , success for ");
                    sb2.append(context);
                    C21704119q8.LIZLLL(StringBuilderCache.release(sb2));
                    if (iIntValue > 0) {
                        z = true;
                    }
                    return z;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.env3", "addResource", "java/lang/Exception", ProfileManager.VERSION);
                C21704119q8.LIZ("[init host res] : invoke method error ! ", e.toString());
            }
            return false;
        } finally {
            Trace.endSection();
        }
    }
}
