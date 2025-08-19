package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.LineHeightSpan;
import android.text.style.ReplacementSpan;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.text.TextSpanOpt;

/* renamed from: X.0Wnp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838300Wnp extends ReplacementSpan implements LineHeightSpan {
    public Context a;
    public String b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public String j;
    public String k;

    /* renamed from: m, reason: collision with root package name */
    public float f2389m;
    public TextPaint o;
    public int l = -1;
    public boolean n = true;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
    }

    public final void LIZ() {
        if (TextUtils.isEmpty(this.b)) {
            return;
        }
        if (this.b.length() > 1) {
            Rect rect = new Rect();
            Paint paint = new Paint();
            paint.setTextSize(this.h);
            String str = this.b;
            paint.getTextBounds(str, 0, str.length(), rect);
            this.d = rect.width() + (this.f2389m * 2.0f);
            return;
        }
        this.d = this.c;
    }

    public C838300Wnp(Context context, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2)) {
            this.a = context;
            this.j = str;
            this.b = str2;
            float fApplyDimension = TypedValue.applyDimension(2, 1.0f, context.getResources().getDisplayMetrics());
            this.i = fApplyDimension;
            this.c = 21.0f * fApplyDimension;
            this.g = 0.0f;
            this.f = 0.0f;
            this.e = 2.0f * fApplyDimension;
            this.h = 12.0f * fApplyDimension;
            this.k = str3;
            this.f2389m = fApplyDimension * 4.0f;
            LIZ();
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d + this.g + this.f);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint;
        canvas.save();
        Paint paint2 = new Paint();
        try {
            if (!TextUtils.isEmpty(this.j)) {
                paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.j));
            } else {
                paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f0601c9));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.TextTagSpan", "draba", "java/lang/Exception", ProfileManager.VERSION);
            paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f0601c9));
        }
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f2 = fontMetrics.descent;
        float f3 = fontMetrics.ascent;
        float f4 = i4 + (((f2 - f3) - this.c) / 2.0f) + f3;
        float f5 = this.g + f;
        RectF rectF = new RectF(f5, f4, this.d + f5, this.c + f4);
        float f6 = this.e;
        canvas.drawRoundRect(rectF, f6, f6, paint2);
        if (TextSpanOpt.LIZ()) {
            if (this.o == null) {
                TextPaint textPaint2 = new TextPaint();
                this.o = textPaint2;
                textPaint2.setAntiAlias(true);
            }
            textPaint = this.o;
        } else {
            textPaint = new TextPaint();
            textPaint.setAntiAlias(true);
        }
        textPaint.setTextSize(this.h);
        try {
            if (!TextUtils.isEmpty(this.k)) {
                textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.k));
            } else {
                int i6 = this.l;
                if (i6 != -1) {
                    textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, i6));
                } else {
                    textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.Primary2));
                }
            }
            textPaint.setFakeBoldText(this.n);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.w.TextTagSpan", "drate", "java/lang/Exception", ProfileManager.VERSION);
            textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.Primary2));
        }
        Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
        float f7 = f + this.g;
        RectF rectF2 = new RectF(f7, f4, this.d + f7, this.c + f4);
        int i7 = (int) ((((rectF2.bottom + rectF2.top) - fontMetricsInt.bottom) - fontMetricsInt.top) / 2.0f);
        String str = this.b;
        float f8 = f7 + this.f2389m;
        float f9 = this.i * 0.5f;
        canvas.drawText(str, f8 - f9, i7 - f9, textPaint);
        canvas.restore();
    }
}
