package Y;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterListView;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIScene;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.ScrollCenterLayoutManager;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class ASListenerS0S0111000_29 extends RecyclerView.OnScrollListener {
    public final int $t;
    public int i2 = -1;
    public Object l0;
    public boolean z1;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    public ASListenerS0S0111000_29(FilterListView filterListView, int i) {
        this.$t = i;
        this.l0 = filterListView;
    }

    public ASListenerS0S0111000_29(FilterUIScene filterUIScene, int i) {
        this.$t = i;
        this.l0 = filterUIScene;
    }

    public static final void onScrollStateChanged$0(ASListenerS0S0111000_29 aSListenerS0S0111000_29, RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 2) {
            if (aSListenerS0S0111000_29.i2 == 1) {
                z = true;
            } else {
                z = false;
            }
            aSListenerS0S0111000_29.z1 = z;
        } else if (i == 0) {
            if (aSListenerS0S0111000_29.i2 != 1 && !aSListenerS0S0111000_29.z1) {
                return;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                FilterListView filterListView = (FilterListView) aSListenerS0S0111000_29.l0;
                Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(filterListView.LJI.getData(), filterListView.LJII.LLLLLILLIL(iFindFirstVisibleItemPosition));
                if (pair != null) {
                    filterListView.LJIIL.onNext(pair.getFirst());
                }
            }
        }
        aSListenerS0S0111000_29.i2 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrollStateChanged$1(ASListenerS0S0111000_29 aSListenerS0S0111000_29, RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        Object orNull;
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((FilterUIScene) aSListenerS0S0111000_29.l0).getUiActions().LJIIIZ.invoke();
        if (i == 2) {
            if (aSListenerS0S0111000_29.i2 == 1) {
                z = true;
            } else {
                z = false;
            }
            aSListenerS0S0111000_29.z1 = z;
        } else if (i == 0) {
            if (aSListenerS0S0111000_29.i2 != 1 && !aSListenerS0S0111000_29.z1) {
                return;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof ScrollCenterLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                FilterUIScene filterUIScene = (FilterUIScene) aSListenerS0S0111000_29.l0;
                RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
                if (layoutManager2 != null && layoutManager2.findViewByPosition(iFindFirstVisibleItemPosition) != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(filterUIScene.LLJJIJIIJIL().a, iFindFirstVisibleItemPosition)) != null) {
                    filterUIScene.getUiActions().LJIIJ.invoke(orNull);
                }
            }
        }
        aSListenerS0S0111000_29.i2 = i;
    }
}
