package X;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;

/* renamed from: X.0Wpt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C839580Wpt extends C846020X0r {
    public final SeekBar LIZLLL;
    public Drawable LJ;
    public ColorStateList LJFF;
    public PorterDuff.Mode LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    public final void LIZJ() {
        Drawable drawable = this.LJ;
        if (drawable != null) {
            if (this.LJII || this.LJIIIIZZ) {
                Drawable drawableMutate = drawable.mutate();
                DrawableCompat.wrap(drawableMutate);
                this.LJ = drawableMutate;
                if (this.LJII) {
                    DrawableCompat.setTintList(drawableMutate, this.LJFF);
                }
                if (this.LJIIIIZZ) {
                    DrawableCompat.setTintMode(this.LJ, this.LJI);
                }
                if (this.LJ.isStateful()) {
                    this.LJ.setState(this.LIZLLL.getDrawableState());
                }
            }
        }
    }

    public C839580Wpt(SeekBar seekBar) {
        super(seekBar);
        this.LIZLLL = seekBar;
    }

    public final void LIZLLL(Canvas canvas) {
        int i;
        if (this.LJ != null) {
            int max = this.LIZLLL.getMax();
            int i2 = 1;
            if (max > 1) {
                int intrinsicWidth = this.LJ.getIntrinsicWidth();
                int intrinsicHeight = this.LJ.getIntrinsicHeight();
                if (intrinsicWidth >= 0) {
                    i = intrinsicWidth / 2;
                } else {
                    i = 1;
                }
                if (intrinsicHeight >= 0) {
                    i2 = intrinsicHeight / 2;
                }
                this.LJ.setBounds(-i, -i2, i, i2);
                float width = ((this.LIZLLL.getWidth() - this.LIZLLL.getPaddingLeft()) - this.LIZLLL.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.LIZLLL.getPaddingLeft(), this.LIZLLL.getHeight() / 2);
                int i3 = 0;
                do {
                    this.LJ.draw(canvas);
                    canvas.translate(width, 0.0f);
                    i3++;
                } while (i3 <= max);
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // X.C846020X0r
    public final void LIZ(AttributeSet attributeSet, int i) {
        super.LIZ(attributeSet, i);
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(this.LIZLLL.getContext(), attributeSet, new int[]{R.attr.thumb, com.ss.android.ugc.aweme.R.attr.__res_0x7f040dc5, com.ss.android.ugc.aweme.R.attr.__res_0x7f040dc6, com.ss.android.ugc.aweme.R.attr.__res_0x7f040dc7}, i, 0);
        SeekBar seekBar = this.LIZLLL;
        ViewCompat.saveAttributeDataForStyleable(seekBar, seekBar.getContext(), new int[]{R.attr.thumb, com.ss.android.ugc.aweme.R.attr.__res_0x7f040dc5, com.ss.android.ugc.aweme.R.attr.__res_0x7f040dc6, com.ss.android.ugc.aweme.R.attr.__res_0x7f040dc7}, attributeSet, tintTypedArrayObtainStyledAttributes.LIZIZ, i, 0);
        Drawable drawableLIZIZ = tintTypedArrayObtainStyledAttributes.LIZIZ(0);
        if (drawableLIZIZ != null) {
            this.LIZLLL.setThumb(drawableLIZIZ);
        }
        Drawable drawable = tintTypedArrayObtainStyledAttributes.getDrawable(1);
        Drawable drawable2 = this.LJ;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.LJ = drawable;
        if (drawable != null) {
            drawable.setCallback(this.LIZLLL);
            DrawableCompat.setLayoutDirection(drawable, ViewCompat.getLayoutDirection(this.LIZLLL));
            if (drawable.isStateful()) {
                drawable.setState(this.LIZLLL.getDrawableState());
            }
            LIZJ();
        }
        this.LIZLLL.invalidate();
        if (tintTypedArrayObtainStyledAttributes.hasValue(3)) {
            this.LJI = C0XNE.LIZJ(tintTypedArrayObtainStyledAttributes.getInt(3, -1), this.LJI);
            this.LJIIIIZZ = true;
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(2)) {
            this.LJFF = tintTypedArrayObtainStyledAttributes.getColorStateList(2);
            this.LJII = true;
        }
        tintTypedArrayObtainStyledAttributes.recycle();
        LIZJ();
    }
}
