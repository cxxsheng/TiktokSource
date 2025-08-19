package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.text.TextSpanOpt;
import java.lang.ref.WeakReference;

/* renamed from: X.04BJ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04BJ extends ReplacementSpan {
    public Context a;
    public int b;
    public String c;
    public float d;
    public final float e;
    public float f;
    public float g;
    public float h;
    public int i;
    public Paint j;
    public TextPaint k;
    public Paint l;

    /* renamed from: m, reason: collision with root package name */
    public WeakReference<Drawable> f1154m;

    public final Drawable LIZ() throws Resources.NotFoundException {
        Drawable drawable;
        WeakReference<Drawable> weakReference = this.f1154m;
        if (weakReference == null || (drawable = weakReference.get()) == null) {
            Drawable drawable2 = this.a.getResources().getDrawable(this.i);
            this.f1154m = new WeakReference<>(drawable2);
            return drawable2;
        }
        return drawable;
    }

    public final void LIZIZ() {
        if (this.k == null) {
            TextPaint textPaint = new TextPaint();
            this.k = textPaint;
            textPaint.setTextSize(this.g);
            this.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            this.k.setAntiAlias(true);
        }
    }

    public C04BJ(Context context, String str) {
        float fWidth;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a = context.getApplicationContext();
        this.b = R.color.ConstTextInverse;
        this.c = str;
        float fApplyDimension = TypedValue.applyDimension(1, 1.0f, context.getApplicationContext().getResources().getDisplayMetrics());
        this.h = fApplyDimension;
        this.d = 15 * fApplyDimension;
        this.f = 2.0f * fApplyDimension;
        this.g = fApplyDimension * 12.0f;
        this.i = R.drawable.__res_0x7f084241;
        if (str.length() > 1) {
            LIZIZ();
            this.k.getTextBounds(str, 0, str.length(), new Rect());
            fWidth = r3.width() + (this.h * 4.0f * 3.0f) + LIZ().getIntrinsicWidth();
        } else {
            fWidth = this.d;
        }
        this.e = fWidth;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) this.e;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Paint paint2;
        if (this.j == null) {
            Paint paint3 = new Paint();
            this.j = paint3;
            paint3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, this.b));
            this.j.setStyle(Paint.Style.FILL);
            this.j.setAntiAlias(true);
        }
        LIZIZ();
        Paint.FontMetrics fontMetrics = this.k.getFontMetrics();
        float f2 = i4;
        float f3 = fontMetrics.ascent + f2;
        float f4 = fontMetrics.descent + f2;
        float fMin = Math.min(Math.min(f3, canvas.getHeight() - f4), (this.d - (f4 - f3)) * 0.5f);
        RectF rectF = new RectF(f, f3 - fMin, this.e + f, f4 + fMin);
        float f5 = this.f;
        canvas.drawRoundRect(rectF, f5, f5, this.j);
        canvas.drawText(this.c, (this.h * 6.0f) + f + LIZ().getIntrinsicWidth(), f2, this.k);
        Bitmap bitmap = ((BitmapDrawable) LIZ()).getBitmap();
        if (TextSpanOpt.LIZ()) {
            if (this.l == null) {
                Paint paint4 = new Paint();
                this.l = paint4;
                paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            }
            paint2 = this.l;
        } else {
            paint2 = new Paint();
            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        canvas.drawBitmap(bitmap, f + UIUtils.dip2Px(this.a, 4.0f), (i4 - LIZ().getMinimumHeight()) + UIUtils.dip2Px(this.a, 1.5f), paint2);
    }
}
