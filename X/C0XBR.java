package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XBR, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XBR implements C0XBS {
    public final String LIZ;
    public final float LIZIZ;
    public final float LIZJ;

    @Override // X.C0XBS
    public final void LIZ(Canvas canvas, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        String str = this.LIZ;
        canvas.drawText(str, 0, str.length(), 0.0f + this.LIZIZ, 0.0f + this.LIZJ, paint);
    }

    public C0XBR(String content, float f, float f2) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = content;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
