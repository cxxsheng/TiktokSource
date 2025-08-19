package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19793912Pu {
    public static int LIZ;
    public static int LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static long LJFF;
    public static boolean LJI;
    public static boolean LJII;
    public static float LJIIIIZZ;
    public static long LJIIIZ;
    public static long LJIIJ;
    public static long LJIIJJI;
    public static long LJIIL;
    public static final C19794012Pv LJIILIIL;
    public static final List<String> LJIILJJIL;
    public static Integer LJIILL;
    public static Integer LJIILLIIL;
    public static float LJIIZILJ;
    public static float LJIJ;
    public static C0WUW LJIJI;

    static {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C19794012Pv c19794012Pv = C19794112Pw.LIZ;
        C19794012Pv c19794012Pv2 = (C19794012Pv) settingsManager.getValueSafely("hamlet_world_predownload_config", C19794012Pv.class, c19794012Pv);
        if (c19794012Pv2 != null) {
            c19794012Pv = c19794012Pv2;
        }
        LJIILIIL = c19794012Pv;
        LJIILJJIL = new ArrayList();
        LJIILL = 0;
        LJIILLIIL = 0;
    }

    public static void LIZIZ() {
        LJIILL = 0;
        Integer num = LJIILLIIL;
        if (num != null && num.intValue() == 0) {
            Downloader.getInstance(C1223300hpV.LIZ()).stopThrottle((String[]) ((ArrayList) LJIILJJIL).toArray(new String[0]));
            LogUtil.LIZ("PreDownloadManager", "[onApkDownloadEnd]stopThrottle");
        }
        LJIJ = 0.0f;
        C0WUW c0wuw = LJIJI;
        if (c0wuw != null) {
            c0wuw.LIZ(0.0f);
        }
    }

    public static void LIZLLL() {
        LJIILLIIL = 0;
        Integer num = LJIILL;
        if (num != null && num.intValue() == 0) {
            Downloader.getInstance(C1223300hpV.LIZ()).stopThrottle((String[]) ((ArrayList) LJIILJJIL).toArray(new String[0]));
            LogUtil.LIZ("PreDownloadManager", "[onResDownloadEnd]stopThrottle");
        }
        LJIIZILJ = 0.0f;
        C0WUW c0wuw = LJIJI;
        if (c0wuw != null) {
            c0wuw.LIZ(0.0f);
        }
    }

    public static void LIZ(String url) {
        int iLJIIIZ;
        Intrinsics.checkNotNullParameter(url, "url");
        if (LJIIIIZZ == 0.0f) {
            int i = LIZ;
            C19794012Pv c19794012Pv = LJIILIIL;
            if (i < c19794012Pv.LJI()) {
                iLJIIIZ = c19794012Pv.LJFF();
            } else if (LIZ > c19794012Pv.LJIIIIZZ()) {
                iLJIIIZ = c19794012Pv.LJII();
            } else {
                iLJIIIZ = c19794012Pv.LJIIIZ();
            }
            LJIIIIZZ = iLJIIIZ;
        }
        try {
            String host = new URI(url).getHost();
            if (host != null && host.length() != 0) {
                List<String> list = LJIILJJIL;
                if (!((ArrayList) list).contains(host)) {
                    ((ArrayList) list).add(host);
                    Downloader.getInstance(C1223300hpV.LIZ()).startThrottle((String[]) ((ArrayList) list).toArray(new String[0]), (long) LJIIIIZZ);
                    Lazy lazy = LogUtil.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initWantSpeed, throttleNetSpeed:");
                    sb.append(LJIIIIZZ / 1024);
                    sb.append("KB/s, host:");
                    sb.append(host);
                    LogUtil.LIZ("PreDownloadManager", StringBuilderCache.release(sb));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.ca.PreDownloadManager", "initWantSpeed", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZJ(int i, int i2) {
        Integer num;
        boolean z;
        Integer num2;
        Integer num3 = LJIILL;
        if (num3 != null && num3.intValue() == 0 && (num2 = LJIILLIIL) != null && num2.intValue() == 0) {
            return;
        }
        LIZ = i;
        if (LIZIZ == 0) {
            LIZIZ = i;
        }
        if (LIZLLL == 0) {
            LIZLLL = i2;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - LJFF;
        C19794012Pv c19794012Pv = LJIILIIL;
        if (jCurrentTimeMillis >= c19794012Pv.LIZJ() * 2000) {
            boolean z2 = true;
            if (LJ <= c19794012Pv.LIZIZ() && LIZJ <= c19794012Pv.LIZLLL()) {
                z = true;
            } else {
                z = false;
            }
            LJI = z;
            if (LJ <= c19794012Pv.LIZIZ() || LIZJ <= c19794012Pv.LIZLLL()) {
                z2 = false;
            }
            LJII = z2;
            LJFF = System.currentTimeMillis();
            LIZIZ = LIZJ;
            LIZLLL = LJ;
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkDownOrUp, _checkUp:[");
            sb.append(LJI);
            sb.append("], _checkDown:[");
            sb.append(LJII);
            sb.append(']');
            LogUtil.LIZ("PreDownloadManager", StringBuilderCache.release(sb));
            LIZJ = i;
            LJ = i2;
        } else {
            int i3 = LIZJ;
            if (i3 != 0) {
                i = (i3 + i) / 2;
            }
            LIZJ = i;
            int i4 = LJ;
            if (i4 != 0) {
                i2 = (i4 + i2) / 2;
            }
            LJ = i2;
            Lazy lazy2 = LogUtil.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkDownOrUp, newAvgBDTime:[");
            sb2.append(LJ);
            sb2.append("],newAvgRtt:[");
            sb2.append(LIZJ);
            sb2.append(']');
            LogUtil.LIZ("PreDownloadManager", StringBuilderCache.release(sb2));
        }
        if (LJI) {
            float fLJIIJ = LJIIIIZZ * c19794012Pv.LJIIJ();
            LJIIIIZZ = fLJIIJ;
            if (fLJIIJ > c19794012Pv.LIZ()) {
                LJIIIIZZ = c19794012Pv.LIZ();
            }
        }
        if (LJII) {
            float fLJ = LJIIIIZZ * c19794012Pv.LJ();
            LJIIIIZZ = fLJ;
            if (fLJ < c19794012Pv.LJII()) {
                LJIIIIZZ = c19794012Pv.LJII();
            }
        }
        Integer num4 = LJIILLIIL;
        if (num4 == null || num4.intValue() != 0 || (num = LJIILL) == null || num.intValue() != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("updateWantSpeed:");
            sb3.append(LJIIIIZZ / 1024);
            sb3.append("KB/s");
            LogUtil.LIZ("PreDownloadManager", StringBuilderCache.release(sb3));
            Downloader.getInstance(C1223300hpV.LIZ()).startThrottle((String[]) ((ArrayList) LJIILJJIL).toArray(new String[0]), (long) LJIIIIZZ);
        }
    }
}
