package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.pendant_base.presenter.active.FloatViewActiveStatusManager;
import java.util.HashMap;

/* renamed from: X.0fSu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132410fSu {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;

    public static void LIZ(float f, String str) {
        String str2;
        try {
            HashMap map = new HashMap();
            map.put("group_id", str);
            map.put("cycle", String.valueOf(FloatViewActiveStatusManager.e / 1000));
            map.put("prc", ((int) (f * 100)) + "");
            if (LJFF) {
                str2 = "ad";
            } else {
                str2 = UGCMonitor.TYPE_VIDEO;
            }
            map.put("type", str2);
            TrackerAttributionWrapper.LIZJ("read_progress_bar_prc", "com.ss.android.ugc.pendant_base.util.ProgressEvent", "com.ss.android.ugc.pendant_base.util.ProgressEvent", "sendProgressEvent", "(FLjava/lang/String;)V", "0", map);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.uti.pro221", "senpro2e", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(String str, float f, boolean z) {
        LJFF = z;
        double d = f;
        if (d < 0.4d && d >= 0.2d && !LIZ) {
            LIZ(f, str);
            LIZ = true;
        }
        if (d >= 0.4d && d < 0.6d && !LIZIZ) {
            LIZ(f, str);
            LIZIZ = true;
        }
        if (d >= 0.6d && d < 0.8d && !LIZJ) {
            LIZ(f, str);
            LIZJ = true;
        }
        if (d >= 0.8d && f < 1.0f && !LIZLLL) {
            LIZ(f, str);
            LIZLLL = true;
        }
        if (f >= 1.0f && !LJ) {
            LIZ(f, str);
            LJ = true;
        }
    }
}
