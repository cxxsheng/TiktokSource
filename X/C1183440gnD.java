package X;

import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.search.common.utils.DisposableScope;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.0gnD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1183440gnD extends QViewModel {
    public final DisposableScope a;

    public C1183440gnD() {
        this(0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        clearDisposable();
    }

    public void clearDisposable() {
        ((CompositeDisposable) this.a.LIZ.getValue()).clear();
    }

    public C1183440gnD(int i) {
        this.a = new DisposableScope();
    }
}
