package X;

import Y.ASListenerS2S0110000_26;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0goP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1184180goP<T extends RecyclerView.ViewHolder> extends C0YJO implements InterfaceC872890Y6a, InterfaceC1184310goc {
    public WeakReference<RecyclerView> A;
    public final Lazy B;
    public final Lazy C;
    public final ASListenerS2S0110000_26 D;
    public final FrameLayout w;
    public final Lazy x;
    public final SelectStatusViewModel y;
    public boolean z;

    @Override // X.C0YJO, X.InterfaceC877010YLw
    public final void LJJIL() {
    }

    public abstract void bindViewHolder(SearchAggregateCommodity searchAggregateCommodity, int i);

    public final T K2() {
        return (T) this.x.getValue();
    }

    public final View J2() {
        WeakReference<InterfaceC1182950gmQ> weakReference;
        InterfaceC1182950gmQ interfaceC1182950gmQ;
        WeakReference<InterfaceC1182630glu> weakReference2;
        InterfaceC1182630glu interfaceC1182630glu;
        Fragment fragment;
        List<RenderLine> renderInfo;
        SelectStatusViewModel selectStatusViewModel = this.y;
        if (selectStatusViewModel != null && (weakReference2 = selectStatusViewModel.c) != null && (interfaceC1182630glu = weakReference2.get()) != null && (fragment = interfaceC1182630glu.getFragment()) != null) {
            if (fragment.isDetached() || fragment.getActivity() == null) {
                return null;
            }
            SelectInfo selectInfo = C1187770guC.LIZIZ(fragment).a;
            if (selectInfo != null && (renderInfo = selectInfo.getRenderInfo()) != null && renderInfo.size() == 1) {
                return null;
            }
        }
        SelectStatusViewModel selectStatusViewModel2 = this.y;
        if (selectStatusViewModel2 == null || (weakReference = selectStatusViewModel2.g) == null || (interfaceC1182950gmQ = weakReference.get()) == null) {
            return null;
        }
        return interfaceC1182950gmQ.o();
    }

    public AbstractC1184180goP(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        Intrinsics.checkNotNullParameter(context, "context");
        super(frameLayout, null, 254);
        this.w = frameLayout;
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, (AbstractC1184180goP<RecyclerView.ViewHolder>) 87));
        float f = SelectStatusViewModel.o;
        this.y = C0ZJ7.LIZ(this.itemView.getContext());
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS551S0200000_26((AbstractC1184180goP) this, (AbstractC1184180goP<RecyclerView.ViewHolder>) context, (Context) 4));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, (AbstractC1184180goP<RecyclerView.ViewHolder>) 88));
        this.D = new ASListenerS2S0110000_26(this, (AbstractC1184180goP<RecyclerView.ViewHolder>) 1);
    }

    public final boolean L2(RecyclerView recyclerView) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        ViewGroup viewGroupLIZJ;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        View viewJ2 = J2();
        if (viewJ2 == null) {
            return false;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof StaggeredGridLayoutManager) || (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) == null || (viewGroupLIZJ = C1192810h2K.LIZJ(recyclerView)) == null || (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(staggeredGridLayoutManager.findFirstVisibleItemPositions(null)[0])) == null || !Intrinsics.areEqual(viewHolderFindViewHolderForAdapterPosition.getClass(), getClass())) {
            return false;
        }
        int top = viewHolderFindViewHolderForAdapterPosition.itemView.getTop() - recyclerView.getPaddingTop();
        if (viewHolderFindViewHolderForAdapterPosition.itemView.getTop() >= (-viewJ2.getHeight())) {
            viewGroupLIZJ.setTranslationY(top);
            return true;
        }
        return true;
    }

    @Override // X.C0YJO
    public final void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        C875470YFy c875470YFy = C0BNZ.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c875470YFy.getClass();
        C875470YFy.LIZIZ(itemView, false);
        if (!this.z) {
            SelectStatusViewModel selectStatusViewModel = this.y;
            if (selectStatusViewModel != null) {
                selectStatusViewModel.g = (WeakReference) this.C.getValue();
            }
            bindViewHolder(searchAggregateCommodity, i);
        }
    }
}
