package X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.common.internal.Preconditions;
import com.facebook.drawee.drawable.ForwardingDrawable;

/* renamed from: X.0zEW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892290zEW extends ForwardingDrawable {
    public final Matrix a;
    public final int b;
    public final int c;
    public final Matrix d;
    public final RectF e;

    @Override // com.facebook.drawee.drawable.ForwardingDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        int i = this.c;
        if (i != 5 && i != 7 && this.b % 180 == 0) {
            return super.getIntrinsicHeight();
        }
        return super.getIntrinsicWidth();
    }

    @Override // com.facebook.drawee.drawable.ForwardingDrawable, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        int i = this.c;
        if (i != 5 && i != 7 && this.b % 180 == 0) {
            return super.getIntrinsicWidth();
        }
        return super.getIntrinsicHeight();
    }

    @Override // com.facebook.drawee.drawable.ForwardingDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        if (this.b <= 0 && ((i = this.c) == 0 || i == 1)) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.concat(this.a);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // com.facebook.drawee.drawable.ForwardingDrawable, com.facebook.drawee.drawable.TransformCallback
    public final void getTransform(Matrix matrix) {
        getParentTransform(matrix);
        if (!this.a.isIdentity()) {
            matrix.preConcat(this.a);
        }
    }

    @Override // com.facebook.drawee.drawable.ForwardingDrawable, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        int i;
        Drawable current = getCurrent();
        int i2 = this.b;
        if (i2 > 0 || ((i = this.c) != 0 && i != 1)) {
            int i3 = this.c;
            if (i3 != 2) {
                if (i3 != 7) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            this.a.setRotate(i2, rect.centerX(), rect.centerY());
                        } else {
                            this.a.setRotate(270.0f, rect.centerX(), rect.centerY());
                            this.a.postScale(1.0f, -1.0f);
                        }
                    } else {
                        this.a.setScale(1.0f, -1.0f);
                    }
                } else {
                    this.a.setRotate(270.0f, rect.centerX(), rect.centerY());
                    this.a.postScale(-1.0f, 1.0f);
                }
            } else {
                this.a.setScale(-1.0f, 1.0f);
            }
            this.d.reset();
            this.a.invert(this.d);
            this.e.set(rect);
            this.d.mapRect(this.e);
            RectF rectF = this.e;
            current.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            return;
        }
        current.setBounds(rect);
    }

    public C1892290zEW(Drawable drawable, int i, int i2) {
        boolean z;
        super(drawable);
        this.d = new Matrix();
        this.e = new RectF();
        if (i % 90 == 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        Preconditions.checkArgument(i2 >= 0 && i2 <= 8);
        this.a = new Matrix();
        this.b = i;
        this.c = i2;
    }
}
