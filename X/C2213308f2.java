package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.style.ReplacementSpan;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08f2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2213308f2 extends ReplacementSpan {
    public final boolean a;
    public final String b;
    public final String c;
    public final Drawable d;
    public final Drawable e;
    public final int f;
    public final int g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final int f1293m;
    public final int n;
    public final Drawable o;
    public final Drawable p;
    public final int q;

    public final float LIZ(Paint paint) {
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f = fontMetrics.descent;
        return ((this.q / 2) + ((f - fontMetrics.ascent) / 2)) - f;
    }

    public C2213308f2(Context context, int i) throws Resources.NotFoundException {
        boolean z;
        String strRelease;
        int iLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (i > 100) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        String string = context.getResources().getText(R.string.__res_0x7f1110df).toString();
        this.b = string;
        if (z) {
            strRelease = "NO.100";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NO.");
            sb.append(i);
            strRelease = StringBuilderCache.release(sb);
        }
        this.c = strRelease;
        Drawable drawable = context.getResources().getDrawable(R.drawable.__res_0x7f080f95);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.d = drawable;
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.__res_0x7f080f97);
        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        this.e = drawable2;
        int iLIZ2 = C08SH.LIZ(11);
        int iLIZ3 = C08SH.LIZ(3);
        this.f = iLIZ3;
        if (z) {
            iLIZ = C08SH.LIZ(5);
        } else {
            iLIZ = C08SH.LIZ(3);
        }
        this.g = C08SH.LIZ(4);
        int iDip2Px = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 8.5f);
        Paint paint = new Paint();
        paint.setTypeface(Typeface.createFromAsset(context.getAssets(), "fonts/SairaExtraCondensed-Bold.ttf"));
        paint.setTextSize(iLIZ2);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        paint.setAntiAlias(true);
        paint.setDither(true);
        this.h = paint;
        Paint paint2 = new Paint();
        paint2.setTextSize(paint.getTextSize());
        paint2.setTypeface(paint.getTypeface());
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4000C8"));
        paint2.setStrokeWidth(C08SH.LIZ(1));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        this.i = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2C0087"));
        paint3.setAntiAlias(true);
        paint3.setDither(true);
        Paint paint4 = new Paint();
        paint4.setTextSize(iDip2Px);
        paint4.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        paint4.setAntiAlias(true);
        paint4.setDither(true);
        this.j = paint4;
        float fMeasureText = paint.measureText(strRelease);
        this.k = fMeasureText;
        this.l = paint4.measureText(string);
        int i2 = (int) (iLIZ3 + fMeasureText + iLIZ);
        this.f1293m = i2;
        this.n = drawable2.getBounds().width();
        Drawable drawable3 = context.getResources().getDrawable(R.drawable.__res_0x7f080f98);
        drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), drawable3.getIntrinsicHeight());
        this.o = drawable3;
        Drawable drawable4 = context.getResources().getDrawable(R.drawable.__res_0x7f080f96);
        drawable4.setBounds(0, 0, i2, drawable4.getIntrinsicHeight());
        this.p = drawable4;
        this.q = drawable4.getBounds().height();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        return this.f1293m + this.n;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f2 = fontMetrics.bottom;
        float f3 = fontMetrics.top;
        float f4 = i4 + f3;
        canvas.save();
        float f5 = 2;
        float f6 = (f2 - f3) / f5;
        canvas.translate(this.f1293m + f, (f6 - (this.q / 2)) + f4);
        this.e.draw(canvas);
        canvas.drawText(this.b, this.g, LIZ(this.j), this.j);
        canvas.translate(this.g + this.l, ((this.e.getBounds().height() / f5) - (this.d.getBounds().height() / 2)) - ((int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 0.5f)));
        this.d.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(f, (f6 - (this.q / 2)) + f4);
        this.p.draw(canvas);
        canvas.translate(this.f, 0.0f);
        canvas.drawText(this.c, 0.0f, LIZ(this.i), this.i);
        canvas.drawText(this.c, 0.0f, LIZ(this.h), this.h);
        canvas.restore();
        if (this.a) {
            canvas.save();
            canvas.translate((int) (((f + this.f) + this.k) - C08SH.LIZ(3)), (int) ((f6 - (this.q / 2)) + f4 + C08SH.LIZ(1)));
            this.o.draw(canvas);
            canvas.restore();
        }
    }
}
