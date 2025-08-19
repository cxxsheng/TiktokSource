package X;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.observers.LambdaObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14LU, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14LU implements Disposable {
    public final C143W a;
    public LambdaObserver b;
    public LambdaObserver c;
    public final /* synthetic */ C14LT d;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        LambdaObserver lambdaObserver = this.b;
        if (lambdaObserver != null) {
            return lambdaObserver.isDisposed();
        }
        return true;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        LambdaObserver lambdaObserver = this.b;
        if (lambdaObserver != null) {
            C14LT c14lt = this.d;
            lambdaObserver.dispose();
            c14lt.d.remove(lambdaObserver);
        }
        this.b = null;
        LambdaObserver lambdaObserver2 = this.c;
        if (lambdaObserver2 != null) {
            C14LT c14lt2 = this.d;
            lambdaObserver2.dispose();
            c14lt2.d.remove(lambdaObserver2);
        }
        this.c = null;
        this.d.LJFF(this, true);
    }

    public C14LU(C14LT c14lt, C143W config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.d = c14lt;
        this.a = config;
    }
}
