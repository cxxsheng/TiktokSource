package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Eax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2288401Eax {
    public Canvas LIZ;
    public final Paint LIZIZ;
    public final Paint LIZJ;
    public final C2291341Efh LIZLLL;

    public final Canvas LIZ() {
        Canvas canvas = this.LIZ;
        if (canvas == null) {
            Intrinsics.throwUninitializedPropertyAccessException("canvas");
        }
        return canvas;
    }

    public C2288401Eax() {
        Paint paint = new Paint();
        this.LIZIZ = paint;
        Paint paint2 = new Paint();
        this.LIZJ = paint2;
        this.LIZLLL = new C2291341Efh();
        paint.setStrokeWidth(1.0f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(-1);
    }
}
