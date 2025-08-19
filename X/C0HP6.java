package X;

import android.content.Context;
import android.os.Build;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.InvocationTargetException;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: X.0HP6, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HP6 {
    public static int LIZ(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104014, statFs)) {
            return statFs.getBlockCount();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104014, statFs, objArr)) {
            return statFs.getBlockCount();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-129628858);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int blockCount = statFs.getBlockCount();
        heliosApiHook.postInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, Integer.valueOf(blockCount), extraInfo, true);
        return blockCount;
    }

    public static String LIZLLL() {
        try {
            Iterator it = Collections.list(DeviceInfoProxy.getNetworkInterfaces(TokenCert.with("bpea-auto_create_com_weibo_ssosdk_MfpBuilder_getMacAddr_java_net_NetworkInterface_getNetworkInterfaces"))).iterator();
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    byte[] hardwareAddress = DeviceInfoProxy.getHardwareAddress(networkInterface, TokenCert.with("bpea-auto_create_com_weibo_ssosdk_MfpBuilder_getMacAddr_java_net_NetworkInterface_getHardwareAddress"));
                    if (hardwareAddress != null) {
                        StringBuilder sb = new StringBuilder();
                        for (byte b : hardwareAddress) {
                            sb.append(String.format("%02X:", Byte.valueOf(b)));
                        }
                        if (sb.length() > 0) {
                            sb.deleteCharAt(sb.length() - 1);
                        }
                        return sb.toString();
                    }
                    return "";
                }
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static String LJI() {
        String serial = "";
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                serial = DeviceInfoProxy.getSerial(TokenCert.with("bpea-auto_create_com_weibo_ssosdk_MfpBuilder_getSerialNoForO_android_os_Build_getSerial"));
                return serial;
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return serial;
            }
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"ro.serialno", "unknown"});
        } catch (Exception unused) {
            return "";
        }
    }

    public static double LIZJ(Context context) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        try {
            objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.os.PowerProfile").getConstructor(Context.class).newInstance(context);
        } catch (Exception unused) {
            objNewInstance = null;
        }
        try {
            return ((Double) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.os.PowerProfile").getMethod("getAveragePower", String.class), objNewInstance, new Object[]{"battery.capacity"})).doubleValue();
        } catch (Exception unused2) {
            return 0.0d;
        }
    }

    public static String LJFF(Context context) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(String.valueOf(displayMetrics.widthPixels));
            sb.append("*");
            sb.append(String.valueOf(displayMetrics.heightPixels));
            return StringBuilderCache.release(sb);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String LIZIZ(Context context) {
        String str;
        StringBuilder sb = new StringBuilder();
        String packageName = context.getPackageName();
        if (!TextUtils.isEmpty(packageName) && packageName.contains("com.sina.weibo")) {
            str = "weibo";
        } else {
            str = "ssosdk";
        }
        sb.append(Build.MANUFACTURER);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(Build.MODEL);
        sb.append("__");
        sb.append(str);
        sb.append("__");
        try {
            sb.append("1.0".replaceAll("\\s+", "_"));
        } catch (Exception unused) {
            sb.append("unknown");
        }
        sb.append("__android__android");
        sb.append(Build.VERSION.RELEASE);
        return sb.toString();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(74:0|2|(2:140|3)|122|5|(1:7)|128|8|10|(1:12)|130|13|15|(1:17)|(2:136|18)|20|(1:22)|23|(1:25)|(2:138|26)|28|(1:30)|31|(1:33)|111|34|36|(1:38)|132|39|41|(1:43)|113|44|46|(1:48)|120|49|51|(1:53)|54|(1:56)|57|124|58|(1:60)(1:61)|62|(1:64)|65|126|66|(1:68)(1:69)|70|(1:72)|109|73|75|(1:77)|78|116|79|(5:81|(2:83|84)(2:89|(1:91))|118|103|104)|115|92|(1:94)|134|95|98|(1:100)|101|118|103|104|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01da, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01db, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
        r1 = "";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(android.content.Context r10) throws org.json.JSONException, java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HP6.LJ(android.content.Context):java.lang.String");
    }
}
