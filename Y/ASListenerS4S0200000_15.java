package Y;

import X.C652010Pb2;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.soloktv.view.MvControlTabWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class ASListenerS4S0200000_15 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS4S0200000_15(RecyclerView recyclerView, MvControlTabWrapper mvControlTabWrapper, int i) {
        this.$t = i;
        this.l0 = recyclerView;
        this.l1 = mvControlTabWrapper;
    }

    public static final void onScrolled$0(ASListenerS4S0200000_15 aSListenerS4S0200000_15, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (!((RecyclerView) aSListenerS4S0200000_15.l0).canScrollHorizontally(1)) {
            C652010Pb2.LJFF("onScrolled");
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) aSListenerS4S0200000_15.l0).getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null && linearLayoutManager.findLastVisibleItemPosition() >= linearLayoutManager.getItemCount() - 1) {
                ((MvControlTabWrapper) aSListenerS4S0200000_15.l1).LJIIZILJ.LIZ();
            }
        }
    }

    public static final void onScrolled$1(ASListenerS4S0200000_15 aSListenerS4S0200000_15, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (!((RecyclerView) aSListenerS4S0200000_15.l0).canScrollHorizontally(1)) {
            C652010Pb2.LJFF("onScrolled");
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) aSListenerS4S0200000_15.l0).getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null && linearLayoutManager.findLastVisibleItemPosition() >= linearLayoutManager.getItemCount() - 1) {
                ((MvControlTabWrapper) aSListenerS4S0200000_15.l1).LJIILLIIL.LIZ();
            }
        }
    }
}
