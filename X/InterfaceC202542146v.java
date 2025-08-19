package X;

import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.operators.FeedShareExtRequestParams;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel;
import java.util.List;

/* renamed from: X.146v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public interface InterfaceC202542146v<T extends BaseListPresenter<?>> {
    T LIZ();

    boolean LIZIZ();

    boolean LIZJ();

    void LIZLLL(FeedShareFragmentPanel feedShareFragmentPanel, boolean z);

    void LJ();

    void LJFF(int i, FeedShareExtRequestParams feedShareExtRequestParams);

    void LJI(InterfaceC202568147v interfaceC202568147v, boolean z);

    boolean LJIIIIZZ();

    void LJIIIZ(int i, C202556147j c202556147j, boolean z);

    void LJIIJ(int i, Aweme aweme);

    void LLZZLLIL(InsertParam<Aweme> insertParam);

    void apply();

    List<Aweme> getItems();

    String getTag();

    void onDestroyView();
}
