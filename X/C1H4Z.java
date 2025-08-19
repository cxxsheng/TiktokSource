package X;

import rx.Subscriber;

/* renamed from: X.1H4Z, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H4Z implements C1H48 {
    public final /* synthetic */ Subscriber a;
    public final /* synthetic */ C1H4Y b;

    @Override // X.C1H48
    public final void call() {
        final C1HAL c1halCreateWorker = this.b.a.createWorker();
        c1halCreateWorker.LIZIZ(new C1H48() { // from class: X.1H4a
            @Override // X.C1H48
            public final void call() {
                this.b.a.unsubscribe();
                c1halCreateWorker.unsubscribe();
            }
        });
    }

    public C1H4Z(C1H4Y c1h4y, C2355641H2x c2355641H2x) {
        this.b = c1h4y;
        this.a = c2355641H2x;
    }
}
