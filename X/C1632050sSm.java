package X;

import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.0sSm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632050sSm extends CountDownLatch implements Consumer<Throwable>, Action {
    public Throwable a;

    @Override // io.reactivex.functions.Action
    public final void run() {
        countDown();
    }

    public C1632050sSm() {
        super(1);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Throwable th) {
        this.a = th;
        countDown();
    }
}
