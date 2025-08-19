package X;

import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04GB, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04GB {
    public final ViewGroup LIZ;
    public final RectF LIZIZ;
    public final Path LIZJ;
    public final PaintFlagsDrawFilter LIZLLL;
    public final float[] LJ;

    public final void LIZ(Canvas canvas) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (canvas != null && this.LIZ.getChildCount() > 0 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LIZ, 0)) != null) {
            this.LIZJ.reset();
            this.LIZIZ.top = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop();
            this.LIZIZ.bottom = this.LIZ.getHeight();
            RectF rectF = this.LIZIZ;
            rectF.left = 0.0f;
            rectF.right = this.LIZ.getWidth();
            this.LIZJ.addRoundRect(this.LIZIZ, this.LJ, Path.Direction.CW);
            canvas.setDrawFilter(this.LIZLLL);
            canvas.clipPath(this.LIZJ);
        }
    }

    public C04GB(float f, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.LIZ = viewGroup;
        this.LIZIZ = new RectF();
        this.LIZJ = new Path();
        this.LIZLLL = new PaintFlagsDrawFilter(0, 3);
        this.LJ = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
        viewGroup.setWillNotDraw(false);
    }
}
