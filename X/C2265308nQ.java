package X;

import Y.AObjectS144S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08nQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2265308nQ extends LandscapeFragmentBasePresenter {
    public DiggLayout u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2265308nQ(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(view, "view");
        ILongVideoPlusService.LIZ.getClass();
        ILongVideoPlusService iLongVideoPlusServiceLIZ = ILongVideoPlusService.Companion.LIZ();
        LandscapeFeedItem landscapeFeedItemLLFZ = LLFZ();
        if (landscapeFeedItemLLFZ != null) {
            aweme = landscapeFeedItemLLFZ.getAweme();
        } else {
            aweme = null;
        }
        if (iLongVideoPlusServiceLIZ.LJJ(aweme) && !LLJZ().b2) {
            getQuery().gone();
        } else {
            this.u = (DiggLayout) view;
            LLJZIJLIL().U.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 158));
        }
    }
}
