package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.SearchMusicViewHolder;
import com.ss.android.ugc.aweme.discover.adapter.SearchSquareAdapter;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestMusic;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.mob.EnterMusicDetailMobEvent;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YRb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C878360YRb extends AbstractC878390YRe implements InterfaceC878370YRc {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C878360YRb(SearchSquareAdapter<?> adapter) {
        super(adapter);
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    @Override // X.AbstractC878390YRe
    public final RecyclerView.ViewHolder LJI(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = SearchMusicViewHolder.u;
        SearchMusicViewHolder searchMusicViewHolder = new SearchMusicViewHolder(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3085, parent), this, null);
        searchMusicViewHolder.r = "search_for_you_list";
        ViewOnClickListenerC878510YRq viewOnClickListenerC878510YRq = searchMusicViewHolder.s;
        if (viewOnClickListenerC878510YRq != null) {
            viewOnClickListenerC878510YRq.g = "search_for_you_list";
        }
        return searchMusicViewHolder;
    }

    @Override // X.InterfaceC878370YRc
    public final void LIZJ(Music music) {
        Intrinsics.checkNotNullParameter(music, "music");
        EnterMusicDetailMobEvent enterMusicDetailMobEvent = new EnterMusicDetailMobEvent(null);
        enterMusicDetailMobEvent.LJJIJIIJI("search_for_you_list");
        enterMusicDetailMobEvent.LJJIL(music.getMid());
        enterMusicDetailMobEvent.LJJLIIIJL(C1972707hK.LIZ.LIZIZ(music.getRequestId()));
        enterMusicDetailMobEvent.LJJLIIIJLJLI(Integer.valueOf(LJ(music)));
        enterMusicDetailMobEvent.post();
    }

    @Override // X.AbstractC878390YRe
    public final void LJFF(List<? extends Object> items, int i, RecyclerView.ViewHolder holder, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Object obj = items.get(i);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.model.suggest.SuggestMusic");
        SuggestMusic suggestMusic = (SuggestMusic) obj;
        SearchMusicViewHolder searchMusicViewHolder = (SearchMusicViewHolder) holder;
        searchMusicViewHolder.getClass();
        if (suggestMusic != null) {
            searchMusicViewHolder.s2("", suggestMusic.LIZ());
        }
    }
}
