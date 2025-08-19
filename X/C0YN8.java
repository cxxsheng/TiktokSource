package X;

import android.graphics.Paint;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0YN8, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YN8 {
    public final View LIZ;
    public final View LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public int LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public final Paint LJIILIIL;
    public float LJIILJJIL;
    public float LJIILL;
    public float LJIILLIIL;
    public float LJIIZILJ;
    public float LJIJ;
    public final RectF LJIJI;
    public final RectF LJIJJ;
    public final RectF LJIJJLI;
    public final RectF LJIL;
    public final RectF LJJ;
    public final RectF LJJI;

    public C0YN8(View containerView, C04EH c04eh) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LIZ = containerView;
        this.LIZIZ = c04eh;
        float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LIZJ = fRoundToInt;
        float fLIZ = C938603ev.LIZ(2);
        this.LIZLLL = fLIZ;
        this.LJFF = true;
        this.LJI = true;
        Paint paint = new Paint();
        this.LJIILIIL = paint;
        this.LJIILJJIL = fLIZ;
        this.LJIILL = fLIZ;
        this.LJIILLIIL = fLIZ;
        this.LJIIZILJ = -1.0f;
        this.LJIJ = -1.0f;
        this.LJIJI = new RectF();
        this.LJIJJ = new RectF();
        this.LJIJJLI = new RectF();
        this.LJIL = new RectF();
        this.LJJ = new RectF();
        this.LJJI = new RectF();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(containerView.getContext(), R.color.__res_0x7f060156);
        this.LJII = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        this.LJIIIIZZ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        this.LJIIJJI = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        this.LJIIL = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStrokeWidth(fRoundToInt);
    }
}
