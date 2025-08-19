package X;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import androidx.core.graphics.drawable.DrawableCompat;

/* renamed from: X.1Hjj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2370281Hjj extends Drawable.ConstantState {
    public final C2370261Hjh LIZ;
    public Resources LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public SparseArray<Drawable.ConstantState> LJFF;
    public Drawable[] LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public Rect LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public boolean LJIIZILJ;
    public int LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public int LJJI;
    public int LJJIFFI;
    public int LJJII;
    public boolean LJJIII;
    public ColorFilter LJJIIJ;
    public boolean LJJIIJZLJL;
    public ColorStateList LJJIIZ;
    public PorterDuff.Mode LJJIIZI;
    public boolean LJJIJ;
    public boolean LJJIJIIJI;

    public abstract void LJ();

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.LIZLLL | this.LJ;
    }

    public final void LIZJ() {
        SparseArray<Drawable.ConstantState> sparseArray = this.LJFF;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = this.LJFF.keyAt(i);
                Drawable.ConstantState constantStateValueAt = this.LJFF.valueAt(i);
                Drawable[] drawableArr = this.LJI;
                Drawable drawableNewDrawable = constantStateValueAt.newDrawable(this.LIZIZ);
                DrawableCompat.setLayoutDirection(drawableNewDrawable, this.LJJI);
                Drawable drawableMutate = drawableNewDrawable.mutate();
                drawableMutate.setCallback(this.LIZ);
                drawableArr[iKeyAt] = drawableMutate;
            }
            this.LJFF = null;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        int i = this.LJII;
        Drawable[] drawableArr = this.LJI;
        for (int i2 = 0; i2 < i; i2++) {
            Drawable drawable = drawableArr[i2];
            if (drawable != null) {
                if (DrawableCompat.canApplyTheme(drawable)) {
                    return true;
                }
            } else {
                Drawable.ConstantState constantState = this.LJFF.get(i2);
                if (constantState != null && constantState.canApplyTheme()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void LIZIZ() {
        this.LJIIL = true;
        LIZJ();
        int i = this.LJII;
        Drawable[] drawableArr = this.LJI;
        this.LJIILJJIL = -1;
        this.LJIILIIL = -1;
        this.LJIILLIIL = 0;
        this.LJIILL = 0;
        for (int i2 = 0; i2 < i; i2++) {
            Drawable drawable = drawableArr[i2];
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (intrinsicWidth > this.LJIILIIL) {
                this.LJIILIIL = intrinsicWidth;
            }
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicHeight > this.LJIILJJIL) {
                this.LJIILJJIL = intrinsicHeight;
            }
            int minimumWidth = drawable.getMinimumWidth();
            if (minimumWidth > this.LJIILL) {
                this.LJIILL = minimumWidth;
            }
            int minimumHeight = drawable.getMinimumHeight();
            if (minimumHeight > this.LJIILLIIL) {
                this.LJIILLIIL = minimumHeight;
            }
        }
    }

    public final int LIZ(Drawable drawable) {
        int i = this.LJII;
        if (i >= this.LJI.length) {
            int i2 = i + 10;
            C2370291Hjk c2370291Hjk = (C2370291Hjk) this;
            Drawable[] drawableArr = new Drawable[i2];
            Drawable[] drawableArr2 = c2370291Hjk.LJI;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i);
            }
            c2370291Hjk.LJI = drawableArr;
            int[][] iArr = new int[i2][];
            System.arraycopy(c2370291Hjk.LJJIJIIJIL, 0, iArr, 0, i);
            c2370291Hjk.LJJIJIIJIL = iArr;
        }
        drawable.mutate();
        drawable.setVisible(false, true);
        drawable.setCallback(this.LIZ);
        this.LJI[i] = drawable;
        this.LJII++;
        this.LJ = drawable.getChangingConfigurations() | this.LJ;
        this.LJIIZILJ = false;
        this.LJIJI = false;
        this.LJIIJ = null;
        this.LJIIIZ = false;
        this.LJIIL = false;
        this.LJIJJLI = false;
        return i;
    }

    public final Drawable LIZLLL(int i) {
        int iIndexOfKey;
        Drawable drawable = this.LJI[i];
        if (drawable != null) {
            return drawable;
        }
        SparseArray<Drawable.ConstantState> sparseArray = this.LJFF;
        if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i)) < 0) {
            return null;
        }
        Drawable drawableNewDrawable = this.LJFF.valueAt(iIndexOfKey).newDrawable(this.LIZIZ);
        DrawableCompat.setLayoutDirection(drawableNewDrawable, this.LJJI);
        Drawable drawableMutate = drawableNewDrawable.mutate();
        drawableMutate.setCallback(this.LIZ);
        this.LJI[i] = drawableMutate;
        this.LJFF.removeAt(iIndexOfKey);
        if (this.LJFF.size() == 0) {
            this.LJFF = null;
        }
        return drawableMutate;
    }

    public AbstractC2370281Hjj(AbstractC2370281Hjj abstractC2370281Hjj, C2370261Hjh c2370261Hjh, Resources resources) {
        Resources resources2;
        int i;
        this.LJJ = true;
        this.LIZ = c2370261Hjh;
        if (resources != null) {
            resources2 = resources;
        } else if (abstractC2370281Hjj != null) {
            resources2 = abstractC2370281Hjj.LIZIZ;
        } else {
            resources2 = null;
        }
        this.LIZIZ = resources2;
        if (abstractC2370281Hjj != null) {
            i = abstractC2370281Hjj.LIZJ;
        } else {
            i = 0;
        }
        int iResolveDensity = C2370261Hjh.resolveDensity(resources, i);
        this.LIZJ = iResolveDensity;
        if (abstractC2370281Hjj != null) {
            this.LIZLLL = abstractC2370281Hjj.LIZLLL;
            this.LJ = abstractC2370281Hjj.LJ;
            this.LJIJJLI = true;
            this.LJIL = true;
            this.LJIIIIZZ = abstractC2370281Hjj.LJIIIIZZ;
            this.LJIIJJI = abstractC2370281Hjj.LJIIJJI;
            this.LJJ = abstractC2370281Hjj.LJJ;
            this.LJJI = abstractC2370281Hjj.LJJI;
            this.LJJIFFI = abstractC2370281Hjj.LJJIFFI;
            this.LJJII = abstractC2370281Hjj.LJJII;
            this.LJJIII = abstractC2370281Hjj.LJJIII;
            this.LJJIIJ = abstractC2370281Hjj.LJJIIJ;
            this.LJJIIJZLJL = abstractC2370281Hjj.LJJIIJZLJL;
            this.LJJIIZ = abstractC2370281Hjj.LJJIIZ;
            this.LJJIIZI = abstractC2370281Hjj.LJJIIZI;
            this.LJJIJ = abstractC2370281Hjj.LJJIJ;
            this.LJJIJIIJI = abstractC2370281Hjj.LJJIJIIJI;
            if (abstractC2370281Hjj.LIZJ == iResolveDensity) {
                if (abstractC2370281Hjj.LJIIIZ) {
                    this.LJIIJ = abstractC2370281Hjj.LJIIJ != null ? new Rect(abstractC2370281Hjj.LJIIJ) : null;
                    this.LJIIIZ = true;
                }
                if (abstractC2370281Hjj.LJIIL) {
                    this.LJIILIIL = abstractC2370281Hjj.LJIILIIL;
                    this.LJIILJJIL = abstractC2370281Hjj.LJIILJJIL;
                    this.LJIILL = abstractC2370281Hjj.LJIILL;
                    this.LJIILLIIL = abstractC2370281Hjj.LJIILLIIL;
                    this.LJIIL = true;
                }
            }
            if (abstractC2370281Hjj.LJIIZILJ) {
                this.LJIJ = abstractC2370281Hjj.LJIJ;
                this.LJIIZILJ = true;
            }
            if (abstractC2370281Hjj.LJIJI) {
                this.LJIJJ = abstractC2370281Hjj.LJIJJ;
                this.LJIJI = true;
            }
            Drawable[] drawableArr = abstractC2370281Hjj.LJI;
            this.LJI = new Drawable[drawableArr.length];
            this.LJII = abstractC2370281Hjj.LJII;
            SparseArray<Drawable.ConstantState> sparseArray = abstractC2370281Hjj.LJFF;
            if (sparseArray != null) {
                this.LJFF = sparseArray.clone();
            } else {
                this.LJFF = new SparseArray<>(this.LJII);
            }
            int i2 = this.LJII;
            for (int i3 = 0; i3 < i2; i3++) {
                Drawable drawable = drawableArr[i3];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.LJFF.put(i3, constantState);
                    } else {
                        this.LJI[i3] = drawableArr[i3];
                    }
                }
            }
            return;
        }
        this.LJI = new Drawable[10];
        this.LJII = 0;
    }
}
