package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.095y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23587095y {
    public static final C1399990mQU LIZ(QFragmentPresenter qFragmentPresenter) {
        Intrinsics.checkNotNullParameter(qFragmentPresenter, "<this>");
        if (qFragmentPresenter.getFragment().isDetached()) {
            return new C1399990mQU();
        }
        return (C1399990mQU) ViewModelProviders.of(qFragmentPresenter.getFragment()).get(C1399990mQU.class);
    }

    public static final C1389190m94 LIZIZ(QFragmentPresenter qFragmentPresenter) {
        Intrinsics.checkNotNullParameter(qFragmentPresenter, "<this>");
        FragmentActivity activity = qFragmentPresenter.getFragment().getActivity();
        if (activity == null) {
            return new C1389190m94();
        }
        return (C1389190m94) ViewModelProviders.of(activity).get(C1389190m94.class);
    }
}
