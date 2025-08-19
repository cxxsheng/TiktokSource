package X;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HhB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2368701HhB {
    public final InterfaceC2368711HhC LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public final RectF LJFF;
    public final float[] LJI;
    public final Path LJII;
    public final Paint LJIIIIZZ;
    public final PorterDuffXfermode LJIIIZ;

    public C2368701HhB(InterfaceC2368711HhC view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LJFF = new RectF();
        this.LJI = new float[8];
        this.LJII = new Path();
        this.LJIIIIZZ = new Paint(1);
        this.LJIIIZ = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
    }

    public final void LIZ(int i, int i2, int i3, int i4) {
        View view;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        float[] fArr = this.LJI;
        float f = i;
        fArr[0] = f;
        fArr[1] = f;
        float f2 = i3;
        fArr[2] = f2;
        fArr[3] = f2;
        float f3 = i4;
        fArr[4] = f3;
        fArr[5] = f3;
        float f4 = i2;
        fArr[6] = f4;
        fArr[7] = f4;
        if (i2 > 0 || i > 0 || i3 > 0 || i4 > 0) {
            Object obj = this.LIZ;
            if ((obj instanceof ViewGroup) && (view = (View) obj) != null) {
                view.setWillNotDraw(false);
            }
        }
        this.LIZ.LJFF();
    }
}
