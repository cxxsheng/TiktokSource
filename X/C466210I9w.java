package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.AppContext;
import com.ss.android.deviceregister.DeviceCategory;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I9w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466210I9w {
    public static String LIZ = null;
    public static AppContext LIZIZ = null;
    public static String LIZJ = null;
    public static String LIZLLL = null;
    public static int LJ = 0;
    public static int LJFF = 0;
    public static String LJI = null;
    public static String LJII = "2.15.0";
    public static volatile JSONObject LJIIIZ;
    public static String LJIIJ;
    public static String LJIIJJI;
    public static String LJIIL;
    public static C0I8X LJIILJJIL;
    public static C0I94 LJIILL;
    public static String LJIIZILJ;
    public static volatile DeviceCategory LJIJ;
    public static String LJIJI;
    public static volatile boolean LJIJJ;
    public static final ConcurrentHashMap<String, Object> LJIIIIZZ = new ConcurrentHashMap<>();
    public static final Object LJIILIIL = new Object();
    public static boolean LJIILLIIL = false;
    public static long LJIJJLI = 0;

    public static int LIZJ() {
        AppContext appContext;
        if (LJFF <= 0 && (appContext = LIZIZ) != null) {
            appContext.getAid();
        }
        return LJFF;
    }

    public static int LJII() {
        AppContext appContext;
        if (LJ <= 0 && (appContext = LIZIZ) != null) {
            LJ = appContext.getVersionCode();
        }
        return LJ;
    }

    public static void LIZIZ(JSONObject jSONObject) {
        if (jSONObject != null && !(!LJIILLIIL)) {
            try {
                jSONObject.remove("sim_serial_number");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.ba.DrHelperWithRegion", "filterHeader", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static String LJI(Context context) {
        if (StringUtils.isEmpty(LJIIJJI)) {
            LJIIJJI = C0I8S.LIZ(context).getString("user_agent", null);
        }
        return LJIIJJI;
    }

    public static String LIZLLL(Context context) {
        if (!TextUtils.isEmpty(LIZ)) {
            return LIZ;
        }
        AppContext appContext = LIZIZ;
        if (appContext != null) {
            return appContext.getTweakedChannel();
        }
        try {
            Bundle bundle = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128).metaData;
            if (bundle != null) {
                LIZ = bundle.getString("UMENG_CHANNEL");
                return null;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dev4.ba.RegistrationHeaderHelper", "getChannelCompat", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static void LJIIIIZZ(Throwable th) throws JSONException {
        AppContext appContext = LIZIZ;
        if (appContext == null) {
            return;
        }
        C0I94 c0i94 = LJIILL;
        appContext.getContext();
        if (c0i94 != null) {
            String stackTraceString = Log.getStackTraceString(th);
            if (!StringUtils.isEmpty(stackTraceString)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("stack", stackTraceString);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dev4.ba.RegistrationHeaderHelper", "oe", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                c0i94.onDeviceRegisterEvent("device_register", jSONObject);
            }
        }
    }

    public static String LJFF(Context context) {
        Signature[] signatureArr;
        if (StringUtils.isEmpty(LJIIJ) && context != null) {
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 64);
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null && (signatureArr = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures) != null && signatureArr.length >= 1) {
                    Signature signature = signatureArr[0];
                    if (signature == null) {
                        return LJIIJ;
                    }
                    LJIIJ = DigestUtils.md5Hex(signature.toByteArray());
                } else {
                    return LJIIJ;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.ba.RegistrationHeaderHelper", "getSigHash", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return LJIIJ;
    }

    public static void LJIIIZ(Context context, JSONObject jSONObject) throws JSONException {
        String strLJFF = LJFF(context);
        if (strLJFF != null) {
            try {
                jSONObject.put("sig_hash", strLJFF);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.ba.RegistrationHeaderHelper", "prepareSigHash", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                jSONObject2.put(next, jSONObject.opt(next));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.ba.RegistrationHeaderHelper", "cop", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static boolean LJ(Context context, JSONObject jSONObject, boolean z) {
        boolean z2;
        String strLIZLLL;
        String str;
        AppContext appContext;
        int i;
        HashMap map = new HashMap();
        synchronized (LJIILIIL) {
            if (LJIIIZ != null && LJIJJ == z) {
                LIZ(LJIIIZ, jSONObject);
                return true;
            }
            boolean zIsTouristMode = DeviceRegisterManager.isTouristMode();
            JSONObject jSONObject2 = new JSONObject();
            boolean z3 = false;
            try {
                String packageName = context.getPackageName();
                try {
                    Bundle bundle = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), packageName, 128).metaData;
                    String str2 = LIZ;
                    if (str2 != null && str2.length() > 0) {
                        map.put("channel", LIZ);
                    } else if (bundle != null && !TextUtils.isEmpty("UMENG_CHANNEL")) {
                        map.put("channel", bundle.getString("UMENG_CHANNEL"));
                    }
                    if (bundle != null && !TextUtils.isEmpty("UMENG_APPKEY")) {
                        map.put("appkey", bundle.getString("UMENG_APPKEY"));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dev4.ba.RegistrationHeaderHelper", "ghea", "java/lang/Exception", ProfileManager.VERSION);
                    LJIIIIZZ(e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (!TextUtils.isEmpty(LJIJI)) {
                    map.put("package", LJIJI);
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("real_package_name", context.getPackageName());
                    DeviceRegisterManager.addCustomerHeaser(bundle2);
                } else {
                    map.put("package", context.getPackageName());
                }
                AppContext appContext2 = LIZIZ;
                if (appContext2 != null) {
                    LIZJ = appContext2.getVersion();
                }
                if (!StringUtils.isEmpty(LIZLLL)) {
                    LIZJ = LIZLLL;
                }
                map.put(Constants.EXTRA_KEY_APP_VERSION, LIZJ);
                AppContext appContext3 = LIZIZ;
                if (appContext3 != null) {
                    LJ = appContext3.getVersionCode();
                }
                ApplicationInfo applicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), packageName, 0).applicationInfo;
                if (applicationInfo != null && (i = applicationInfo.labelRes) > 0) {
                    jSONObject2.put("display_name", context.getString(i));
                }
                AppContext appContext4 = LIZIZ;
                if (appContext4 != null) {
                    int updateVersionCode = appContext4.getUpdateVersionCode();
                    if (updateVersionCode > 0) {
                        jSONObject2.put("update_version_code", updateVersionCode);
                    }
                    int manifestVersionCode = LIZIZ.getManifestVersionCode();
                    if (manifestVersionCode > 0) {
                        jSONObject2.put("manifest_version_code", manifestVersionCode);
                    }
                    if (!TextUtils.isEmpty(DeviceRegisterManager.getAppVersionMinor())) {
                        jSONObject2.put("app_version_minor", DeviceRegisterManager.getAppVersionMinor());
                    } else {
                        jSONObject2.put("app_version_minor", "");
                    }
                }
                String[] strArr = {"channel", "appkey", "package", Constants.EXTRA_KEY_APP_VERSION};
                try {
                    if (LJFF == 0 && (appContext = LIZIZ) != null) {
                        LJFF = appContext.getAid();
                    }
                    jSONObject2.put("aid", LJFF);
                    int i2 = 0;
                    do {
                        String str3 = strArr[i2];
                        String str4 = (String) map.get(str3);
                        if (StringUtils.isEmpty(str4)) {
                            if (!"appkey".equals(str3)) {
                                return false;
                            }
                        } else {
                            jSONObject2.put(str3, str4);
                        }
                        i2++;
                    } while (i2 < 4);
                    jSONObject2.put("version_code", LJ);
                    jSONObject2.put("sdk_version", LJII);
                    jSONObject2.put("sdk_target_version", 29);
                    jSONObject2.put("git_hash", "523738e");
                    jSONObject2.put("os", "Android");
                    jSONObject2.put("os_version", Build.VERSION.RELEASE);
                    jSONObject2.put("os_api", Build.VERSION.SDK_INT);
                    jSONObject2.put("device_model", Build.MODEL);
                    jSONObject2.put("device_brand", Build.BRAND);
                    jSONObject2.put("device_manufacturer", Build.MANUFACTURER);
                    if (LJIJ != null) {
                        jSONObject2.put("device_category", LJIJ.getLower());
                    }
                    jSONObject2.put("cpu_abi", Build.CPU_ABI);
                    String str5 = LJI;
                    if (str5 == null) {
                        str5 = "";
                    }
                    jSONObject2.put("release_build", str5);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.dev4.ba.RegistrationHeaderHelper", "ghea", "java/lang/Exception", ProfileManager.VERSION);
                    LJIIIIZZ(e2);
                }
                try {
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    int i3 = displayMetrics.densityDpi;
                    jSONObject2.put("density_dpi", i3);
                    if (i3 != 120) {
                        if (i3 != 240) {
                            if (i3 != 320) {
                                str = "mdpi";
                            } else {
                                str = "xhdpi";
                            }
                        } else {
                            str = "hdpi";
                        }
                    } else {
                        str = "ldpi";
                    }
                    jSONObject2.put("display_density", str);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(displayMetrics.heightPixels);
                    sb.append("x");
                    sb.append(displayMetrics.widthPixels);
                    jSONObject2.put("resolution", StringBuilderCache.release(sb));
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.dev4.ba.RegistrationHeaderHelper", "ghea", "java/lang/Exception", ProfileManager.VERSION);
                    LJIIIIZZ(e3);
                }
                SharedPreferences sharedPreferencesLIZ = C0I8S.LIZ(context);
                try {
                    String language = context.getResources().getConfiguration().locale.getLanguage();
                    if (!StringUtils.isEmpty(language)) {
                        jSONObject2.put("language", language);
                    }
                    float rawOffset = (TimeZone.getDefault().getRawOffset() * 1.0f) / 3600000.0f;
                    if (rawOffset < -12.0f) {
                        rawOffset = -12.0f;
                    } else if (rawOffset > 12.0f) {
                        rawOffset = 12.0f;
                    }
                    if (DeviceRegisterManager.isEnableTimezoneOpt()) {
                        rawOffset = C466400IAp.LIZ();
                    }
                    jSONObject2.put("timezone", rawOffset);
                    String networkAccessType = NetworkUtils.getNetworkAccessType(context);
                    if (networkAccessType != null) {
                        jSONObject2.put("access", networkAccessType);
                    }
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.dev4.ba.RegistrationHeaderHelper", "ghea", "java/lang/Exception", ProfileManager.VERSION);
                    LJIIIIZZ(e4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                }
                try {
                    ConcurrentHashMap<String, Object> concurrentHashMap = LJIIIIZZ;
                    if (!concurrentHashMap.isEmpty()) {
                        for (Map.Entry<String, Object> entry : concurrentHashMap.entrySet()) {
                            if (entry != null) {
                                jSONObject2.put(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    jSONObject2.put("not_request_sender", 0);
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.dev4.ba.RegistrationHeaderHelper", "ghea", "java/lang/Exception", ProfileManager.VERSION);
                    LJIIIIZZ(e5);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                }
                try {
                    String strLJIIJ = C453330HjM.LJIIJ(context);
                    String strLJIILJJIL = C453330HjM.LJIILJJIL(context);
                    if (!StringUtils.isEmpty(strLJIIJ)) {
                        jSONObject2.put("carrier", strLJIIJ);
                    }
                    if (!StringUtils.isEmpty(strLJIILJJIL)) {
                        jSONObject2.put("mcc_mnc", strLJIILJJIL);
                    }
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.dev4.ba.RegistrationHeaderHelper", "ghea", "java/lang/Exception", ProfileManager.VERSION);
                    LJIIIIZZ(e6);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                }
                StringBuilder sb2 = new StringBuilder();
                try {
                    if (C442330HGa.LJIIJ()) {
                        sb2.append("MIUI-");
                    } else if (C442330HGa.LJI()) {
                        sb2.append("FLYME-");
                    } else {
                        String strLIZLLL2 = C442330HGa.LIZLLL("ro.build.version.emui");
                        if (TextUtils.isEmpty(strLIZLLL2)) {
                            strLIZLLL = C442330HGa.LIZLLL("ro.build.version.emui");
                        } else {
                            strLIZLLL = strLIZLLL2;
                        }
                        if ((!TextUtils.isEmpty(strLIZLLL) && (strLIZLLL.toLowerCase().contains("emotionui") || strLIZLLL.toLowerCase().contains("magicui"))) || C442330HGa.LJIIIZ() || C442330HGa.LJIIIIZZ()) {
                            sb2.append("EMUI-");
                        }
                        if (!TextUtils.isEmpty(strLIZLLL2)) {
                            sb2.append(strLIZLLL2);
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        }
                    }
                    sb2.append(Build.VERSION.INCREMENTAL);
                    if (sb2.length() > 0) {
                        jSONObject2.put("rom", sb2.toString());
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.dev4.ba.RegistrationHeaderHelper", "ghea", "java/lang/Throwable", ProfileManager.VERSION);
                    LJIIIIZZ(th);
                }
                try {
                    String strLIZJ = C442330HGa.LIZJ();
                    if (!StringUtils.isEmpty(strLIZJ)) {
                        jSONObject2.put("rom_version", strLIZJ);
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.dev4.ba.RegistrationHeaderHelper", "ghea", "java/lang/Throwable", ProfileManager.VERSION);
                    LJIIIIZZ(th2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
                try {
                    String strLIZ = C465980I8z.LIZ(context);
                    if (!StringUtils.isEmpty(strLIZ)) {
                        jSONObject2.put("cdid", strLIZ);
                    }
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.dev4.ba.RegistrationHeaderHelper", "ghea", "java/lang/Throwable", ProfileManager.VERSION);
                    LJIIIIZZ(th3);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                }
                LJIIIZ(context, jSONObject2);
                String string = sharedPreferencesLIZ.getString("app_language", null);
                String string2 = sharedPreferencesLIZ.getString("app_region", null);
                try {
                    String str6 = C466620IBl.LIZIZ;
                    String str7 = C466620IBl.LIZJ;
                    if (!z && !zIsTouristMode) {
                        DeviceRegisterManager.isNewUserMode(context);
                    }
                    if (!StringUtils.isEmpty(str6) && !str6.equals(string)) {
                        string = str6;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!StringUtils.isEmpty(string)) {
                        jSONObject2.put("app_language", string);
                    }
                    if (!StringUtils.isEmpty(str7) && !str7.equals(string2)) {
                        z3 = true;
                        string2 = str7;
                    }
                    if (!StringUtils.isEmpty(string2)) {
                        jSONObject2.put("app_region", string2);
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferencesLIZ.edit();
                    if (z2) {
                        editorEdit.putString("app_language", string);
                    }
                    if (z3) {
                        editorEdit.putString("app_region", string2);
                    }
                    if (z2 || z3) {
                        editorEdit.commit();
                    }
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.s.a.dev4.ba.RegistrationHeaderHelper", "ghea", "java/lang/Throwable", ProfileManager.VERSION);
                    LJIIIIZZ(th4);
                }
                String string3 = sharedPreferencesLIZ.getString("app_track", "");
                LJIIL = string3;
                try {
                    if (!StringUtils.isEmpty(string3)) {
                        jSONObject2.put("app_track", new JSONObject(LJIIL));
                    }
                } catch (Throwable th5) {
                    CatcherTrace.reportThrowable(th5, "c.s.a.dev4.ba.RegistrationHeaderHelper", "ghea", "java/lang/Throwable", ProfileManager.VERSION);
                    LJIIIIZZ(th5);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
                }
                C0I8X c0i8x = LJIILJJIL;
                if (c0i8x != null) {
                    try {
                        String strLIZJ2 = ((C0I8V) c0i8x.LJ).LIZJ();
                        if (!StringUtils.isEmpty(strLIZJ2)) {
                            jSONObject2.put("device_id", strLIZJ2);
                        }
                        if (!z) {
                            String strLJ = LJIILJJIL.LJ();
                            if (!StringUtils.isEmpty(strLJ)) {
                                jSONObject2.put("openudid", strLJ);
                            }
                        }
                        String str8 = LJIILJJIL.LJIIJ;
                        if (!StringUtils.isEmpty(str8)) {
                            jSONObject2.put("install_id", str8);
                        }
                        String strLIZIZ = ((C0I8V) LJIILJJIL.LJ).LIZIZ();
                        if (!StringUtils.isEmpty(strLIZIZ)) {
                            jSONObject2.put("clientudid", strLIZIZ);
                        }
                        String strLIZJ3 = LJIILJJIL.LIZJ();
                        if (!StringUtils.isEmpty(strLIZJ3)) {
                            jSONObject2.put("klink_egdi", strLIZJ3);
                        }
                        JSONArray jSONArrayLIZLLL = LJIILJJIL.LIZLLL();
                        if (jSONArrayLIZLLL.length() > 0) {
                            jSONObject2.put("ipv6_list", jSONArrayLIZLLL);
                        }
                    } catch (Exception e7) {
                        CatcherTrace.reportThrowable(e7, "c.s.a.dev4.ba.RegistrationHeaderHelper", "ghea", "java/lang/Exception", ProfileManager.VERSION);
                        LJIIIIZZ(e7);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                    }
                }
                if (DeviceRegisterManager.isNewUserMode(context)) {
                    try {
                        jSONObject2.put("new_user_mode", 1);
                    } catch (JSONException e8) {
                        CatcherTrace.reportThrowable(e8, "c.s.a.dev4.ba.RegistrationHeaderHelper", "ghea", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
                    }
                }
                try {
                    String country = Locale.getDefault().getCountry();
                    if (!StringUtils.isEmpty(country)) {
                        jSONObject2.put("region", country);
                    }
                    String id = Calendar.getInstance().getTimeZone().getID();
                    if (!StringUtils.isEmpty(id)) {
                        jSONObject2.put("tz_name", id);
                    }
                    jSONObject2.put("tz_offset", Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()) / 1000);
                    String strLJIJI = C453330HjM.LJIJI(context);
                    if (!StringUtils.isEmpty(strLJIJI)) {
                        jSONObject2.put("sim_region", strLJIJI);
                    }
                } catch (Throwable th6) {
                    CatcherTrace.reportThrowable(th6, "c.s.a.dev4.ba.RegistrationHeaderHelper", "ghea", "java/lang/Throwable", ProfileManager.VERSION);
                    LJIIIIZZ(th6);
                }
                if (!z) {
                    C465900I8r.LIZJ(context, LJIILJJIL, jSONObject2, !LJIILLIIL, zIsTouristMode);
                }
                if (!TextUtils.isEmpty(LJIIZILJ)) {
                    try {
                        jSONObject2.put("old_did", LJIIZILJ);
                    } catch (JSONException e9) {
                        CatcherTrace.reportThrowable(e9, "c.s.a.dev4.ba.RegistrationHeaderHelper", "ghea", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e9);
                    }
                }
                synchronized (LJIILIIL) {
                    LJIIIZ = jSONObject2;
                    LJIJJ = z;
                    LIZ(jSONObject2, jSONObject);
                }
                return true;
            } catch (Exception e10) {
                CatcherTrace.reportThrowable(e10, "c.s.a.dev4.ba.RegistrationHeaderHelper", "ghea", "java/lang/Exception", ProfileManager.VERSION);
                LJIIIIZZ(e10);
                return false;
            }
        }
    }
}
