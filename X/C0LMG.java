package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* renamed from: X.0LMG, reason: invalid class name */
/* loaded from: classes6.dex */
public interface C0LMG {
    boolean LIZJ();

    void LJ();

    boolean LJIIIIZZ(C0LO6 c0lo6, String str);

    C0M0H LJIIL();

    boolean LJIILIIL(int i, String str, List list);

    void LJIILJJIL(List<? extends Aweme> list);

    void LJIILL();

    boolean LJIJJLI(int i);

    boolean LJJIII(int i, String str, List list);

    boolean LJJIJ();

    void LJJIJL();

    boolean LJJJJLL(C0LO6 c0lo6);

    boolean LJJJJZ(C0LMC c0lmc);

    boolean LJJJLIIL();

    void LJJJLL();

    List<Aweme> LJJLIIIIJ(List<? extends Aweme> list);

    List<Aweme> getInitData();

    boolean hasMore();

    void loadMore();

    void onLoadMoreResult(List<? extends Aweme> list);

    void onRefreshResult(List<? extends Aweme> list);

    void refresh();
}
