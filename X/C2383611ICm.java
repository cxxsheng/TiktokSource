package X;

import Y.ASListenerS38S0100000_52;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.dito.baseview.DitoStickLayout;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.view.SaaSDitoNestedParentRecyclerViewV2;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ICm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2383611ICm {
    public final RecyclerView LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final boolean LJ;
    public final DitoViewModel LJFF;
    public final DitoStickLayout LJI;
    public final boolean LJII;
    public final C0IUP LJIIIIZZ;
    public final String LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public final Lazy LJIILJJIL;

    public final void LIZIZ() {
        int i;
        SaaSDitoNestedParentRecyclerViewV2 saaSDitoNestedParentRecyclerViewV2;
        if (this.LJ) {
            this.LIZ.addOnScrollListener(new ASListenerS38S0100000_52(this, 1));
            C1916390zrO.LIZ.d("DitoSmoothScrollHelper", "start listening for scroll State");
            i = LIZ().LIZIZ;
        } else {
            i = this.LIZJ;
        }
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("smoothScrollToPosition ");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(this.LIZJ);
        sb.append(", ");
        sb.append(i);
        c1916390zrO.d("DitoSmoothScrollHelper", StringBuilderCache.release(sb));
        RecyclerView recyclerView = this.LIZ;
        if ((recyclerView instanceof SaaSDitoNestedParentRecyclerViewV2) && (saaSDitoNestedParentRecyclerViewV2 = (SaaSDitoNestedParentRecyclerViewV2) recyclerView) != null) {
            saaSDitoNestedParentRecyclerViewV2.setDisableNestedResetToEdge(this.LJII);
        }
        RecyclerView recyclerView2 = this.LIZ;
        C2383591ICk c2383591ICk = new C2383591ICk(this, i, recyclerView2.getContext());
        c2383591ICk.setTargetPosition(this.LIZIZ);
        RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.startSmoothScroll(c2383591ICk);
        }
    }

    public final C960510aze LIZ() {
        int iMax;
        int top;
        int lastStickViewVisibleHeight;
        DitoStickLayout ditoStickLayout = this.LJI;
        if (ditoStickLayout != null && ditoStickLayout.getChildCount() != 0) {
            int realBottom = this.LJI.getRealBottom();
            DitoFragment ditoFragment = this.LJFF.a;
            if (ditoFragment.h && ditoFragment.YV().getChildCount() > 0) {
                top = ditoFragment.YV().getBottom();
            } else {
                top = this.LIZ.getTop();
            }
            if (realBottom > top) {
                lastStickViewVisibleHeight = realBottom - top;
            } else {
                lastStickViewVisibleHeight = 0;
            }
            DitoStickLayout ditoStickLayout2 = this.LJI;
            C1911370zjI c1911370zjI = ditoStickLayout2.a.get(ditoStickLayout2.LIZLLL());
            if (c1911370zjI != null && c1911370zjI.LIZJ == 1) {
                lastStickViewVisibleHeight -= this.LJI.getLastStickViewVisibleHeight();
            }
            iMax = Math.max(lastStickViewVisibleHeight, 1);
        } else {
            iMax = 1;
        }
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stickContainerVisibleHeight, new = ");
        sb.append(iMax);
        sb.append(", last = ");
        sb.append(this.LJIIJ);
        c1916390zrO.d("DitoSmoothScrollHelper", StringBuilderCache.release(sb));
        if (iMax != this.LJIIJ) {
            this.LJIIJ = iMax;
            return new C960510aze(true, (this.LIZJ + iMax) - this.LJIIJJI);
        }
        return new C960510aze(false, this.LIZJ - this.LJIIJJI);
    }

    public C2383611ICm(RecyclerView ditoList, int i, int i2, float f, boolean z, DitoViewModel ditoViewModel, DitoStickLayout ditoStickLayout, boolean z2, C0IUO c0iuo, String str) {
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
        this.LJIIIIZZ = c0iuo;
        this.LJIIIZ = str;
        this.LJIIJ = 1;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 44));
    }
}
