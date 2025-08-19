package com.amap.api.col.s;

import O.O;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Xml;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.security.MessageDigest;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes41.dex */
public final class bo {
    public static String A = "";
    public static String B = "";
    public static boolean C = false;
    public static boolean D = false;
    public static String E = "";
    public static boolean F = false;
    public static boolean G = false;
    public static long H = 0;
    public static int I = 0;

    /* renamed from: J, reason: collision with root package name */
    public static String f5148J = null;
    public static String K = "";
    public static boolean L = true;
    public static boolean M = false;
    public static String N = "";

    /* renamed from: O, reason: collision with root package name */
    public static boolean f5149O = false;
    public static int P = -1;
    public static boolean Q = false;
    public static int R = -1;
    public static boolean S = false;
    public static volatile b T = null;
    public static String a = "";
    public static String b = "";
    public static volatile boolean c = true;
    public static boolean d = false;
    public static String e = "";
    public static boolean f = false;
    public static a g = null;
    public static int h = -1;
    public static String i = "";
    public static String j = "";
    public static String k = null;
    public static boolean l = false;

    /* renamed from: m, reason: collision with root package name */
    public static volatile boolean f5150m = false;
    public static String n = "";
    public static boolean o = false;
    public static boolean p = false;
    public static boolean q = false;
    public static String r = "";
    public static String s = "";

    /* renamed from: t, reason: collision with root package name */
    public static boolean f5151t = false;
    public static boolean u = false;
    public static String v = "";
    public static boolean w = false;
    public static String x = "";
    public static boolean y = false;
    public static String z = "";

    public interface a {
        df a(byte[] bArr, Map<String, String> map);

        String a();

        String a(Context context, String str);

        String a(String str, String str2, String str3, String str4);

        Map<String, String> b();
    }

    /* renamed from: com_amap_api_col_s_bo_-1989785119_android_os_StatFs_getBlockCount, reason: not valid java name */
    public static int m181x351cf365(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104014, statFs)) {
            return statFs.getBlockCount();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104014, statFs, objArr)) {
            return statFs.getBlockCount();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-1989785119);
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

    /* renamed from: com_amap_api_col_s_bo_-1989785119_android_os_StatFs_getBlockCountLong, reason: not valid java name */
    public static long m182xad1ef381(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104015, statFs)) {
            return statFs.getBlockCountLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104015, statFs, objArr)) {
            return statFs.getBlockCountLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(-1989785119);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long blockCountLong = statFs.getBlockCountLong();
        heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, Long.valueOf(blockCountLong), extraInfo, true);
        return blockCountLong;
    }

    public static String com_amap_api_col_s_bo_1852283239_android_telephony_TelephonyManager_getSimOperatorName(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102147, telephonyManager)) {
            return telephonyManager.getSimOperatorName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102147, telephonyManager, objArr)) {
            return telephonyManager.getSimOperatorName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1852283239);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102147, "android/telephony/TelephonyManager", "getSimOperatorName", telephonyManager, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102147, "android/telephony/TelephonyManager", "getSimOperatorName", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String simOperatorName = telephonyManager.getSimOperatorName();
        heliosApiHook.postInvoke(102147, "android/telephony/TelephonyManager", "getSimOperatorName", telephonyManager, objArr, simOperatorName, extraInfo, true);
        return simOperatorName;
    }

    public static String com_amap_api_col_s_bo_1852283272_android_provider_Settings$System_getString(ContentResolver contentResolver, String str) {
        if (HeliosOptimize.shouldSkip(102003, Settings.System.class)) {
            return Settings.System.getString(contentResolver, str);
        }
        Object[] objArr = {contentResolver, str};
        if (HeliosOptimize.shouldSkip(102003, Settings.System.class, objArr)) {
            return Settings.System.getString(contentResolver, str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(1852283272);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102003, "android/provider/Settings$System", "getString", Settings.System.class, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102003, "android/provider/Settings$System", "getString", Settings.System.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String string = Settings.System.getString(contentResolver, str);
        heliosApiHook.postInvoke(102003, "android/provider/Settings$System", "getString", Settings.System.class, objArr, string, extraInfo, true);
        return string;
    }

    public static int com_amap_api_col_s_bo_2042297423_android_telephony_TelephonyManager_getSimState(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102048, telephonyManager)) {
            return telephonyManager.getSimState();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102048, telephonyManager, objArr)) {
            return telephonyManager.getSimState();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(2042297423);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102048, "android/telephony/TelephonyManager", "getSimState", telephonyManager, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : telephonyManager.getSimState();
    }

    public static /* synthetic */ boolean h() {
        p = true;
        return true;
    }

    public static a c() {
        return g;
    }

    public static String a() {
        return k;
    }

    public static String[] d() {
        return new String[]{"", ""};
    }

    public static String b() {
        try {
            if (!TextUtils.isEmpty(e)) {
                return e;
            }
            a aVar = g;
            if (aVar == null) {
                return "";
            }
            return aVar.a();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String f() {
        if (!TextUtils.isEmpty(f5148J)) {
            return f5148J;
        }
        String property = System.getProperty("os.arch");
        f5148J = property;
        return property;
    }

    public static void g() {
        P = -1;
        Q = false;
        R = -1;
        S = false;
        N = "";
        f5149O = false;
        x = "";
        y = false;
    }

    public static long e() {
        long j2 = H;
        if (j2 != 0) {
            return j2;
        }
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath());
            H = ((m182xad1ef381(statFs) * statFs.getBlockSizeLong()) / Config.DEFAULT_MAX_FILE_LENGTH) + ((m182xad1ef381(statFs2) * statFs2.getBlockSizeLong()) / Config.DEFAULT_MAX_FILE_LENGTH);
        } catch (Throwable unused) {
        }
        return H;
    }

    public static class c implements ServiceConnection {
        public static String a;
        public AsyncContext _async_context;
        public Context b;
        public int c;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_amap_api_col_s_bo$c_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        private String a() {
            try {
                if (!TextUtils.isEmpty(a)) {
                    return a;
                }
                byte[] bArrDigest = MessageDigest.getInstance(bw.c("IU0hBMQ")).digest(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.b.getPackageManager(), this.b.getPackageName(), 64).signatures[0].toByteArray());
                StringBuffer stringBuffer = new StringBuffer();
                for (byte b : bArrDigest) {
                    stringBuffer.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                }
                String string = stringBuffer.toString();
                if (!TextUtils.isEmpty(string)) {
                    a = string;
                }
                return string;
            } catch (Throwable unused) {
                return "";
            }
        }

        public c(Context context, int i) {
            this.b = context;
            this.c = i;
        }

        public final void com_amap_api_col_s_bo$c_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                int i = this.c;
                if (i != 2) {
                    if (i != 4) {
                        if (i == 5) {
                            parcelObtain.writeInterfaceToken(bw.c("KY29tLmhleXRhcC5vcGVuaWQuSU9wZW5JRA"));
                            parcelObtain.writeString(this.b.getPackageName());
                            parcelObtain.writeString(a());
                            parcelObtain.writeString(bw.c("IT1VJRA"));
                        }
                    }
                    parcelObtain.writeInterfaceToken(bw.c("UY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuSURldmljZUlkU2VydmljZQ"));
                } else {
                    parcelObtain.writeInterfaceToken(bw.c("UY29tLnVvZGlzLm9wZW5kZXZpY2UuYWlkbC5PcGVuRGV2aWNlSWRlbnRpZmllclNlcnZpY2U"));
                }
                iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                String unused = bo.n = parcelObtain2.readString();
            } catch (Throwable th) {
                try {
                    ci.a(th, "oac", String.valueOf(this.c));
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }

    public static int m(Context context) {
        try {
            return J(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static int n(Context context) {
        try {
            return H(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String t(Context context) {
        try {
            return F(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String v(Context context) {
        try {
            return G(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static ConnectivityManager I(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    public static TelephonyManager K(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static String b(Context context) {
        try {
            return G(context);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }

    public static int d(Context context) {
        try {
            return J(context);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return -1;
        }
    }

    public static int e(Context context) {
        try {
            return H(context);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return -1;
        }
    }

    public static String f(Context context) {
        try {
            return F(context);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }

    public static boolean E(Context context) {
        int iCom_amap_api_col_s_bo_2042297423_android_telephony_TelephonyManager_getSimState;
        TelephonyManager telephonyManagerK = K(context);
        if (telephonyManagerK == null || (iCom_amap_api_col_s_bo_2042297423_android_telephony_TelephonyManager_getSimState = com_amap_api_col_s_bo_2042297423_android_telephony_TelephonyManager_getSimState(telephonyManagerK)) == 0 || iCom_amap_api_col_s_bo_2042297423_android_telephony_TelephonyManager_getSimState == 1) {
            return false;
        }
        return true;
    }

    public static void a(a aVar) {
        if (g == null) {
            g = aVar;
        }
    }

    public static String x(Context context) {
        try {
            String strB = co.b(context, "Alvin2", "UTDID2", "");
            if (TextUtils.isEmpty(strB)) {
                return co.b(context, "Alvin2", "UTDID", "");
            }
            return strB;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String G(Context context) {
        if (f5149O) {
            return N;
        }
        P(context);
        if (!c(context, bw.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return N;
        }
        TelephonyManager telephonyManagerK = K(context);
        if (telephonyManagerK == null) {
            return N;
        }
        String strCom_amap_api_col_s_bo_1852283239_android_telephony_TelephonyManager_getSimOperatorName = com_amap_api_col_s_bo_1852283239_android_telephony_TelephonyManager_getSimOperatorName(telephonyManagerK);
        N = strCom_amap_api_col_s_bo_1852283239_android_telephony_TelephonyManager_getSimOperatorName;
        if (TextUtils.isEmpty(strCom_amap_api_col_s_bo_1852283239_android_telephony_TelephonyManager_getSimOperatorName)) {
            N = DeviceInfoProxy.getNetworkOperatorName(telephonyManagerK, TokenCert.with("bpea-auto_create_com_amap_api_col_s_bo_G_android_telephony_TelephonyManager_getNetworkOperatorName"));
        }
        f5149O = true;
        return N;
    }

    public static int H(Context context) {
        if (Q) {
            return P;
        }
        P(context);
        if (context != null && c(context, bw.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF"))) {
            ConnectivityManager connectivityManagerI = I(context);
            if (connectivityManagerI == null) {
                return P;
            }
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManagerI);
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
                Q = true;
                return P;
            }
            int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
            P = type;
            Q = true;
            return type;
        }
        return P;
    }

    public static int J(Context context) {
        if (S) {
            return R;
        }
        P(context);
        if (!c(context, bw.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return R;
        }
        TelephonyManager telephonyManagerK = K(context);
        if (telephonyManagerK == null) {
            return R;
        }
        int iIntValue = DeviceInfoProxy.getNetworkType(telephonyManagerK, TokenCert.with("bpea-auto_create_com_amap_api_col_s_bo_J_android_telephony_TelephonyManager_getNetworkType")).intValue();
        R = iIntValue;
        S = true;
        return iIntValue;
    }

    public static String L(Context context) {
        String strM;
        if (!c) {
            return "";
        }
        try {
            strM = M(context);
        } catch (Throwable unused) {
            strM = null;
        }
        if (TextUtils.isEmpty(strM)) {
            c = false;
            return "";
        }
        try {
            byte[] bytes = bw.c("MAAAAAAAAAAAAAAAAAAAAAA").getBytes("UTF-8");
            return new String(bp.a(bw.c("HYW1hcGFkaXVhbWFwYWRpdWFtYXBhZGl1YW1hcGFkaXU").getBytes("UTF-8"), bp.b(strM), bytes), "UTF-8");
        } catch (Throwable unused2) {
            c = false;
            return "";
        }
    }

    public static String M(Context context) {
        String strN;
        try {
            strN = N(context);
        } catch (Throwable unused) {
            strN = "";
        }
        if (!TextUtils.isEmpty(strN)) {
            return strN;
        }
        if (context == null) {
            return "";
        }
        return KevaSpAopHook.getSharedPreferences(context, bw.c("SU2hhcmVkUHJlZmVyZW5jZUFkaXU"), 0).getString(bs.a(bw.c("RYW1hcF9kZXZpY2VfYWRpdQ")), "");
    }

    public static synchronized b P(Context context) {
        if (T == null) {
            if (context == null) {
                return null;
            }
            b bVar = new b();
            T = bVar;
            bVar.a(context.getApplicationContext());
        }
        return T;
    }

    public static String a(final Context context) {
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        if (context == null) {
            return "";
        }
        String strL = L(context);
        b = strL;
        if (!TextUtils.isEmpty(strL)) {
            return b;
        }
        if (c() == null || f5150m) {
            return "";
        }
        f5150m = true;
        ed.a().b(new ee() { // from class: com.amap.api.col.s.bo.1
            public CallbackRunnable _d_p;

            @Override // com.amap.api.col.s.ee
            public final void a() {
                try {
                    Map<String, String> mapB = bo.g.b();
                    String strA = bo.g.a(bo.h(context), "", "", bo.t(context));
                    if (TextUtils.isEmpty(strA)) {
                        return;
                    }
                    cz.a();
                    String strA2 = bo.g.a(context, new String(cz.a(bo.g.a(strA.getBytes(), mapB)).a));
                    if (!TextUtils.isEmpty(strA2)) {
                        bo.b = strA2;
                    }
                } catch (Throwable unused) {
                }
            }
        });
        return "";
    }

    public static String c(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            String strT = t(context);
            if (strT == null || strT.length() < 5) {
                return "";
            }
            return strT.substring(3, 5);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }

    public static String g(final Context context) {
        if (o) {
            return "";
        }
        if (!TextUtils.isEmpty(n)) {
            return n;
        }
        if (p) {
            return n;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            ed.a().b(new ee() { // from class: com.amap.api.col.s.bo.2
                public CallbackRunnable _d_p;

                @Override // com.amap.api.col.s.ee
                public final void a() {
                    bo.B(context);
                    bo.h();
                }
            });
            return n;
        }
        p = true;
        return B(context);
    }

    public static String j(Context context) {
        if (!TextUtils.isEmpty(r)) {
            return r;
        }
        if (u) {
            return r;
        }
        try {
            String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(context.getContentResolver(), bw.c(new String(cf.a(13))));
            r = strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString;
            u = true;
            if (strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString == null) {
                return "";
            }
            return strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString;
        } catch (Throwable unused) {
            return r;
        }
    }

    public static String l(Context context) {
        TelephonyManager telephonyManagerK;
        if (y) {
            return x;
        }
        try {
            P(context);
            telephonyManagerK = K(context);
        } catch (Throwable unused) {
        }
        if (telephonyManagerK == null) {
            return x;
        }
        String networkOperator = telephonyManagerK.getNetworkOperator();
        if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
            x = networkOperator.substring(3);
            y = true;
            return x;
        }
        y = true;
        return x;
    }

    public static String p(Context context) {
        ConnectivityManager connectivityManagerI;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        try {
            if (!c(context, bw.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) || (connectivityManagerI = I(context)) == null || (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManagerI)) == null) {
                return "";
            }
            return networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getTypeName();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String q(Context context) {
        try {
            String strR = r(context);
            try {
                if (TextUtils.isEmpty(strR)) {
                    strR = a(context);
                }
                if (TextUtils.isEmpty(strR)) {
                    strR = h(context);
                }
                if (TextUtils.isEmpty(strR)) {
                    strR = g(context);
                }
                if (TextUtils.isEmpty(strR)) {
                    strR = j(context);
                }
                if (TextUtils.isEmpty(strR)) {
                    strR = D(context);
                    return strR;
                }
                return strR;
            } catch (Throwable unused) {
                return strR;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static int u(Context context) {
        int i2 = I;
        if (i2 != 0) {
            return i2;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return 0;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        int i3 = ((int) (memoryInfo.totalMem / 1024)) / 1024;
        I = i3;
        return i3;
    }

    public static String z(Context context) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(bw.c("WY29tLmFuZHJvaWQuaWQuaW1wbC5JZFByb3ZpZGVySW1wbA"));
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(bw.c("MZ2V0T0FJRA"), Context.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance(), new Object[]{context});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                String str = (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                n = str;
                return str;
            }
        } catch (Throwable th) {
            ci.a(th, "oa", "xm");
            o = true;
        }
        return n;
    }

    public static class b {
        public static Context a;
        public static BroadcastReceiver b;
        public static ConnectivityManager c;
        public static NetworkRequest d;
        public static ConnectivityManager.NetworkCallback e;

        public final void a(Context context) {
            if (Build.VERSION.SDK_INT < 24) {
                if (context != null && b == null) {
                    b = new BroadcastReceiver() { // from class: com.amap.api.col.s.bo.b.1
                        public AsyncContext _async_context;

                        public final void com_amap_api_col_s_bo$b$1_fork_by_transmit_onReceive(Context context2, Intent intent) {
                            com_amap_api_col_s_bo$b$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context2, intent);
                        }

                        @Override // android.content.BroadcastReceiver
                        public final void onReceive(Context context2, Intent intent) {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                com_amap_api_col_s_bo$b$1_fork_by_transmit_onReceive(context2, intent);
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }

                        public final void com_amap_api_col_s_bo$b$1__onReceive$___twin___(Context context2, Intent intent) {
                            if (bw.c("WYW5kcm9pZC5uZXQuY29ubi5DT05ORUNUSVZJVFlfQ0hBTkdF").equals(intent.getAction())) {
                                bo.g();
                            }
                        }

                        public static void com_amap_api_col_s_bo$b$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass1 anonymousClass1, Context context2, Intent intent) {
                            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                            LocationManagerLancet.dealWithLocationEnableChanged(intent);
                            com_amap_api_col_s_bo$b$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass1, context2, intent);
                        }

                        public static void com_amap_api_col_s_bo$b$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass1 anonymousClass1, Context context2, Intent intent) {
                            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                PlayerJatoHelper.onReceiverReceive();
                            }
                            anonymousClass1.com_amap_api_col_s_bo$b$1__onReceive$___twin___(context2, intent);
                        }
                    };
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction(bw.c("WYW5kcm9pZC5uZXQuY29ubi5DT05ORUNUSVZJVFlfQ0hBTkdF"));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, b, intentFilter);
                    return;
                }
                return;
            }
            if (bo.c(context, bw.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && context != null && c == null) {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                c = connectivityManager;
                if (connectivityManager != null) {
                    d = new NetworkRequest.Builder().addCapability(0).addCapability(1).build();
                    ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.amap.api.col.s.bo.b.2
                        public AsyncContext _async_context;

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public final void onAvailable(Network network) {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                com_amap_api_col_s_bo$b$2_fork_by_transmit_onAvailable(network);
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }

                        public final void com_amap_api_col_s_bo$b$2_fork_by_transmit_onAvailable(Network network) {
                            super.onAvailable(network);
                            bo.g();
                        }

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public final void onLost(Network network) {
                            super.onLost(network);
                            bo.g();
                        }
                    };
                    e = networkCallback;
                    c.registerNetworkCallback(d, networkCallback);
                    a = context;
                }
            }
        }
    }

    public static String A(Context context) {
        try {
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), Uri.parse(bw.c("QY29udGVudDovL2NvbS52aXZvLnZtcy5JZFByb3ZpZGVyL0lkZW50aWZpZXJJZC9PQUlE")), null, null, null, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                    int columnCount = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= columnCount) {
                            break;
                        }
                        if (bw.c("IdmFsdWU").equals(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnName(i2))) {
                            n = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(i2);
                            break;
                        }
                        i2++;
                    }
                }
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
        } catch (Throwable th) {
            o = true;
            ci.a(th, "oa", "vivo");
        }
        return n;
    }

    public static String D(Context context) {
        if (!TextUtils.isEmpty(E)) {
            return E;
        }
        try {
            String strB = co.b(context, "open_common", "a1", "");
            if (TextUtils.isEmpty(strB)) {
                E = O.C("amap", UUID.randomUUID().toString().replace("_", "").toLowerCase());
                SharedPreferences.Editor editorA = co.a(context, "open_common");
                co.a(editorA, "a1", bw.b(E));
                co.a(editorA);
            } else {
                E = bw.c(strB);
            }
        } catch (Throwable unused) {
        }
        return E;
    }

    public static String F(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        boolean zE = E(context);
        if (L != zE) {
            if (zE) {
                K = "";
                M = false;
            }
            L = zE;
        }
        String str = K;
        if (str != null && !"".equals(str)) {
            return K;
        }
        if (M) {
            return K;
        }
        if (!L) {
            return "";
        }
        if (!c(context, bw.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return K;
        }
        TelephonyManager telephonyManagerK = K(context);
        if (telephonyManagerK == null) {
            return "";
        }
        Method methodA = bw.a(telephonyManagerK.getClass(), "UZ2V0U3Vic2NyaWJlcklk", (Class<?>[]) new Class[0]);
        if (methodA != null) {
            K = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodA, telephonyManagerK, new Object[0]);
        }
        if (K == null) {
            K = "";
        }
        M = true;
        return K;
    }

    public static String O(Context context) {
        try {
            StorageManager storageManager = (StorageManager) context.getSystemService("storage");
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(bw.c("SYW5kcm9pZC5vcy5zdG9yYWdlLlN0b3JhZ2VWb2x1bWU"));
            Method method = storageManager.getClass().getMethod(bw.c("MZ2V0Vm9sdW1lTGlzdA"), new Class[0]);
            Method method2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(bw.c("FZ2V0UGF0aA"), new Class[0]);
            Method method3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(bw.c("DaXNSZW1vdmFibGU"), new Class[0]);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, storageManager, new Object[0]);
            int length = Array.getLength(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            for (int i2 = 0; i2 < length; i2++) {
                Object obj = Array.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, i2);
                String str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, obj, new Object[0]);
                if (!((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method3, obj, new Object[0])).booleanValue()) {
                    return str;
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String h(Context context) {
        String str;
        if (q) {
            String str2 = a;
            if (str2 == null) {
                return "";
            }
            return str2;
        }
        try {
            str = a;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return a;
        }
        if (c(context, bw.c("WYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFVFRJTkdT"))) {
            a = com_amap_api_col_s_bo_1852283272_android_provider_Settings$System_getString(context.getContentResolver(), "mqBRboGZkQPcAkyk");
        }
        if (!TextUtils.isEmpty(a)) {
            q = true;
            return a;
        }
        try {
            String strX = x(context);
            a = strX;
            if (!TextUtils.isEmpty(strX)) {
                q = true;
                return a;
            }
        } catch (Throwable unused2) {
        }
        try {
            a = y(context);
            q = true;
        } catch (Throwable unused3) {
        }
        String str3 = a;
        if (str3 == null) {
            return "";
        }
        return str3;
    }

    public static String i(Context context) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            return "";
        }
        if (!TextUtils.isEmpty(s)) {
            return s;
        }
        if (f5151t) {
            return s;
        }
        if (!c(context, bw.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return "";
        }
        if (i2 >= 26) {
            String str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(bw.a(Build.class, "MZ2V0U2VyaWFs", (Class<?>[]) new Class[0]), Build.class, new Object[0]);
            f5151t = true;
            return str;
        }
        s = DeviceInfoProxy.getSerial(TokenCert.with("bpea-auto_create_com_amap_api_col_s_bo_i_android_os_Build_SERIAL"));
        f5151t = true;
        String str2 = s;
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public static String k(Context context) {
        if (Build.VERSION.SDK_INT < 30 || context.getApplicationInfo().targetSdkVersion < 30) {
            try {
                String str = v;
                if (str != null && !"".equals(str)) {
                    return v;
                }
                if (w) {
                    return v;
                }
                if (!c(context, bw.c("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF"))) {
                    return v;
                }
                WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
                if (wifiManager == null) {
                    return "";
                }
                v = DeviceInfoProxy.getMacAddress(DeviceInfoProxy.getConnectionInfo(wifiManager, TokenCert.with("bpea-auto_create_com_amap_api_col_s_bo_k_android_net_wifi_WifiManager_getConnectionInfo")), TokenCert.with("bpea-auto_create_com_amap_api_col_s_bo_k_android_net_wifi_WifiInfo_getMacAddress"));
                if (bw.c("YMDI6MDA6MDA6MDA6MDA6MDA").equals(v) || bw.c("YMDA6MDA6MDA6MDA6MDA6MDA").equals(v)) {
                    v = C(context);
                }
                w = true;
            } catch (Throwable unused) {
            }
        }
        return v;
    }

    public static String o(Context context) {
        String str;
        StringBuilder sb;
        try {
            str = z;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return z;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return "";
        }
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        if (i3 > i2) {
            sb = StringBuilderCache.get();
            sb.append(i2);
            sb.append("*");
            sb.append(i3);
        } else {
            sb = StringBuilderCache.get();
            sb.append(i3);
            sb.append("*");
            sb.append(i2);
        }
        z = StringBuilderCache.release(sb);
        return z;
    }

    public static String r(Context context) {
        int i2;
        try {
            i2 = Build.VERSION.SDK_INT;
        } catch (Throwable unused) {
        }
        if (i2 >= 29) {
            return "";
        }
        String str = A;
        if (str != null && !"".equals(str)) {
            return A;
        }
        if (F) {
            return A;
        }
        if (!c(context, bw.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return A;
        }
        TelephonyManager telephonyManagerK = K(context);
        if (telephonyManagerK == null) {
            return "";
        }
        Method methodA = bw.a(telephonyManagerK.getClass(), "QZ2V0RGV2aWNlSWQ", (Class<?>[]) new Class[0]);
        if (i2 >= 26) {
            methodA = bw.a(telephonyManagerK.getClass(), "QZ2V0SW1laQ==", (Class<?>[]) new Class[0]);
        }
        if (methodA != null) {
            A = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodA, telephonyManagerK, new Object[0]);
        }
        if (A == null) {
            A = "";
        }
        F = true;
        return A;
    }

    public static String s(Context context) {
        String str;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            return "";
        }
        try {
            str = B;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return B;
        }
        if (!c(context, bw.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return B;
        }
        TelephonyManager telephonyManagerK = K(context);
        if (telephonyManagerK == null) {
            return "";
        }
        if (G) {
            return B;
        }
        if (i2 >= 26) {
            Method methodA = bw.a(telephonyManagerK.getClass(), "QZ2V0TWVpZA==", (Class<?>[]) new Class[0]);
            if (methodA != null) {
                B = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodA, telephonyManagerK, new Object[0]);
            }
            if (B == null) {
                B = "";
            }
            G = true;
        }
        return B;
    }

    public static String B(Context context) {
        String strC = bw.c("IeGlhb21p");
        String str = Build.MANUFACTURER;
        if (!strC.equalsIgnoreCase(str)) {
            String strC2 = bw.c("IeGlhb21p");
            String str2 = Build.BRAND;
            if (!strC2.equalsIgnoreCase(str2) && !bw.c("IUkVETUk=").equalsIgnoreCase(str) && !bw.c("IUkVETUk=").equalsIgnoreCase(str2)) {
                if (!bw.c("Idml2bw").equalsIgnoreCase(str) && !bw.c("Idml2bw").equalsIgnoreCase(str2)) {
                    if (!bw.c("IaHVhd2Vp").equalsIgnoreCase(str) && !bw.c("IaHVhd2Vp").equalsIgnoreCase(str2) && !bw.c("ISE9OT1I=").equalsIgnoreCase(str)) {
                        if (!bw.c("Mc2Ftc3VuZw").equalsIgnoreCase(str) && !bw.c("Mc2Ftc3VuZw").equalsIgnoreCase(str2)) {
                            if (!bw.c("IT1BQTw").equalsIgnoreCase(str) && !bw.c("IT1BQTw").equalsIgnoreCase(str2) && !bw.c("MT25lUGx1cw").equalsIgnoreCase(str) && !bw.c("MT25lUGx1cw").equalsIgnoreCase(str2) && !bw.c("IUkVBTE1F").equalsIgnoreCase(str2)) {
                                o = true;
                                return n;
                            }
                            return a(context, 5);
                        }
                        return a(context, 4);
                    }
                    return a(context, 2);
                }
                return A(context);
            }
        }
        return z(context);
    }

    public static String C(Context context) {
        byte[] hardwareAddress;
        try {
            Iterator it = Collections.list(DeviceInfoProxy.getNetworkInterfaces(TokenCert.with("bpea-auto_create_com_amap_api_col_s_bo_C_java_net_NetworkInterface_getNetworkInterfaces"))).iterator();
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    if (Build.VERSION.SDK_INT < 30 || context.getApplicationInfo().targetSdkVersion < 30) {
                        hardwareAddress = DeviceInfoProxy.getHardwareAddress(networkInterface, TokenCert.with("bpea-auto_create_com_amap_api_col_s_bo_C_java_net_NetworkInterface_getHardwareAddress"));
                    } else {
                        hardwareAddress = null;
                    }
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (byte b2 : hardwareAddress) {
                        String upperCase = Integer.toHexString(b2 & 255).toUpperCase();
                        if (upperCase.length() == 1) {
                            sb.append("0");
                        }
                        sb.append(upperCase);
                        sb.append(Constants.COLON_SEPARATOR);
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static String N(Context context) {
        RandomAccessFile randomAccessFile;
        ByteArrayOutputStream byteArrayOutputStream;
        String str;
        String[] strArrSplit;
        if (!c(context, bw.c("EYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfRVhURVJOQUxfU1RPUkFHRQ=="))) {
            return "";
        }
        String strA = bs.a(bw.c("LYW1hcF9kZXZpY2VfYWRpdQ"));
        String strO = O(context);
        if (TextUtils.isEmpty(strO)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strO);
        sb.append(File.separator);
        sb.append(bw.c("KYmFja3Vwcw"));
        File file = new File(StringBuilderCache.release(sb), bw.c("MLmFkaXU"));
        if (file.exists() && file.canRead()) {
            if (file.length() == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return "";
            }
            ByteArrayOutputStream byteArrayOutputStream2 = null;
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
                try {
                    byte[] bArr = new byte[1024];
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int i2 = randomAccessFile.read(bArr);
                            if (i2 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i2);
                        } catch (Throwable unused) {
                            byteArrayOutputStream2 = byteArrayOutputStream;
                            a(byteArrayOutputStream2);
                            a(randomAccessFile);
                            return "";
                        }
                    }
                    str = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                randomAccessFile = null;
            }
            if (!TextUtils.isEmpty(str) && str.contains(bw.c("SIw")) && (strArrSplit = str.split(bw.c("SIw"))) != null && strArrSplit.length == 2 && TextUtils.equals(strA, strArrSplit[0])) {
                String str2 = strArrSplit[1];
                a(byteArrayOutputStream);
                a(randomAccessFile);
                return str2;
            }
            a(byteArrayOutputStream);
            a(randomAccessFile);
        }
        return "";
    }

    public static String y(Context context) {
        FileInputStream fileInputStream = null;
        try {
            if (bw.a(context, "android.permission.READ_EXTERNAL_STORAGE") && "mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
                String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(absolutePath);
                sb.append("/.UTSystemConfig/Global/Alvin2.xml");
                File file = new File(StringBuilderCache.release(sb));
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    xmlPullParserNewPullParser.setInput(fileInputStream2, "utf-8");
                    boolean z2 = false;
                    for (int eventType = xmlPullParserNewPullParser.getEventType(); 1 != eventType; eventType = xmlPullParserNewPullParser.next()) {
                        if (eventType != 2) {
                            if (eventType != 3) {
                                if (eventType == 4 && z2) {
                                    String text = xmlPullParserNewPullParser.getText();
                                    try {
                                        fileInputStream2.close();
                                    } catch (Throwable unused) {
                                    }
                                    return text;
                                }
                            } else {
                                z2 = false;
                            }
                        } else if (xmlPullParserNewPullParser.getAttributeCount() > 0) {
                            int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                            for (int i2 = 0; i2 < attributeCount; i2++) {
                                String attributeValue = xmlPullParserNewPullParser.getAttributeValue(i2);
                                if ("UTDID2".equals(attributeValue) || "UTDID".equals(attributeValue)) {
                                    z2 = true;
                                }
                            }
                        }
                    }
                    fileInputStream = fileInputStream2;
                } catch (Throwable unused2) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream == null) {
                        return "";
                    }
                    fileInputStream.close();
                    return "";
                }
            }
            if (fileInputStream == null) {
                return "";
            }
        } catch (Throwable unused3) {
        }
        try {
            fileInputStream.close();
            return "";
        } catch (Throwable unused4) {
            return "";
        }
    }

    public static boolean c(Context context, String str) {
        if (context != null && context.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    public static String a(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            if (!TextUtils.isEmpty(i)) {
                return i;
            }
            if (D) {
                return i;
            }
            TelephonyManager telephonyManagerK = K(context);
            if (h == -1) {
                Method methodA = bw.a(TelephonyManager.class, "UZ2V0UGhvbmVDb3VudA=", (Class<?>[]) new Class[0]);
                if (methodA != null) {
                    try {
                        h = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodA, telephonyManagerK, new Object[0])).intValue();
                    } catch (Throwable unused) {
                    }
                } else {
                    h = 0;
                }
            }
            Method methodA2 = bw.a(TelephonyManager.class, "MZ2V0SW1laQ=", (Class<?>[]) new Class[]{Integer.TYPE});
            if (methodA2 == null) {
                h = 0;
                D = true;
                return "";
            }
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < h; i2++) {
                try {
                    sb.append((String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodA2, telephonyManagerK, new Object[]{Integer.valueOf(i2)}));
                    sb.append(str);
                } catch (Throwable unused2) {
                }
            }
            String string = sb.toString();
            if (string.length() == 0) {
                h = 0;
                D = true;
                return "";
            }
            String strSubstring = string.substring(0, string.length() - 1);
            i = strSubstring;
            D = true;
            return strSubstring;
        } catch (Throwable unused3) {
            return "";
        }
    }

    public static String a(Context context, int i2) {
        try {
            Intent intent = new Intent();
            if (i2 != 2) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        o = true;
                        return n;
                    }
                    intent.setClassName(bw.c("YY29tLmhleXRhcC5vcGVuaWQ"), bw.c("SY29tLmhleXRhcC5vcGVuaWQuSWRlbnRpZnlTZXJ2aWNl"));
                    intent.setAction(bw.c("EYWN0aW9uLmNvbS5oZXl0YXAub3BlbmlkLk9QRU5fSURfU0VSVklDRQ"));
                } else {
                    intent.setClassName(bw.c("WY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2U"), bw.c("QY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuRGV2aWNlSWRTZXJ2aWNl"));
                }
            } else {
                intent.setAction(bw.c("WY29tLnVvZGlzLm9wZW5kZXZpY2UuT1BFTklEU19TRVJWSUNF"));
                intent.setPackage(bw.c("UY29tLmh1YXdlaS5od2lk"));
            }
            c cVar = new c(context, i2);
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, intent, cVar, 1)) {
                int i3 = 0;
                while (i3 < 100 && TextUtils.isEmpty(n)) {
                    i3++;
                    Thread.sleep(15L);
                }
                context.unbindService(cVar);
            }
            return n;
        } catch (Throwable th) {
            ci.a(th, "oa", String.valueOf(i2));
            o = true;
            return n;
        }
    }
}
