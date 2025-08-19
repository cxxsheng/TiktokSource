package X;

import Y.ASListenerS38S0100000_52;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.view.DitoNestedParentRecyclerView;
import com.bytedance.ies.ugc.aweme.dito.view.DitoNestedParentRecyclerViewV2;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ICl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2383601ICl {
    public final RecyclerView LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final boolean LJ;
    public final DitoViewModel LJFF;
    public final DitoStickLayout LJI;
    public final boolean LJII;
    public final C0IUN LJIIIIZZ;
    public final String LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public final Lazy LJIILJJIL;

    public final void LIZIZ() {
        int i;
        DitoNestedParentRecyclerView ditoNestedParentRecyclerView;
        DitoNestedParentRecyclerViewV2 ditoNestedParentRecyclerViewV2;
        if (this.LJ) {
            this.LIZ.addOnScrollListener(new ASListenerS38S0100000_52(this, 0));
            C1916670zrq.LIZ.d("DitoSmoothScrollHelper", "start listening for scroll State");
            i = LIZ().LIZIZ;
        } else {
            i = this.LIZJ;
        }
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("smoothScrollToPosition ");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(this.LIZJ);
        sb.append(", ");
        sb.append(i);
        c1916670zrq.d("DitoSmoothScrollHelper", StringBuilderCache.release(sb));
        RecyclerView recyclerView = this.LIZ;
        if ((recyclerView instanceof DitoNestedParentRecyclerViewV2) && (ditoNestedParentRecyclerViewV2 = (DitoNestedParentRecyclerViewV2) recyclerView) != null) {
            ditoNestedParentRecyclerViewV2.setDisableNestedResetToEdge(this.LJII);
        }
        RecyclerView recyclerView2 = this.LIZ;
        if ((recyclerView2 instanceof DitoNestedParentRecyclerView) && (ditoNestedParentRecyclerView = (DitoNestedParentRecyclerView) recyclerView2) != null) {
            ditoNestedParentRecyclerView.LJJIIZ();
        }
        RecyclerView recyclerView3 = this.LIZ;
        C2383581ICj c2383581ICj = new C2383581ICj(this, i, recyclerView3.getContext());
        c2383581ICj.setTargetPosition(this.LIZIZ);
        RecyclerView.LayoutManager layoutManager = recyclerView3.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.startSmoothScroll(c2383581ICj);
        }
    }

    public final C960500azd LIZ() {
        int iMax;
        int top;
        int lastStickViewVisibleHeight;
        DitoStickLayout ditoStickLayout = this.LJI;
        if (ditoStickLayout != null && ditoStickLayout.getChildCount() != 0) {
            int realBottom = this.LJI.getRealBottom();
            DitoFragment ditoFragment = this.LJFF.a;
            if (ditoFragment.h && ditoFragment.WV().getChildCount() > 0) {
                top = ditoFragment.WV().getBottom();
            } else {
                top = this.LIZ.getTop();
            }
            if (realBottom > top) {
                lastStickViewVisibleHeight = realBottom - top;
            } else {
                lastStickViewVisibleHeight = 0;
            }
            DitoStickLayout ditoStickLayout2 = this.LJI;
            C1911470zjS c1911470zjS = ditoStickLayout2.a.get(ditoStickLayout2.LIZLLL());
            if (c1911470zjS != null && c1911470zjS.LIZJ == 1) {
                lastStickViewVisibleHeight -= this.LJI.getLastStickViewVisibleHeight();
            }
            iMax = Math.max(lastStickViewVisibleHeight, 1);
        } else {
            iMax = 1;
        }
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stickContainerVisibleHeight, new = ");
        sb.append(iMax);
        sb.append(", last = ");
        sb.append(this.LJIIJJI);
        c1916670zrq.d("DitoSmoothScrollHelper", StringBuilderCache.release(sb));
        if (iMax != this.LJIIJJI) {
            this.LJIIJJI = iMax;
            return new C960500azd(true, (this.LIZJ + iMax) - this.LJIIJ);
        }
        return new C960500azd(false, this.LIZJ - this.LJIIJ);
    }

    public C2383601ICl(RecyclerView ditoList, int i, int i2, float f, boolean z, DitoViewModel ditoViewModel, DitoStickLayout ditoStickLayout, boolean z2, C0IUM c0ium, String str) {
        Intrinsics.checkNotNullParameter(ditoList, "ditoList");
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        this.LIZ = ditoList;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = f;
        this.LJ = z;
        this.LJFF = ditoViewModel;
        this.LJI = ditoStickLayout;
        this.LJII = z2;
        this.LJIIIIZZ = c0ium;
        this.LJIIIZ = str;
        this.LJIIJJI = 1;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 34));
    }
}
