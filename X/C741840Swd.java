package X;

import android.graphics.Paint;
import android.graphics.RectF;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0Swd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741840Swd {
    public final RectF LIZ = new RectF();
    public final Paint LIZIZ;
    public final RectF LIZJ;
    public final float LIZLLL;
    public final Paint LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final /* synthetic */ C741830Swc LJIIIZ;

    public final void LIZ() {
        if (this.LJIIIZ.getCurOrientation() != 0) {
            RectF rectF = this.LIZ;
            rectF.left = this.LIZLLL;
            rectF.right = (this.LJIIIZ.getWidth() - this.LJIIIIZZ) - this.LIZLLL;
        } else {
            RectF rectF2 = this.LIZ;
            rectF2.left = this.LJIIIIZZ + this.LIZLLL;
            rectF2.right = this.LJIIIZ.getWidth() - this.LIZLLL;
        }
        RectF rectF3 = this.LIZ;
        rectF3.top = this.LIZLLL;
        rectF3.bottom = this.LJIIIZ.getHeight() - this.LIZLLL;
        if (this.LJIIIZ.getCurOrientation() != 0) {
            RectF rectF4 = this.LIZJ;
            float f = 2;
            rectF4.left = this.LIZLLL / f;
            rectF4.right = (this.LJIIIZ.getWidth() - this.LJIIIIZZ) - (this.LIZLLL / f);
        } else {
            RectF rectF5 = this.LIZJ;
            float f2 = 2;
            rectF5.left = this.LJIIIIZZ + (this.LIZLLL / f2);
            rectF5.right = this.LJIIIZ.getWidth() - (this.LIZLLL / f2);
        }
        RectF rectF6 = this.LIZJ;
        float f3 = 2;
        rectF6.top = this.LIZLLL / f3;
        rectF6.bottom = this.LJIIIZ.getHeight() - (this.LIZLLL / f3);
    }

    public C741840Swd(C741830Swc c741830Swc) {
        this.LJIIIZ = c741830Swc;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c741830Swc.getResources(), R.color.__res_0x7f06007e));
        paint.setStyle(Paint.Style.FILL);
        this.LIZIZ = paint;
        this.LIZJ = new RectF();
        float fLIZ = c741830Swc.LIZ(1.0f);
        this.LIZLLL = fLIZ;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(872415231);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(fLIZ);
        this.LJ = paint2;
        this.LJFF = (int) c741830Swc.LIZ(12.0f);
        this.LJI = (int) c741830Swc.LIZ(24.0f);
        this.LJII = (int) c741830Swc.LIZ(20.0f);
        this.LJIIIIZZ = (int) c741830Swc.LIZ(14.0f);
    }
}
