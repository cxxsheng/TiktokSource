package X;

import androidx.lifecycle.ViewModel;
import io.reactivex.Completable;
import io.reactivex.subjects.CompletableSubject;

/* renamed from: X.0sLS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1627510sLS extends ViewModel {
    public final CompletableSubject a = new CompletableSubject();

    public final Completable Yk1() {
        return this.a;
    }

    public final boolean isCleared() {
        return this.a.LIZIZ();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        if (this.a.LIZIZ()) {
            return;
        }
        this.a.onComplete();
    }
}
