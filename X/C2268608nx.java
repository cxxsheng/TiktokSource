package X;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.profile.model.RankingInfo;

/* renamed from: X.08nx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2268608nx extends ReplacementSpan {
    public static final int[] l = {R.drawable.__res_0x7f084254, R.drawable.__res_0x7f084260, R.drawable.__res_0x7f08426b, R.drawable.__res_0x7f08426e, R.drawable.__res_0x7f08426f, R.drawable.__res_0x7f084270, R.drawable.__res_0x7f084271, R.drawable.__res_0x7f084272, R.drawable.__res_0x7f084273, R.drawable.__res_0x7f084255, R.drawable.__res_0x7f084257, R.drawable.__res_0x7f084258, R.drawable.__res_0x7f084259, R.drawable.__res_0x7f08425a, R.drawable.__res_0x7f08425b, R.drawable.__res_0x7f08425c, R.drawable.__res_0x7f08425d, R.drawable.__res_0x7f08425e, R.drawable.__res_0x7f08425f, R.drawable.__res_0x7f084261, R.drawable.__res_0x7f084262, R.drawable.__res_0x7f084263, R.drawable.__res_0x7f084264, R.drawable.__res_0x7f084265, R.drawable.__res_0x7f084266, R.drawable.__res_0x7f084267, R.drawable.__res_0x7f084268, R.drawable.__res_0x7f084269, R.drawable.__res_0x7f08426a, R.drawable.__res_0x7f08426c, R.drawable.__res_0x7f08426d};
    public final int a;
    public final int b;
    public Drawable c;
    public Drawable d;
    public final String e;
    public final int f;
    public final int g;
    public final float h;
    public Drawable i;
    public int j;
    public boolean k;

    public final Drawable LIZ() throws Resources.NotFoundException {
        if (this.c == null) {
            Drawable drawable = AppContextManager.INSTANCE.getApplicationContext().getResources().getDrawable(R.drawable.__res_0x7f084203);
            this.c = drawable;
            drawable.setBounds(0, 0, (int) (drawable.getIntrinsicWidth() * this.h), (int) (this.c.getIntrinsicHeight() * this.h));
        }
        return this.c;
    }

    public final Drawable LIZIZ(int i) throws Resources.NotFoundException {
        int i2;
        int i3 = this.b;
        int[] iArr = l;
        if (i3 == 10) {
            if (i > 0 && i <= 10) {
                i2 = iArr[i - 1];
            } else {
                i2 = R.drawable.__res_0x7f084256;
            }
        } else if (i > 0 && i <= 30) {
            i2 = iArr[i - 1];
        } else {
            i2 = iArr[30];
        }
        if (this.i == null) {
            Drawable drawable = AppContextManager.INSTANCE.getApplicationContext().getResources().getDrawable(i2);
            this.i = drawable;
            drawable.setBounds(0, 0, (int) (drawable.getIntrinsicWidth() * this.h), (int) (this.i.getIntrinsicHeight() * this.h));
        }
        return this.i;
    }

    public C2268608nx(RankingInfo rankingInfo) {
        this.h = 1.0f;
        this.k = true;
        this.a = rankingInfo.LIZIZ();
        this.e = rankingInfo.LIZLLL();
        this.b = rankingInfo.LIZ();
        float fLIZJ = rankingInfo.LIZJ();
        this.h = fLIZJ;
        this.f = UnitUtils.dp2px(fLIZJ * 8.5d);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8b3312");
        this.j = UnitUtils.dp2px(fLIZJ * 10.0f);
    }

    public C2268608nx(int i, String str) {
        this.h = 1.0f;
        this.k = true;
        this.a = i;
        this.e = str;
        this.f = UnitUtils.sp2px(8.5d);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8b3312");
        this.j = UnitUtils.dp2px(10.0d);
    }

    public C2268608nx(int i, String str, int i2) {
        this.h = 1.0f;
        this.k = true;
        this.a = i;
        this.e = str;
        this.f = UnitUtils.sp2px(8.5d);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8b3312");
        this.j = UnitUtils.dp2px(10.0d);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Rect bounds = LIZ().getBounds();
        if (!TextUtils.isEmpty(this.e)) {
            paint.setTextSize(this.f);
            return bounds.right + ((int) paint.measureText(this.e)) + 14 + this.j;
        }
        return bounds.right;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) throws Resources.NotFoundException {
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f2 = LIZ().getBounds().bottom;
        float f3 = i4;
        float f4 = fontMetrics.ascent;
        float f5 = fontMetrics.descent;
        float f6 = f3 + (((f4 + f5) - f2) / 2.0f);
        float f7 = f3 + (((f4 + f5) + f2) / 2.0f);
        if (TextUtils.isEmpty(this.e)) {
            int iRound = Math.round(f6);
            Drawable drawableLIZ = LIZ();
            canvas.save();
            canvas.translate(f, iRound);
            drawableLIZ.draw(canvas);
            Drawable drawableLIZIZ = LIZIZ(this.a);
            canvas.translate(9.0f, 0.0f);
            drawableLIZIZ.draw(canvas);
            canvas.restore();
            return;
        }
        Drawable drawableLIZ2 = LIZ();
        if (!TextUtils.isEmpty(this.e)) {
            canvas.save();
            canvas.translate(f, 0.0f);
            canvas.translate(drawableLIZ2.getBounds().right - 2, 0.0f);
            paint.reset();
            paint.setTextSize(this.f);
            float fMeasureText = paint.measureText(this.e) + 16.0f + this.j;
            paint.setShader(new LinearGradient(0.0f, 0.0f, fMeasureText, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFD95E"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFB700"), Shader.TileMode.CLAMP));
            RectF rectF = new RectF(0.0f, f6, fMeasureText, f7);
            float fDp2px = UnitUtils.dp2px(2.0d);
            canvas.drawRoundRect(rectF, fDp2px, fDp2px, paint);
            canvas.drawRect(rectF.left, f6, fDp2px, f6 + fDp2px, paint);
            canvas.drawRect(rectF.left, f7 - fDp2px, fDp2px, rectF.bottom, paint);
            paint.reset();
            paint.setAntiAlias(true);
            paint.setTypeface(Typeface.DEFAULT_BOLD);
            paint.setTextSize(this.f);
            paint.setColor(this.g);
            canvas.drawText(this.e, 8.0f, drawableLIZ2.getBounds().bottom - (((((drawableLIZ2.getBounds().bottom + paint.getFontMetrics().descent) + drawableLIZ2.getBounds().bottom) + paint.getFontMetrics().ascent) / 2.0f) - ((rectF.bottom + rectF.top) / 2.0f)), paint);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f, f6);
        drawableLIZ2.draw(canvas);
        Drawable drawableLIZIZ2 = LIZIZ(this.a);
        canvas.translate((this.c.getBounds().width() / 2) - (drawableLIZIZ2.getBounds().width() / 2), 0.0f);
        drawableLIZIZ2.draw(canvas);
        canvas.restore();
        if (this.k) {
            canvas.save();
            if (this.d == null) {
                Drawable drawable = AppContextManager.INSTANCE.getApplicationContext().getResources().getDrawable(R.drawable.__res_0x7f084204);
                this.d = drawable;
                drawable.setBounds(0, 0, (int) (drawable.getIntrinsicWidth() * this.h), (int) (this.d.getIntrinsicHeight() * this.h));
            }
            Drawable drawable2 = this.d;
            canvas.translate(drawableLIZ2.getBounds().right + f + paint.measureText(this.e) + 10.0f, f6 + ((f2 - drawable2.getBounds().bottom) / 2.0f));
            drawable2.draw(canvas);
            canvas.restore();
        }
    }
}
