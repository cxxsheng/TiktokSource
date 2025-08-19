package X;

import Y.AObjectS159S0100000_21;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.guide.SearchClickVideoGuide;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XlS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862310XlS extends SearchBasePresenter {
    public boolean i;
    public SearchClickVideoGuide j;
    public final AObjectS159S0100000_21 k = new AObjectS159S0100000_21(this, 123);

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        QLiveData<C860980XjJ> qLiveData;
        super.X();
        C865370XqO c865370XqO = (C865370XqO) getQContext().vmOfManager(C865370XqO.class);
        if (c865370XqO != null && (qLiveData = c865370XqO.g) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.k);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ViewGroup viewGroup = (ViewGroup) getQuery().findViewByIdFromParent(R.id.lk0);
        if (viewGroup != null) {
            this.j = new SearchClickVideoGuide(viewGroup);
        }
    }
}
