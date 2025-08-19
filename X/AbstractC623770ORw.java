package X;

import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ORw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC623770ORw extends QViewModel implements InterfaceC623690ORo {
    public final InterfaceC623690ORo a;

    public AbstractC623770ORw() {
        this(0);
    }

    @Override // X.InterfaceC623690ORo
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        return this.a.add(disposable);
    }

    @Override // X.InterfaceC623690ORo
    public final void clearDisposable() {
        this.a.clearDisposable();
    }

    @Override // X.InterfaceC623690ORo
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.remove(disposable);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        clearDisposable();
    }

    public AbstractC623770ORw(int i) {
        this.a = new C624810OVw();
    }
}
