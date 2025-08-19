package X;

import android.graphics.PointF;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: X.18Zo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21348118Zo {
    public static final C21375718eG LIZ = new ThreadLocal<SimpleDateFormat>() { // from class: X.18eG
        @Override // java.lang.ThreadLocal
        public final SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
        }
    };

    public static String LIZ(long j) {
        try {
            SimpleDateFormat simpleDateFormat = LIZ.get();
            if (simpleDateFormat != null) {
                return simpleDateFormat.format(Long.valueOf(j));
            }
            return String.valueOf(j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.ToolUtils", "forti", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static String LIZJ(String str) {
        if (!C20464714vi.LIZIZ(str)) {
            try {
                return new String(Base64.decode(str, 0), "utf-8");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.ut.ToolUtils", "getVideoSource", "java/lang/Throwable", ProfileManager.VERSION);
                SplashAdLogger.DEFAULT.d("ToolUtils", "error decoding video url");
                return "";
            }
        }
        return "";
    }

    public static double LIZIZ(PointF pointF, PointF pointF2) {
        float f = pointF.x;
        float f2 = pointF2.x * f;
        float f3 = pointF.y;
        return Math.toDegrees(Math.acos((f2 + (pointF2.y * f3)) / (Math.hypot(f, f3) * Math.hypot(pointF2.x, pointF2.y))));
    }
}
