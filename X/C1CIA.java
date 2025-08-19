package X;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;

/* renamed from: X.1CIA, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CIA extends Drawable.ConstantState {
    public int LIZ;
    public C1CI8 LIZIZ;
    public ColorStateList LIZJ;
    public PorterDuff.Mode LIZLLL;
    public boolean LJ;
    public Bitmap LJFF;
    public ColorStateList LJI;
    public PorterDuff.Mode LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public Paint LJIIJJI;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.LIZ;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new VectorDrawableCompat(this);
    }

    public C1CIA() {
        this.LIZLLL = VectorDrawableCompat.j;
        this.LIZIZ = new C1CI8();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new VectorDrawableCompat(this);
    }

    public C1CIA(C1CIA c1cia) {
        this.LIZLLL = VectorDrawableCompat.j;
        if (c1cia != null) {
            this.LIZ = c1cia.LIZ;
            C1CI8 c1ci8 = new C1CI8(c1cia.LIZIZ);
            this.LIZIZ = c1ci8;
            if (c1cia.LIZIZ.LJ != null) {
                c1ci8.LJ = new Paint(c1cia.LIZIZ.LJ);
            }
            if (c1cia.LIZIZ.LIZLLL != null) {
                this.LIZIZ.LIZLLL = new Paint(c1cia.LIZIZ.LIZLLL);
            }
            this.LIZJ = c1cia.LIZJ;
            this.LIZLLL = c1cia.LIZLLL;
            this.LJ = c1cia.LJ;
        }
    }
}
