package X;

import X.C895710YyE;
import android.view.View;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e3A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1078010e3A<Model extends C895710YyE> extends AbstractC1077990e38<Model> implements QIPresenter, InterfaceC1068150dnG {
    public QUIManager f;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final boolean hasBind() {
        return this.e;
    }

    public final QUIManager LJJIJIIJI() {
        QUIManager qUIManager = this.f;
        if (qUIManager != null) {
            return qUIManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiManager");
        return null;
    }

    @Override // X.InterfaceC1068150dnG
    public final ChainLifecycleOwner getOwner() {
        return LJJI().a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void bind(QModel qModel, View view, QUIManager qUIManager) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (qUIManager != null) {
            this.f = qUIManager;
        }
        LJJ(view, qModel);
    }
}
