package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sOB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629200sOB<T> implements Observer<T>, Disposable {
    public final Observer<? super T> a;
    public final Consumer<? super Disposable> b;
    public final Action c;
    public Disposable d;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        Disposable disposable = this.d;
        if (disposable == null) {
            return true;
        }
        return disposable.isDisposed();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        Disposable disposable = this.d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (disposable != disposableHelper) {
            this.d = disposableHelper;
            this.a.onComplete();
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() throws Throwable {
        Disposable disposable = this.d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (disposable != disposableHelper) {
            this.d = disposableHelper;
            if (disposable != null) {
                disposable.dispose();
            }
            try {
                this.c.run();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.flu6.rxj.DisposableLambdaObserver", "dispose", "java/lang/Throwable", ProfileManager.VERSION);
                C19882812k3.LIZ(th);
                RxJavaPlugins.LIZJ(th);
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        this.a.onNext(t2);
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        Disposable disposable = this.d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (disposable != disposableHelper) {
            this.d = disposableHelper;
            this.a.onError(t2);
        } else {
            RxJavaPlugins.LIZJ(t2);
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable d) throws Throwable {
        Intrinsics.checkNotNullParameter(d, "d");
        if (DisposableHelper.validate(this.d, d)) {
            this.d = d;
            this.a.onSubscribe(this);
        }
        try {
            this.b.accept(d);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.flu6.rxj.DisposableLambdaObserver", "onSubscribe", "java/lang/Throwable", ProfileManager.VERSION);
            C19882812k3.LIZ(th);
            d.dispose();
            this.d = DisposableHelper.DISPOSED;
            EmptyDisposable.error(th, this.a);
        }
    }

    public C1629200sOB(Observer<? super T> downstream, Consumer<? super Disposable> onSubscribe, Action onDispose) {
        Intrinsics.checkNotNullParameter(downstream, "downstream");
        Intrinsics.checkNotNullParameter(onSubscribe, "onSubscribe");
        Intrinsics.checkNotNullParameter(onDispose, "onDispose");
        this.a = downstream;
        this.b = onSubscribe;
        this.c = onDispose;
    }
}
