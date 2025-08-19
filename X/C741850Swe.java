package X;

import android.graphics.Paint;

/* renamed from: X.0Swe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741850Swe {
    public final float LIZ;
    public final Paint LIZIZ;
    public final float LIZJ;
    public final Paint LIZLLL;
    public final /* synthetic */ C741830Swc LJ;

    public final float LIZ() {
        if (this.LJ.getCurOrientation() != 0) {
            int measuredWidth = this.LJ.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = this.LJ.LIZIZ().getSecond().intValue();
            }
            return measuredWidth - this.LJ.LIZ(5.0f);
        }
        return this.LJ.LIZ(5.0f);
    }

    public C741850Swe(C741830Swc c741830Swc) {
        this.LJ = c741830Swc;
        this.LIZ = c741830Swc.LIZ(6.0f);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        this.LIZIZ = paint;
        this.LIZJ = c741830Swc.LIZ(10.0f);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(1459617792);
        paint2.setStyle(Paint.Style.FILL);
        this.LIZLLL = paint2;
    }
}
