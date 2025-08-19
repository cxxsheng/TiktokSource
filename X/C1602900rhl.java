package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rhl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1602900rhl extends NinePatchDrawable implements InterfaceC1578010r3c {
    public final Rect a;
    public int b;
    public int c;

    @Override // X.InterfaceC1578010r3c
    public final Drawable getDrawable() {
        return this;
    }

    @Override // android.graphics.drawable.NinePatchDrawable, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // X.InterfaceC1578010r3c
    public final void LIZ() {
        this.c = -1;
        invalidateSelf();
    }

    @Override // X.InterfaceC1578010r3c
    public final void LIZIZ(int i) {
        this.c = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.NinePatchDrawable, android.graphics.drawable.Drawable, X.InterfaceC1578010r3c
    public final void setAlpha(int i) {
        getPaint().setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.NinePatchDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        this.a.set(getBounds());
        int i = this.c;
        if (i >= 0) {
            Rect rect = this.a;
            this.b = rect.right;
            rect.right = rect.left + i;
            setBounds(rect);
        }
        super.draw(canvas);
        canvas.restore();
        getBounds().right = this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1602900rhl(Bitmap bitmap, byte[] chunk, Rect padding) {
        super(C1621630sBy.LJIJI(), bitmap, chunk, padding, null);
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(chunk, "chunk");
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.a = new Rect();
        this.c = -1;
    }
}
