package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;

/* renamed from: X.0cJD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1011080cJD extends QPresenter {
    public boolean a;
    public boolean b;
    public boolean c;
    public AbstractC1011380cJh d;

    public abstract void T();

    public void U(AbstractC1011380cJh abstractC1011380cJh) {
    }

    public abstract void observeVM(Fragment fragment);

    public void unBindSafe() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        if (this.b) {
            unBindSafe();
            this.b = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        AbstractC1011380cJh abstractC1011380cJh;
        Fragment fragment;
        FragmentActivity activity;
        Fragment fragment2 = null;
        if (qModel instanceof AbstractC1011380cJh) {
            abstractC1011380cJh = (AbstractC1011380cJh) qModel;
        } else {
            abstractC1011380cJh = null;
        }
        this.d = abstractC1011380cJh;
        if (abstractC1011380cJh != null && (fragment = abstractC1011380cJh.a) != null && !fragment.isDetached() && !fragment.isRemoving() && (activity = fragment.getActivity()) != null && !activity.isFinishing()) {
            if (!this.a) {
                this.a = true;
                T();
            }
            U(this.d);
            if (!this.c) {
                this.c = true;
                AbstractC1011380cJh abstractC1011380cJh2 = this.d;
                if (abstractC1011380cJh2 != null) {
                    fragment2 = abstractC1011380cJh2.a;
                }
                observeVM(fragment2);
            }
            this.b = true;
        }
    }
}
