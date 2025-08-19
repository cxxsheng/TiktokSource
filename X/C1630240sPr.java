package X;

import com.bytedance.android.live.core.utils.rxutils.autodispose.AutoDisposableHelper;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0sPr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630240sPr<T> implements InterfaceC1629370sOS, Disposable {
    public final AtomicReference<Disposable> a = new AtomicReference<>();
    public final AtomicReference<Disposable> b = new AtomicReference<>();
    public final CompletableSource c;
    public final InterfaceC1629370sOS<? super T> d;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        AutoDisposableHelper.dispose(this.b);
        AutoDisposableHelper.dispose(this.a);
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        if (this.a.get() == AutoDisposableHelper.DISPOSED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1629370sOS
    public final void onComplete() {
        if (!isDisposed()) {
            this.a.lazySet(AutoDisposableHelper.DISPOSED);
            AutoDisposableHelper.dispose(this.b);
            this.d.onComplete();
        }
    }

    @Override // X.InterfaceC1629370sOS
    public final void onError(Throwable th) {
        if (!isDisposed()) {
            this.a.lazySet(AutoDisposableHelper.DISPOSED);
            AutoDisposableHelper.dispose(this.b);
            this.d.onError(th);
        }
    }

    @Override // X.InterfaceC1629370sOS
    public final void onSuccess(T t2) {
        if (!isDisposed()) {
            this.a.lazySet(AutoDisposableHelper.DISPOSED);
            AutoDisposableHelper.dispose(this.b);
            this.d.onSuccess(t2);
        }
    }

    @Override // X.InterfaceC1629370sOS
    public final void onSubscribe(Disposable disposable) {
        AbstractC1629230sOE abstractC1629230sOE = new AbstractC1629230sOE() { // from class: X.0sPt
            @Override // X.InterfaceC1629260sOH
            public final void onComplete() {
                this.b.b.lazySet(AutoDisposableHelper.DISPOSED);
                AutoDisposableHelper.dispose(this.b.a);
            }

            @Override // X.InterfaceC1629260sOH
            public final void onError(Throwable th) {
                this.b.b.lazySet(AutoDisposableHelper.DISPOSED);
                this.b.onError(th);
            }
        };
        if (C1630220sPp.LIZIZ(this.b, abstractC1629230sOE, C1630240sPr.class)) {
            this.d.onSubscribe(this);
            this.c.subscribe(abstractC1629230sOE);
            C1630220sPp.LIZIZ(this.a, disposable, C1630240sPr.class);
        }
    }

    public C1630240sPr(CompletableSource completableSource, InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        this.c = completableSource;
        this.d = interfaceC1629370sOS;
    }
}
