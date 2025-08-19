package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import java.util.List;

/* renamed from: X.1B63, reason: invalid class name */
/* loaded from: classes42.dex */
public interface C1B63 {
    void LIZ();

    void LIZIZ(C1BCQ c1bcq);

    C2ItemViewHolder LIZJ(String str);

    void LIZLLL(C1B66 c1b66);

    void LJ();

    void LJFF();

    List<C2ItemViewHolder> LJI();

    void LJII(C1BCQ c1bcq);

    C2FeedState LJIIIIZZ();

    List<String> LJIIIZ();

    void LJIIJ(RecyclerView.OnScrollListener onScrollListener);

    OScrollStateHelper LJIIJJI();

    void addOnScrollListener(RecyclerView.OnScrollListener onScrollListener);

    RecyclerView getRecyclerView();

    void notifyItemChanged(int i);
}
