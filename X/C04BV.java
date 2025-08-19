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
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.text.TextSpanOpt;

/* renamed from: X.04BV, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04BV extends ReplacementSpan {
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
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public TextPaint f1155m;
    public Paint n;

    public C04BV(Context context, String str, String str2, String str3) {
        LIZ(context, str, str2, str3, -1.0f);
    }

    public C04BV(FragmentActivity fragmentActivity, String str, String str2, String str3, float f) {
        LIZ(fragmentActivity, str, str2, str3, f);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d + this.f);
    }

    public final void LIZ(Context context, String str, String str2, String str3, float f) {
        float fWidth;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.a = context.getApplicationContext();
        this.j = str;
        this.b = str2;
        this.i = TypedValue.applyDimension(1, 1.0f, context.getApplicationContext().getResources().getDisplayMetrics());
        this.c = UIUtils.sp2px(this.a, 16.0f);
        this.e = this.i * 2.0f;
        this.g = UIUtils.sp2px(this.a, 10.0f);
        this.h = UIUtils.sp2px(this.a, 4.0f);
        this.k = str3;
        this.f = this.i * 3.0f;
        if (f > 0.0f) {
            this.g = UIUtils.dip2Px(context, f);
        }
        if (str2.length() > 1) {
            Rect rect = new Rect();
            Paint paint = new Paint();
            paint.setTextSize(this.g);
            paint.getTextBounds(str2, 0, str2.length(), rect);
            fWidth = rect.width() + (this.h * 2.0f);
        } else {
            fWidth = this.c;
        }
        this.d = fWidth;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Paint paint2;
        float f2;
        TextPaint textPaint;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        float f3 = f;
        new Paint();
        if (TextSpanOpt.LIZ()) {
            if (this.n == null) {
                Paint paint3 = new Paint();
                this.n = paint3;
                paint3.setStyle(Paint.Style.FILL);
                this.n.setAntiAlias(true);
            }
            paint2 = this.n;
        } else {
            paint2 = new Paint();
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
        }
        try {
            if (!TextUtils.isEmpty(this.j)) {
                paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.j));
            } else {
                paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f0601d8));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.adt2", "draadba", "java/lang/Exception", ProfileManager.VERSION);
            paint2.setColor(-1);
        }
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f4 = fontMetrics.descent;
        float f5 = fontMetrics.ascent;
        float f6 = i4 + (((f4 - f5) - this.c) / 2.0f) + f5;
        if (f3 != 0.0f) {
            f2 = this.f + f3;
        } else {
            f2 = f3;
        }
        RectF rectF = new RectF(f2, f6, this.d + f2, this.c + f6);
        float f7 = this.e;
        canvas.drawRoundRect(rectF, f7, f7, paint2);
        if (TextSpanOpt.LIZ()) {
            if (this.f1155m == null) {
                TextPaint textPaint2 = new TextPaint();
                this.f1155m = textPaint2;
                textPaint2.setTextSize(this.g);
            }
            textPaint = this.f1155m;
        } else {
            textPaint = new TextPaint();
            textPaint.setTextSize(this.g);
        }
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
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.w.adt2", "draadte", "java/lang/Exception", ProfileManager.VERSION);
            textPaint.setColor(-1);
        }
        textPaint.setAntiAlias(true);
        Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
        if (f3 != 0.0f) {
            f3 += this.f;
        }
        RectF rectF2 = new RectF(f3, f6, this.d + f3, this.c + f6);
        canvas.drawText(this.b, (f3 + this.h) - UIUtils.sp2px(this.a, 0.5f), ((int) ((((rectF2.bottom + rectF2.top) - fontMetricsInt.bottom) - fontMetricsInt.top) / 2.0f)) - (this.i * 0.5f), textPaint);
    }
}
