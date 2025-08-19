package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.Iterator;

/* renamed from: X.0VwL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818100VwL extends QGroupPresenter implements QIMust {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        Iterator<QIPresenter> it = getPresenters().iterator();
        while (it.hasNext()) {
            QIPresenter next = it.next();
            if (next instanceof QIMust) {
                ((QIMust) next).mustUnbind();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        Iterator<QIPresenter> it = getPresenters().iterator();
        while (it.hasNext()) {
            QIPresenter next = it.next();
            if (next instanceof QIMust) {
                ((QIMust) next).mustBind(qModel, qUIManager);
            }
        }
    }
}
