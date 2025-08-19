package X;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;

/* renamed from: X.0yjH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1872920yjH {
    public final float[] LIZ = new float[8];
    public final Path LIZIZ = new Path();
    public final Path LIZJ = new Path();
    public float LIZLLL = C1868950ycs.LIZJ(Float.valueOf(0.0f));
    public final Paint LJ;
    public final PorterDuffXfermode LJFF;

    public C1872920yjH() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.LJ = paint;
        this.LJFF = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
    }

    public final boolean LIZ() {
        float[] fArr = this.LIZ;
        if (fArr[0] == 0.0f && fArr[2] == 0.0f && fArr[4] == 0.0f && fArr[6] == 0.0f) {
            return false;
        }
        return true;
    }
}
