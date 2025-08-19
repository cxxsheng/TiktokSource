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
import android.text.style.LineHeightSpan;
import android.text.style.ReplacementSpan;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wnk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838250Wnk extends ReplacementSpan implements LineHeightSpan {
    public static final float n;
    public final boolean a;
    public final Object b;
    public final Object c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public Context h;
    public float i;
    public final float j;
    public final String k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public TextPaint f2388m;

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence text, int i, int i2, int i3, int i4, Paint.FontMetricsInt fm) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(fm, "fm");
    }

    static {
        AhaUtil.Companion.getClass();
        n = C1865690yXc.LIZ(4.0f);
    }

    public final void LIZ() {
        if (TextUtils.isEmpty(this.k)) {
            return;
        }
        if (this.k.length() > 1) {
            Rect rect = new Rect();
            Paint paint = new Paint();
            paint.setTextSize(this.j);
            String str = this.k;
            paint.getTextBounds(str, 0, str.length(), rect);
            this.i = rect.width() + (this.l * 2);
            return;
        }
        this.i = this.d;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        return (int) (this.i + this.f + this.g);
    }

    public C838250Wnk(Context context, float f, String str, Object textColor, Object bgColor, float f2, float f3, float f4, float f5) {
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        this.a = true;
        this.b = textColor;
        this.c = bgColor;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.j = f;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.k = str2;
        new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        if (str != null && str.length() != 0) {
            this.h = context.getApplicationContext();
            this.l = n;
            LIZ();
            LIZ();
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        TextPaint textPaint;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        canvas.save();
        Paint paint2 = new Paint();
        Object obj = this.c;
        if (obj instanceof Integer) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = ((Number) obj).intValue();
        } else if (obj instanceof String) {
            try {
                if (!TextUtils.isEmpty((CharSequence) obj)) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) obj);
                } else {
                    Context context = this.h;
                    Intrinsics.checkNotNull(context);
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601c9);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.rad1", "draba", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                Context context2 = this.h;
                Intrinsics.checkNotNull(context2);
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0601c9);
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal color: ");
            sb.append(obj);
            C559630LqQ.LJI(new IllegalArgumentException(StringBuilderCache.release(sb)), false, false, 14);
            Context context3 = this.h;
            Intrinsics.checkNotNull(context3);
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.__res_0x7f0601c9);
        }
        paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f2 = fontMetrics.descent;
        float f3 = fontMetrics.ascent;
        float f4 = 2;
        float f5 = i4 + (((f2 - f3) - this.d) / f4) + f3;
        float f6 = f + this.f;
        RectF rectF = new RectF(f6, f5, this.i + f6, this.d + f5);
        float f7 = this.e;
        canvas.drawRoundRect(rectF, f7, f7, paint2);
        if (PlatformAbility.LIZIZ.getPerfOpt().LJIILJJIL()) {
            if (this.f2388m == null) {
                TextPaint textPaint2 = new TextPaint();
                this.f2388m = textPaint2;
                textPaint2.setAntiAlias(true);
            }
            textPaint = this.f2388m;
            if (textPaint != null) {
            }
            canvas.restore();
        }
        textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(this.j);
        textPaint.setFakeBoldText(this.a);
        Object obj2 = this.b;
        if (obj2 instanceof Integer) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = ((Number) obj2).intValue();
        } else if (obj2 instanceof String) {
            try {
                if (TextUtils.isEmpty((CharSequence) obj2)) {
                    Context context4 = this.h;
                    Intrinsics.checkNotNull(context4);
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context4, R.color.__res_0x7f060156);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) obj2);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.cha.v.rad1", "drate", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e2, false, false, 14);
                Context context5 = this.h;
                Intrinsics.checkNotNull(context5);
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context5, R.color.__res_0x7f060156);
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Illegal color: ");
            sb2.append(obj2);
            C559630LqQ.LJI(new IllegalArgumentException(StringBuilderCache.release(sb2)), false, false, 14);
            Context context6 = this.h;
            Intrinsics.checkNotNull(context6);
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context6, R.color.__res_0x7f060156);
        }
        textPaint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
        Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
        float f8 = f + this.f;
        RectF rectF2 = new RectF(f8, f5, this.i + f8, this.d + f5);
        int i6 = (int) ((((rectF2.bottom + rectF2.top) - fontMetricsInt.bottom) - fontMetricsInt.top) / f4);
        String str = this.k;
        float f9 = f8 + this.l;
        AhaUtil.Companion.getClass();
        canvas.drawText(str, f9 - C1865690yXc.LIZ(0.5f), i6 - C1865690yXc.LIZ(0.5f), textPaint);
        canvas.restore();
    }
}
