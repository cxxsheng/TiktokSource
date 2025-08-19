package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ag6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189671Ag6 extends AbstractC1334170kiK {
    public RecyclerView v;
    public final C2189691Ag8 w;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.w.LIZJ.size();
    }

    public final List<Object> LLLLLZ() {
        ArrayList<Object> arrayList = this.w.LIZJ;
        ArrayList arrayList2 = new ArrayList();
        Iterator<Object> it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof C2194521Anv) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.v = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.v = null;
    }

    public final void LLLLLZIL(Object obj) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        if (obj instanceof C2194521Anv) {
            int iLJI = this.w.LJI(obj);
            RecyclerView recyclerView = this.v;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iLJI);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof C2190051Agi) {
                C2190051Agi c2190051Agi = (C2190051Agi) viewHolderFindViewHolderForAdapterPosition;
                CollectStatus collectStatus = ((C2194521Anv) obj).LJIILJJIL;
                if (collectStatus == null) {
                    collectStatus = CollectStatus.UNCOLLECTED;
                }
                c2190051Agi.h2(collectStatus);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        Object obj = this.w.LIZJ.get(i);
        if (obj instanceof C2194581Ao1) {
            return 1;
        }
        if (obj instanceof C1363620lTp) {
            return 0;
        }
        if (obj instanceof C301240Bkd) {
            return 2;
        }
        if (obj instanceof C2189931AgW) {
            return 3;
        }
        return -1;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C2190051Agi c2190051Agi;
        C2194521Anv c2194521Anv;
        PlaybackState playbackStateLu;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C2190051Agi) && (c2194521Anv = (c2190051Agi = (C2190051Agi) holder).l) != null) {
            ICollectClickListener iCollectClickListener = c2190051Agi.b;
            if (iCollectClickListener == null || (playbackStateLu = iCollectClickListener.Lu(c2194521Anv)) == null) {
                playbackStateLu = PlaybackState.PLAYBACK_STATE_STOPPED;
            }
            c2190051Agi.i2(playbackStateLu);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C2189691Ag8 c2189691Ag8 = this.w;
        c2189691Ag8.LJ(i, holder, c2189691Ag8.LIZJ, C1018110cUY.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        RecyclerView.ViewHolder viewHolderLJFF = this.w.LJFF(viewGroup, i);
        Intrinsics.checkNotNullExpressionValue(viewHolderLJFF, "onCreateViewHolder(...)");
        return viewHolderLJFF;
    }

    public C2189671Ag6(ICollectClickListener collectListener, C08PB collectPageOtherDelegateListener) {
        Intrinsics.checkNotNullParameter(collectListener, "collectListener");
        Intrinsics.checkNotNullParameter(collectPageOtherDelegateListener, "collectPageOtherDelegateListener");
        this.w = new C2189691Ag8(collectListener, collectPageOtherDelegateListener, new RecyclerView.RecycledViewPool());
    }
}
