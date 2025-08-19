package X;

import Y.ASListenerS6S0200000_21;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.search.api.business.OnScrollListenerOnce;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yhs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885570Yhs<T extends RecyclerView> implements InterfaceC889500YoD {
    public final View LIZ;

    @Override // X.InterfaceC892650YtI
    public final InterfaceC893430YuY LJFF() {
        return null;
    }

    @Override // X.InterfaceC892650YtI
    public final List<String> LJIILLIIL(String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        return null;
    }

    @Override // X.InterfaceC892650YtI
    public final String LJJJI() {
        return "";
    }

    @Override // X.InterfaceC892650YtI
    public final void LJJJJLL(int i) {
    }

    @Override // X.InterfaceC892650YtI
    public final List<String> LJJJJZI(int i) {
        return null;
    }

    @Override // X.InterfaceC889500YoD
    public final View LJIIIIZZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC892650YtI
    public final Pair<Integer, Integer> LJJJLIIL() {
        return LIZIZ();
    }

    @Override // X.InterfaceC892650YtI
    public final int LJJJJZ() {
        View view = this.LIZ;
        if ((view instanceof RecyclerView) && view != null) {
            return view.getPaddingTop();
        }
        return 0;
    }

    @Override // X.InterfaceC892650YtI
    public final Pair<Integer, Integer> LIZIZ() {
        View view = this.LIZ;
        if (!(view instanceof RecyclerView) || view == null) {
            return null;
        }
        return new Pair<>(Integer.valueOf(view.getTop()), Integer.valueOf(view.getBottom()));
    }

    @Override // X.InterfaceC889500YoD
    public final InterfaceC887440Ykt LIZJ(int i) {
        return null;
    }

    public C885570Yhs(View view) {
        this.LIZ = view;
    }

    @Override // X.InterfaceC889500YoD
    public final void LIZLLL(boolean z) {
        boolean z2 = this.LIZ instanceof RecyclerView;
    }

    @Override // X.InterfaceC889500YoD
    public final void LJII(InterfaceC873680Y9b interfaceC873680Y9b) {
        boolean z = this.LIZ instanceof RecyclerView;
    }

    @Override // X.InterfaceC892650YtI
    public final void LJJJJLI(InterfaceC893530Yui DetailPageStatusListener) {
        Intrinsics.checkNotNullParameter(DetailPageStatusListener, "DetailPageStatusListener");
    }

    @Override // X.InterfaceC892650YtI
    public final void LJJJLL(C893340YuP DetailPageStatusListener) {
        Intrinsics.checkNotNullParameter(DetailPageStatusListener, "DetailPageStatusListener");
    }

    @Override // X.InterfaceC889500YoD
    public final void LJ(Runnable block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.run();
    }

    @Override // X.InterfaceC892650YtI
    public final void LJI(OnScrollListenerOnce listener) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(listener, "listener");
        View view = this.LIZ;
        if ((view instanceof RecyclerView) && (recyclerView = (RecyclerView) view) != null) {
            recyclerView.addOnScrollListener(new ASListenerS6S0200000_21(listener, recyclerView, 4));
        }
    }

    @Override // X.InterfaceC892650YtI
    public final void LIZ(int i, final int i2) {
        RecyclerView recyclerView;
        View view = this.LIZ;
        if ((view instanceof RecyclerView) && (recyclerView = (RecyclerView) view) != null) {
            final Context context = recyclerView.getContext();
            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0OHh
                @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                public final void onTargetFound(View targetView, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                    Intrinsics.checkNotNullParameter(targetView, "targetView");
                    Intrinsics.checkNotNullParameter(state, "state");
                    Intrinsics.checkNotNullParameter(action, "action");
                    super.onTargetFound(targetView, state, action);
                    int iCalculateDxToMakeVisible = calculateDxToMakeVisible(targetView, getHorizontalSnapPreference());
                    int iCalculateDyToMakeVisible = calculateDyToMakeVisible(targetView, -1);
                    int iCalculateTimeForDeceleration = calculateTimeForDeceleration((int) Math.sqrt((iCalculateDxToMakeVisible * iCalculateDxToMakeVisible) + (iCalculateDyToMakeVisible * iCalculateDyToMakeVisible)));
                    if (iCalculateTimeForDeceleration > 0) {
                        action.update(-iCalculateDxToMakeVisible, (-iCalculateDyToMakeVisible) - i2, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
                    }
                }
            };
            linearSmoothScroller.setTargetPosition(i);
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.startSmoothScroll(linearSmoothScroller);
            }
        }
    }

    @Override // X.InterfaceC892650YtI
    public final void scrollToPositionWithOffset(int i, int i2) {
        RecyclerView recyclerView;
        View view = this.LIZ;
        if ((view instanceof RecyclerView) && (recyclerView = (RecyclerView) view) != null) {
            if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, i2);
            } else {
                if (!(recyclerView.getLayoutManager() instanceof StaggeredGridLayoutManager)) {
                    return;
                }
                RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
                ((StaggeredGridLayoutManager) layoutManager2).scrollToPositionWithOffset(i, i2);
            }
        }
    }
}
