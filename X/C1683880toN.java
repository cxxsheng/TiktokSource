package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0toN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683880toN extends QPresenter implements QIMust {
    public final DClientConfig a;
    public QUIManager b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        QUIManager qUIManager = this.b;
        if (qUIManager != null) {
            DClientConfig config = this.a;
            Intrinsics.checkNotNullParameter(config, "config");
            C1684210tou.LJFF(String.valueOf(System.identityHashCode(qUIManager)));
        }
    }

    public C1683880toN(DClientConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        this.b = qUIManager;
        if (qUIManager != null && C1684210tou.LJ(qUIManager) == null && qUIManager != null) {
            DClientConfig config = this.a;
            Intrinsics.checkNotNullParameter(config, "config");
            C1684210tou.LIZIZ(String.valueOf(System.identityHashCode(qUIManager)), config);
        }
    }
}
