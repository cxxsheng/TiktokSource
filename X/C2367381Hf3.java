package X;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;

/* renamed from: X.1Hf3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367381Hf3 {
    public static final PathMeasure LIZ = new PathMeasure();
    public static final Path LIZIZ = new Path();
    public static final Path LIZJ = new Path();
    public static final float[] LIZLLL = new float[4];
    public static final float LJ = (float) Math.sqrt(2.0d);
    public static float LJFF = -1.0f;

    public static float LIZLLL() {
        if (LJFF == -1.0f) {
            LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
        }
        return LJFF;
    }

    public static void LIZJ(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.lot.ut.Utils", "cloqui1", "java/lang/RuntimeException", ProfileManager.VERSION);
                throw e;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.lot.ut.Utils", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static float LJ(Matrix matrix) {
        float[] fArr = LIZLLL;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f = LJ;
        fArr[2] = f;
        fArr[3] = f;
        matrix.mapPoints(fArr);
        return ((float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1])) / 2.0f;
    }

    public static void LIZIZ(Path path, C2366271HdG c2366271HdG) {
        if (c2366271HdG == null) {
            return;
        }
        LIZ(path, c2366271HdG.LIZJ.LJ().floatValue() / 100.0f, c2366271HdG.LIZLLL.LJ().floatValue() / 100.0f, c2366271HdG.LJ.LJ().floatValue() / 360.0f);
    }

    public static void LIZ(Path path, float f, float f2, float f3) {
        PathMeasure pathMeasure = LIZ;
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f == 1.0f && f2 == 0.0f) {
            C1900160zRD.LIZ();
            return;
        }
        if (length >= 1.0f && Math.abs((f2 - f) - 1.0f) >= 0.01d) {
            float f4 = f * length;
            float f5 = f2 * length;
            float f6 = f3 * length;
            float fMin = Math.min(f4, f5) + f6;
            float fMax = Math.max(f4, f5) + f6;
            if (fMin >= length && fMax >= length) {
                fMin = C2366531Hdg.LIZJ(fMin, length);
                fMax = C2366531Hdg.LIZJ(fMax, length);
            }
            if (fMin < 0.0f) {
                fMin = C2366531Hdg.LIZJ(fMin, length);
            }
            if (fMax < 0.0f) {
                fMax = C2366531Hdg.LIZJ(fMax, length);
            }
            if (fMin == fMax) {
                path.reset();
                C1900160zRD.LIZ();
                return;
            }
            if (fMin >= fMax) {
                fMin -= length;
            }
            Path path2 = LIZIZ;
            path2.reset();
            pathMeasure.getSegment(fMin, fMax, path2, true);
            if (fMax > length) {
                Path path3 = LIZJ;
                path3.reset();
                pathMeasure.getSegment(0.0f, fMax % length, path3, true);
                path2.addPath(path3);
            } else if (fMin < 0.0f) {
                Path path4 = LIZJ;
                path4.reset();
                pathMeasure.getSegment(fMin + length, length, path4, true);
                path2.addPath(path4);
            }
            path.set(path2);
            C1900160zRD.LIZ();
            return;
        }
        C1900160zRD.LIZ();
    }
}
