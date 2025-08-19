package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Dd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC2377409Dd extends QPresenter {
    public void U() {
    }

    public void V() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        super.onUnBind();
    }

    public final Fragment getFragment() {
        Fragment fragment = getQContext().getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        U();
        V();
    }

    public final <T extends View> T T(int i) {
        return (T) getQuery().find(i).view();
    }

    public final <T extends ViewModel> T W(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) ViewModelProviders.of(getQContext().activity()).get(clazz);
    }
}
