package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zm5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1913100zm5 {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public final List<Integer> LJFF = new ArrayList();

    public final void LIZ(Canvas canvas, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        int i = this.LIZ;
        int i2 = this.LIZIZ;
        float f = i + this.LIZJ;
        float f2 = i2 + this.LIZLLL;
        int i3 = this.LJ;
        canvas.drawRoundRect(i, i2, f, f2, i3, i3, paint);
    }
}
