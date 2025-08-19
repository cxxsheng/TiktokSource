package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04GF, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04GF extends ReplacementSpan {
    public final Context a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final int g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public Paint f1163m;
    public Paint n;
    public WeakReference<Drawable> o;
    public float p;

    public final Drawable LIZ() throws Resources.NotFoundException {
        Drawable drawable;
        WeakReference<Drawable> weakReference = this.o;
        if (weakReference == null || (drawable = weakReference.get()) == null) {
            Drawable drawable2 = this.a.getResources().getDrawable(this.d);
            Intrinsics.checkNotNullExpressionValue(drawable2, "getDrawable(...)");
            this.o = new WeakReference<>(drawable2);
            return drawable2;
        }
        return drawable;
    }

    public final void LIZIZ() {
        if (!TextUtils.isEmpty(this.b) && this.n == null) {
            this.n = new TextPaint();
            try {
                if (TextUtils.isEmpty(this.c)) {
                    Paint paint = this.n;
                    Intrinsics.checkNotNull(paint);
                    paint.setColor(this.g);
                } else {
                    Paint paint2 = this.n;
                    Intrinsics.checkNotNull(paint2);
                    paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.c));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.w.new39", "intepai", "java/lang/Exception", ProfileManager.VERSION);
                Paint paint3 = this.n;
                Intrinsics.checkNotNull(paint3);
                paint3.setColor(this.g);
            }
            Paint paint4 = this.n;
            Intrinsics.checkNotNull(paint4);
            paint4.setTextSize(this.l);
            Paint paint5 = this.n;
            Intrinsics.checkNotNull(paint5);
            paint5.setAntiAlias(true);
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        return (int) this.h;
    }

    public C04GF(Context context, String str, String str2, int i, String str3, String str4) {
        float fWidth;
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.a = applicationContext;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15");
        float fApplyDimension = TypedValue.applyDimension(2, 1.0f, applicationContext.getResources().getDisplayMetrics());
        this.k = fApplyDimension;
        this.l = 13 * fApplyDimension;
        this.i = 16 * fApplyDimension;
        this.j = 2 * fApplyDimension;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        if (TextUtils.isEmpty(str)) {
            fWidth = 0.0f;
        } else {
            LIZIZ();
            Rect rect = new Rect();
            Paint paint = this.n;
            Intrinsics.checkNotNull(paint);
            Intrinsics.checkNotNull(str);
            paint.getTextBounds(str, 0, str.length(), rect);
            fWidth = rect.width() + (4 * fApplyDimension * 3) + LIZ().getIntrinsicWidth();
        }
        this.h = fWidth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) throws Resources.NotFoundException {
        BitmapDrawable bitmapDrawable;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = "java/lang/Exception";
        if (!TextUtils.isEmpty(this.f) && this.f1163m == null) {
            Paint paint2 = new Paint();
            this.f1163m = paint2;
            try {
                Intrinsics.checkNotNull(paint2);
                paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.f));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.w.new39", "inbgpai", "java/lang/Exception", ProfileManager.VERSION);
                Paint paint3 = this.f1163m;
                Intrinsics.checkNotNull(paint3);
                paint3.setColor(-1);
            }
            Paint paint4 = this.f1163m;
            Intrinsics.checkNotNull(paint4);
            paint4.setStyle(Paint.Style.FILL);
            Paint paint5 = this.f1163m;
            Intrinsics.checkNotNull(paint5);
            paint5.setAntiAlias(true);
        }
        LIZIZ();
        Paint paint6 = this.n;
        if (paint6 != null && this.f1163m != null) {
            Intrinsics.checkNotNull(paint6);
            Paint.FontMetrics fontMetrics = paint6.getFontMetrics();
            float f2 = i4;
            float f3 = fontMetrics.ascent + f2;
            float f4 = f2 + fontMetrics.descent;
            float fMin = Math.min(Math.min(f3, canvas.getHeight() - f4), (this.i - (f4 - f3)) * 0.5f);
            float f5 = 1 * this.k;
            RectF rectF = new RectF(f, (f3 - fMin) - f5, this.h + f, (f4 + fMin) - f5);
            float f6 = this.j;
            Paint paint7 = this.f1163m;
            Intrinsics.checkNotNull(paint7);
            canvas.drawRoundRect(rectF, f6, f6, paint7);
        }
        float f7 = i4;
        if (this.n != null) {
            String str = this.b;
            if (str == null) {
                str = "";
            }
            float intrinsicWidth = (3 * this.k) + f + LIZ().getIntrinsicWidth();
            Paint paint8 = this.n;
            Intrinsics.checkNotNull(paint8);
            canvas.drawText(str, intrinsicWidth, f7, paint8);
        }
        Drawable drawableLIZ = LIZ();
        if ((drawableLIZ instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawableLIZ) != null) {
            Bitmap bitmap = bitmapDrawable.getBitmap();
            Paint paint9 = new Paint();
            try {
                if (TextUtils.isEmpty(this.e)) {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = this.g;
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.e);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.en.w.new39", "draadic", iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, ProfileManager.VERSION);
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = this.g;
            }
            paint9.setColorFilter(new PorterDuffColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, PorterDuff.Mode.SRC_ATOP));
            paint9.setAntiAlias(true);
            canvas.drawBitmap(bitmap, f + UIUtils.dip2Px(this.a, 0.0f), (f7 - bitmapDrawable.getMinimumHeight()) + this.p, paint9);
        }
    }
}
