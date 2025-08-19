package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.util.TypedValue;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04BW, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04BW extends ReplacementSpan {
    public Context a;
    public String b;
    public float c;
    public final float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public String j;
    public String k;
    public boolean l;

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        return (int) (this.d + this.f);
    }

    public C04BW(Context context, String bgColor, String text, String textColor, float f) {
        float fWidth;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        this.a = context.getApplicationContext();
        this.j = bgColor;
        this.b = text;
        this.i = TypedValue.applyDimension(1, 1.0f, context.getApplicationContext().getResources().getDisplayMetrics());
        this.c = C04BY.LIZJ(this.a, 16.0f);
        float f2 = 2;
        this.e = this.i * f2;
        this.g = C04BY.LIZ(this.a, f * 10.0f);
        this.h = C04BY.LIZJ(this.a, 4.0f);
        this.k = textColor;
        this.f = this.i * 3.0f;
        if (text.length() > 1) {
            Rect rect = new Rect();
            Paint paint = new Paint();
            paint.setTextSize(this.g);
            paint.getTextBounds(text, 0, text.length(), rect);
            fWidth = rect.width() + (this.h * f2);
        } else {
            fWidth = this.c;
        }
        this.d = fWidth;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float f2;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        float f3 = f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        new Paint();
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        try {
            if (!TextUtils.isEmpty(this.j)) {
                paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.j));
            } else {
                Context context = this.a;
                Intrinsics.checkNotNull(context);
                paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060211));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.man1.com3.adtag.adt2", "draadba", "java/lang/Exception", ProfileManager.VERSION);
            paint2.setColor(-1);
        }
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f4 = fontMetrics.descent;
        float f5 = fontMetrics.ascent;
        float f6 = 2;
        float f7 = i4 + (((f4 - f5) - this.c) / f6) + f5;
        if (f3 == 0.0f) {
            f2 = f3;
        } else {
            f2 = f3 + this.f;
        }
        RectF rectF = new RectF(f2, f7, this.d + f2, this.c + f7);
        float f8 = this.e;
        canvas.drawRoundRect(rectF, f8, f8, paint2);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(this.g);
        if (this.l) {
            textPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        try {
            if (!TextUtils.isEmpty(this.k)) {
                if (this.l) {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = ViewCompat.MEASURED_STATE_MASK;
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.k);
                }
                textPaint.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            } else {
                textPaint.setColor(-1);
            }
            textPaint.setFakeBoldText(true);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.man1.com3.adtag.adt2", "draadte", "java/lang/Exception", ProfileManager.VERSION);
            textPaint.setColor(-1);
        }
        textPaint.setAntiAlias(true);
        Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
        if (f3 != 0.0f) {
            f3 += this.f;
        }
        RectF rectF2 = new RectF(f3, f7, this.d + f3, this.c + f7);
        int i6 = (int) ((((rectF2.bottom + rectF2.top) - fontMetricsInt.bottom) - fontMetricsInt.top) / f6);
        String str = this.b;
        Intrinsics.checkNotNull(str);
        canvas.drawText(str, (f3 + this.h) - C04BY.LIZJ(this.a, 0.5f), i6 - (this.i * 0.5f), textPaint);
    }
}
