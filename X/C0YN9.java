package X;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YN9, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YN9 {
    public final View LIZ;
    public final float LIZIZ;
    public float LIZJ;
    public int LIZLLL;
    public final Paint LJ;
    public final RectF LJFF;
    public final int LJI;

    public C0YN9(View containerView) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LIZ = containerView;
        this.LIZIZ = C938603ev.LIZ(60);
        Paint paint = new Paint();
        this.LJ = paint;
        this.LJFF = new RectF();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(containerView.getContext(), R.color.__res_0x7f060156);
        this.LJI = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        this.LIZLLL = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        paint.setAntiAlias(true);
        paint.setDither(true);
    }
}
