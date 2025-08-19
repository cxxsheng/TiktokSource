package X;

import Y.AObserverS382S0200000_1;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;

/* renamed from: X.03dk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C931303dk extends QPresenter {
    public View a;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C992003nX c992003nX;
        ShareFissionFeedVM shareFissionFeedVMLIZ;
        QLiveData<C1141390fhO> qLiveData;
        this.a = getQuery().find(R.id.s94).viewNullable();
        if ((qModel instanceof C992003nX) && (c992003nX = (C992003nX) qModel) != null && (shareFissionFeedVMLIZ = c992003nX.LIZ()) != null && (qLiveData = shareFissionFeedVMLIZ.f) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), new AObserverS382S0200000_1(this, c992003nX, 12), true);
        }
    }
}
