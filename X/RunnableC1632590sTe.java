package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0sTe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1632590sTe implements Runnable {
    public CallbackRunnable _d_p;
    public final AtomicBoolean a;
    public final CompositeDisposable b;
    public final InterfaceC1629260sOH c;
    public final /* synthetic */ C1632580sTd d;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.compareAndSet(false, true)) {
            this.b.clear();
            CompletableSource completableSource = this.d.e;
            if (completableSource == null) {
                InterfaceC1629260sOH interfaceC1629260sOH = this.c;
                C1632580sTd c1632580sTd = this.d;
                interfaceC1629260sOH.onError(new TimeoutException(ExceptionHelper.timeoutMessage(c1632580sTd.b, c1632580sTd.c)));
                return;
            }
            completableSource.subscribe(new InterfaceC1629260sOH() { // from class: X.0sTf
                @Override // X.InterfaceC1629260sOH
                public final void onComplete() {
                    this.a.b.dispose();
                    this.a.c.onComplete();
                }

                @Override // X.InterfaceC1629260sOH
                public final void onSubscribe(Disposable disposable) {
                    this.a.b.add(disposable);
                }

                @Override // X.InterfaceC1629260sOH
                public final void onError(Throwable th) {
                    this.a.b.dispose();
                    this.a.c.onError(th);
                }
            });
        }
    }

    public RunnableC1632590sTe(C1632580sTd c1632580sTd, AtomicBoolean atomicBoolean, CompositeDisposable compositeDisposable, InterfaceC1629260sOH interfaceC1629260sOH) {
        this.d = c1632580sTd;
        this.a = atomicBoolean;
        this.b = compositeDisposable;
        this.c = interfaceC1629260sOH;
    }
}
