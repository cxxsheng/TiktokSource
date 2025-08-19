package X;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wpy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C839630Wpy extends Drawable {
    public float LIZ;
    public final Paint LIZIZ;
    public final RectF LIZJ;
    public final Rect LIZLLL;
    public ColorStateList LJ;
    public PorterDuffColorFilter LJFF;
    public ColorStateList LJI;
    public PorterDuff.Mode LJII = PorterDuff.Mode.SRC_IN;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    static {
        Math.cos(Math.toRadians(45.0d));
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.LJI;
        if (colorStateList == null) {
            return false;
        }
        if (!colorStateList.isStateful()) {
            ColorStateList colorStateList2 = this.LJ;
            if (colorStateList2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBackground");
                colorStateList2 = null;
            }
            if (!colorStateList2.isStateful() && !super.isStateful()) {
                return false;
            }
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.LIZIZ.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.LIZIZ.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Intrinsics.checkNotNullParameter(outline, "outline");
        outline.setRoundRect(this.LIZLLL, this.LIZ);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        LIZIZ(bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.LJI = colorStateList;
        this.LJFF = LIZ(colorStateList, this.LJII);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.LJII = mode;
        this.LJFF = LIZ(this.LJI, mode);
        invalidateSelf();
    }

    public final void LIZIZ(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.LIZJ.set(rect.left, rect.top, rect.right, rect.bottom);
        this.LIZLLL.set(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Paint paint = this.LIZIZ;
        if (this.LJFF != null && paint.getColorFilter() == null) {
            paint.setColorFilter(this.LJFF);
            z = true;
        } else {
            z = false;
        }
        RectF rectF = this.LIZJ;
        float f = this.LIZ;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    public C839630Wpy(float f) {
        this.LIZ = f;
        Paint paint = new Paint(5);
        this.LIZIZ = paint;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(0);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        this.LJ = colorStateListValueOf;
        ColorStateList colorStateList = null;
        int[] state = getState();
        ColorStateList colorStateList2 = this.LJ;
        if (colorStateList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBackground");
        } else {
            colorStateList = colorStateList2;
        }
        paint.setColor(colorStateListValueOf.getColorForState(state, colorStateList.getDefaultColor()));
        this.LIZJ = new RectF();
        this.LIZLLL = new Rect();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] stateSet) {
        boolean z;
        PorterDuff.Mode mode;
        Intrinsics.checkNotNullParameter(stateSet, "stateSet");
        ColorStateList colorStateList = this.LJ;
        ColorStateList colorStateList2 = null;
        if (colorStateList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBackground");
            colorStateList = null;
        }
        ColorStateList colorStateList3 = this.LJ;
        if (colorStateList3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBackground");
        } else {
            colorStateList2 = colorStateList3;
        }
        int colorForState = colorStateList.getColorForState(stateSet, colorStateList2.getDefaultColor());
        if (colorForState != this.LIZIZ.getColor()) {
            z = true;
            this.LIZIZ.setColor(colorForState);
        } else {
            z = false;
        }
        ColorStateList colorStateList4 = this.LJI;
        if (colorStateList4 != null && (mode = this.LJII) != null) {
            this.LJFF = LIZ(colorStateList4, mode);
            return true;
        }
        return z;
    }

    public final PorterDuffColorFilter LIZ(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList != null && mode != null) {
            return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        }
        return null;
    }
}
