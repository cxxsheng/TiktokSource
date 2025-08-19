package X;

import android.view.View;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xp8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C864590Xp8<S> extends QPresenter {
    public S a;

    public void U(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public void V(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public void T(S s) {
        this.a = s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        T(qModel);
    }
}
