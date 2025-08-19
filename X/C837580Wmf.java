package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.text.style.ReplacementSpan;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.larus.business.markdown.api.NormalLineHeight;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wmf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837580Wmf extends ReplacementSpan implements NormalLineHeight, InterfaceC837590Wmg {
    public final String a;
    public final int b;
    public final int c;
    public int d;
    public int e;
    public int f;
    public final Paint g;
    public final float h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;

    public static int LIZIZ(float f) {
        return (int) UIUtils.INSTANCE.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), f);
    }

    public C837580Wmf(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.a = title;
        this.b = R.drawable.__res_0x7f085324;
        this.c = 10;
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1B84FF"));
        paint.setTextSize(LIZIZ(13.0f));
        this.g = paint;
        this.h = paint.measureText(title);
        this.i = LIZIZ(6.0f);
        this.j = LIZIZ(4.0f);
        this.k = LIZIZ(6.0f);
        this.l = 454788351;
    }

    @Override // X.InterfaceC837590Wmg
    public final void LIZ(int i, int i2, int i3) {
        this.d = i;
        this.e = i2;
        this.f = i3;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        int iLIZIZ = ((int) this.h) + LIZIZ(this.c);
        int i3 = this.i;
        return iLIZIZ + (i3 * 2) + (this.j * 2) + (i3 / 3);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        paint.setAntiAlias(true);
        paint.setDither(true);
        float fDescent = paint.descent() - paint.ascent();
        if (i >= this.d && i2 <= this.e) {
            paint.setColor(this.f);
            float fLIZIZ = f + this.h + LIZIZ(this.c);
            int i6 = this.i;
            canvas.drawRect(f, i3, fLIZIZ + (i6 * 2) + (this.j * 2) + (i6 / 3), i5, paint);
        }
        paint.setColor(this.l);
        float f2 = i4;
        float fAscent = paint.ascent() + f2;
        float fLIZIZ2 = f + this.h + LIZIZ(this.c);
        int i7 = this.i;
        RectF rectF = new RectF(f + this.j, fAscent, fLIZIZ2 + (i7 * 2) + this.j + (i7 / 3), paint.descent() + f2);
        float f3 = this.k;
        canvas.drawRoundRect(rectF, f3, f3, paint);
        paint.setTextSize(this.g.getTextSize());
        paint.setColor(this.g.getColor());
        canvas.drawText(this.a, f + this.i + this.j, f2 - ((fDescent - (paint.descent() - paint.ascent())) / 4), paint);
        float f4 = f + this.h + this.i + (r2 / 3) + this.j;
        int iLIZIZ = i4 - LIZIZ(this.c);
        float fLIZIZ3 = f4 + LIZIZ(this.c);
        try {
            Drawable drawable = AppContextManager.INSTANCE.getApplicationContext().getDrawable(this.b);
            if (drawable instanceof VectorDrawable) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(LIZIZ(this.c), LIZIZ(this.c), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                ((VectorDrawable) drawable).setBounds(0, 0, canvas2.getWidth(), canvas2.getHeight());
                ((VectorDrawable) drawable).draw(canvas2);
                canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, (Rect) null, new RectF(f4, iLIZIZ, fLIZIZ3, f2), paint);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.spa6.ReferenceInlineSpan$CustomReplacementSpan", "getBitmapFromRes", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
