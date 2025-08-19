package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Region;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1Bnu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219991Bnu {
    public final ViewGroup LIZ;
    public final LinkedList<Bitmap> LIZIZ;
    public final Path LIZJ;
    public final Path LIZLLL;

    public C2219991Bnu(C2222671BsE framePager) {
        Intrinsics.checkNotNullParameter(framePager, "framePager");
        this.LIZ = framePager;
        this.LIZIZ = new LinkedList<>();
        this.LIZJ = new Path();
        this.LIZLLL = new Path();
    }

    public final Bitmap LIZIZ(AbstractC2222311Bre abstractC2222311Bre) {
        Bitmap bitmap;
        Bitmap bitmapLIZJ;
        Object tag = abstractC2222311Bre.getTag(R.id.szk);
        if (tag instanceof Bitmap) {
            bitmap = (Bitmap) tag;
        } else {
            bitmap = null;
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        abstractC2222311Bre.setDrawingCacheEnabled(true);
        abstractC2222311Bre.destroyDrawingCache();
        try {
            bitmapLIZJ = abstractC2222311Bre.getDrawingCache();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.fli2.im.simulation.SimulationDrawV1", "getViewBitmap", "java/lang/Exception", ProfileManager.VERSION);
            bitmapLIZJ = LIZJ(abstractC2222311Bre);
        }
        if (bitmapLIZJ == null) {
            bitmapLIZJ = LIZJ(abstractC2222311Bre);
        }
        abstractC2222311Bre.setTag(R.id.szk, bitmapLIZJ);
        return bitmapLIZJ;
    }

    public final Bitmap LIZJ(AbstractC2222311Bre abstractC2222311Bre) {
        if (abstractC2222311Bre.getHeight() != 0 && abstractC2222311Bre.getWidth() != 0) {
            Bitmap bitmapPoll = this.LIZIZ.poll();
            if (bitmapPoll == null) {
                bitmapPoll = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(abstractC2222311Bre.getWidth(), abstractC2222311Bre.getHeight(), Bitmap.Config.RGB_565);
                Intrinsics.checkNotNullExpressionValue(bitmapPoll, "createBitmap(v.width, v.…t, Bitmap.Config.RGB_565)");
            }
            Canvas canvas = new Canvas(bitmapPoll);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            abstractC2222311Bre.draw(canvas);
            return bitmapPoll;
        }
        return null;
    }

    public final void LIZ(Canvas canvas, Bitmap bitmap, C2220001Bnv c2220001Bnv) {
        int i;
        int i2;
        GradientDrawable gradientDrawable;
        float f;
        float f2;
        float f3 = c2220001Bnv.LIZLLL.x;
        float fAbs = Math.abs((((int) (f3 + r1)) / 2) - c2220001Bnv.LJ.x);
        float f4 = c2220001Bnv.LJII.y;
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(fAbs, Math.abs((((int) (f4 + r1)) / 2) - c2220001Bnv.LJIIIIZZ.y));
        this.LIZLLL.reset();
        Path path = this.LIZLLL;
        PointF pointF = c2220001Bnv.LJIIIZ;
        path.moveTo(pointF.x, pointF.y);
        Path path2 = this.LIZLLL;
        PointF pointF2 = c2220001Bnv.LJFF;
        path2.lineTo(pointF2.x, pointF2.y);
        Path path3 = this.LIZLLL;
        PointF pointF3 = c2220001Bnv.LJI;
        path3.lineTo(pointF3.x, pointF3.y);
        this.LIZLLL.lineTo(c2220001Bnv.LJJIJIIJIL, c2220001Bnv.LJJIJIL);
        Path path4 = this.LIZLLL;
        PointF pointF4 = c2220001Bnv.LJIIJ;
        path4.lineTo(pointF4.x, pointF4.y);
        this.LIZLLL.close();
        PointF pointF5 = c2220001Bnv.LIZLLL;
        if (c2220001Bnv.LJIJJ) {
            float f5 = pointF5.x;
            float f6 = 1;
            i = (int) (f5 - f6);
            i2 = (int) (f5 + fCoerceAtMost + f6);
            gradientDrawable = c2220001Bnv.LJJII;
            if (gradientDrawable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFolderShadowDrawableLR");
                gradientDrawable = null;
            }
        } else {
            float f7 = pointF5.x;
            float f8 = 1;
            i = (int) ((f7 - fCoerceAtMost) - f8);
            i2 = (int) (f7 + f8);
            gradientDrawable = c2220001Bnv.LJJIII;
            if (gradientDrawable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFolderShadowDrawableRL");
                gradientDrawable = null;
            }
        }
        if (c2220001Bnv.LIZ) {
            if (c2220001Bnv.LJIJJ) {
                PointF pointF6 = c2220001Bnv.LJFF;
                float f9 = pointF6.x;
                float f10 = pointF6.y;
                PointF pointF7 = c2220001Bnv.LJIIIZ;
                float f11 = (pointF7.y - f10) / (pointF7.x - f9);
                pointF5 = new PointF((0.0f - (f10 - (f9 * f11))) / f11, 0.0f);
                f2 = pointF5.x;
                f = 1;
                i = (int) ((f2 - fCoerceAtMost) - f);
            } else {
                PointF pointF8 = c2220001Bnv.LJFF;
                float f12 = pointF8.x;
                float f13 = pointF8.y;
                PointF pointF9 = c2220001Bnv.LJIIIZ;
                float f14 = pointF9.x;
                float f15 = pointF9.y;
                float f16 = c2220001Bnv.LIZJ;
                float f17 = (f15 - f13) / (f14 - f12);
                pointF5 = new PointF((f16 - (f13 - (f12 * f17))) / f17, f16);
                float f18 = pointF5.x;
                f = 1;
                i = (int) (f18 - f);
                f2 = f18 + fCoerceAtMost;
            }
            i2 = (int) (f2 + f);
        }
        canvas.save();
        try {
            canvas.clipPath(this.LIZJ);
            canvas.clipPath(this.LIZLLL, Region.Op.INTERSECT);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.fli2.im.simulation.SimulationDrawV1", "drawCurrentBackArea", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        c2220001Bnv.LJJIJLIJ.setColorFilter(c2220001Bnv.LJIILLIIL);
        int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, 1, 1);
        int iArgb = Color.argb(CameraPositionSearchWaitTime.DEFAULT, (16711680 & iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel) >> 16, (65280 & iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel) >> 8, iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel & 255);
        float fHypot = (float) Math.hypot(c2220001Bnv.LJIIJJI - c2220001Bnv.LJ.x, c2220001Bnv.LJIIIIZZ.y - c2220001Bnv.LJIIL);
        float f19 = (c2220001Bnv.LJIIJJI - c2220001Bnv.LJ.x) / fHypot;
        float f20 = (c2220001Bnv.LJIIIIZZ.y - c2220001Bnv.LJIIL) / fHypot;
        c2220001Bnv.LJIJ.reset();
        c2220001Bnv.LJIJ.preScale(-1.0f, 1.0f);
        c2220001Bnv.LJIJ.postTranslate(bitmap.getWidth(), 0.0f);
        float[] fArr = c2220001Bnv.LJIJI;
        float f21 = 1;
        float f22 = 2;
        fArr[0] = f21 - ((f22 * f20) * f20);
        float f23 = f22 * f19;
        float f24 = f20 * f23;
        fArr[1] = f24;
        fArr[3] = f24;
        fArr[4] = f21 - (f23 * f19);
        c2220001Bnv.LJIIZILJ.reset();
        c2220001Bnv.LJIIZILJ.setValues(c2220001Bnv.LJIJI);
        Matrix matrix = c2220001Bnv.LJIIZILJ;
        PointF pointF10 = c2220001Bnv.LJ;
        matrix.preTranslate(-pointF10.x, -pointF10.y);
        Matrix matrix2 = c2220001Bnv.LJIIZILJ;
        PointF pointF11 = c2220001Bnv.LJ;
        matrix2.postTranslate(pointF11.x, pointF11.y);
        if (c2220001Bnv.LIZ) {
            c2220001Bnv.LJIIZILJ.preConcat(c2220001Bnv.LJIJ);
        }
        canvas.drawBitmap(bitmap, c2220001Bnv.LJIIZILJ, c2220001Bnv.LJJIJLIJ);
        if (!c2220001Bnv.LIZ) {
            canvas.drawColor(iArgb);
        }
        c2220001Bnv.LJJIJLIJ.setColorFilter(null);
        if (c2220001Bnv.LIZ) {
            float f25 = c2220001Bnv.LJFF.x;
            PointF pointF12 = c2220001Bnv.LJIIIZ;
            c2220001Bnv.LJIILIIL = (float) Math.toDegrees(Math.atan2(f25 - pointF12.x, pointF12.y - r10.y));
        }
        canvas.rotate(c2220001Bnv.LJIILIIL, pointF5.x, pointF5.y);
        float f26 = c2220001Bnv.LIZLLL.y;
        gradientDrawable.setBounds(i, (int) f26, i2, (int) (f26 + c2220001Bnv.LJIJJLI));
        gradientDrawable.draw(canvas);
        canvas.restore();
    }

    public final void LIZLLL(Canvas canvas, AbstractC2222311Bre baseView, AbstractC2222311Bre slipTarget, C2220001Bnv simulationParam) {
        Bitmap bitmapLIZIZ;
        int iLIZLLL;
        int iLIZLLL2;
        GradientDrawable gradientDrawable;
        double dAtan2;
        double d;
        int i;
        int i2;
        GradientDrawable gradientDrawable2;
        int i3;
        int i4;
        GradientDrawable gradientDrawable3;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(baseView, "baseView");
        Intrinsics.checkNotNullParameter(slipTarget, "slipTarget");
        Intrinsics.checkNotNullParameter(simulationParam, "simulationParam");
        Bitmap bitmapLIZIZ2 = LIZIZ(slipTarget);
        if (bitmapLIZIZ2 == null || (bitmapLIZIZ = LIZIZ(baseView)) == null) {
            return;
        }
        Path path = this.LIZJ;
        path.reset();
        Path path2 = this.LIZJ;
        PointF pointF = simulationParam.LIZLLL;
        path2.moveTo(pointF.x, pointF.y);
        Path path3 = this.LIZJ;
        PointF pointF2 = simulationParam.LJ;
        float f = pointF2.x;
        float f2 = pointF2.y;
        PointF pointF3 = simulationParam.LJI;
        path3.quadTo(f, f2, pointF3.x, pointF3.y);
        this.LIZJ.lineTo(simulationParam.LJJIJIIJIL, simulationParam.LJJIJIL);
        Path path4 = this.LIZJ;
        PointF pointF4 = simulationParam.LJIIJ;
        path4.lineTo(pointF4.x, pointF4.y);
        Path path5 = this.LIZJ;
        PointF pointF5 = simulationParam.LJIIIIZZ;
        float f3 = pointF5.x;
        float f4 = pointF5.y;
        PointF pointF6 = simulationParam.LJII;
        path5.quadTo(f3, f4, pointF6.x, pointF6.y);
        this.LIZJ.lineTo(simulationParam.LJIIJJI, simulationParam.LJIIL);
        this.LIZJ.close();
        canvas.save();
        if (Build.VERSION.SDK_INT >= 26) {
            canvas.clipOutPath(path);
        } else {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
        }
        canvas.drawBitmap(bitmapLIZIZ2, 0.0f, 0.0f, (Paint) null);
        try {
            canvas.restore();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.fli2.im.simulation.SimulationDrawV1", "drawCurrentPageArea", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.LIZLLL.reset();
        Path path6 = this.LIZLLL;
        PointF pointF7 = simulationParam.LIZLLL;
        path6.moveTo(pointF7.x, pointF7.y);
        Path path7 = this.LIZLLL;
        PointF pointF8 = simulationParam.LJFF;
        path7.lineTo(pointF8.x, pointF8.y);
        Path path8 = this.LIZLLL;
        PointF pointF9 = simulationParam.LJIIIZ;
        path8.lineTo(pointF9.x, pointF9.y);
        Path path9 = this.LIZLLL;
        PointF pointF10 = simulationParam.LJII;
        path9.lineTo(pointF10.x, pointF10.y);
        this.LIZLLL.lineTo(simulationParam.LJIIJJI, simulationParam.LJIIL);
        this.LIZLLL.close();
        if (simulationParam.LIZ) {
            float f5 = simulationParam.LJFF.x;
            PointF pointF11 = simulationParam.LJIIIZ;
            simulationParam.LJIILIIL = (float) Math.toDegrees(Math.atan2(f5 - pointF11.x, pointF11.y - r10.y));
        } else {
            simulationParam.LJIILIIL = (float) Math.toDegrees(Math.atan2(simulationParam.LJ.x - simulationParam.LJIIJJI, simulationParam.LJIIIIZZ.y - simulationParam.LJIIL));
        }
        if (simulationParam.LJIJJ) {
            float f6 = simulationParam.LIZLLL.x;
            iLIZLLL = (int) f6;
            iLIZLLL2 = (int) (f6 + simulationParam.LIZLLL());
            gradientDrawable = simulationParam.LJJI;
            if (gradientDrawable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBackShadowDrawableLR");
                gradientDrawable = null;
            }
        } else {
            iLIZLLL = (int) (simulationParam.LIZLLL.x - simulationParam.LIZLLL());
            iLIZLLL2 = (int) simulationParam.LIZLLL.x;
            gradientDrawable = simulationParam.LJJIFFI;
            if (gradientDrawable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBackShadowDrawableRL");
                gradientDrawable = null;
            }
        }
        canvas.save();
        try {
            canvas.clipPath(this.LIZJ);
            canvas.clipPath(this.LIZLLL, Region.Op.INTERSECT);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.rea1.ui.fli2.im.simulation.SimulationDrawV1", "drawNextPageAreaAndShadow", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        canvas.drawBitmap(bitmapLIZIZ, 0.0f, 0.0f, (Paint) null);
        float f7 = simulationParam.LJIILIIL;
        PointF pointF12 = simulationParam.LIZLLL;
        canvas.rotate(f7, pointF12.x, pointF12.y);
        float f8 = simulationParam.LIZLLL.y;
        gradientDrawable.setBounds(iLIZLLL, (int) f8, iLIZLLL2, (int) (simulationParam.LJIJJLI + f8));
        gradientDrawable.draw(canvas);
        canvas.restore();
        float f9 = simulationParam.LJIL;
        float f10 = simulationParam.LJJIJIIJIL;
        PointF pointF13 = simulationParam.LJI;
        float fHypot = (float) Math.hypot(f10 - pointF13.x, simulationParam.LJJIJIL - pointF13.y);
        float f11 = simulationParam.LJJIJIIJIL;
        PointF pointF14 = simulationParam.LJIIJ;
        float fMin = Math.min(f9, Math.min(fHypot, (float) Math.hypot(f11 - pointF14.x, simulationParam.LJJIJIL - pointF14.y)));
        if (simulationParam.LJIJJ) {
            PointF pointF15 = simulationParam.LJ;
            dAtan2 = Math.atan2(pointF15.y - simulationParam.LJJIJIL, simulationParam.LJJIJIIJIL - pointF15.x);
        } else {
            float f12 = simulationParam.LJJIJIL;
            PointF pointF16 = simulationParam.LJ;
            dAtan2 = Math.atan2(f12 - pointF16.y, simulationParam.LJJIJIIJIL - pointF16.x);
        }
        double d2 = 0.7853981633974483d - dAtan2;
        double d3 = fMin * 1.414d;
        double dCos = Math.cos(d2) * d3;
        double dSin = d3 * Math.sin(d2);
        float f13 = (float) (simulationParam.LJJIJIIJIL + dCos);
        if (simulationParam.LJIJJ) {
            d = simulationParam.LJJIJIL + dSin;
        } else {
            d = simulationParam.LJJIJIL - dSin;
        }
        float f14 = (float) d;
        this.LIZLLL.reset();
        this.LIZLLL.moveTo(f13, f14);
        this.LIZLLL.lineTo(simulationParam.LJJIJIIJIL, simulationParam.LJJIJIL);
        Path path10 = this.LIZLLL;
        PointF pointF17 = simulationParam.LJ;
        path10.lineTo(pointF17.x, pointF17.y);
        Path path11 = this.LIZLLL;
        PointF pointF18 = simulationParam.LIZLLL;
        path11.lineTo(pointF18.x, pointF18.y);
        this.LIZLLL.close();
        canvas.save();
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                canvas.clipOutPath(this.LIZJ);
                canvas.clipPath(this.LIZLLL);
            } else {
                canvas.clipPath(this.LIZJ, Region.Op.XOR);
                canvas.clipPath(this.LIZLLL, Region.Op.INTERSECT);
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.ap.m.rea1.ui.fli2.im.simulation.SimulationDrawV1", "drawCurrentPageShadow", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        if (simulationParam.LJIJJ) {
            float f15 = simulationParam.LJ.x;
            i = (int) f15;
            i2 = (int) (f15 + fMin);
            gradientDrawable2 = simulationParam.LJJIIZ;
            if (gradientDrawable2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFrontShadowDrawableVLR");
                gradientDrawable2 = null;
            }
        } else {
            float f16 = simulationParam.LJ.x;
            i = (int) (f16 - fMin);
            i2 = ((int) f16) + 1;
            gradientDrawable2 = simulationParam.LJJIIZI;
            if (gradientDrawable2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFrontShadowDrawableVRL");
                gradientDrawable2 = null;
            }
        }
        float f17 = simulationParam.LJJIJIIJIL;
        PointF pointF19 = simulationParam.LJ;
        float degrees = (float) Math.toDegrees(Math.atan2(f17 - pointF19.x, pointF19.y - simulationParam.LJJIJIL));
        PointF pointF20 = simulationParam.LJ;
        canvas.rotate(degrees, pointF20.x, pointF20.y);
        float f18 = simulationParam.LJ.y;
        gradientDrawable2.setBounds(i, (int) (f18 - simulationParam.LJIJJLI), i2, (int) f18);
        gradientDrawable2.draw(canvas);
        canvas.restore();
        this.LIZLLL.reset();
        this.LIZLLL.moveTo(f13, f14);
        this.LIZLLL.lineTo(simulationParam.LJJIJIIJIL, simulationParam.LJJIJIL);
        Path path12 = this.LIZLLL;
        PointF pointF21 = simulationParam.LJIIIIZZ;
        path12.lineTo(pointF21.x, pointF21.y);
        Path path13 = this.LIZLLL;
        PointF pointF22 = simulationParam.LJII;
        path13.lineTo(pointF22.x, pointF22.y);
        this.LIZLLL.close();
        canvas.save();
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                canvas.clipOutPath(this.LIZJ);
                canvas.clipPath(this.LIZLLL);
            } else {
                canvas.clipPath(this.LIZJ, Region.Op.XOR);
                canvas.clipPath(this.LIZLLL, Region.Op.INTERSECT);
            }
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.bd.ap.m.rea1.ui.fli2.im.simulation.SimulationDrawV1", "drawCurrentPageShadow", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
        if (simulationParam.LJIJJ) {
            float f19 = simulationParam.LJIIIIZZ.y;
            i3 = (int) f19;
            i4 = (int) (f19 + fMin);
            gradientDrawable3 = simulationParam.LJJIIJZLJL;
            if (gradientDrawable3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFrontShadowDrawableHTB");
                gradientDrawable3 = null;
            }
        } else {
            float f20 = simulationParam.LJIIIIZZ.y;
            i3 = (int) (f20 - fMin);
            i4 = (int) (f20 + 1);
            gradientDrawable3 = simulationParam.LJJIIJ;
            if (gradientDrawable3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFrontShadowDrawableHBT");
                gradientDrawable3 = null;
            }
        }
        PointF pointF23 = simulationParam.LJIIIIZZ;
        float degrees2 = (float) Math.toDegrees(Math.atan2(pointF23.y - simulationParam.LJJIJIL, pointF23.x - simulationParam.LJJIJIIJIL));
        PointF pointF24 = simulationParam.LJIIIIZZ;
        canvas.rotate(degrees2, pointF24.x, pointF24.y);
        float f21 = simulationParam.LJIIIIZZ.y;
        if (f21 < 0.0f) {
            f21 -= simulationParam.LIZJ;
        }
        int iHypot = (int) Math.hypot(r2.x, f21);
        float f22 = iHypot;
        float f23 = simulationParam.LJIJJLI;
        if (f22 > f23) {
            float f24 = simulationParam.LJIIIIZZ.x;
            gradientDrawable3.setBounds(((int) (f24 - fMin)) - iHypot, i3, ((int) (f24 + f23)) - iHypot, i4);
        } else {
            float f25 = simulationParam.LJIIIIZZ.x;
            gradientDrawable3.setBounds((int) (f25 - f23), i3, (int) f25, i4);
        }
        gradientDrawable3.draw(canvas);
        canvas.restore();
        if (simulationParam.LIZ) {
            LIZ(canvas, bitmapLIZIZ, simulationParam);
        } else {
            LIZ(canvas, bitmapLIZIZ2, simulationParam);
        }
    }
}
