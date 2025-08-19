package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k7W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1311350k7W extends QPresenter {
    public boolean a;
    public boolean b;
    public C1308580k33 c;
    public Aweme d;
    public Fragment e;
    public C1318760kJT f;

    public abstract void T();

    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    public void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        super.onUnBind();
        this.d = null;
        this.e = null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1308580k33 c1308580k33;
        Aweme aweme;
        Fragment fragment;
        C1318760kJT c1318760kJT = null;
        if (qModel instanceof C1308580k33) {
            c1308580k33 = (C1308580k33) qModel;
        } else {
            c1308580k33 = null;
        }
        this.c = c1308580k33;
        if (c1308580k33 != null) {
            aweme = c1308580k33.a;
        } else {
            aweme = null;
        }
        this.d = aweme;
        if (c1308580k33 != null) {
            fragment = c1308580k33.b;
        } else {
            fragment = null;
        }
        this.e = fragment;
        if (c1308580k33 != null) {
            c1318760kJT = c1308580k33.d;
        }
        this.f = c1318760kJT;
        if (!this.b) {
            initView(getView());
            this.b = true;
        }
        T();
        if (!this.a) {
            Fragment fragment2 = this.e;
            if (fragment2 != null) {
                observeVM(fragment2);
            }
            this.a = true;
        }
    }
}
