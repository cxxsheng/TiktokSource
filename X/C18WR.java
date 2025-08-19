package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18WR, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18WR implements InterfaceC21332018Tj {
    public static volatile C18WR LIZJ;
    public static String LIZLLL;
    public static final Calendar LJ = Calendar.getInstance();
    public volatile C21344018Xz LIZ;
    public JSONObject LIZIZ;

    public final void LIZJ() {
        this.LIZ.apply();
    }

    public final InterfaceC21332018Tj LIZ() {
        this.LIZ.LIZ(LJIIJ() + 1, "key_splash_ad_show_sequence");
        return this;
    }

    public final long LJFF() {
        return this.LIZ.getLong("key_splash_ad_showed_time", -1L);
    }

    public static int LJ() {
        Calendar calendar = LJ;
        calendar.setTimeInMillis(System.currentTimeMillis());
        return calendar.get(5) + calendar.get(2) + calendar.get(1);
    }

    public static C18WR LJII() {
        if (LIZJ == null) {
            synchronized (C18WR.class) {
                if (LIZJ == null) {
                    LIZJ = new C18WR();
                }
            }
        }
        return LIZJ;
    }

    public static String LJIIIZ() {
        String strRelease = C18WZ.LJIIL;
        if (TextUtils.isEmpty(strRelease)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C18WZ.LJII).getAbsolutePath());
            sb.append("/splashCache/");
            strRelease = StringBuilderCache.release(sb);
        }
        String str = File.separator;
        if (!strRelease.endsWith(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(str);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    public final String LIZLLL() {
        Calendar calendar = LJ;
        calendar.setTimeInMillis(System.currentTimeMillis());
        return calendar.get(1) + "/" + calendar.get(2) + "/" + calendar.get(5);
    }

    public final boolean LJI() {
        if (LJ() != this.LIZ.getInt("show_splash_ad_day")) {
            int iLJ = LJ();
            C21344018Xz c21344018Xz = this.LIZ;
            c21344018Xz.LIZ(iLJ, "show_splash_ad_day");
            c21344018Xz.apply();
            this.LIZ.LIZ(0, "splash_ad_show_count");
            this.LIZ.LIZJ("splash_ad_has_first_refresh", false);
            LIZJ();
            return false;
        }
        return this.LIZ.getBoolean("splash_ad_has_first_refresh");
    }

    public final String[] LJIIIIZZ() {
        String string = this.LIZ.getString("key_last_request_show_ads", "");
        if (string != null && !string.isEmpty()) {
            SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLastRequestShowAds");
            sb.append(string);
            splashAdLogger.aLogI("SplashAdRepertory", StringBuilderCache.release(sb), 0L);
            return string.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        return null;
    }

    public final int LJIIJ() {
        if (!LIZLLL().equals(this.LIZ.getString("key_last_show_sequence_day", ""))) {
            C21344018Xz c21344018Xz = this.LIZ;
            c21344018Xz.LIZ(0, "key_splash_ad_show_sequence");
            c21344018Xz.apply();
            String strLIZLLL = LIZLLL();
            C21344018Xz c21344018Xz2 = this.LIZ;
            c21344018Xz2.storeString("key_last_show_sequence_day", strLIZLLL);
            c21344018Xz2.apply();
            return 0;
        }
        return this.LIZ.getInt("key_splash_ad_show_sequence");
    }

    public final int LJIIL() {
        if (LJ() != this.LIZ.getInt("show_splash_ad_day")) {
            this.LIZ.LIZ(0, "splash_ad_show_count");
            this.LIZ.LIZJ("splash_ad_has_first_refresh", false);
            LIZJ();
            int iLJ = LJ();
            C21344018Xz c21344018Xz = this.LIZ;
            c21344018Xz.LIZ(iLJ, "show_splash_ad_day");
            c21344018Xz.apply();
            return 0;
        }
        return this.LIZ.getInt("splash_ad_show_count");
    }

    public C18WR() {
        JSONObject jSONObject;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C18WZ.LJII));
        sb.append("/SplashData/");
        LIZLLL = StringBuilderCache.release(sb);
        if (this.LIZ == null) {
            this.LIZ = new C21344018Xz(C18WZ.LJII);
        }
        try {
            jSONObject = new JSONObject(this.LIZ.getString("splash_ad_extra_data", "{}"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.SplashAdRepertory", "getSplashAdExtraDataFromLocal", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            jSONObject = new JSONObject();
        }
        this.LIZIZ = jSONObject;
    }

    public final String LJIIJJI() throws Throwable {
        FileInputStream fileInputStream;
        if (C18WZ.LJJIFFI) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZLLL);
            sb.append("splash_ad_ordered_data");
            File file = new File(StringBuilderCache.release(sb));
            FileInputStream fileInputStream2 = null;
            strLIZIZ = null;
            String strLIZIZ = null;
            if (!file.exists()) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        strLIZIZ = C1787070wUo.LIZIZ(fileInputStream);
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.FileUtils", "gstrffi", "java/lang/Exception", ProfileManager.VERSION);
                        C1787070wUo.LIZ(fileInputStream);
                        return strLIZIZ;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    C1787070wUo.LIZ(fileInputStream2);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                C1787070wUo.LIZ(fileInputStream2);
                throw th;
            }
            C1787070wUo.LIZ(fileInputStream);
            return strLIZIZ;
        }
        return this.LIZ.getString("splash_ad_data", "");
    }

    public final void LJIILJJIL(C21342218Xh c21342218Xh) {
        if (c21342218Xh != null && !C20464714vi.LIZIZ(c21342218Xh.LIZLLL)) {
            LJIIZILJ(c21342218Xh.LIZLLL);
        }
    }

    public final void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bda_splash");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        C21344018Xz c21344018Xz = this.LIZ;
        c21344018Xz.LIZ(this.LIZ.getInt(strRelease) + 1, strRelease);
        c21344018Xz.apply();
    }

    public final synchronized boolean LJIILIIL(String str) {
        if (C20464714vi.LIZIZ(str)) {
            return false;
        }
        C21344018Xz c21344018Xz = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("splash_ad_url_has_download_");
        sb.append(C0HG5.LIZ(str));
        return c21344018Xz.getBoolean(StringBuilderCache.release(sb));
    }

    public final synchronized void LJIIZILJ(String str) {
        if (C20464714vi.LIZIZ(str)) {
            return;
        }
        C21344018Xz c21344018Xz = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("splash_ad_url_has_download_");
        sb.append(C0HG5.LIZ(str));
        c21344018Xz.LIZJ(StringBuilderCache.release(sb), true);
        c21344018Xz.apply();
    }

    public final InterfaceC21332018Tj LJIILL(String str) {
        if (str != null && !str.isEmpty() && !str.contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            String string = this.LIZ.getString("key_last_request_show_ads", "");
            if (string != null && !string.isEmpty()) {
                for (String str2 : string.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    if (str2 != null && str2.equals(str)) {
                        return this;
                    }
                }
                C21344018Xz c21344018Xz = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(string);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(str);
                c21344018Xz.storeString("key_last_request_show_ads", StringBuilderCache.release(sb));
            } else {
                this.LIZ.storeString("key_last_request_show_ads", str);
            }
            SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("saveLastRequestShowAds，存入");
            sb2.append(str);
            splashAdLogger.aLogI("SplashAdRepertory", StringBuilderCache.release(sb2), 0L);
            return this;
        }
        SplashAdLogger.PICK.aLogI("SplashAdRepertory", "saveLastRequestShowAds，ID非法", 0L);
        return this;
    }

    public final void LJIILLIIL(String str) {
        byte[] bytes;
        FileOutputStream fileOutputStream;
        if (C18WZ.LJJIFFI) {
            String str2 = LIZLLL;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty("splash_ad_ordered_data") && (bytes = str.getBytes()) != null && bytes.length > 0 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty("splash_ad_ordered_data")) {
                File file = new File(str2);
                if (!file.exists() && !file.mkdir()) {
                    return;
                }
                FileOutputStream fileOutputStream2 = null;
                try {
                    try {
                        fileOutputStream = new FileOutputStream(str2 + "splash_ad_ordered_data", false);
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                    }
                } catch (Exception e) {
                    e = e;
                }
                try {
                    fileOutputStream.write(bytes);
                    fileOutputStream.flush();
                    C1787070wUo.LIZ(fileOutputStream);
                    return;
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream2 = fileOutputStream;
                    CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.FileUtils", "wrtfi", "java/lang/Exception", ProfileManager.VERSION);
                    SplashAdLogger.DEFAULT.e("FileUtils", "Exception:" + e);
                    C1787070wUo.LIZ(fileOutputStream2);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    C1787070wUo.LIZ(fileOutputStream);
                    throw th;
                }
            }
            return;
        }
        this.LIZ.storeString("splash_ad_data", str);
    }

    public final void LJIJ(List<C18YD> list) throws JSONException {
        if (list != null) {
            ArrayList arrayList = (ArrayList) list;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C18YD c18yd = (C18YD) it.next();
                    long j = c18yd.k;
                    long j2 = c18yd.c;
                    try {
                        String str = j + "";
                        JSONObject jSONObjectOptJSONObject = this.LIZIZ.optJSONObject(str);
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        jSONObjectOptJSONObject.putOpt("model_fetch_time", Long.valueOf(j2));
                        this.LIZIZ.putOpt(str, jSONObjectOptJSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.SplashAdRepertory", "setAdFetchTime", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    long j3 = c18yd.k;
                    int i = c18yd.E;
                    try {
                        String str2 = j3 + "";
                        JSONObject jSONObjectOptJSONObject2 = this.LIZIZ.optJSONObject(str2);
                        if (jSONObjectOptJSONObject2 == null) {
                            jSONObjectOptJSONObject2 = new JSONObject();
                        }
                        jSONObjectOptJSONObject2.putOpt("callback_code", Integer.valueOf(i));
                        this.LIZIZ.putOpt(str2, jSONObjectOptJSONObject2);
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.ad.spl.co.SplashAdRepertory", "setCallbackCode", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    List<C18YD> list2 = c18yd.y;
                    if (list2 != null && !((ArrayList) list2).isEmpty()) {
                        LJIJ(list2);
                    }
                }
            }
        }
    }
}
