package X;

import java.util.ArrayList;
import java.util.List;
import rx.Subscriber;

/* renamed from: X.1H2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355651H2y<T> extends Subscriber<T> {
    public final Subscriber<? super List<T>> a;
    public final int b;
    public List<T> c;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        List<T> list = this.c;
        if (list != null) {
            this.a.onNext(list);
        }
        this.a.onCompleted();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.c = null;
        this.a.onError(th);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        List arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList(this.b);
            this.c = arrayList;
        }
        arrayList.add(t2);
        if (arrayList.size() == this.b) {
            this.c = null;
            this.a.onNext(arrayList);
        }
    }

    public C2355651H2y(Subscriber<? super List<T>> subscriber, int i) {
        this.a = subscriber;
        this.b = i;
        request(0L);
    }
}
