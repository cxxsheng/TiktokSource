package X;

import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import io.reactivex.disposables.Disposable;

/* renamed from: X.10FV, reason: invalid class name */
/* loaded from: classes33.dex */
public class C10FV extends QViewModel implements Disposable {
    public final /* synthetic */ C1075160dyZ a = new C1075160dyZ();

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.isDisposed();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        dispose();
        super.onCleared();
    }
}
