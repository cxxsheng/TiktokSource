package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.18WV, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18WV {
    public static volatile C18WV LIZIZ;
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();

    public static C18WV LIZJ() {
        if (LIZIZ == null) {
            synchronized (C18WV.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C18WV();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZLLL() {
        if (!C18WZ.LJIILJJIL) {
            return;
        }
        if (Math.abs(System.currentTimeMillis() - C18WR.LJII().LIZ.getLong("clear_local_cache_time", 0L)) < Math.min(C18WZ.LJIILIIL, 3600000L)) {
            return;
        }
        C18WZ.LIZIZ().execute(new Runnable() { // from class: X.18WX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
                C18WR.LJII().getClass();
                String strLJIIIZ = C18WR.LJIIIZ();
                if (!C20464714vi.LIZIZ(strLJIIIZ)) {
                    C18WV.LIZ(strLJIIIZ);
                }
                String str = C18WZ.LIZ;
                if (!TextUtils.isEmpty(null)) {
                    C18WV.LIZ(null);
                }
                try {
                    JSONArray jSONArray = new JSONArray(C18WR.LJII().LIZ.getString("splash_ad_local_cache_data", ""));
                    JSONArray jSONArray2 = new JSONArray();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C18WR c18wrLJII = C18WR.LJII();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("local_url");
                            long jOptLong = jSONObjectOptJSONObject.optLong("local_data_expire_time");
                            if (!C20464714vi.LIZIZ(strOptString)) {
                                File file = new File(strOptString);
                                if (file.exists()) {
                                    if (jCurrentTimeMillis > jOptLong) {
                                        if (file.isDirectory()) {
                                            C1759730vmi.LIZ(file);
                                        } else {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                        }
                                        SplashAdLogger.DEFAULT.d("SplashAdDiskCacheManager", "文件 " + strOptString + "已过期，被系统删除");
                                    } else {
                                        jSONArray2.put(jSONObjectOptJSONObject);
                                    }
                                }
                                C21344018Xz c21344018Xz = c18wrLJII.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("bda_splash");
                                sb.append(strOptString);
                                c21344018Xz.erase(StringBuilderCache.release(sb));
                            }
                        }
                    }
                    c18wrLJII.LIZ.storeString("splash_ad_local_cache_data", jSONArray2.toString());
                    c18wrLJII.LIZJ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.SplashAdDiskCacheManager", "clearDiskCacheByExpireTime", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                C18WR c18wrLJII2 = C18WR.LJII();
                c18wrLJII2.LIZ.LIZIZ(System.currentTimeMillis(), "clear_local_cache_time");
                c18wrLJII2.LIZJ();
            }
        });
    }

    public static void LIZIZ() {
        long jLJ;
        C18WR.LJII().getClass();
        String strLJIIIZ = C18WR.LJIIIZ();
        if (!C20464714vi.LIZIZ(strLJIIIZ)) {
            try {
                jLJ = C1787070wUo.LJ(new File(strLJIIIZ)) / 1024;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.SplashAdDiskCacheManager", "reportDiskUsageAndReport", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                jLJ = 0;
            }
            Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
            C21331618Tf.LIZ().getClass();
            HashMap map = new HashMap();
            map.put("size", Long.valueOf(jLJ));
            SplashMonitorEventManager.LIZ("bdas_splash_monitor_splash_folder_size", map);
        }
    }

    public final void LJ() {
        ConcurrentHashMap<String, String> concurrentHashMap = this.LIZ;
        if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
            for (Map.Entry<String, String> entry : this.LIZ.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                    File file = new File(key);
                    if (file.exists() && !C18WR.LJII().LJIILIIL(value)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                }
            }
            this.LIZ.clear();
        }
    }

    public static void LIZ(String str) {
        File[] fileArrListFiles;
        try {
            File file = new File(str);
            if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
                for (File file2 : fileArrListFiles) {
                    long j = C18WZ.LJIILIIL;
                    if (file2 != null) {
                        if (j <= 0 || System.currentTimeMillis() - file2.lastModified() > j) {
                            if (file2.exists()) {
                                if (file2.isDirectory()) {
                                    C1787070wUo.LIZJ(file2);
                                } else {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                }
                            }
                            SplashAdLogger splashAdLogger = SplashAdLogger.DEFAULT;
                            new StringBuilder();
                            splashAdLogger.d("SplashAdDiskCacheManager", O.C("文件 ", str, "已过期，被系统删除"));
                        }
                    } else {
                        SplashAdLogger splashAdLogger2 = SplashAdLogger.DEFAULT;
                        new StringBuilder();
                        splashAdLogger2.d("SplashAdDiskCacheManager", O.C("文件 ", str, "已过期，被系统删除"));
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.SplashAdDiskCacheManager", "cleca", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
