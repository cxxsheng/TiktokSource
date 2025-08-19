package X;

import rx.Notification;
import rx.Observable;

/* renamed from: X.1H6j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356541H6j implements InterfaceC2214731BfQ<Observable<? extends Notification<?>>, Observable<?>> {
    public final long a;

    public C2356541H6j(long j) {
        this.a = j;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Observable<?> call(Observable<? extends Notification<?>> observable) {
        return observable.map(new InterfaceC2214731BfQ<Notification<?>, Notification<?>>() { // from class: X.1H6k
            public int a;

            @Override // X.InterfaceC2214731BfQ
            public final Notification<?> call(Notification<?> notification) {
                long j = this.b.a;
                if (j != 0) {
                    int i = this.a + 1;
                    this.a = i;
                    if (i <= j) {
                        return new Notification<>(Notification.Kind.OnNext, Integer.valueOf(i), null);
                    }
                    return notification;
                }
                return notification;
            }
        }).dematerialize();
    }
}
