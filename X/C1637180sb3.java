package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sb3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1637180sb3<T> implements Disposable, Callback<T> {
    public final Call<?> a;
    public final Observer<? super SsResponse<T>> b;
    public boolean c;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a.cancel();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.isCanceled();
    }

    public C1637180sb3(Call<?> call, Observer<? super SsResponse<T>> observer) {
        this.a = call;
        this.b = observer;
    }

    @Override // com.bytedance.retrofit2.Callback
    public final void onFailure(Call<T> call, Throwable th) throws Throwable {
        if (call.isCanceled()) {
            return;
        }
        try {
            this.b.onError(th);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ne.rxj.cal7", "ofai1", "java/lang/Throwable", ProfileManager.VERSION);
            C19882812k3.LIZ(th2);
            RxJavaPlugins.LIZJ(new CompositeException(th, th2));
        }
    }

    @Override // com.bytedance.retrofit2.Callback
    public final void onResponse(Call<T> call, SsResponse<T> ssResponse) throws Throwable {
        if (call.isCanceled()) {
            return;
        }
        try {
            this.b.onNext(ssResponse);
            if (!call.isCanceled()) {
                this.c = true;
                this.b.onComplete();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ne.rxj.cal7", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
            if (this.c) {
                RxJavaPlugins.LIZJ(th);
                return;
            }
            if (call.isCanceled()) {
                return;
            }
            try {
                this.b.onError(th);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ne.rxj.cal7", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                C19882812k3.LIZ(th2);
                RxJavaPlugins.LIZJ(new CompositeException(th, th2));
            }
        }
    }
}
