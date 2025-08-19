package Y;

import X.C1441240nV1;
import X.C925540a5F;
import X.C930750aDe;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.search.impl.search.LiveSearchUserFragment;
import com.bytedance.android.live.search.impl.search.adapter.LiveSearchUserAdapter;
import com.bytedance.android.live.search.impl.search.viewmodel.LiveSearchUserViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.livesdk.profile.VSProgramListFragment;
import com.bytedance.livesdk.profile.view.VSProgramAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class ASListenerS7S0200000_22 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public Object l1;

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

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        if (1 - this.$t != 0) {
            super.onScrolled(recyclerView, i, i2);
        } else {
            onScrolled$0(this, recyclerView, i, i2);
        }
    }

    public ASListenerS7S0200000_22(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onScrollStateChanged$1(ASListenerS7S0200000_22 aSListenerS7S0200000_22, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (((VSProgramListFragment) aSListenerS7S0200000_22.l0).f7911t && i == 0 && i == recyclerView.getScrollState()) {
            VSProgramListFragment vSProgramListFragment = (VSProgramListFragment) aSListenerS7S0200000_22.l0;
            vSProgramListFragment.f7911t = false;
            C925540a5F c925540a5F = (C925540a5F) aSListenerS7S0200000_22.l1;
            String str = vSProgramListFragment.u;
            RecyclerView recyclerView2 = vSProgramListFragment.e;
            Intrinsics.checkNotNull(recyclerView2);
            c925540a5F.LLLLIL(recyclerView2, str);
            ((VSProgramListFragment) aSListenerS7S0200000_22.l0).u = "";
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS7S0200000_22 aSListenerS7S0200000_22, RecyclerView recyclerView, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            LiveSearchUserFragment liveSearchUserFragment = (LiveSearchUserFragment) aSListenerS7S0200000_22.l0;
            LiveSearchUserAdapter liveSearchUserAdapter = liveSearchUserFragment.s;
            LiveSearchUserViewModel liveSearchUserViewModel = liveSearchUserFragment.k;
            RecyclerView recyclerView2 = (RecyclerView) aSListenerS7S0200000_22.l1;
            if (liveSearchUserAdapter != null && liveSearchUserViewModel != null) {
                RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                if (((LinearLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition() >= liveSearchUserAdapter.getItemCount() - 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (!liveSearchUserViewModel.cl1().c && !((C1441240nV1) liveSearchUserViewModel.e.getValue()).c && !liveSearchUserViewModel.bl1().c && liveSearchUserFragment.u && z) {
                    liveSearchUserViewModel.loadMore();
                }
            }
        }
    }

    public static final void onScrolled$0(ASListenerS7S0200000_22 aSListenerS7S0200000_22, RecyclerView recyclerView, int i, int i2) {
        AlbumItem albumItemLLLLIL;
        IRoom iRoom;
        IEpisodeExtraInfo episodeExtra;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        VSProgramListFragment vSProgramListFragment = (VSProgramListFragment) aSListenerS7S0200000_22.l0;
        if (!vSProgramListFragment.f7911t) {
            C925540a5F c925540a5F = (C925540a5F) aSListenerS7S0200000_22.l1;
            vSProgramListFragment.getClass();
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
            int i3 = C930750aDe.LIZ;
            VSProgramAdapter vSProgramAdapter = vSProgramListFragment.n;
            String strSeasonId = null;
            if (vSProgramAdapter != null && (albumItemLLLLIL = vSProgramAdapter.LLLLIL(iFindFirstVisibleItemPosition)) != null) {
                int i4 = albumItemLLLLIL.type;
                if (i4 == 1) {
                    Episode episode = albumItemLLLLIL.episode;
                    if (episode != null) {
                        strSeasonId = episode.seasonId;
                    }
                } else if (i4 == 2 && (iRoom = albumItemLLLLIL.room) != null && (episodeExtra = iRoom.getEpisodeExtra()) != null) {
                    strSeasonId = episodeExtra.seasonId();
                }
            }
            RecyclerView recyclerView2 = vSProgramListFragment.e;
            Intrinsics.checkNotNull(recyclerView2);
            c925540a5F.LLLLIL(recyclerView2, strSeasonId);
        }
    }
}
