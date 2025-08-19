package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* renamed from: X.0sbF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1637300sbF<T> implements Disposable, Callback<T> {
    public final Call<?> a;
    public final Observer<? super Response<T>> b;
    public volatile boolean c;
    public boolean d;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c = true;
        this.a.cancel();
    }

    public C1637300sbF(Call<?> call, Observer<? super Response<T>> observer) {
        this.a = call;
        this.b = observer;
    }

    @Override // retrofit2.Callback
    public final void onFailure(Call<T> call, Throwable th) throws Throwable {
        if (call.isCanceled()) {
            return;
        }
        try {
            this.b.onError(th);
        } catch (Throwable th2) {
            C19882812k3.LIZ(th2);
            RxJavaPlugins.LIZJ(new CompositeException(th, th2));
        }
    }

    @Override // retrofit2.Callback
    public final void onResponse(Call<T> call, Response<T> response) throws Throwable {
        if (this.c) {
            return;
        }
        try {
            this.b.onNext(response);
            if (!this.c) {
                this.d = true;
                this.b.onComplete();
            }
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            if (this.d) {
                RxJavaPlugins.LIZJ(th);
                return;
            }
            if (this.c) {
                return;
            }
            try {
                this.b.onError(th);
            } catch (Throwable th2) {
                C19882812k3.LIZ(th2);
                RxJavaPlugins.LIZJ(new CompositeException(th, th2));
            }
        }
    }
}
