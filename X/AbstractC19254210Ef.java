package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.10Ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19254210Ef extends C10FX {
    public void Z() {
    }

    @Override // X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
    }

    @Override // X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        Z();
        EventBusWrapper.register(this);
    }
}
