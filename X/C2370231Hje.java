package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat;
import androidx.collection.RenamedLongSparseArray;
import androidx.collection.RenamedSparseArrayCompat;

/* renamed from: X.1Hje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2370231Hje extends C2370291Hjk {
    public static final /* synthetic */ int LJJIJLIJ = 0;
    public RenamedLongSparseArray<Long> LJJIJIL;
    public RenamedSparseArrayCompat<Integer> LJJIJL;

    @Override // X.C2370291Hjk, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new AnimatedStateListDrawableCompat(this, null);
    }

    @Override // X.C2370291Hjk, X.AbstractC2370281Hjj
    public final void LJ() {
        this.LJJIJIL = this.LJJIJIL.m59clone();
        this.LJJIJL = this.LJJIJL.m60clone();
    }

    @Override // X.C2370291Hjk, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new AnimatedStateListDrawableCompat(this, resources);
    }

    public C2370231Hje(C2370231Hje c2370231Hje, AnimatedStateListDrawableCompat animatedStateListDrawableCompat, Resources resources) {
        super(c2370231Hje, animatedStateListDrawableCompat, resources);
        if (c2370231Hje != null) {
            this.LJJIJIL = c2370231Hje.LJJIJIL;
            this.LJJIJL = c2370231Hje.LJJIJL;
        } else {
            this.LJJIJIL = new RenamedLongSparseArray<>();
            this.LJJIJL = new RenamedSparseArrayCompat<>();
        }
    }

    public final int LJI(int i, int i2, Drawable drawable, boolean z) {
        long j;
        int iLIZ = LIZ(drawable);
        long j2 = i;
        long j3 = i2;
        long j4 = (j2 << 32) | j3;
        if (z) {
            j = 8589934592L;
        } else {
            j = 0;
        }
        long j5 = iLIZ;
        this.LJJIJIL.append(j4, Long.valueOf(j5 | j));
        if (z) {
            this.LJJIJIL.append(j2 | (j3 << 32), Long.valueOf(4294967296L | j5 | j));
        }
        return iLIZ;
    }
}
