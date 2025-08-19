package X;

import com.ss.android.ugc.aweme.interest.model.InterestPageParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;

/* renamed from: X.1Dkp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2269041Dkp extends QPresenter implements QIMust {
    public InterestPageParam a;

    public void mustBind(QModel qModel, QUIManager qUIManager) {
        InterestPageParam interestPageParam;
        if (qModel instanceof InterestPageParam) {
            interestPageParam = (InterestPageParam) qModel;
        } else {
            interestPageParam = null;
        }
        this.a = interestPageParam;
    }
}
