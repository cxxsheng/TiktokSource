package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10FX, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10FX extends QPresenter implements Disposable {
    public final /* synthetic */ C1075160dyZ a = new C1075160dyZ();

    public void W() {
    }

    public void X() {
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.isDisposed();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        super.onUnBind();
        dispose();
    }

    public final Fragment getFragment() {
        Fragment fragment = getQContext().getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        W();
        X();
    }

    public final void T(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        C1075160dyZ c1075160dyZ = this.a;
        c1075160dyZ.getClass();
        c1075160dyZ.LIZ(disposable);
    }

    public final <T extends View> T V(int i) {
        return (T) getQuery().find(i).view();
    }

    public final <T extends View> T U(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    public final <T extends ViewModel> T Y(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) ViewModelProviders.of(getFragment()).get(clazz);
    }
}
