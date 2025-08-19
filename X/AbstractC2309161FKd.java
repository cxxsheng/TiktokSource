package X;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.poi.nearby.ui.PoiBarrageLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FKd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2309161FKd {
    public final ViewGroup LIZ;
    public int LIZIZ;
    public final List<View> LIZJ;
    public int LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public boolean LJI;
    public float LJII;
    public View.OnClickListener LJIIIIZZ;

    public abstract int LIZ();

    public abstract int LIZIZ();

    public abstract C1057503y6 LIZLLL(int i, View view, ViewGroup viewGroup);

    public final void LJ() {
        this.LJI = false;
        if (((AnimatorSet) this.LJ.getValue()).isStarted()) {
            ((AnimatorSet) this.LJ.getValue()).end();
        }
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            ((View) it.next()).clearAnimation();
        }
    }

    public AbstractC2309161FKd(PoiBarrageLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = parent;
        this.LIZIZ = -1;
        this.LIZJ = new ArrayList();
        this.LIZLLL = 4;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 252));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(782));
    }

    public final View LIZJ(int i) {
        int iIntValue;
        int i2;
        Integer numValueOf;
        Integer numValueOf2;
        int iLIZ = LIZ();
        View view = null;
        if (iLIZ > 0 && (numValueOf2 = Integer.valueOf((i + iLIZ) % iLIZ)) != null) {
            iIntValue = numValueOf2.intValue();
        } else {
            iIntValue = 0;
        }
        if ((!((ArrayList) this.LIZJ).isEmpty()) && (i2 = this.LIZLLL) > 0 && (numValueOf = Integer.valueOf((i + i2) % i2)) != null) {
            view = (View) CollectionsKt___CollectionsKt.getOrNull(this.LIZJ, numValueOf.intValue());
        }
        C1057503y6 c1057503y6LIZLLL = LIZLLL(iIntValue, view, this.LIZ);
        if (view == null) {
            ((ArrayList) this.LIZJ).add(c1057503y6LIZLLL);
        }
        return c1057503y6LIZLLL;
    }
}
