package Y;

import X.C1223780hqH;
import X.C423420GcD;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitArchivesScene;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.view.LoraHistoryListAdapter;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ASListenerS4S0100000_9 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 2:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 3:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 4:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS4S0100000_9(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$1(ASListenerS4S0100000_9 aSListenerS4S0100000_9, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0 && i != 1 && i != 2) {
            return;
        }
        ((C1223780hqH) aSListenerS4S0100000_9.l0).LIZ();
    }

    public static final void onScrollStateChanged$0(ASListenerS4S0100000_9 aSListenerS4S0100000_9, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if ((!((LoraHistoryListAdapter) aSListenerS4S0100000_9.l0).l.invoke().booleanValue() || !NetworkUtils.isNetworkAvailableFast(((LoraHistoryListAdapter) aSListenerS4S0100000_9.l0).a)) && !((LoraHistoryListAdapter) aSListenerS4S0100000_9.l0).k.invoke().booleanValue() && !recyclerView.canScrollVertically(1) && i == 0 && !((LoraHistoryListAdapter) aSListenerS4S0100000_9.l0).p.getFirst().booleanValue()) {
            LoraHistoryListAdapter loraHistoryListAdapter = (LoraHistoryListAdapter) aSListenerS4S0100000_9.l0;
            if (!loraHistoryListAdapter.q) {
                loraHistoryListAdapter.LLLLLLJ(recyclerView);
            }
        }
    }

    public static final void onScrolled$1(ASListenerS4S0100000_9 aSListenerS4S0100000_9, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((AIProfilePortraitArchivesScene) aSListenerS4S0100000_9.l0).LLL();
    }

    public static final void onScrolled$3(ASListenerS4S0100000_9 aSListenerS4S0100000_9, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((C1223780hqH) aSListenerS4S0100000_9.l0).LIZ();
    }

    public static final void onScrolled$4(ASListenerS4S0100000_9 aSListenerS4S0100000_9, RecyclerView recyclerView, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        InspireRVAdapter inspireRVAdapter = (InspireRVAdapter) aSListenerS4S0100000_9.l0;
        if (i2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        inspireRVAdapter.LLZ(recyclerView, z);
    }

    public static final void onScrolled$0(ASListenerS4S0100000_9 aSListenerS4S0100000_9, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
        if (((StaggeredGridLayoutManager) layoutManager).findLastVisibleItemPositions(null)[0] >= ((C423420GcD) aSListenerS4S0100000_9.l0).h.size() - 4 && i2 > 0 && ((C423420GcD) aSListenerS4S0100000_9.l0).f.invoke().booleanValue() && !((C423420GcD) aSListenerS4S0100000_9.l0).g) {
            ((C423420GcD) aSListenerS4S0100000_9.l0).g = true;
            Function0<Unit> function0 = ((C423420GcD) aSListenerS4S0100000_9.l0).d;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public static final void onScrolled$2(ASListenerS4S0100000_9 aSListenerS4S0100000_9, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
        if (((StaggeredGridLayoutManager) layoutManager).findLastVisibleItemPositions(null)[0] >= ((ArrayList) ((LoraHistoryListAdapter) aSListenerS4S0100000_9.l0).h).size() - 4 && i2 >= 0 && ((LoraHistoryListAdapter) aSListenerS4S0100000_9.l0).l.invoke().booleanValue() && !((LoraHistoryListAdapter) aSListenerS4S0100000_9.l0).k.invoke().booleanValue() && NetworkUtils.isNetworkAvailableFast(((LoraHistoryListAdapter) aSListenerS4S0100000_9.l0).a)) {
            ((LoraHistoryListAdapter) aSListenerS4S0100000_9.l0).j.invoke();
        }
    }
}
