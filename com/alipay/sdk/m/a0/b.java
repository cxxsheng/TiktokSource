package com.alipay.sdk.m.a0;

import O.O;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class b {
    public static b b = new b();
    public f a;

    public static b a(f fVar) {
        b bVar = b;
        bVar.a = fVar;
        return bVar;
    }

    public static boolean a(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) != 0;
    }

    public static String b() {
        long jM174xfaa8b1a;
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            jM174xfaa8b1a = m174xfaa8b1a(statFs) * statFs.getBlockSize();
        } catch (Throwable unused) {
            jM174xfaa8b1a = 0;
        }
        return String.valueOf(jM174xfaa8b1a);
    }

    public static String c() {
        long blockSize;
        try {
            StatFs statFs = new StatFs("/sdcard");
            blockSize = statFs.getBlockSize() * m173xae57ee7b(statFs);
        } catch (Throwable unused) {
            blockSize = 0;
        }
        return String.valueOf(blockSize);
    }

    /* renamed from: com_alipay_sdk_m_a0_b_-1361298383_java_net_NetworkInterface_getInetAddresses, reason: not valid java name */
    public static Enumeration m170x36abb1e4(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-1361298383);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    /* renamed from: com_alipay_sdk_m_a0_b_-1361298396_android_os_StatFs_getBlockCount, reason: not valid java name */
    public static int m171x2a120d90(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104014, statFs)) {
            return statFs.getBlockCount();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104014, statFs, objArr)) {
            return statFs.getBlockCount();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-1361298396);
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

    /* renamed from: com_alipay_sdk_m_a0_b_-1361298397_android_os_StatFs_getBlockCount, reason: not valid java name */
    public static int m172xa7e9c991(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104014, statFs)) {
            return statFs.getBlockCount();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104014, statFs, objArr)) {
            return statFs.getBlockCount();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-1361298397);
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

    /* renamed from: com_alipay_sdk_m_a0_b_-1361298402_android_os_StatFs_getAvailableBlocks, reason: not valid java name */
    public static int m173xae57ee7b(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104011, statFs)) {
            return statFs.getAvailableBlocks();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104011, statFs, objArr)) {
            return statFs.getAvailableBlocks();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-1361298402);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int availableBlocks = statFs.getAvailableBlocks();
        heliosApiHook.postInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, Integer.valueOf(availableBlocks), extraInfo, true);
        return availableBlocks;
    }

    /* renamed from: com_alipay_sdk_m_a0_b_-1361298403_android_os_StatFs_getAvailableBlocks, reason: not valid java name */
    public static int m174xfaa8b1a(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104011, statFs)) {
            return statFs.getAvailableBlocks();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104011, statFs, objArr)) {
            return statFs.getAvailableBlocks();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-1361298403);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int availableBlocks = statFs.getAvailableBlocks();
        heliosApiHook.postInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, Integer.valueOf(availableBlocks), extraInfo, true);
        return availableBlocks;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        r6 = r2.substring(r2.indexOf(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR) + 1, r2.length()).trim();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String d() {
        /*
            java.lang.String r6 = "0000000000000000"
            r2 = 0
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L4d
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L4d
            java.lang.String r0 = "/proc/cpuinfo"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L4d
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L4d
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L50
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L50
            java.io.LineNumberReader r3 = new java.io.LineNumberReader     // Catch: java.lang.Throwable -> L51
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L51
            r1 = 1
        L1a:
            r0 = 100
            if (r1 >= r0) goto L46
            java.lang.String r2 = r3.readLine()     // Catch: java.lang.Throwable -> L44
            if (r2 == 0) goto L46
            java.lang.String r0 = "Serial"
            int r0 = r2.indexOf(r0)     // Catch: java.lang.Throwable -> L44
            if (r0 < 0) goto L41
            java.lang.String r0 = ":"
            int r0 = r2.indexOf(r0)     // Catch: java.lang.Throwable -> L44
            int r1 = r0 + 1
            int r0 = r2.length()     // Catch: java.lang.Throwable -> L44
            java.lang.String r0 = r2.substring(r1, r0)     // Catch: java.lang.Throwable -> L44
            java.lang.String r6 = r0.trim()     // Catch: java.lang.Throwable -> L44
            goto L46
        L41:
            int r1 = r1 + 1
            goto L1a
        L44:
            r2 = r3
            goto L51
        L46:
            r3.close()     // Catch: java.lang.Throwable -> L49
        L49:
            r4.close()     // Catch: java.lang.Throwable -> L5d
            goto L5d
        L4d:
            r5 = r2
            r4 = r2
            goto L51
        L50:
            r4 = r2
        L51:
            if (r2 == 0) goto L56
            r2.close()     // Catch: java.lang.Throwable -> L56
        L56:
            if (r4 == 0) goto L5b
            r4.close()     // Catch: java.lang.Throwable -> L5b
        L5b:
            if (r5 == 0) goto L60
        L5d:
            r5.close()     // Catch: java.lang.Throwable -> L60
        L60:
            if (r6 != 0) goto L64
            java.lang.String r6 = ""
        L64:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.m.a0.b.d():java.lang.String");
    }

    public static String e() {
        String strT = t();
        return !com.alipay.sdk.m.z.a.a(strT) ? strT : u();
    }

    public static String f() {
        BufferedReader bufferedReader;
        String[] strArrSplit;
        try {
            FileReader fileReader = new FileReader("/proc/cpuinfo");
            try {
                bufferedReader = new BufferedReader(fileReader);
            } catch (Throwable unused) {
                bufferedReader = null;
            }
            try {
                strArrSplit = bufferedReader.readLine().split(":\\s+", 2);
            } catch (Throwable unused2) {
                try {
                    fileReader.close();
                } catch (Throwable unused3) {
                }
                if (bufferedReader == null) {
                    return "";
                }
                bufferedReader.close();
                return "";
            }
            if (strArrSplit == null || strArrSplit.length <= 1) {
                try {
                    fileReader.close();
                } catch (Throwable unused4) {
                }
                bufferedReader.close();
                return "";
            }
            String str = strArrSplit[1];
            try {
                fileReader.close();
            } catch (Throwable unused5) {
            }
            try {
                bufferedReader.close();
            } catch (Throwable unused6) {
            }
            return str;
        } catch (Throwable unused7) {
            return "";
        }
    }

    public static String f(Context context) {
        int i = 0;
        try {
            i = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
        } catch (Throwable unused) {
        }
        return i == 1 ? ProfileManager.VERSION : "0";
    }

    public static String g() {
        BufferedReader bufferedReader;
        FileReader fileReader = null;
        try {
            FileReader fileReader2 = new FileReader("/proc/meminfo");
            try {
                bufferedReader = new BufferedReader(fileReader2, 8192);
            } catch (Throwable unused) {
                bufferedReader = null;
            }
            try {
                j = bufferedReader.readLine() != null ? Integer.parseInt(r1.split("\\s+")[1]) : 0L;
                try {
                    fileReader2.close();
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                fileReader = fileReader2;
                if (fileReader != null) {
                    try {
                        fileReader.close();
                    } catch (Throwable unused4) {
                    }
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                return String.valueOf(j);
            }
        } catch (Throwable unused5) {
            bufferedReader = null;
        }
        try {
            bufferedReader.close();
        } catch (Throwable unused6) {
        }
        return String.valueOf(j);
    }

    public static String g(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            int i = audioManager.getRingerMode() == 0 ? 1 : 0;
            int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 0);
            int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume2 = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 1);
            int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume3 = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 2);
            int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume4 = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3);
            int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume5 = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 4);
            jSONObject.put("ringermode", String.valueOf(i));
            jSONObject.put("call", String.valueOf(iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume));
            jSONObject.put("system", String.valueOf(iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume2));
            jSONObject.put("ring", String.valueOf(iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume3));
            jSONObject.put("music", String.valueOf(iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume4));
            jSONObject.put("alarm", String.valueOf(iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume5));
        } catch (Throwable unused) {
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static String h() {
        long jM172xa7e9c991;
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            jM172xa7e9c991 = m172xa7e9c991(statFs) * statFs.getBlockSize();
        } catch (Throwable unused) {
            jM172xa7e9c991 = 0;
        }
        return String.valueOf(jM172xa7e9c991);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String h(android.content.Context r3) {
        /*
            if (r3 == 0) goto L54
            java.lang.String r0 = "sensor"
            java.lang.Object r2 = r3.getSystemService(r0)     // Catch: java.lang.Throwable -> L54
            android.hardware.SensorManager r2 = (android.hardware.SensorManager) r2     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L54
            java.lang.String r0 = "bpea-auto_create_com_alipay_sdk_m_a0_b_h_android_hardware_SensorManager_getSensorList"
            com.bytedance.bpea.cert.token.TokenCert r1 = com.bytedance.bpea.cert.token.TokenCert.with(r0)     // Catch: java.lang.Throwable -> L54
            r0 = -1
            java.util.List r1 = com.bytedance.helios.mark.proxy.DeviceInfoProxy.getSensorList(r2, r0, r1)     // Catch: java.lang.Throwable -> L54
            if (r1 == 0) goto L54
            int r0 = r1.size()     // Catch: java.lang.Throwable -> L54
            if (r0 <= 0) goto L54
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L54
            r3.<init>()     // Catch: java.lang.Throwable -> L54
            java.util.Iterator r2 = r1.iterator()     // Catch: java.lang.Throwable -> L54
        L29:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L54
            if (r0 == 0) goto L4b
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L54
            android.hardware.Sensor r1 = (android.hardware.Sensor) r1     // Catch: java.lang.Throwable -> L54
            java.lang.String r0 = r1.getName()     // Catch: java.lang.Throwable -> L54
            r3.append(r0)     // Catch: java.lang.Throwable -> L54
            int r0 = r1.getVersion()     // Catch: java.lang.Throwable -> L54
            r3.append(r0)     // Catch: java.lang.Throwable -> L54
            java.lang.String r0 = r1.getVendor()     // Catch: java.lang.Throwable -> L54
            r3.append(r0)     // Catch: java.lang.Throwable -> L54
            goto L29
        L4b:
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L54
            java.lang.String r0 = com.alipay.sdk.m.z.a.e(r0)     // Catch: java.lang.Throwable -> L54
            goto L55
        L54:
            r0 = 0
        L55:
            if (r0 != 0) goto L59
            java.lang.String r0 = ""
        L59:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.m.a0.b.h(android.content.Context):java.lang.String");
    }

    public static String i() {
        long blockSize;
        try {
            StatFs statFs = new StatFs("/sdcard");
            blockSize = statFs.getBlockSize() * m171x2a120d90(statFs);
        } catch (Throwable unused) {
            blockSize = 0;
        }
        return String.valueOf(blockSize);
    }

    public static String i(Context context) {
        List<Sensor> sensorList;
        JSONArray jSONArray = new JSONArray();
        if (context != null) {
            try {
                SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
                if (sensorManager != null && (sensorList = DeviceInfoProxy.getSensorList(sensorManager, -1, TokenCert.with("bpea-auto_create_com_alipay_sdk_m_a0_b_i_android_hardware_SensorManager_getSensorList"))) != null && sensorList.size() > 0) {
                    for (Sensor sensor : sensorList) {
                        if (sensor != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("name", sensor.getName());
                            jSONObject.put("version", sensor.getVersion());
                            jSONObject.put("vendor", sensor.getVendor());
                            jSONArray.put(jSONObject);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return jSONArray.toString();
    }

    public static String j() {
        String str;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance(), new Object[]{"gsm.version.baseband", "no message"});
        } catch (Throwable unused) {
            str = "";
        }
        return str != null ? str : "";
    }

    public static String j(Context context) {
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            new StringBuilder();
            return O.C(Integer.toString(displayMetrics.widthPixels), "*", Integer.toString(displayMetrics.heightPixels));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String k() {
        String string;
        try {
            string = Locale.getDefault().toString();
        } catch (Throwable unused) {
            string = "";
        }
        return string != null ? string : "";
    }

    public static String k(Context context) {
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            StringBuilder sb = new StringBuilder();
            sb.append(displayMetrics.widthPixels);
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String l() {
        String displayName;
        try {
            displayName = TimeZone.getDefault().getDisplayName(false, 0);
        } catch (Throwable unused) {
            displayName = "";
        }
        return displayName != null ? displayName : "";
    }

    public static String l(Context context) {
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            StringBuilder sb = new StringBuilder();
            sb.append(displayMetrics.heightPixels);
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String m() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
            StringBuilder sb = new StringBuilder();
            sb.append(jCurrentTimeMillis - (jCurrentTimeMillis % 1000));
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String m(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return telephonyManager != null ? String.valueOf(DeviceInfoProxy.getNetworkType(telephonyManager, TokenCert.with("bpea-auto_create_com_alipay_sdk_m_a0_b_m_android_telephony_TelephonyManager_getNetworkType")).intValue()) : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String n() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(SystemClock.elapsedRealtime());
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String n(Context context) {
        String serial;
        int i;
        int i2 = context.getApplicationInfo().targetSdkVersion;
        try {
            i = Build.VERSION.SDK_INT;
        } catch (Throwable unused) {
        }
        if (i < 29) {
            serial = DeviceInfoProxy.getSerial(TokenCert.with((i < 26 || i2 < 28) ? "bpea-auto_create_com_alipay_sdk_m_a0_b_n_android_os_Build_SERIAL" : "bpea-auto_create_com_alipay_sdk_m_a0_b_n_android_os_Build_getSerial"));
        } else {
            serial = "";
        }
        return serial != null ? serial : "";
    }

    public static String o() {
        try {
            StringBuilder sb = new StringBuilder();
            String[] strArr = {"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
            sb.append("00:");
            for (int i = 0; i < 7; i++) {
                sb.append(new File(strArr[i]).exists() ? ProfileManager.VERSION : "0");
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String o(Context context) {
        long jLastModified;
        try {
            if (!((KeyguardManager) context.getSystemService("keyguard")).isKeyguardSecure()) {
                return "0:0";
            }
            String[] strArr = {"/data/system/password.key", "/data/system/gesture.key", "/data/system/gatekeeper.password.key", "/data/system/gatekeeper.gesture.key", "/data/system/gatekeeper.pattern.key"};
            long jMax = 0;
            for (int i = 0; i < 5; i++) {
                try {
                    jLastModified = new File(strArr[i]).lastModified();
                } catch (Throwable unused) {
                    jLastModified = -1;
                }
                jMax = Math.max(jLastModified, jMax);
            }
            return "1:" + jMax;
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static String p() {
        String[] strArr = {"dalvik.system.Taint"};
        StringBuilder sb = new StringBuilder("00:");
        for (char c = 0; c <= 0; c = 1) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strArr[0]);
                sb.append(ProfileManager.VERSION);
            } catch (Throwable unused) {
                sb.append("0");
            }
        }
        return sb.toString();
    }

    public static String p(Context context) {
        try {
            Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("level", -1);
            int intExtra2 = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("status", -1);
            boolean z = intExtra2 == 2 || intExtra2 == 5;
            StringBuilder sb = new StringBuilder();
            sb.append(z ? ProfileManager.VERSION : "0");
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(intExtra);
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String q() {
        LineNumberReader lineNumberReader;
        StringBuilder sb = new StringBuilder("00:");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("/system/build.prop", "ro.product.name=sdk");
        linkedHashMap.put("/proc/tty/drivers", "goldfish");
        linkedHashMap.put("/proc/cpuinfo", "goldfish");
        for (String str : linkedHashMap.keySet()) {
            char c = '0';
            try {
                lineNumberReader = new LineNumberReader(new InputStreamReader(new FileInputStream(str)));
                while (true) {
                    try {
                        String line = lineNumberReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (line.toLowerCase().contains((CharSequence) linkedHashMap.get(str))) {
                            c = '1';
                            break;
                        }
                    } catch (Throwable unused) {
                        sb.append('0');
                        if (lineNumberReader != null) {
                            lineNumberReader.close();
                        }
                    }
                }
                sb.append(c);
            } catch (Throwable unused2) {
                lineNumberReader = null;
            }
            try {
                lineNumberReader.close();
            } catch (Throwable unused3) {
            }
        }
        return sb.toString();
    }

    public static String q(Context context) {
        if (a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return "";
        }
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
                return null;
            }
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() == 1) {
                return "WIFI";
            }
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() != 0) {
                return null;
            }
            int subtype = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getSubtype();
            return (subtype == 4 || subtype == 1 || subtype == 2 || subtype == 7 || subtype == 11) ? "2G" : (subtype == 3 || subtype == 5 || subtype == 6 || subtype == 8 || subtype == 9 || subtype == 10 || subtype == 12 || subtype == 14 || subtype == 15) ? "3G" : subtype == 13 ? "4G" : "UNKNOW";
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String r() {
        StringBuilder sb = new StringBuilder("00:");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("BRAND", "generic");
        linkedHashMap.put("BOARD", "unknown");
        linkedHashMap.put("DEVICE", "generic");
        linkedHashMap.put("HARDWARE", "goldfish");
        linkedHashMap.put("PRODUCT", "sdk");
        linkedHashMap.put("MODEL", "sdk");
        for (String str : linkedHashMap.keySet()) {
            char c = '0';
            try {
                String str2 = (String) Build.class.getField(str).get(null);
                String str3 = (String) linkedHashMap.get(str);
                String lowerCase = str2 != null ? str2.toLowerCase() : null;
                if (lowerCase != null && lowerCase.contains(str3)) {
                    c = '1';
                }
            } catch (Throwable unused) {
            }
            sb.append(c);
        }
        return sb.toString();
    }

    public static String s() {
        StringBuilder sb = new StringBuilder("00:");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ro.hardware", "goldfish");
        linkedHashMap.put("ro.kernel.qemu", ProfileManager.VERSION);
        linkedHashMap.put("ro.product.device", "generic");
        linkedHashMap.put("ro.product.model", "sdk");
        linkedHashMap.put("ro.product.brand", "generic");
        linkedHashMap.put("ro.product.name", "sdk");
        linkedHashMap.put("ro.build.fingerprint", "test-keys");
        linkedHashMap.put("ro.product.manufacturer", "unknow");
        for (String str : linkedHashMap.keySet()) {
            String str2 = (String) linkedHashMap.get(str);
            String strB = com.alipay.sdk.m.z.a.b(str, "");
            sb.append((strB == null || !strB.contains(str2)) ? '0' : '1');
        }
        return sb.toString();
    }

    public static String t() {
        FileReader fileReader;
        BufferedReader bufferedReader;
        String line;
        BufferedReader bufferedReader2 = null;
        try {
            fileReader = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq");
            try {
                bufferedReader = new BufferedReader(fileReader, 8192);
                try {
                    line = bufferedReader.readLine();
                } catch (Throwable unused) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    if (fileReader == null) {
                        return "";
                    }
                    try {
                        fileReader.close();
                        return "";
                    } catch (Throwable unused3) {
                        return "";
                    }
                }
            } catch (Throwable unused4) {
            }
        } catch (Throwable unused5) {
            fileReader = null;
        }
        if (com.alipay.sdk.m.z.a.a(line)) {
            try {
                bufferedReader.close();
            } catch (Throwable unused6) {
            }
            fileReader.close();
            return "";
        }
        String strTrim = line.trim();
        try {
            bufferedReader.close();
        } catch (Throwable unused7) {
        }
        try {
            fileReader.close();
        } catch (Throwable unused8) {
        }
        return strTrim;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        r6 = r3[1].trim();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String u() {
        /*
            java.lang.String r0 = "/proc/cpuinfo"
            java.lang.String r6 = ""
            r1 = 0
            java.io.FileReader r5 = new java.io.FileReader     // Catch: java.lang.Throwable -> L41
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L41
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L3e
            r0 = 8192(0x2000, float:1.14794E-41)
            r4.<init>(r5, r0)     // Catch: java.lang.Throwable -> L3e
        L11:
            java.lang.String r1 = r4.readLine()     // Catch: java.lang.Throwable -> L3f
            if (r1 == 0) goto L3a
            boolean r0 = com.alipay.sdk.m.z.a.a(r1)     // Catch: java.lang.Throwable -> L3f
            if (r0 != 0) goto L11
            java.lang.String r0 = ":"
            java.lang.String[] r3 = r1.split(r0)     // Catch: java.lang.Throwable -> L3f
            if (r3 == 0) goto L11
            int r0 = r3.length     // Catch: java.lang.Throwable -> L3f
            r2 = 1
            if (r0 <= r2) goto L11
            r0 = 0
            r1 = r3[r0]     // Catch: java.lang.Throwable -> L3f
            java.lang.String r0 = "BogoMIPS"
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L11
            r0 = r3[r2]     // Catch: java.lang.Throwable -> L3f
            java.lang.String r6 = r0.trim()     // Catch: java.lang.Throwable -> L3f
        L3a:
            r5.close()     // Catch: java.lang.Throwable -> L49
            goto L49
        L3e:
            r4 = r1
        L3f:
            r1 = r5
            goto L42
        L41:
            r4 = r1
        L42:
            if (r1 == 0) goto L47
            r1.close()     // Catch: java.lang.Throwable -> L47
        L47:
            if (r4 == 0) goto L4c
        L49:
            r4.close()     // Catch: java.lang.Throwable -> L4c
        L4c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.m.a0.b.u():java.lang.String");
    }

    private String v() {
        String strA = d.a("ip");
        if (strA != null) {
            return strA;
        }
        if (this.a.isBackgroundRunning()) {
            return "";
        }
        try {
            Enumeration<NetworkInterface> networkInterfaces = DeviceInfoProxy.getNetworkInterfaces(TokenCert.with("bpea-auto_create_com_alipay_sdk_m_a0_b_v_java_net_NetworkInterface_getNetworkInterfaces"));
            while (networkInterfaces.hasMoreElements() && strA == null) {
                Enumeration enumerationM170x36abb1e4 = m170x36abb1e4(networkInterfaces.nextElement());
                while (true) {
                    if (enumerationM170x36abb1e4.hasMoreElements()) {
                        InetAddress inetAddress = (InetAddress) enumerationM170x36abb1e4.nextElement();
                        if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address)) {
                            String hostAddress = DeviceInfoProxy.getHostAddress(inetAddress, TokenCert.with("bpea-auto_create_com_alipay_sdk_m_a0_b_v_java_net_InetAddress_getHostAddress"));
                            hostAddress.toString();
                            strA = hostAddress;
                            break;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        String str = strA != null ? strA : "";
        d.a("ip", str);
        return str;
    }

    public final String a() {
        try {
            return String.valueOf(new File("/sys/devices/system/cpu/").listFiles(new c(this)).length);
        } catch (Throwable unused) {
            return ProfileManager.VERSION;
        }
    }

    public final synchronized String a(Context context) {
        String subscriberId = this.a.getSubscriberId();
        if (subscriberId != null) {
            return subscriberId;
        }
        String strA = d.a("imsi");
        if (strA != null) {
            return strA;
        }
        if (this.a.isBackgroundRunning()) {
            return "";
        }
        if (a(context, "android.permission.READ_PHONE_STATE")) {
            return "";
        }
        if (context != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    strA = DeviceInfoProxy.getSubscriberId(telephonyManager, TokenCert.with("bpea-auto_create_com_alipay_sdk_m_a0_b_a_android_telephony_TelephonyManager_getSubscriberId"));
                }
            } catch (Throwable unused) {
            }
        }
        if (strA == null) {
            strA = "";
        }
        d.a("imsi", strA);
        return strA;
    }

    public final synchronized String b(Context context) {
        String strA = d.a("NetworkOperatorName");
        if (strA != null) {
            return strA;
        }
        if (context != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    strA = DeviceInfoProxy.getNetworkOperatorName(telephonyManager, TokenCert.with("bpea-auto_create_com_alipay_sdk_m_a0_b_b_android_telephony_TelephonyManager_getNetworkOperatorName"));
                }
            } catch (Throwable unused) {
            }
        }
        if (strA == null || "null".equals(strA)) {
            strA = "";
        }
        d.a("NetworkOperatorName", strA);
        return strA;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.lang.String c(android.content.Context r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "SimSerial"
            java.lang.String r2 = com.alipay.sdk.m.a0.d.a(r0)     // Catch: java.lang.Throwable -> L47
            if (r2 == 0) goto Lb
            monitor-exit(r3)
            return r2
        Lb:
            com.alipay.sdk.m.a0.f r0 = r3.a     // Catch: java.lang.Throwable -> L47
            boolean r0 = r0.isBackgroundRunning()     // Catch: java.lang.Throwable -> L47
            if (r0 == 0) goto L17
            java.lang.String r0 = ""
            monitor-exit(r3)
            return r0
        L17:
            java.lang.String r0 = "android.permission.READ_PHONE_STATE"
            boolean r0 = a(r4, r0)     // Catch: java.lang.Throwable -> L47
            if (r0 == 0) goto L23
            java.lang.String r0 = ""
            monitor-exit(r3)
            return r0
        L23:
            java.lang.String r0 = "phone"
            java.lang.Object r1 = r4.getSystemService(r0)     // Catch: java.lang.Throwable -> L40
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1     // Catch: java.lang.Throwable -> L40
            java.lang.String r0 = "bpea-auto_create_com_alipay_sdk_m_a0_b_c_android_telephony_TelephonyManager_getSimSerialNumber"
            com.bytedance.bpea.cert.token.TokenCert r0 = com.bytedance.bpea.cert.token.TokenCert.with(r0)     // Catch: java.lang.Throwable -> L40
            java.lang.String r2 = com.bytedance.helios.mark.proxy.DeviceInfoProxy.getSimSerialNumber(r1, r0)     // Catch: java.lang.Throwable -> L40
            if (r2 == 0) goto L3e
            int r0 = r2.length()     // Catch: java.lang.Throwable -> L40
            if (r0 != 0) goto L40
        L3e:
            java.lang.String r2 = ""
        L40:
            java.lang.String r0 = "SimSerial"
            com.alipay.sdk.m.a0.d.a(r0, r2)     // Catch: java.lang.Throwable -> L47
            monitor-exit(r3)
            return r2
        L47:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.m.a0.b.c(android.content.Context):java.lang.String");
    }

    public final synchronized String d(Context context) {
        String androidId = this.a.getAndroidId();
        if (androidId != null) {
            return androidId;
        }
        String strA = d.a("ANDROIDID");
        if (strA != null) {
            return strA;
        }
        if (this.a.isBackgroundRunning()) {
            return "";
        }
        try {
            strA = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(context.getContentResolver(), "android_id");
        } catch (Throwable unused) {
        }
        if (strA == null) {
            strA = "";
        }
        d.a("ANDROIDID", strA);
        return strA;
    }

    public final String e(Context context) {
        try {
            String strQ = q(context);
            String strV = v();
            if (!com.alipay.sdk.m.z.a.b(strQ) || !com.alipay.sdk.m.z.a.b(strV)) {
                return "";
            }
            new StringBuilder();
            return O.C(strQ, Constants.COLON_SEPARATOR, v());
        } catch (Throwable unused) {
            return "";
        }
    }
}
