package X;

import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FV0, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FV0 {
    public final RecyclerView.ItemAnimator LIZ;
    public boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final Function1<? super ViewGroup, ? extends RecyclerView.ViewHolder> LJ;
    public final Function1<? super RecyclerView.ViewHolder, Boolean> LJFF;
    public final boolean LJI;
    public final Function1<? super ViewGroup, ? extends RecyclerView.ViewHolder> LJII;
    public final Function1<? super RecyclerView.ViewHolder, Boolean> LJIIIIZZ;
    public boolean LJIIIZ;
    public final Function2<? super RecyclerView.ViewHolder, ? super Long, ? extends ViewPropertyAnimator> LJIIJ;
    public final Function2<? super RecyclerView.ViewHolder, ? super Long, ? extends ViewPropertyAnimator> LJIIJJI;
    public final Function1<Boolean, Unit> LJIIL;
    public final Function1<Boolean, Unit> LJIILIIL;

    public C1FV0() {
        throw null;
    }

    public C1FV0(Function1 showHideHeader, Function1 showHideFooter) {
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setAddDuration(250L);
        defaultItemAnimator.setMoveDuration(250L);
        defaultItemAnimator.setRemoveDuration(250L);
        defaultItemAnimator.setChangeDuration(250L);
        Intrinsics.checkNotNullParameter(showHideHeader, "showHideHeader");
        Intrinsics.checkNotNullParameter(showHideFooter, "showHideFooter");
        this.LIZ = defaultItemAnimator;
        this.LIZIZ = true;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = false;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = false;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = showHideHeader;
        this.LJIILIIL = showHideFooter;
    }
}
