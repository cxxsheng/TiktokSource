package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Y2V, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0Y2V<T> extends QPresenter {
    public boolean a;
    public Function1<? super QModel, Unit> b;

    public abstract void T(QModel qModel);

    public void U() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        QModel qModel2;
        if (!this.a) {
            U();
            this.a = true;
        }
        if (qModel instanceof Object) {
            qModel2 = qModel;
        } else {
            qModel2 = null;
        }
        T(qModel2);
        Function1<? super QModel, Unit> function1 = this.b;
        if (function1 != null) {
            function1.invoke(qModel);
        }
    }
}
