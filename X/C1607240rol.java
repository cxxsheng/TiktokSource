package X;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import com.ss.ugc.live.barrage.barrage.StrokeTextBarrage;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0rol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607240rol extends StrokeTextBarrage implements C07T7 {
    public final boolean LJJIJIIJI;
    public C07SS LJJIJIIJIL;
    public final LinearGradient LJJIJIL;
    public final Matrix LJJIJL;

    @Override // com.ss.ugc.live.barrage.barrage.StrokeTextBarrage, com.ss.ugc.live.barrage.barrage.TextBarrage, com.ss.ugc.live.barrage.barrage.AbsBarrage
    public final void LJI(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.LJJIJIIJI) {
            RectF rectF = this.LJFF;
            float f = rectF.left;
            float f2 = this.LJIJ;
            if (f2 <= 0.0f) {
                f2 = this.LJIIL.LIZIZ;
            }
            float f3 = f + f2;
            float f4 = (rectF.bottom - this.LJIJJ) + this.LJIIL.LIZJ;
            this.LJJIJL.reset();
            this.LJJIJL.setScale(this.LJIJJLI.width(), this.LJIJJLI.height(), 0.0f, 0.0f);
            this.LJJIJL.postTranslate(f3, f4);
            this.LJJIJIL.setLocalMatrix(this.LJJIJL);
            LJIILLIIL().setShader(this.LJJIJIL);
            if (this.LJJIIJZLJL > 0.0f) {
                String str = this.LJIL;
                RectF rectF2 = this.LJFF;
                float f5 = rectF2.left;
                float f6 = this.LJIJ;
                if (f6 <= 0.0f) {
                    f6 = this.LJIIL.LIZIZ;
                }
                float f7 = f5 + f6;
                float f8 = (rectF2.bottom - this.LJIJJ) + this.LJIIL.LIZJ;
                Lazy lazy = this.LJJIIJ;
                KProperty[] kPropertyArr = StrokeTextBarrage.LJJIJ;
                canvas.drawText(str, f7, f8, (Paint) lazy.getValue());
            }
            canvas.drawText(this.LJIL, f3, f4, LJIILLIIL());
            return;
        }
        super.LJI(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1607240rol(String text, float f, int i, Typeface typeface, float f2, C1607110roY config, float f3, int i2, int i3, boolean z, boolean z2, int i4, int i5) {
        super(text, f, i, typeface, f2, config, f3, i2, i3);
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJJIJIIJI = z2;
        this.LJJIJIL = new LinearGradient(0.0f, 1.0f, 1.0f, 1.0f, i4, i5, Shader.TileMode.CLAMP);
        this.LJJIJL = new Matrix();
        if (z) {
            LJIILLIIL().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        }
    }
}
