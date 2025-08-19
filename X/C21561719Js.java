package X;

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Js, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21561719Js extends View.DragShadowBuilder {
    public final ColorDrawable LIZ;

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.LIZ.draw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21561719Js(View v) {
        super(v);
        Intrinsics.checkNotNullParameter(v, "v");
        this.LIZ = new ColorDrawable(-3355444);
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point size, Point touch) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(touch, "touch");
        int width = getView().getWidth() / 2;
        int height = getView().getHeight() / 2;
        this.LIZ.setBounds(0, 0, width, height);
        size.set(width, height);
        touch.set(width / 2, height / 2);
    }
}
