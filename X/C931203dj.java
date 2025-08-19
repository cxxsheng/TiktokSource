package X;

import Y.AObserverS235S0100000_1;
import android.view.View;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;

/* renamed from: X.03dj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C931203dj extends QPresenter {
    public DuxTextView a;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        DuxTextView duxTextView;
        C992003nX c992003nX;
        ShareFissionFeedVM shareFissionFeedVMLIZ;
        QLiveData<C1141390fhO> qLiveData;
        View view = getView();
        if (view instanceof DuxTextView) {
            duxTextView = (DuxTextView) view;
        } else {
            duxTextView = null;
        }
        this.a = duxTextView;
        if ((qModel instanceof C992003nX) && (c992003nX = (C992003nX) qModel) != null && (shareFissionFeedVMLIZ = c992003nX.LIZ()) != null && (qLiveData = shareFissionFeedVMLIZ.f) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), new AObserverS235S0100000_1(this, 49), true);
        }
    }
}
