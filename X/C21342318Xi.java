package X;

import O.O;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.utils.ScreenUtils;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18Xi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21342318Xi {
    public static int[] LJIILL() {
        DisplayMetrics displayMetrics = C18WZ.LJII.getResources().getDisplayMetrics();
        if (displayMetrics == null) {
            displayMetrics = C18WZ.LJII.getResources().getDisplayMetrics();
        }
        int[] iArr = new int[2];
        if (displayMetrics != null) {
            iArr[0] = displayMetrics.widthPixels;
            iArr[1] = displayMetrics.heightPixels;
        }
        return iArr;
    }

    public static JSONObject LJJIIJZLJL() {
        try {
            String string = C18WR.LJII().LIZ.getString("key_splash_show_times_map", "");
            if (!TextUtils.isEmpty(string)) {
                return new JSONObject(string);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.SplashAdUtils", "tryGetShowTimesInfo", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static int LJFF() {
        int i;
        int iLIZIZ = (int) C2198208cb.LIZIZ(C18WZ.LJII, 0);
        if (iLIZIZ <= 0) {
            Point point = new Point();
            WindowManager windowManager = (WindowManager) C18WZ.LJII.getSystemService("window");
            if (windowManager != null) {
                windowManager.getDefaultDisplay().getSize(point);
            }
            double d = C18WZ.LJII.getResources().getDisplayMetrics().density;
            if (d <= 1.1d) {
                i = 100;
            } else if (d <= 1.6d) {
                i = 960;
            } else {
                i = 1260;
            }
            int i2 = point.y;
            String str = ScreenUtils.LIZ;
            return (((i2 - ScreenUtils.LJ(C18WZ.LJII)) * CameraPositionSearchWaitTime.DEFAULT) / i) + ((int) C2198208cb.LIZIZ(C18WZ.LJII, 25.0f));
        }
        return iLIZIZ;
    }

    public static StringBuilder LJII() {
        StringBuilder sb = new StringBuilder(1024);
        TelephonyManager telephonyManager = (TelephonyManager) C18WZ.LJII.getSystemService("phone");
        InterfaceC21348718Zu interfaceC21348718ZuLIZJ = C18WZ.LIZJ();
        String strLIZ = interfaceC21348718ZuLIZJ.LIZ(telephonyManager);
        if (!C20464714vi.LIZIZ(strLIZ)) {
            sb.append("&carrier=");
            sb.append(Uri.encode(strLIZ));
        }
        String strLIZJ = interfaceC21348718ZuLIZJ.LIZJ(telephonyManager);
        if (!C20464714vi.LIZIZ(strLIZJ)) {
            sb.append("&mcc_mnc=");
            sb.append(Uri.encode(strLIZJ));
        }
        DisplayMetrics displayMetrics = C18WZ.LJII.getResources().getDisplayMetrics();
        Context context = C18WZ.LJII;
        int iLIZ = ScreenUtils.LIZ(context);
        int iLIZIZ = ScreenUtils.LIZIZ(C18WZ.LJII, false);
        int iLJ = displayMetrics.heightPixels - ScreenUtils.LJ(context);
        sb.append("&sdk_version=");
        sb.append(C18WZ.LIZ);
        sb.append("&ad_area=");
        sb.append(displayMetrics.widthPixels);
        sb.append("x");
        sb.append(iLJ);
        sb.append("&display_density=");
        sb.append(iLIZIZ);
        sb.append("x");
        sb.append(iLIZ);
        sb.append("&dpi=");
        if (C2198208cb.LIZ == -1 && context != null) {
            C2198208cb.LIZ = context.getApplicationContext().getResources().getDisplayMetrics().densityDpi;
        }
        sb.append(C2198208cb.LIZ);
        int iLJFF = LJFF();
        if (iLJFF > 0) {
            sb.append("&bh=");
            sb.append(iLJFF);
        }
        sb.append("&display_dpi=");
        sb.append(displayMetrics.densityDpi);
        sb.append("&density=");
        sb.append(displayMetrics.density);
        return sb;
    }

    public static String LJIIZILJ() {
        String strLIZJ = C18WZ.LIZ().LIZJ();
        if (C20464714vi.LIZIZ(strLIZJ)) {
            SplashAdLogger.DEFAULT.aLogI("SplashAdUtils", "app_name = null，请确认是否正确初始化 SDK！", 0L);
            return null;
        }
        StringBuilder sb = new StringBuilder(5120);
        try {
            sb.append("/api/ad/splash/");
            sb.append(strLIZJ);
            sb.append("/v14/");
            sb.append("?_unused=0");
            sb.append((CharSequence) LJII());
            C18WB c18wb = (C18WB) C1571770qtY.a.getService(C18WB.class);
            if (c18wb != null) {
                sb.append(LJIIIZ(c18wb.LIZJ()));
            }
            sb.append("&refresh_num=");
            sb.append(C18WR.LJII().LJIIJ() + 1);
            sb.append("&is_cold_start=");
            sb.append(C18WZ.LJIJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.SplashAdUtils", "getSplashPreloadUrl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return sb.toString();
    }

    public static boolean LJJ(C21342218Xh c21342218Xh) {
        return LJJI(c21342218Xh, C18WR.LJII());
    }

    public static boolean LJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    public static String LJIIIIZZ(C21342518Xk c21342518Xk) {
        if (c21342518Xk != null && c21342518Xk.LIZJ()) {
            return LJIILJJIL(c21342518Xk.LIZIZ());
        }
        return null;
    }

    public static String LJIIJ(String str) {
        if (C20464714vi.LIZIZ(str)) {
            return null;
        }
        String str2 = C18WZ.LIZ;
        if (TextUtils.isEmpty(null)) {
            return null;
        }
        return LIZLLL(null, str);
    }

    public static String LJIILJJIL(String str) {
        if (C20464714vi.LIZIZ(str)) {
            return null;
        }
        C18WR.LJII().getClass();
        String strLJIIIZ = C18WR.LJIIIZ();
        if (TextUtils.isEmpty(strLJIIIZ)) {
            return null;
        }
        return LIZLLL(strLJIIIZ, str);
    }

    public static String LJIILLIIL(C21342218Xh c21342218Xh) {
        if (c21342218Xh != null && c21342218Xh.LIZJ()) {
            return LJIILJJIL(c21342218Xh.LIZLLL);
        }
        return null;
    }

    public static String LJIJI(C21342518Xk c21342518Xk) {
        if (c21342518Xk != null && c21342518Xk.LIZJ()) {
            return LJIILJJIL(c21342518Xk.LIZLLL);
        }
        return null;
    }

    public static C1570330qrE LJIJJLI(String str) {
        if (!TextUtils.isEmpty(str)) {
            return new C1570330qrE(str, LJIJ(str));
        }
        return null;
    }

    public static HashMap<String, Object> LJI(JSONObject jSONObject) {
        HashMap<String, Object> map = new HashMap<>();
        if (jSONObject == null) {
            return map;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt instanceof JSONObject) {
                map.put(next, LJI((JSONObject) objOpt));
            } else if (objOpt instanceof JSONArray) {
                map.put(next, LJJIII((JSONArray) objOpt));
            } else {
                map.put(next, objOpt);
            }
        }
        return map;
    }

    public static String LJIIJJI(C21342218Xh c21342218Xh) {
        List<String> list;
        if (c21342218Xh == null || (list = c21342218Xh.LIZ) == null || list.isEmpty()) {
            return null;
        }
        String str = list.get(0);
        if (C20464714vi.LIZIZ(str) && list.size() >= 2) {
            String str2 = list.get(1);
            if (C20464714vi.LIZIZ(str2) && list.size() >= 3) {
                return list.get(2);
            }
            return str2;
        }
        return str;
    }

    public static List<Object> LJJIII(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objOpt = jSONArray.opt(i);
            if (objOpt instanceof JSONObject) {
                arrayList.add(LJI((JSONObject) objOpt));
            } else if (objOpt instanceof JSONArray) {
                arrayList.add(LJJIII((JSONArray) objOpt));
            } else {
                arrayList.add(objOpt);
            }
        }
        return arrayList;
    }

    public static boolean LJJIIJ(C21342218Xh c21342218Xh) {
        if (c21342218Xh != null && c21342218Xh.LIZJ()) {
            boolean zLJIL = LJIL(c21342218Xh.LIZLLL, C18WR.LJII());
            if (!zLJIL && !TextUtils.isEmpty(c21342218Xh.LJ) && (zLJIL = LJIL(c21342218Xh.LJFF, C18WR.LJII()))) {
                c21342218Xh.LJIIIIZZ = true;
            }
            return zLJIL;
        }
        return false;
    }

    public static String LJIIIZ(Map<String, String> map) {
        if (map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!C20464714vi.LIZIZ(entry.getKey()) && !C20464714vi.LIZIZ(entry.getValue())) {
                sb.append("&");
                sb.append(String.format("%s=%s", entry.getKey(), entry.getValue()));
            }
        }
        return sb.toString();
    }

    public static int LJIJ(String str) {
        if (C20464714vi.LIZIZ(str)) {
            return 0;
        }
        try {
            String scheme = Uri.parse(str).getScheme();
            if (C20464714vi.LIZIZ(scheme)) {
                return 0;
            }
            if (!TextUtils.isEmpty(str) && (str.startsWith("http://") || str.startsWith("https://"))) {
                return 2;
            }
            if (C18WZ.LIZ() != null && "13".equals(C18WZ.LIZ().LIZIZ())) {
                if ("jdsdk".equalsIgnoreCase(scheme)) {
                    return 3;
                }
                if ("taobaosdk".equalsIgnoreCase(scheme)) {
                    return 4;
                }
            }
            if (!TextUtils.isEmpty(str) && str.startsWith("sslocal://")) {
                String host = Uri.parse(str).getHost();
                if (!"microapp".equals(host)) {
                    if ("microgame".equals(host)) {
                        return 5;
                    }
                } else {
                    return 5;
                }
            }
            return 1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.SplashAdUtils", "getSplashUrlType", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static boolean LJJII(C18YD c18yd) {
        String str;
        C21342818Xn c21342818Xn;
        Function2 function2 = new Function2() { // from class: X.18Xj
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C18YD c18yd2 = (C18YD) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return Boolean.TRUE;
                }
                C21342918Xo c21342918Xo = c18yd2.V2;
                if (c21342918Xo != null && C21342318Xi.LJJIIJ(c21342918Xo.LIZ)) {
                    c18yd2.T2 = 0;
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            }
        };
        int iLJFF = c18yd.LJFF();
        if (iLJFF != 0) {
            boolean zLJIL = false;
            if (iLJFF != 2) {
                if (iLJFF == 6 && (c21342818Xn = c18yd.q) != null && c21342818Xn.LIZIZ() && LJJIIJ(c18yd.LJJJIL())) {
                    return true;
                }
                return false;
            }
            C21342518Xk c21342518Xk = c18yd.C;
            if (c21342518Xk != null && c21342518Xk.LIZJ()) {
                C21342518Xk c21342518Xk2 = c18yd.C;
                if (c21342518Xk2 != null) {
                    str = c21342518Xk2.LJI;
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str) && (zLJIL = LJIL(c21342518Xk.LIZIZ(), C18WR.LJII()))) {
                    c21342518Xk.LJIIIZ = true;
                } else {
                    zLJIL = LJIL(c21342518Xk.LIZLLL, C18WR.LJII());
                }
            }
            return ((Boolean) function2.invoke(Boolean.valueOf(zLJIL), c18yd)).booleanValue();
        }
        return ((Boolean) function2.invoke(Boolean.valueOf(LJJIIJ(c18yd.LJJJIL())), c18yd)).booleanValue();
    }

    public static int LJIIL(int i, String str) {
        try {
            i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.SplashAdUtils", "getOrDefaultColor", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return i;
        }
    }

    public static int LJIILIIL(String str, String str2) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.SplashAdUtils", "getOrDefaultColor", "java/lang/Exception", ProfileManager.VERSION);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
        }
    }

    public static boolean LJJI(C21342218Xh c21342218Xh, C18WR c18wr) {
        if (c21342218Xh != null && c21342218Xh.LIZJ() && LJIL(c21342218Xh.LIZLLL, c18wr)) {
            return true;
        }
        return false;
    }

    public static boolean LJJIFFI(C21342518Xk c21342518Xk, C18WR c18wr) {
        if (c21342518Xk != null && c21342518Xk.LIZJ() && LJIL(c21342518Xk.LIZLLL, c18wr)) {
            return true;
        }
        return false;
    }

    public static String LIZLLL(String str, String str2) {
        try {
            File file = new File(str);
            if (!file.isDirectory()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            if (!file.exists()) {
                file.mkdirs();
            }
            new StringBuilder();
            return O.C(str, C0HG5.LIZ(str2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.SplashAdUtils", "checkPath", "java/lang/Exception", ProfileManager.VERSION);
            SplashAdLogger.DEFAULT.e("SplashAdUtils", "开屏广告缓存路径不合法！");
            return null;
        }
    }

    public static String LJIJJ(C21342518Xk c21342518Xk, boolean z) {
        if (!TextUtils.isEmpty(c21342518Xk.LJI)) {
            String str = C18WZ.LIZ;
            if (!TextUtils.isEmpty(null) && z) {
                if (!c21342518Xk.LIZJ()) {
                    return null;
                }
                return LJIIJ(c21342518Xk.LIZIZ());
            }
            return LJIIIIZZ(c21342518Xk);
        }
        String str2 = C18WZ.LIZ;
        if (!TextUtils.isEmpty(null) && z) {
            if (!c21342518Xk.LIZJ()) {
                return null;
            }
            return LJIIJ(c21342518Xk.LIZLLL);
        }
        return LJIJI(c21342518Xk);
    }

    public static boolean LJIL(String str, C18WR c18wr) {
        if (C20464714vi.LIZIZ(str)) {
            return false;
        }
        String[] strArr = {LJIIJ(str), LJIILJJIL(str)};
        int i = 0;
        do {
            String str2 = strArr[i];
            if (!TextUtils.isEmpty(str2) && new File(str2).exists()) {
                if (c18wr.LJIILIIL(str)) {
                    return true;
                }
                C18W1.LIZIZ().getClass();
                C18WV c18wvLIZJ = C18WV.LIZJ();
                c18wvLIZJ.getClass();
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                    c18wvLIZJ.LIZ.put(str2, str);
                }
            }
            i++;
        } while (i < 2);
        synchronized (c18wr) {
            if (C20464714vi.LIZIZ(str)) {
                return false;
            }
            C21344018Xz c21344018Xz = c18wr.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("splash_ad_url_has_download_");
            sb.append(C0HG5.LIZ(str));
            c21344018Xz.erase(StringBuilderCache.release(sb));
            c21344018Xz.apply();
            return false;
        }
    }

    public static void LIZIZ(StringBuilder sb, int i, String str) {
        sb.append("?_unused=0");
        sb.append((CharSequence) LJII());
        C18WB c18wb = (C18WB) C1571770qtY.a.getService(C18WB.class);
        if (c18wb != null) {
            sb.append(LJIIIZ(c18wb.LIZJ()));
        }
        int iLJIIJ = C18WR.LJII().LJIIJ();
        int i2 = C18WZ.LJIJ;
        SplashAdLogger splashAdLogger = SplashAdLogger.DEFAULT;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("发送 stock 请求，当前刷次是 ");
        sb2.append(iLJIIJ);
        splashAdLogger.aLogI("SplashAdUtils", StringBuilderCache.release(sb2), 0L);
        sb.append("&refresh_num=");
        sb.append(iLJIIJ);
        sb.append("&reason=");
        sb.append(i);
        if (!TextUtils.isEmpty(str)) {
            sb.append("&launch_mode=");
            sb.append(str);
        }
        sb.append("&is_cold_start=");
        sb.append(i2);
    }

    public static FrameLayout.LayoutParams LIZJ(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        if (i > 0 && i2 > 0) {
            float f = i;
            float f2 = i2;
            float f3 = f / f2;
            float f4 = i3;
            float f5 = i4;
            float f6 = f4 / f5;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (f6 > f3) {
                i6 = (int) ((f4 * f2) / f5);
                i5 = i2;
            } else {
                if (f6 < f3) {
                    i5 = (int) ((f * f5) / f4);
                    i6 = i;
                }
                return layoutParams;
            }
            int i7 = (-Math.abs(i6 - i)) / 2;
            int i8 = (-Math.abs(i5 - i2)) / 2;
            layoutParams.setMargins(i7, i8, i7, i8);
            return layoutParams;
        }
        return null;
    }

    public static List<C18YD> LIZ(JSONArray jSONArray, long j, boolean z, boolean z2) throws JSONException {
        JSONObject jSONObjectLJJIIJZLJL;
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            int length = jSONArray.length();
            if (!z && !C18WZ.LIZLLL().LJIL) {
                jSONObjectLJJIIJZLJL = null;
            } else {
                jSONObjectLJJIIJZLJL = LJJIIJZLJL();
            }
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    C18YD c18yd = new C18YD();
                    c18yd.LJJIJIIJIL(jSONObjectOptJSONObject, j, z);
                    if ((z || C18WZ.LIZLLL().LJIL) && jSONObjectLJJIIJZLJL != null) {
                        int iOptInt = jSONObjectLJJIIJZLJL.optInt(String.valueOf(c18yd.k), 0);
                        c18yd.L0 = iOptInt;
                        SplashAdLogger splashAdLogger = SplashAdLogger.DEFAULT;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("更新了展示次数，id为：");
                        sb.append(c18yd.k);
                        sb.append("，当前展示次数为：");
                        sb.append(iOptInt);
                        splashAdLogger.aLogI("SplashAdUtils", StringBuilderCache.release(sb), 0L);
                    }
                    c18yd.H1 = z2;
                    arrayList.add(c18yd);
                }
            }
        }
        return arrayList;
    }
}
