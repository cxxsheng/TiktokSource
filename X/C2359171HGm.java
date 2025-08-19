package X;

import android.graphics.Paint;

/* renamed from: X.1HGm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359171HGm {
    public final float LIZ;
    public final Paint LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final Paint LJ;
    public final /* synthetic */ C2359141HGj LJFF;

    public final float LIZ() {
        C2359141HGj c2359141HGj = this.LJFF;
        if (c2359141HGj.h) {
            return c2359141HGj.getMeasuredWidth() - this.LJFF.LIZ(8.0f);
        }
        return c2359141HGj.LIZ(8.0f);
    }

    public C2359171HGm(C2359141HGj c2359141HGj) {
        this.LJFF = c2359141HGj;
        this.LIZ = c2359141HGj.LIZ(6.0f);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        this.LIZIZ = paint;
        this.LIZJ = 1.0f;
        this.LIZLLL = c2359141HGj.LIZ(10.0f);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(1459617792);
        paint2.setStyle(Paint.Style.FILL);
        this.LJ = paint2;
    }
}
