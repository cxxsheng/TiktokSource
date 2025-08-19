package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.04G9, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04G9 extends ReplacementSpan {
    public final boolean a;
    public final Context b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final RectF g;
    public final float h;
    public final float i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public Paint f1161m;
    public TextPaint n;
    public String o;
    public WeakReference<Drawable> p;
    public float q;

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        return (int) this.i;
    }

    public /* synthetic */ C04G9(Context context, String str, String str2, String str3, int i, Integer num) {
        this(context, str, str2, str3, i, num, false);
    }

    public C04G9(Context context, String str, String str2, String str3, int i, Integer num, boolean z) {
        int iIntValue;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        float fWidth;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = z;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.b = applicationContext;
        float fApplyDimension = TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
        this.c = fApplyDimension;
        this.d = 16 * fApplyDimension;
        this.e = 2 * fApplyDimension;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 12;
        }
        this.f = iIntValue * fApplyDimension;
        this.g = new RectF();
        this.h = 12 * fApplyDimension;
        this.o = "";
        if (str2 != null && str2.length() != 0) {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = -1;
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.adt3", "indefva", "java/lang/Exception", ProfileManager.VERSION);
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
            }
            this.k = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str3);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.w.adt3", "indefva", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.l = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
            this.o = str2;
            this.j = i;
            Paint paint = new Paint();
            this.f1161m = paint;
            paint.setColor(this.k);
            Paint paint2 = this.f1161m;
            TextPaint textPaint = null;
            if (paint2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paint");
                paint2 = null;
            }
            paint2.setStyle(Paint.Style.FILL);
            Paint paint3 = this.f1161m;
            if (paint3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paint");
                paint3 = null;
            }
            paint3.setAntiAlias(true);
            TextPaint textPaint2 = new TextPaint();
            this.n = textPaint2;
            textPaint2.setColor(this.l);
            TextPaint textPaint3 = this.n;
            if (textPaint3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textPaint");
                textPaint3 = null;
            }
            textPaint3.setTextSize(this.f);
            TextPaint textPaint4 = this.n;
            if (textPaint4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textPaint");
                textPaint4 = null;
            }
            textPaint4.setAntiAlias(true);
            if (this.o.length() > 0) {
                Rect rect = new Rect();
                TextPaint textPaint5 = this.n;
                if (textPaint5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textPaint");
                } else {
                    textPaint = textPaint5;
                }
                String str4 = this.o;
                textPaint.getTextBounds(str4, 0, str4.length(), rect);
                fWidth = rect.width() + (11 * this.c) + this.h;
            } else {
                fWidth = this.d;
            }
            this.i = fWidth;
            if (this.a) {
                this.d = UIUtils.sp2px(context, 16.0f);
            }
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) throws Resources.NotFoundException {
        RectF rectF;
        boolean z;
        Drawable drawable;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f2 = fontMetrics.descent;
        float f3 = fontMetrics.ascent;
        float f4 = i4;
        float f5 = 2;
        this.q = (((f2 - f3) - this.d) / f5) + f4 + f3;
        TextPaint textPaint = this.n;
        if (textPaint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textPaint");
            textPaint = null;
        }
        Paint.FontMetrics fontMetrics2 = textPaint.getFontMetrics();
        if (this.a) {
            float f6 = this.q;
            rectF = new RectF(f, f6, this.i + f, this.d + f6);
        } else {
            float f7 = fontMetrics2.ascent + f4;
            float f8 = fontMetrics2.descent + f4;
            float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtMost(f7, canvas.getHeight() - f8), (this.d - (f8 - f7)) * 0.5f);
            rectF = new RectF(f, f7 - fCoerceAtMost, this.i + f, f8 + fCoerceAtMost);
        }
        float f9 = this.e;
        Paint paint2 = this.f1161m;
        if (paint2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paint");
            paint2 = null;
        }
        canvas.drawRoundRect(rectF, f9, f9, paint2);
        if (this.o.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (this.a) {
                TextPaint textPaint2 = this.n;
                if (textPaint2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textPaint");
                    textPaint2 = null;
                }
                Paint.FontMetrics fontMetrics3 = textPaint2.getFontMetrics();
                float f10 = this.q;
                RectF rectF2 = new RectF(f, f10, this.i + f, this.d + f10);
                float f11 = (((rectF2.bottom + rectF2.top) - fontMetrics3.bottom) - fontMetrics3.top) / f5;
                String str = this.o;
                float f12 = (this.c * 7.0f) + f + this.h;
                TextPaint textPaint3 = this.n;
                if (textPaint3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textPaint");
                    textPaint3 = null;
                }
                canvas.drawText(str, f12, f11, textPaint3);
            } else {
                String str2 = this.o;
                float f13 = (this.c * 4.0f) + f;
                TextPaint textPaint4 = this.n;
                if (textPaint4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textPaint");
                    textPaint4 = null;
                }
                canvas.drawText(str2, f13, f4, textPaint4);
            }
        }
        WeakReference<Drawable> weakReference = this.p;
        if (weakReference == null || (drawable = weakReference.get()) == null) {
            drawable = this.b.getResources().getDrawable(this.j);
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
            this.p = new WeakReference<>(drawable);
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        Intrinsics.checkNotNull(bitmapDrawable);
        Bitmap bitmap = bitmapDrawable.getBitmap();
        Paint paint3 = new Paint();
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        paint3.setFilterBitmap(true);
        if (this.a) {
            float f14 = f + (this.c * 4.0f);
            float fSp2px = this.q + UIUtils.sp2px(this.b, 1.5f);
            RectF rectF3 = this.g;
            float f15 = this.h;
            rectF3.set(f14, fSp2px, f14 + f15, f15 + fSp2px);
        } else {
            float f16 = f + this.i;
            float f17 = this.h;
            float f18 = this.c;
            float f19 = (f16 - f17) - (4.0f * f18);
            float f20 = (f4 - f17) + (f18 * 1.5f);
            this.g.set(f19, f20, f19 + f17, f17 + f20);
        }
        canvas.drawBitmap(bitmap, (Rect) null, this.g, paint3);
    }
}
