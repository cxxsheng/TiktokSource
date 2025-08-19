package X;

import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;

/* renamed from: X.0sVQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633690sVQ<T, U extends Collection<? super T>, B> extends AbstractC1630430sQA<B> {
    public final C1633620sVJ<T, U, B> b;
    public boolean c;

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.LJI();
    }

    public C1633690sVQ(C1633620sVJ<T, U, B> c1633620sVJ) {
        this.b = c1633620sVJ;
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.c) {
            RxJavaPlugins.LIZJ(th);
        } else {
            this.c = true;
            this.b.onError(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(B b) {
        if (this.c) {
            return;
        }
        this.c = true;
        dispose();
        this.b.LJI();
    }
}
