package X;

import io.reactivex.disposables.Disposable;
import retrofit2.Call;

/* renamed from: X.0sbD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1637280sbD implements Disposable {
    public final Call<?> a;
    public volatile boolean b;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.b = true;
        this.a.cancel();
    }

    public C1637280sbD(Call<?> call) {
        this.a = call;
    }
}
