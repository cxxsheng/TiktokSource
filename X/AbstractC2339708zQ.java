package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08zQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC2339708zQ extends QPresenter {
    public boolean a;

    public abstract void T(C0XAI c0xai);

    public void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C0XAI c0xai;
        Fragment fragmentLJJLIL;
        if ((qModel instanceof C0XAI) && (c0xai = (C0XAI) qModel) != null && (fragmentLJJLIL = c0xai.LJJLIL()) != null && fragmentLJJLIL.isAdded()) {
            T(c0xai);
            if (!this.a) {
                this.a = true;
                observeVM(fragmentLJJLIL);
            }
        }
    }
}
