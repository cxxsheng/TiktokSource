package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* renamed from: X.1FVW, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FVW<DATA> {
    public int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final boolean LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final int LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final Function1<? super C2312661FXp, Unit> LJIIL;
    public final RecyclerView.RecycledViewPool LJIILIIL;
    public final Function1<? super InterfaceC546960LQl, Integer> LJIILJJIL;
    public final double LJIILL;
    public final float LJIILLIIL;
    public final float LJIIZILJ;
    public final RecyclerView.ItemAnimator LJIJ;
    public final InterfaceC212568180l LJIJI;
    public final InterfaceC2312021FVd LJIJJ;
    public boolean LJIJJLI;
    public final boolean LJIL;
    public final boolean LJJ;
    public final boolean LJJI;
    public final boolean LJJIFFI;
    public final Function1<? super ViewGroup, ? extends RecyclerView.ViewHolder> LJJII;
    public final Function1<? super RecyclerView.ViewHolder, Boolean> LJJIII;
    public final boolean LJJIIJ;
    public final boolean LJJIIJZLJL;
    public final boolean LJJIIZ;
    public final Function1<? super ViewGroup, ? extends RecyclerView.ViewHolder> LJJIIZI;
    public final Function1<? super RecyclerView.ViewHolder, Boolean> LJJIJ;
    public final Function2<? super Integer, ? super DATA, Integer> LJJIJIIJI;
    public final Function4<? super ViewGroup, ? super Integer, ? super Function3<? super DATA, ? super Integer, ? super MaterialSelectedState, Unit>, ? super Function3<? super DATA, ? super Integer, ? super MaterialSelectedState, Unit>, ? extends RecyclerView.ViewHolder> LJJIJIIJIL;
    public final Function4<? super RecyclerView.ViewHolder, ? super Integer, ? super DATA, ? super C1FVM, Boolean> LJJIJIL;
    public final Function1<? super C1FVV, Unit> LJJIJL;
    public final BaseMediaSelectListView.ExtraMaterialSourceConfigure LJJIJLIJ;

    public C1FVW() {
        this(null);
    }

    public C1FVW(Object obj) {
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        BaseMediaSelectListView.ExtraMaterialSourceConfigure extraMaterialSourceConfigure = new BaseMediaSelectListView.ExtraMaterialSourceConfigure();
        this.LIZ = 4;
        this.LIZIZ = 4;
        this.LIZJ = true;
        this.LIZLLL = true;
        this.LJ = false;
        this.LJFF = 20;
        this.LJI = false;
        this.LJII = 1.0f;
        this.LJIIIIZZ = 0.0f;
        this.LJIIIZ = 0;
        this.LJIIJ = false;
        this.LJIIJJI = false;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = 1.0d;
        this.LJIILLIIL = 1.5f;
        this.LJIIZILJ = 0.0f;
        this.LJIJ = defaultItemAnimator;
        this.LJIJI = null;
        this.LJIJJ = null;
        this.LJIJJLI = true;
        this.LJIL = true;
        this.LJJ = false;
        this.LJJI = true;
        this.LJJIFFI = true;
        this.LJJII = null;
        this.LJJIII = null;
        this.LJJIIJ = false;
        this.LJJIIJZLJL = true;
        this.LJJIIZ = true;
        this.LJJIIZI = null;
        this.LJJIJ = null;
        this.LJJIJIIJI = null;
        this.LJJIJIIJIL = null;
        this.LJJIJIL = null;
        this.LJJIJL = null;
        this.LJJIJLIJ = extraMaterialSourceConfigure;
    }
}
