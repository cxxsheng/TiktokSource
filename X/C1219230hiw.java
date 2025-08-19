package X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hiw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219230hiw extends LayerDrawable {
    public float a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1219230hiw(Drawable[] layers) {
        super(layers);
        Intrinsics.checkNotNullParameter(layers, "layers");
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.translate(0.0f, this.a);
        super.draw(canvas);
    }
}
