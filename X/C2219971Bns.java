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
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.ReaderUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1Bns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219971Bns implements InterfaceC2216961Bj1 {
    public final LinkedList<Bitmap> LIZ = new LinkedList<>();
    public final Path LIZIZ = new Path();
    public final Path LIZJ = new Path();
    public final ViewGroup LIZLLL;

    @Override // X.InterfaceC2216961Bj1
    public final void clean() {
        Iterator<Bitmap> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ReaderUtils.LJFF(it.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2216961Bj1
    public final void recycle() {
        int childCount = this.LIZLLL.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LIZLLL, i);
            Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "framePager.getChildAt(i)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setTag(R.id.vgx, null);
            Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(R.id.vgy);
            if (tag instanceof Bitmap) {
                this.LIZ.push(tag);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setTag(R.id.vgy, null);
        }
    }

    public C2219971Bns(ViewGroup viewGroup) {
        this.LIZLLL = viewGroup;
    }

    public final Bitmap LIZIZ(View view) {
        Object tag = view.getTag(R.id.vgx);
        Bitmap bitmapPoll = null;
        if (!(tag instanceof Bitmap)) {
            tag = null;
        }
        Bitmap bitmap = (Bitmap) tag;
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        Object tag2 = view.getTag(R.id.vgy);
        if (!(tag2 instanceof Bitmap)) {
            tag2 = null;
        }
        Bitmap bitmap2 = (Bitmap) tag2;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            return bitmap2;
        }
        view.setDrawingCacheEnabled(true);
        view.destroyDrawingCache();
        Bitmap drawingCache = view.getDrawingCache();
        view.setTag(R.id.vgx, drawingCache);
        if (drawingCache == null) {
            ReaderLog.w("bitmap from drawing cache is null.", new Object[0]);
            if (view.getHeight() != 0 && view.getWidth() != 0) {
                bitmapPoll = this.LIZ.poll();
                if (bitmapPoll == null) {
                    bitmapPoll = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                    Intrinsics.checkExpressionValueIsNotNull(bitmapPoll, "Bitmap.createBitmap(v.wi…t, Bitmap.Config.RGB_565)");
                }
                Canvas canvas = new Canvas(bitmapPoll);
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                view.draw(canvas);
            }
            view.setTag(R.id.vgy, bitmapPoll);
            return bitmapPoll;
        }
        return drawingCache;
    }

    @Override // X.InterfaceC2216961Bj1
    public final void LIZ(Canvas canvas, View view, View view2, C2217061BjB c2217061BjB) {
        Bitmap bitmapLIZIZ;
        int iLIZIZ;
        int iLIZIZ2;
        GradientDrawable gradientDrawable;
        double dAtan2;
        double d;
        int i;
        int i2;
        GradientDrawable gradientDrawable2;
        int i3;
        int i4;
        GradientDrawable gradientDrawable3;
        int i5;
        int i6;
        GradientDrawable gradientDrawable4;
        int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel;
        Bitmap bitmapLIZIZ2 = LIZIZ(view2);
        if (bitmapLIZIZ2 != null && (bitmapLIZIZ = LIZIZ(view)) != null) {
            Path path = this.LIZIZ;
            path.reset();
            Path path2 = this.LIZIZ;
            PointF pointF = c2217061BjB.LIZJ;
            path2.moveTo(pointF.x, pointF.y);
            Path path3 = this.LIZIZ;
            PointF pointF2 = c2217061BjB.LIZLLL;
            float f = pointF2.x;
            float f2 = pointF2.y;
            PointF pointF3 = c2217061BjB.LJFF;
            path3.quadTo(f, f2, pointF3.x, pointF3.y);
            this.LIZIZ.lineTo(c2217061BjB.LJJIJ, c2217061BjB.LJJIJIIJI);
            Path path4 = this.LIZIZ;
            PointF pointF4 = c2217061BjB.LJIIIZ;
            path4.lineTo(pointF4.x, pointF4.y);
            Path path5 = this.LIZIZ;
            PointF pointF5 = c2217061BjB.LJII;
            float f3 = pointF5.x;
            float f4 = pointF5.y;
            PointF pointF6 = c2217061BjB.LJI;
            path5.quadTo(f3, f4, pointF6.x, pointF6.y);
            this.LIZIZ.lineTo(c2217061BjB.LJIIJ, c2217061BjB.LJIIJJI);
            this.LIZIZ.close();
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.LIZJ.reset();
            Path path6 = this.LIZJ;
            PointF pointF7 = c2217061BjB.LIZJ;
            path6.moveTo(pointF7.x, pointF7.y);
            Path path7 = this.LIZJ;
            PointF pointF8 = c2217061BjB.LJ;
            path7.lineTo(pointF8.x, pointF8.y);
            Path path8 = this.LIZJ;
            PointF pointF9 = c2217061BjB.LJIIIIZZ;
            path8.lineTo(pointF9.x, pointF9.y);
            Path path9 = this.LIZJ;
            PointF pointF10 = c2217061BjB.LJI;
            path9.lineTo(pointF10.x, pointF10.y);
            this.LIZJ.lineTo(c2217061BjB.LJIIJ, c2217061BjB.LJIIJJI);
            this.LIZJ.close();
            c2217061BjB.LJIIL = (float) Math.toDegrees(Math.atan2(c2217061BjB.LIZLLL.x - c2217061BjB.LJIIJ, c2217061BjB.LJII.y - c2217061BjB.LJIIJJI));
            if (c2217061BjB.LJIIZILJ) {
                float f5 = c2217061BjB.LIZJ.x;
                iLIZIZ = (int) f5;
                iLIZIZ2 = (int) (f5 + c2217061BjB.LIZIZ());
                gradientDrawable = c2217061BjB.LJIJJLI;
                if (gradientDrawable == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBackShadowDrawableLR");
                }
            } else {
                iLIZIZ = (int) (c2217061BjB.LIZJ.x - c2217061BjB.LIZIZ());
                iLIZIZ2 = (int) c2217061BjB.LIZJ.x;
                gradientDrawable = c2217061BjB.LJIL;
                if (gradientDrawable == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBackShadowDrawableRL");
                }
            }
            canvas.save();
            try {
                canvas.clipPath(this.LIZIZ);
                canvas.clipPath(this.LIZJ, Region.Op.INTERSECT);
            } catch (Exception e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            canvas.drawBitmap(bitmapLIZIZ, 0.0f, 0.0f, (Paint) null);
            float f6 = c2217061BjB.LJIIL;
            PointF pointF11 = c2217061BjB.LIZJ;
            canvas.rotate(f6, pointF11.x, pointF11.y);
            float f7 = c2217061BjB.LIZJ.y;
            gradientDrawable.setBounds(iLIZIZ, (int) f7, iLIZIZ2, (int) (c2217061BjB.LJIJ + f7));
            gradientDrawable.draw(canvas);
            canvas.restore();
            float f8 = c2217061BjB.LJIJI;
            float f9 = c2217061BjB.LJJIJ;
            PointF pointF12 = c2217061BjB.LJFF;
            float fHypot = (float) Math.hypot(f9 - pointF12.x, c2217061BjB.LJJIJIIJI - pointF12.y);
            float f10 = c2217061BjB.LJJIJ;
            PointF pointF13 = c2217061BjB.LJIIIZ;
            float fMin = Math.min(f8, Math.min(fHypot, (float) Math.hypot(f10 - pointF13.x, c2217061BjB.LJJIJIIJI - pointF13.y)));
            if (c2217061BjB.LJIIZILJ) {
                PointF pointF14 = c2217061BjB.LIZLLL;
                dAtan2 = Math.atan2(pointF14.y - c2217061BjB.LJJIJIIJI, c2217061BjB.LJJIJ - pointF14.x);
            } else {
                float f11 = c2217061BjB.LJJIJIIJI;
                PointF pointF15 = c2217061BjB.LIZLLL;
                dAtan2 = Math.atan2(f11 - pointF15.y, c2217061BjB.LJJIJ - pointF15.x);
            }
            double d2 = 0.7853981633974483d - dAtan2;
            double d3 = fMin * 1.414d;
            double dCos = Math.cos(d2) * d3;
            double dSin = d3 * Math.sin(d2);
            float f12 = (float) (c2217061BjB.LJJIJ + dCos);
            if (c2217061BjB.LJIIZILJ) {
                d = c2217061BjB.LJJIJIIJI + dSin;
            } else {
                d = c2217061BjB.LJJIJIIJI - dSin;
            }
            float f13 = (float) d;
            this.LIZJ.reset();
            this.LIZJ.moveTo(f12, f13);
            this.LIZJ.lineTo(c2217061BjB.LJJIJ, c2217061BjB.LJJIJIIJI);
            Path path10 = this.LIZJ;
            PointF pointF16 = c2217061BjB.LIZLLL;
            path10.lineTo(pointF16.x, pointF16.y);
            Path path11 = this.LIZJ;
            PointF pointF17 = c2217061BjB.LIZJ;
            path11.lineTo(pointF17.x, pointF17.y);
            this.LIZJ.close();
            canvas.save();
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    canvas.clipOutPath(this.LIZIZ);
                    canvas.clipPath(this.LIZJ);
                } else {
                    canvas.clipPath(this.LIZIZ, Region.Op.XOR);
                    canvas.clipPath(this.LIZJ, Region.Op.INTERSECT);
                }
            } catch (Exception e3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
            if (c2217061BjB.LJIIZILJ) {
                float f14 = c2217061BjB.LIZLLL.x;
                i = (int) f14;
                i2 = (int) (f14 + fMin);
                gradientDrawable2 = c2217061BjB.LJJIII;
                if (gradientDrawable2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFrontShadowDrawableVLR");
                }
            } else {
                float f15 = c2217061BjB.LIZLLL.x;
                i = (int) (f15 - fMin);
                i2 = ((int) f15) + 1;
                gradientDrawable2 = c2217061BjB.LJJIIJ;
                if (gradientDrawable2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFrontShadowDrawableVRL");
                }
            }
            float f16 = c2217061BjB.LJJIJ;
            PointF pointF18 = c2217061BjB.LIZLLL;
            float degrees = (float) Math.toDegrees(Math.atan2(f16 - pointF18.x, pointF18.y - c2217061BjB.LJJIJIIJI));
            PointF pointF19 = c2217061BjB.LIZLLL;
            canvas.rotate(degrees, pointF19.x, pointF19.y);
            float f17 = c2217061BjB.LIZLLL.y;
            gradientDrawable2.setBounds(i, (int) (f17 - c2217061BjB.LJIJ), i2, (int) f17);
            gradientDrawable2.draw(canvas);
            canvas.restore();
            this.LIZJ.reset();
            this.LIZJ.moveTo(f12, f13);
            this.LIZJ.lineTo(c2217061BjB.LJJIJ, c2217061BjB.LJJIJIIJI);
            Path path12 = this.LIZJ;
            PointF pointF20 = c2217061BjB.LJII;
            path12.lineTo(pointF20.x, pointF20.y);
            Path path13 = this.LIZJ;
            PointF pointF21 = c2217061BjB.LJI;
            path13.lineTo(pointF21.x, pointF21.y);
            this.LIZJ.close();
            canvas.save();
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    canvas.clipOutPath(this.LIZIZ);
                    canvas.clipPath(this.LIZJ);
                } else {
                    canvas.clipPath(this.LIZIZ, Region.Op.XOR);
                    canvas.clipPath(this.LIZJ, Region.Op.INTERSECT);
                }
            } catch (Exception e4) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            }
            if (c2217061BjB.LJIIZILJ) {
                float f18 = c2217061BjB.LJII.y;
                i3 = (int) f18;
                i4 = (int) (f18 + fMin);
                gradientDrawable3 = c2217061BjB.LJJII;
                if (gradientDrawable3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFrontShadowDrawableHTB");
                }
            } else {
                float f19 = c2217061BjB.LJII.y;
                i3 = (int) (f19 - fMin);
                i4 = (int) (f19 + 1);
                gradientDrawable3 = c2217061BjB.LJJIFFI;
                if (gradientDrawable3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFrontShadowDrawableHBT");
                }
            }
            PointF pointF22 = c2217061BjB.LJII;
            float degrees2 = (float) Math.toDegrees(Math.atan2(pointF22.y - c2217061BjB.LJJIJIIJI, pointF22.x - c2217061BjB.LJJIJ));
            PointF pointF23 = c2217061BjB.LJII;
            canvas.rotate(degrees2, pointF23.x, pointF23.y);
            float f20 = c2217061BjB.LJII.y;
            if (f20 < 0) {
                f20 -= c2217061BjB.LIZIZ;
            }
            int iHypot = (int) Math.hypot(r2.x, f20);
            float f21 = iHypot;
            float f22 = c2217061BjB.LJIJ;
            if (f21 > f22) {
                float f23 = c2217061BjB.LJII.x;
                gradientDrawable3.setBounds(((int) (f23 - fMin)) - iHypot, i3, ((int) (f23 + f22)) - iHypot, i4);
            } else {
                float f24 = c2217061BjB.LJII.x;
                gradientDrawable3.setBounds((int) (f24 - f22), i3, (int) f24, i4);
            }
            gradientDrawable3.draw(canvas);
            canvas.restore();
            float f25 = c2217061BjB.LIZJ.x;
            float fAbs = Math.abs((((int) (f25 + r1)) / 2) - c2217061BjB.LIZLLL.x);
            float f26 = c2217061BjB.LJI.y;
            float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(fAbs, Math.abs((((int) (f26 + r1)) / 2) - c2217061BjB.LJII.y));
            this.LIZJ.reset();
            Path path14 = this.LIZJ;
            PointF pointF24 = c2217061BjB.LJIIIIZZ;
            path14.moveTo(pointF24.x, pointF24.y);
            Path path15 = this.LIZJ;
            PointF pointF25 = c2217061BjB.LJ;
            path15.lineTo(pointF25.x, pointF25.y);
            Path path16 = this.LIZJ;
            PointF pointF26 = c2217061BjB.LJFF;
            path16.lineTo(pointF26.x, pointF26.y);
            this.LIZJ.lineTo(c2217061BjB.LJJIJ, c2217061BjB.LJJIJIIJI);
            Path path17 = this.LIZJ;
            PointF pointF27 = c2217061BjB.LJIIIZ;
            path17.lineTo(pointF27.x, pointF27.y);
            this.LIZJ.close();
            if (c2217061BjB.LJIIZILJ) {
                float f27 = c2217061BjB.LIZJ.x;
                float f28 = 1;
                i5 = (int) (f27 - f28);
                i6 = (int) (f27 + fCoerceAtMost + f28);
                gradientDrawable4 = c2217061BjB.LJJ;
                if (gradientDrawable4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFolderShadowDrawableLR");
                }
            } else {
                float f29 = c2217061BjB.LIZJ.x;
                float f30 = 1;
                i5 = (int) ((f29 - fCoerceAtMost) - f30);
                i6 = (int) (f29 + f30);
                gradientDrawable4 = c2217061BjB.LJJI;
                if (gradientDrawable4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFolderShadowDrawableRL");
                }
            }
            canvas.save();
            try {
                canvas.clipPath(this.LIZIZ);
                canvas.clipPath(this.LIZJ, Region.Op.INTERSECT);
            } catch (Exception e5) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
            }
            c2217061BjB.LJJIJIL.setColorFilter(c2217061BjB.LJIILJJIL);
            Integer num = c2217061BjB.LJJIIJZLJL;
            if (num != null) {
                iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = num.intValue();
            } else {
                iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmapLIZIZ2, 1, 1);
            }
            int iArgb = Color.argb(CameraPositionSearchWaitTime.DEFAULT, (16711680 & iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel) >> 16, (65280 & iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel) >> 8, iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel & 255);
            float fHypot2 = (float) Math.hypot(c2217061BjB.LJIIJ - c2217061BjB.LIZLLL.x, c2217061BjB.LJII.y - c2217061BjB.LJIIJJI);
            float f31 = (c2217061BjB.LJIIJ - c2217061BjB.LIZLLL.x) / fHypot2;
            float f32 = (c2217061BjB.LJII.y - c2217061BjB.LJIIJJI) / fHypot2;
            float[] fArr = c2217061BjB.LJIILLIIL;
            float f33 = 1;
            float f34 = 2;
            fArr[0] = f33 - ((f34 * f32) * f32);
            float f35 = f34 * f31;
            float f36 = f32 * f35;
            fArr[1] = f36;
            fArr[3] = f36;
            fArr[4] = f33 - (f35 * f31);
            c2217061BjB.LJIILL.reset();
            c2217061BjB.LJIILL.setValues(c2217061BjB.LJIILLIIL);
            Matrix matrix = c2217061BjB.LJIILL;
            PointF pointF28 = c2217061BjB.LIZLLL;
            matrix.preTranslate(-pointF28.x, -pointF28.y);
            Matrix matrix2 = c2217061BjB.LJIILL;
            PointF pointF29 = c2217061BjB.LIZLLL;
            matrix2.postTranslate(pointF29.x, pointF29.y);
            canvas.drawBitmap(bitmapLIZIZ2, c2217061BjB.LJIILL, c2217061BjB.LJJIJIL);
            canvas.drawColor(iArgb);
            c2217061BjB.LJJIJIL.setColorFilter(null);
            float f37 = c2217061BjB.LJIIL;
            PointF pointF30 = c2217061BjB.LIZJ;
            canvas.rotate(f37, pointF30.x, pointF30.y);
            float f38 = c2217061BjB.LIZJ.y;
            gradientDrawable4.setBounds(i5, (int) f38, i6, (int) (f38 + c2217061BjB.LJIJ));
            gradientDrawable4.draw(canvas);
            canvas.restore();
        }
    }
}
