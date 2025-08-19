package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PkP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657820PkP extends Drawable implements InterfaceC657760PkJ {
    public float a = 0.7f;
    public final Paint b;
    public Integer c;
    public Integer d;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // X.InterfaceC657760PkJ
    public final float LIZIZ() {
        return this.a;
    }

    @Override // X.InterfaceC657760PkJ
    public final Integer LIZLLL() {
        return this.d;
    }

    @Override // X.InterfaceC657760PkJ
    public final Integer LJ() {
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable, X.InterfaceC657760PkJ
    public final void invalidateSelf() {
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return (int) (this.a * 255);
    }

    public C657820PkP() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.b = paint;
        this.c = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#395A88"));
        this.d = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4C78B8"));
    }

    @Override // X.InterfaceC657760PkJ
    public final void LIZ(Integer num) {
        this.c = num;
    }

    @Override // X.InterfaceC657760PkJ
    public final void LIZJ(Integer num) {
        this.d = num;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a = i / 255;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float fWidth = getBounds().width();
        float fHeight = getBounds().height();
        if (this.c != null || this.d != null) {
            Paint paint = this.b;
            Integer num = this.c;
            if (num != null) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = num.intValue();
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#395A88");
            }
            Integer num2 = this.d;
            if (num2 != null) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = num2.intValue();
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#5A8FDB");
            }
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, fHeight, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, Shader.TileMode.MIRROR));
            canvas.drawRect(0.0f, 0.0f, fWidth, fHeight, this.b);
        }
    }
}
