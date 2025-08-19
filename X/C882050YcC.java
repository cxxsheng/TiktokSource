package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0YcC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C882050YcC<T> extends QPresenter {
    public final String a = getClass().getSimpleName();
    public QModel b;

    public void T(T t2) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(final QModel qModel) {
        if ((qModel instanceof Object) && qModel != 0) {
            this.b = qModel;
            if (!SearchTool.LJIIJ()) {
                SearchTool.LJIILJJIL(new Runnable() { // from class: X.0YcD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.T(qModel);
                    }
                });
            } else {
                T(qModel);
            }
        }
    }
}
