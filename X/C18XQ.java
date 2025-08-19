package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.arch.core.util.Function;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdResourcePreloadExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdDataManagerSelector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.event.SplashAdViewEventDispatcher;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.utils.NetworkUtils;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18XQ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18XQ {
    public static volatile C18XQ LIZ;

    public static C18XQ LJI() {
        if (LIZ == null) {
            synchronized (C18XQ.class) {
                if (LIZ == null) {
                    LIZ = new C18XQ();
                }
            }
        }
        return LIZ;
    }

    public static boolean LJFF(C18YD c18yd) throws JSONException {
        boolean zLIZIZ;
        C21342218Xh c21342218Xh;
        C21342918Xo c21342918Xo = c18yd.V2;
        if (c21342918Xo != null && (c21342218Xh = c21342918Xo.LIZ) != null && c21342218Xh.LIZJ()) {
            LIZJ(c21342218Xh, c18yd);
            zLIZIZ = LIZIZ(c18yd, c21342218Xh.LIZLLL, c21342218Xh.LIZ);
        } else {
            zLIZIZ = false;
        }
        C21342918Xo c21342918Xo2 = c18yd.V2;
        if (c21342918Xo2 != null && zLIZIZ) {
            C18WR.LJII().LJIILJJIL(c21342918Xo2.LIZ);
        }
        return zLIZIZ;
    }

    public static void LJIIL(C18YD c18yd) throws Throwable {
        String str;
        String strLJIILJJIL;
        String strRelease;
        C11HT c11ht;
        C18XV c18xv = c18yd.W;
        if (c18xv != null) {
            str = c18xv.LIZ;
            strLJIILJJIL = C21342318Xi.LJIILJJIL(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJIILJJIL);
            sb.append(".zip");
            strRelease = StringBuilderCache.release(sb);
        } else {
            str = "";
            strLJIILJJIL = "";
            strRelease = "";
        }
        File file = new File(strLJIILJJIL);
        if (!file.exists()) {
            if (C1571770qtY.a.getService(C18WB.class) != null && (c11ht = c18yd.f4457J) != null) {
                String siteId = c11ht.LIZ;
                Intrinsics.checkNotNullParameter(siteId, "siteId");
            }
            C1293930jfQ.LIZ(str, strRelease);
            if (new File(strRelease).exists()) {
                SplashAdLogger splashAdLogger = SplashAdLogger.REQUEST;
                splashAdLogger.aLogI("SplashAdDownloadManager", "检查转场文件是否已解压", 0L);
                if (!file.exists()) {
                    splashAdLogger.aLogI("SplashAdDownloadManager", "尝试解压转场文件", 0L);
                    if (!C1787070wUo.LJFF(strRelease, strLJIILJJIL)) {
                        splashAdLogger.aLogI("SplashAdDownloadManager", "解压失败，删除文件", 0L);
                        try {
                            C1787070wUo.LIZJ(file);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.pre1.do.SplashAdDownloadManager", "tryDownloadAdExtraData", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
        }
    }

    public static void LJIIIIZZ(List list) {
        boolean z;
        if (list != null) {
            if (!C18XM.LIZ(list)) {
                SplashAdLogger.REQUEST.aLogI("SplashAdDownloadManager", "准备开始下载广告素材", 0L);
                if (C18WZ.LJIILLIIL != null) {
                    final ArrayList arrayList = new ArrayList();
                    final ArrayList arrayList2 = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C18YD c18yd = (C18YD) it.next();
                        if (c18yd.LJJJJI() && !TextUtils.isEmpty(c18yd.M)) {
                            arrayList.add(c18yd.M);
                            arrayList2.add(c18yd);
                        }
                    }
                    C18XD.LIZ("service_splash_origin_operation", "duration_preload_origin_splash_resources", new Function() { // from class: X.18Tr
                        @Override // androidx.arch.core.util.Function
                        public final Object apply(Object obj) {
                            C18TM c18tm = C18WZ.LJIILLIIL;
                            List<String> list2 = arrayList;
                            C18TL c18tl = (C18TL) c18tm;
                            c18tl.getClass();
                            com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger splashAdLogger = com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger.COMMON;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("preLoadResources ads ");
                            sb.append(list2);
                            splashAdLogger.i(StringBuilderCache.release(sb));
                            if (!((Boolean) SplashAdResourcePreloadExperiment.LIZ.getValue()).booleanValue() && C21332918Ts.LIZ(false)) {
                                SplashAdDataManagerSelector.LIZ.LJIIZILJ(c18tl.LIZ, list2);
                                return null;
                            }
                            return null;
                        }
                    });
                }
                int iLIZ = NetworkUtils.LIZ(C18WZ.LJII);
                if (iLIZ != 0) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        LJ((C18YD) it2.next(), iLIZ);
                    }
                }
            }
            if (!NetworkUtils.LIZIZ(C18WZ.LJII)) {
                z = false;
            } else {
                z = !C18XM.LIZ(list);
            }
            if (z) {
                try {
                    if (NetworkUtils.LIZ(C18WZ.LJII) != 0) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            C18YD c18yd2 = (C18YD) it3.next();
                            if (c18yd2 != null && c18yd2.LJJJJJL()) {
                                int iLJFF = c18yd2.LJFF();
                                if (iLJFF != 0 && iLJFF != 1) {
                                    if (iLJFF != 2) {
                                        if (iLJFF != 6) {
                                        }
                                    } else {
                                        LJIIL(c18yd2);
                                    }
                                }
                                LJIIL(c18yd2);
                                if (!C18XM.LIZ(c18yd2.y)) {
                                    Iterator it4 = ((ArrayList) c18yd2.y).iterator();
                                    while (it4.hasNext()) {
                                        C18YD c18yd3 = (C18YD) it4.next();
                                        if (c18yd3 != null && c18yd3.LJJJJJL()) {
                                            LJIIL(c18yd3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.pre1.do.SplashAdDownloadManager", "tryDownloadExtraResources", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
            if (NetworkUtils.LIZIZ(C18WZ.LJII) && (!C18XM.LIZ(list))) {
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    C18YD c18yd4 = (C18YD) it5.next();
                    if (c18yd4 != null && c18yd4.LJJJJJL() && c18yd4.Q != 0) {
                        if (C21342318Xi.LJIJ(c18yd4.n) == 5) {
                            int i = c18yd4.Q;
                            if (i != 1) {
                                if (i == 2) {
                                    Context context = C18WZ.LJII;
                                    if (!NetworkUtils.LIZIZ(context) || NetworkUtils.LIZ(context) != 1) {
                                    }
                                }
                            }
                            "microgame".equals(Uri.parse(c18yd4.n).getHost());
                            C18WB c18wb = (C18WB) C1571770qtY.a.getService(C18WB.class);
                            if (c18wb != null) {
                                c18wb.LJFF(c18yd4.n);
                            }
                            SplashAdLogger splashAdLogger = SplashAdLogger.REQUEST;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("preload micro app success:");
                            sb.append(false);
                            splashAdLogger.d("SplashAdDownloadManager", StringBuilderCache.release(sb));
                        }
                    } else {
                        SplashAdLogger.REQUEST.d("SplashAdDownloadManager", "invalid splashAd or not preload");
                    }
                }
            }
        }
        if (C18WZ.LJJII) {
            C18WV.LIZJ().LJ();
        }
        C18WV.LIZJ().getClass();
        C18WV.LIZIZ();
    }

    public static void LJIIJ(C18YD c18yd, boolean z) {
        HashMap map = new HashMap();
        map.put("is_necessary", Integer.valueOf(z ? 1 : 0));
        Lazy<SplashAdViewEventDispatcher> lazy = SplashAdViewEventDispatcher.LIZIZ;
        C18XT.LIZ().getClass();
        SplashAdViewEventDispatcher.LIZLLL("splash_start_download", c18yd, null, map);
    }

    public static void LIZ(long j, String str) throws JSONException {
        JSONArray jSONArray;
        try {
            if (!C20464714vi.LIZIZ(str) && j > 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("local_url", str).putOpt("local_data_expire_time", Long.valueOf(j));
                synchronized (C18WR.class) {
                    String string = C18WR.LJII().LIZ.getString("splash_ad_local_cache_data", "");
                    if (C20464714vi.LIZIZ(string)) {
                        jSONArray = new JSONArray();
                    } else {
                        jSONArray = new JSONArray(string);
                    }
                    jSONArray.put(jSONObject);
                    C18WR c18wrLJII = C18WR.LJII();
                    c18wrLJII.LIZ.storeString("splash_ad_local_cache_data", jSONArray.toString());
                    c18wrLJII.LIZJ();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.pre1.do.SplashAdDownloadManager", "appendSplashLocalDataInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZJ(C21342218Xh c21342218Xh, C18YD c18yd) {
        boolean z = false;
        if (!TextUtils.isEmpty(c21342218Xh.LJFF) && (!C18XM.LIZ(c21342218Xh.LJI))) {
            Iterator<String> it = c21342218Xh.LJI.iterator();
            while (it.hasNext()) {
                z |= !TextUtils.isEmpty(it.next());
            }
            if (z && !C21342318Xi.LJIL(c21342218Xh.LJFF, C18WR.LJII()) && LIZIZ(c18yd, c21342218Xh.LJFF, c21342218Xh.LJI)) {
                C18WR.LJII().LJIIZILJ(c21342218Xh.LJFF);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f3  */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.0qjo] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(X.C18YD r14, int r15) {
        /*
            Method dump skipped, instructions count: 1792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18XQ.LJ(X.18YD, int):void");
    }

    public static void LIZLLL(C18YD c18yd, int i, InterfaceC21342018Xf interfaceC21342018Xf) {
        if (interfaceC21342018Xf != null) {
            C18XS c18xs = new C18XS(c18yd, false);
            c18xs.LIZIZ(1);
            C18XZ.LIZIZ(interfaceC21342018Xf, new C21341918Xe(i, c18xs), c18yd, null);
        }
    }

    public static void LJIIIZ(C18YD c18yd, boolean z, boolean z2) {
        HashMap map = new HashMap();
        map.put("is_necessary", Integer.valueOf(z2 ? 1 : 0));
        if (z) {
            Lazy<SplashAdViewEventDispatcher> lazy = SplashAdViewEventDispatcher.LIZIZ;
            C18XT.LIZ().getClass();
            SplashAdViewEventDispatcher.LIZLLL("splash_download_success", c18yd, null, map);
        } else {
            Lazy<SplashAdViewEventDispatcher> lazy2 = SplashAdViewEventDispatcher.LIZIZ;
            C18XT.LIZ().getClass();
            SplashAdViewEventDispatcher.LIZLLL("splash_download_failed", c18yd, null, map);
        }
    }

    public static void LJIIJJI(C18YD c18yd, int i, boolean z) {
        HashMap map = new HashMap();
        map.put("is_necessary", Integer.valueOf(z ? 1 : 0));
        map.put(MiPushCommandMessage.KEY_REASON, Integer.valueOf(i));
        Lazy<SplashAdViewEventDispatcher> lazy = SplashAdViewEventDispatcher.LIZIZ;
        C18XT.LIZ().getClass();
        SplashAdViewEventDispatcher.LIZLLL("splash_no_download", c18yd, null, map);
    }

    public static boolean LIZIZ(C18YD c18yd, String str, List list) throws JSONException {
        boolean z;
        String str2;
        String strLJIILJJIL = C21342318Xi.LJIILJJIL(str);
        if (TextUtils.isEmpty(strLJIILJJIL)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C18WR.LJII().LIZIZ(strLJIILJJIL);
        if (!C18XM.LIZ(list)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                SplashAdLogger splashAdLogger = SplashAdLogger.REQUEST;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("尝试下载图片，url: ");
                if (str3 == null) {
                    str2 = "";
                } else {
                    str2 = str3;
                }
                sb.append(str2);
                splashAdLogger.aLogI("SplashAdDownloadManager", StringBuilderCache.release(sb), c18yd.k);
                if (str3 != null && !str3.isEmpty()) {
                    try {
                        if (C1293930jfQ.LIZ(str3, strLJIILJJIL)) {
                            z = true;
                            break;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.pre1.do.SplashAdDownloadManager", "downloadImageByImageUrlKt", "java/lang/Exception", ProfileManager.VERSION);
                        SplashAdLogger splashAdLogger2 = SplashAdLogger.REQUEST;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("下载图片失败, error: ");
                        sb2.append(e.getMessage());
                        splashAdLogger2.aLogD("SplashAdDownloadManager", StringBuilderCache.release(sb2), 0L);
                    }
                }
            }
            z = false;
        } else {
            z = false;
        }
        SplashAdLogger splashAdLogger3 = SplashAdLogger.REQUEST;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("是否下载成功：");
        sb3.append(z);
        splashAdLogger3.aLogI("SplashAdDownloadManager", StringBuilderCache.release(sb3), c18yd.k);
        if (z) {
            LIZ(c18yd.LJJIL(), strLJIILJJIL);
            LJII(System.currentTimeMillis() - jCurrentTimeMillis, strLJIILJJIL, false, true);
            return z;
        }
        LJII(System.currentTimeMillis() - jCurrentTimeMillis, strLJIILJJIL, false, false);
        return z;
    }

    public static void LJII(long j, String str, boolean z, boolean z2) {
        int i;
        C21344018Xz c21344018Xz = C18WR.LJII().LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bda_splash");
        sb.append(str);
        int i2 = c21344018Xz.getInt(StringBuilderCache.release(sb));
        long jLIZLLL = C1787070wUo.LIZLLL(str);
        int i3 = 1;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        if (z2) {
            C18WR c18wrLJII = C18WR.LJII();
            C21344018Xz c21344018Xz2 = c18wrLJII.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bda_splash");
            sb2.append(str);
            c21344018Xz2.erase(StringBuilderCache.release(sb2));
            c18wrLJII.LIZJ();
        }
        Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
        C21331618Tf.LIZ().getClass();
        HashMap map = new HashMap();
        if (!z2) {
            i3 = 0;
        }
        map.put("download_success", Integer.valueOf(i3));
        map.put("resource_type", Integer.valueOf(i));
        map.put("resource_size", Long.valueOf(jLIZLLL));
        map.put("download_count", Integer.valueOf(i2));
        map.put("duration", Long.valueOf(j));
        SplashMonitorEventManager.LIZ("bdas_splash_monitor_single_download", map);
    }
}
