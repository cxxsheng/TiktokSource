package X;

import android.graphics.Paint;
import android.graphics.RectF;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewElementEditView;

/* renamed from: X.1Bp9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220761Bp9 {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final Paint LIZLLL;
    public final Paint LJ;
    public final RectF LJFF;
    public final RectF LJI;
    public final RectF LJII;
    public final RectF LJIIIIZZ;
    public float LJIIIZ;
    public final /* synthetic */ PreviewElementEditView LJIIJ;

    public C2220761Bp9(PreviewElementEditView previewElementEditView) {
        this.LJIIJ = previewElementEditView;
        float f = (float) 12.0d;
        this.LIZ = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.LIZIZ = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        float fApplyDimension = TypedValue.applyDimension(1, (float) 1.0d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.LIZJ = fApplyDimension;
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(fApplyDimension);
        this.LIZLLL = paint;
        Paint paint2 = new Paint();
        paint2.setColor(521541667);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(fApplyDimension);
        this.LJ = paint2;
        this.LJFF = new RectF();
        this.LJI = new RectF();
        this.LJII = new RectF();
        this.LJIIIIZZ = new RectF();
    }
}
