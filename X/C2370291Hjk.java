package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.StateSet;

/* renamed from: X.1Hjk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2370291Hjk extends AbstractC2370281Hjj {
    public int[][] LJJIJIIJIL;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return new C2370271Hji(this, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2370281Hjj
    public void LJ() throws CloneNotSupportedException {
        Object objClone;
        int[][] iArr = this.LJJIJIIJIL;
        int[][] iArr2 = new int[iArr.length][];
        for (int length = iArr.length - 1; length >= 0; length--) {
            int[] iArr3 = this.LJJIJIIJIL[length];
            if (iArr3 != null) {
                objClone = iArr3.clone();
            } else {
                objClone = null;
            }
            iArr2[length] = objClone;
        }
        this.LJJIJIIJIL = iArr2;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return new C2370271Hji(this, resources);
    }

    public final int LJFF(int[] iArr) {
        int[][] iArr2 = this.LJJIJIIJIL;
        int i = this.LJII;
        for (int i2 = 0; i2 < i; i2++) {
            if (StateSet.stateSetMatches(iArr2[i2], iArr)) {
                return i2;
            }
        }
        return -1;
    }

    public C2370291Hjk(C2370291Hjk c2370291Hjk, C2370271Hji c2370271Hji, Resources resources) {
        super(c2370291Hjk, c2370271Hji, resources);
        if (c2370291Hjk != null) {
            this.LJJIJIIJIL = c2370291Hjk.LJJIJIIJIL;
        } else {
            this.LJJIJIIJIL = new int[this.LJI.length][];
        }
    }
}
