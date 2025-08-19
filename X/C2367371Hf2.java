package X;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import com.GlobalProxyLancet;
import com.airbnb.lottie.L;
import com.airbnb.lottie.animation.content.TrimPathContent;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.Closeable;

/* renamed from: X.1Hf2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367371Hf2 {
    public static final TransmitHandler LIZ;
    public static final C2367521HfH LIZIZ;
    public static final C1904990zZ0 LIZJ;
    public static final C1905000zZ1 LIZLLL;
    public static final C2367551HfK LJ;
    public static final float LJFF;
    public static final PathMeasure LJI;
    public static final Path LJII;
    public static final Path LJIIIIZZ;
    public static final float[] LJIIIZ;
    public static final float LJIIJ;
    public static float LJIIJJI;

    public static float LIZLLL() {
        if (LJIIJJI == -1.0f) {
            LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
        }
        return LJIIJJI;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1HfH] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0zZ0] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0zZ1] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1HfK] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "Utils_<clinit>_MAIN_HANDLER");
        LIZ = transmitHandler;
        LIZIZ = new ThreadLocal<PathMeasure>() { // from class: X.1HfH
            @Override // java.lang.ThreadLocal
            public final PathMeasure initialValue() {
                return new PathMeasure();
            }
        };
        LIZJ = new ThreadLocal<Path>() { // from class: X.0zZ0
            @Override // java.lang.ThreadLocal
            public final Path initialValue() {
                return new Path();
            }
        };
        LIZLLL = new ThreadLocal<Path>() { // from class: X.0zZ1
            @Override // java.lang.ThreadLocal
            public final Path initialValue() {
                return new Path();
            }
        };
        LJ = new ThreadLocal<float[]>() { // from class: X.1HfK
            @Override // java.lang.ThreadLocal
            public final float[] initialValue() {
                return new float[4];
            }
        };
        LJFF = (float) (Math.sqrt(2.0d) / 2.0d);
        LJI = new PathMeasure();
        LJII = new Path();
        LJIIIIZZ = new Path();
        LJIIIZ = new float[4];
        LJIIJ = (float) Math.sqrt(2.0d);
        LJIIJJI = -1.0f;
    }

    public static void LIZJ(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static float LJ(Matrix matrix) {
        if (C2368421Hgj.LIZJ.LIZ) {
            float[] fArr = LJ.get();
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f = LJFF;
            fArr[2] = f;
            fArr[3] = f;
            matrix.mapPoints(fArr);
            return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
        }
        float[] fArr2 = LJIIIZ;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        float f2 = LJIIJ;
        fArr2[2] = f2;
        fArr2[3] = f2;
        matrix.mapPoints(fArr2);
        return ((float) Math.hypot(fArr2[2] - fArr2[0], fArr2[3] - fArr2[1])) / 2.0f;
    }

    public static void LIZIZ(Path path, TrimPathContent trimPathContent) {
        if (trimPathContent == null) {
            return;
        }
        if (C2368421Hgj.LIZJ.LIZ) {
            LIZ(path, ((C2366971HeO) trimPathContent.getStart()).LJIIJJI() / 100.0f, ((C2366971HeO) trimPathContent.getEnd()).LJIIJJI() / 100.0f, ((C2366971HeO) trimPathContent.getOffset()).LJIIJJI() / 360.0f);
            return;
        }
        LIZ(path, trimPathContent.getStart().LJI().floatValue() / 100.0f, trimPathContent.getEnd().LJI().floatValue() / 100.0f, trimPathContent.getOffset().LJI().floatValue() / 360.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap LJFF(android.graphics.Bitmap r4, int r5, int r6, com.airbnb.lottie.LottieImageAsset r7) {
        /*
            if (r4 == 0) goto L67
            if (r5 <= 0) goto L67
            if (r6 <= 0) goto L67
            X.1HgY r0 = X.C2368421Hgj.LIZJ
            boolean r0 = r0.LJFF
            r3 = 1
            if (r0 == 0) goto L56
            boolean r0 = X.C2367691HfY.LIZIZ()
            if (r0 == 0) goto L53
            int r2 = r7.getWidth()
            int r1 = r7.getHeight()
            r0 = 32
            if (r2 < r0) goto L53
            if (r1 < r0) goto L53
            int r2 = r5 / 2
            int r1 = r6 / 2
        L25:
            int r0 = r4.getWidth()
            if (r0 > r2) goto L4e
            int r0 = r4.getHeight()
            if (r0 > r1) goto L4e
            r1 = r4
        L32:
            int r0 = r1.getWidth()
            if (r0 < r5) goto L3e
            int r0 = r1.getHeight()
            if (r0 >= r6) goto L40
        L3e:
            r7.bitmapHasBeenOptMemory = r3
        L40:
            boolean r0 = X.C2368421Hgj.LIZ
            if (r0 == 0) goto L4d
            int r0 = r4.getWidth()
            if (r0 != r5) goto L4d
            r4.getHeight()
        L4d:
            return r1
        L4e:
            android.graphics.Bitmap r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r4, r2, r1, r3)
            goto L32
        L53:
            r2 = r5
            r1 = r6
            goto L25
        L56:
            int r0 = r4.getWidth()
            if (r0 != r5) goto L63
            int r0 = r4.getHeight()
            if (r0 != r6) goto L63
            return r4
        L63:
            android.graphics.Bitmap r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r4, r5, r6, r3)
        L67:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2367371Hf2.LJFF(android.graphics.Bitmap, int, int, com.airbnb.lottie.LottieImageAsset):android.graphics.Bitmap");
    }

    public static void LIZ(Path path, float f, float f2, float f3) {
        PathMeasure pathMeasure;
        Path path2;
        Path path3;
        L.beginSection("applyTrimPathIfNeeded");
        if (C2368421Hgj.LIZJ.LIZ) {
            pathMeasure = LIZIZ.get();
            path2 = LIZJ.get();
            path3 = LIZLLL.get();
        } else {
            pathMeasure = LJI;
            path2 = LJII;
            path3 = LJIIIIZZ;
        }
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f == 1.0f && f2 == 0.0f) {
            L.endSection("applyTrimPathIfNeeded");
            return;
        }
        if (length >= 1.0f && Math.abs((f2 - f) - 1.0f) >= 0.01d) {
            float f4 = f * length;
            float f5 = f2 * length;
            float f6 = f3 * length;
            float fMin = Math.min(f4, f5) + f6;
            float fMax = Math.max(f4, f5) + f6;
            if (fMin >= length && fMax >= length) {
                fMin = C2366561Hdj.LIZJ(fMin, length);
                fMax = C2366561Hdj.LIZJ(fMax, length);
            }
            if (fMin < 0.0f) {
                fMin = C2366561Hdj.LIZJ(fMin, length);
            }
            if (fMax < 0.0f) {
                fMax = C2366561Hdj.LIZJ(fMax, length);
            }
            if (fMin == fMax) {
                path.reset();
                L.endSection("applyTrimPathIfNeeded");
                return;
            }
            if (fMin >= fMax) {
                fMin -= length;
            }
            path2.reset();
            pathMeasure.getSegment(fMin, fMax, path2, true);
            if (fMax > length) {
                path3.reset();
                pathMeasure.getSegment(0.0f, fMax % length, path3, true);
                path2.addPath(path3);
            } else if (fMin < 0.0f) {
                path3.reset();
                pathMeasure.getSegment(fMin + length, length, path3, true);
                path2.addPath(path3);
            }
            path.set(path2);
            L.endSection("applyTrimPathIfNeeded");
            return;
        }
        L.endSection("applyTrimPathIfNeeded");
    }
}
