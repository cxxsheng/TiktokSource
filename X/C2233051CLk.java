package X;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.view.ViewCompat;

/* renamed from: X.1CLk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2233051CLk {
    public final View LIZ;
    public C1CIO LIZLLL;
    public C1CIO LJ;
    public C1CIO LJFF;
    public int LIZJ = -1;
    public final AppCompatDrawableManager LIZIZ = AppCompatDrawableManager.get();

    public final ColorStateList LIZIZ() {
        C1CIO c1cio = this.LJ;
        if (c1cio != null) {
            return c1cio.LIZ;
        }
        return null;
    }

    public final PorterDuff.Mode LIZJ() {
        C1CIO c1cio = this.LJ;
        if (c1cio != null) {
            return c1cio.LIZIZ;
        }
        return null;
    }

    public final void LJ() {
        this.LIZJ = -1;
        LJI(null);
        LIZ();
    }

    public final void LIZ() {
        Drawable background = this.LIZ.getBackground();
        if (background != null) {
            if (this.LIZLLL != null) {
                if (this.LJFF == null) {
                    this.LJFF = new C1CIO();
                }
                C1CIO c1cio = this.LJFF;
                c1cio.LIZ = null;
                c1cio.LIZLLL = false;
                c1cio.LIZIZ = null;
                c1cio.LIZJ = false;
                ColorStateList backgroundTintList = ViewCompat.getBackgroundTintList(this.LIZ);
                if (backgroundTintList != null) {
                    c1cio.LIZLLL = true;
                    c1cio.LIZ = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = ViewCompat.getBackgroundTintMode(this.LIZ);
                if (backgroundTintMode != null) {
                    c1cio.LIZJ = true;
                    c1cio.LIZIZ = backgroundTintMode;
                }
                if (c1cio.LIZLLL || c1cio.LIZJ) {
                    AppCompatDrawableManager.tintDrawable(background, c1cio, this.LIZ.getDrawableState());
                    return;
                }
            }
            C1CIO c1cio2 = this.LJ;
            if (c1cio2 != null) {
                AppCompatDrawableManager.tintDrawable(background, c1cio2, this.LIZ.getDrawableState());
                return;
            }
            C1CIO c1cio3 = this.LIZLLL;
            if (c1cio3 == null) {
                return;
            }
            AppCompatDrawableManager.tintDrawable(background, c1cio3, this.LIZ.getDrawableState());
        }
    }

    public C2233051CLk(View view) {
        this.LIZ = view;
    }

    public final void LJFF(int i) {
        ColorStateList tintList;
        this.LIZJ = i;
        AppCompatDrawableManager appCompatDrawableManager = this.LIZIZ;
        if (appCompatDrawableManager != null) {
            tintList = appCompatDrawableManager.getTintList(this.LIZ.getContext(), i);
        } else {
            tintList = null;
        }
        LJI(tintList);
        LIZ();
    }

    public final void LJI(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.LIZLLL == null) {
                this.LIZLLL = new C1CIO();
            }
            C1CIO c1cio = this.LIZLLL;
            c1cio.LIZ = colorStateList;
            c1cio.LIZLLL = true;
        } else {
            this.LIZLLL = null;
        }
        LIZ();
    }

    public final void LJII(ColorStateList colorStateList) {
        if (this.LJ == null) {
            this.LJ = new C1CIO();
        }
        C1CIO c1cio = this.LJ;
        c1cio.LIZ = colorStateList;
        c1cio.LIZLLL = true;
        LIZ();
    }

    public final void LJIIIIZZ(PorterDuff.Mode mode) {
        if (this.LJ == null) {
            this.LJ = new C1CIO();
        }
        C1CIO c1cio = this.LJ;
        c1cio.LIZIZ = mode;
        c1cio.LIZJ = true;
        LIZ();
    }

    public final void LIZLLL(AttributeSet attributeSet, int i) {
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(this.LIZ.getContext(), attributeSet, new int[]{R.attr.background, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400d0, com.ss.android.ugc.aweme.R.attr.__res_0x7f04017e}, i, 0);
        View view = this.LIZ;
        ViewCompat.saveAttributeDataForStyleable(view, view.getContext(), new int[]{R.attr.background, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400d0, com.ss.android.ugc.aweme.R.attr.__res_0x7f04017e}, attributeSet, tintTypedArrayObtainStyledAttributes.LIZIZ, i, 0);
        try {
            if (tintTypedArrayObtainStyledAttributes.hasValue(0)) {
                this.LIZJ = tintTypedArrayObtainStyledAttributes.getResourceId(0, -1);
                ColorStateList tintList = this.LIZIZ.getTintList(this.LIZ.getContext(), this.LIZJ);
                if (tintList != null) {
                    LJI(tintList);
                }
            }
            if (tintTypedArrayObtainStyledAttributes.hasValue(1)) {
                ViewCompat.setBackgroundTintList(this.LIZ, tintTypedArrayObtainStyledAttributes.getColorStateList(1));
            }
            if (tintTypedArrayObtainStyledAttributes.hasValue(2)) {
                ViewCompat.setBackgroundTintMode(this.LIZ, C0XNE.LIZJ(tintTypedArrayObtainStyledAttributes.getInt(2, -1), null));
            }
        } finally {
            tintTypedArrayObtainStyledAttributes.recycle();
        }
    }
}
