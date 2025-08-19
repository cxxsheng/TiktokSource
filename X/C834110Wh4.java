package X;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wh4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834110Wh4 {
    public final InterfaceC834120Wh5 LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public final RectF LJFF;
    public final float[] LJI;
    public final Path LJII;
    public final Paint LJIIIIZZ;
    public final PorterDuffXfermode LJIIIZ;

    public C834110Wh4(InterfaceC834120Wh5 view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LJFF = new RectF();
        this.LJI = new float[8];
        this.LJII = new Path();
        this.LJIIIIZZ = new Paint(1);
        this.LJIIIZ = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
    }
}
