package X;

import android.graphics.Paint;
import android.graphics.RectF;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1HGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359151HGk {
    public final RectF LIZ = new RectF();
    public final Paint LIZIZ;
    public final RectF LIZJ;
    public final float LIZLLL;
    public final Paint LJ;
    public final float LJFF;
    public final float LJI;
    public final int LJII;
    public final /* synthetic */ C2359141HGj LJIIIIZZ;

    public C2359151HGk(C2359141HGj c2359141HGj) {
        this.LJIIIIZZ = c2359141HGj;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c2359141HGj.getResources(), R.color.__res_0x7f06007e));
        paint.setStyle(Paint.Style.FILL);
        this.LIZIZ = paint;
        this.LIZJ = new RectF();
        float fLIZ = c2359141HGj.LIZ(1.0f);
        this.LIZLLL = fLIZ;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(872415231);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(fLIZ);
        this.LJ = paint2;
        this.LJFF = c2359141HGj.LIZ(12.0f);
        this.LJI = c2359141HGj.LIZ(13.0f);
        this.LJII = (int) c2359141HGj.LIZ(19.0f);
    }
}
