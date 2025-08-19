package X;

import Y.AObjectS144S0100000_4;
import com.bytedance.android.window.shop.holder.presenter.ECWindowHolderBasePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;

/* renamed from: X.0NJg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596050NJg extends ECWindowHolderBasePresenter {
    public final AObjectS144S0100000_4 c = new AObjectS144S0100000_4(this, 15);

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        T().y.removeObserver(this.c);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        T().y.observe(U(), this.c);
    }
}
