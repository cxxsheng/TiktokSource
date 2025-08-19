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
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.search.common.filter.FilterSelectStatusViewModel;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0goR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1184200goR<T extends RecyclerView.ViewHolder> extends RecyclerView.ViewHolder implements InterfaceC1184310goc {
    public final Fragment a;
    public final FrameLayout b;
    public final Lazy c;
    public boolean d;
    public WeakReference<RecyclerView> e;
    public final FilterSelectStatusViewModel f;
    public final Lazy g;
    public final ASListenerS2S0110000_26 h;
    public final Lazy i;

    public final T i2() {
        return (T) this.c.getValue();
    }

    public final View h2() {
        WeakReference<InterfaceC1182950gmQ> weakReference;
        InterfaceC1182950gmQ interfaceC1182950gmQ;
        WeakReference<InterfaceC1182630glu> weakReference2;
        InterfaceC1182630glu interfaceC1182630glu;
        Fragment fragment;
        List<RenderLine> renderInfo;
        FilterSelectStatusViewModel filterSelectStatusViewModel = this.f;
        if (filterSelectStatusViewModel != null && (weakReference2 = filterSelectStatusViewModel.a) != null && (interfaceC1182630glu = weakReference2.get()) != null && (fragment = interfaceC1182630glu.getFragment()) != null) {
            if (fragment.isDetached()) {
                return null;
            }
            SelectInfo selectInfo = C1187770guC.LIZIZ(fragment).a;
            if (selectInfo != null && (renderInfo = selectInfo.getRenderInfo()) != null && renderInfo.size() == 1) {
                return null;
            }
        }
        FilterSelectStatusViewModel filterSelectStatusViewModel2 = this.f;
        if (filterSelectStatusViewModel2 == null || (weakReference = filterSelectStatusViewModel2.c) == null || (interfaceC1182950gmQ = weakReference.get()) == null) {
            return null;
        }
        return interfaceC1182950gmQ.o();
    }

    public final boolean j2(RecyclerView recyclerView) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        ViewGroup viewGroupLIZLLL;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        View viewH2 = h2();
        if (viewH2 == null) {
            return false;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof StaggeredGridLayoutManager) || (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) == null || (viewGroupLIZLLL = C1192810h2K.LIZLLL(this.a)) == null || (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(staggeredGridLayoutManager.findFirstVisibleItemPositions(null)[0])) == null || !Intrinsics.areEqual(viewHolderFindViewHolderForAdapterPosition.getClass(), getClass())) {
            return false;
        }
        int top = viewHolderFindViewHolderForAdapterPosition.itemView.getTop() - recyclerView.getPaddingTop();
        if (viewHolderFindViewHolderForAdapterPosition.itemView.getTop() >= (-viewH2.getHeight())) {
            viewGroupLIZLLL.setTranslationY(top);
            return true;
        }
        return true;
    }

    public AbstractC1184200goR(Fragment fragment, Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        super(frameLayout);
        this.a = fragment;
        this.b = frameLayout;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, (AbstractC1184200goR<RecyclerView.ViewHolder>) 801));
        float f = FilterSelectStatusViewModel.l;
        this.itemView.getContext();
        this.f = C1182640glv.LIZ(fragment);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS551S0200000_26((AbstractC1184200goR) this, (AbstractC1184200goR<RecyclerView.ViewHolder>) context, (Context) 49));
        this.h = new ASListenerS2S0110000_26(this, (AbstractC1184200goR<RecyclerView.ViewHolder>) 2);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, (AbstractC1184200goR<RecyclerView.ViewHolder>) 802));
    }
}
