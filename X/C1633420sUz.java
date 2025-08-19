package X;

import io.reactivex.functions.Predicate;

/* renamed from: X.0sUz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633420sUz<T> extends AbstractC1633390sUw<T, T> implements InterfaceC1632290sTA<T> {
    public final Predicate<? super T> f;

    @Override // X.InterfaceC1630070sPa
    public final T poll() {
        InterfaceC1630650sQW<T> interfaceC1630650sQW = this.c;
        Predicate<? super T> predicate = this.f;
        while (true) {
            T tPoll = interfaceC1630650sQW.poll();
            if (tPoll == null) {
                return null;
            }
            if (predicate.test(tPoll)) {
                return tPoll;
            }
            if (this.e == 2) {
                interfaceC1630650sQW.request(1L);
            }
        }
    }

    @Override // X.InterfaceC1632100sSr
    public final int requestFusion(int i) {
        return LIZIZ(i);
    }

    @Override // X.InterfaceC1631510sRu
    public final void onNext(T t2) {
        if (!LIZJ(t2)) {
            this.b.request(1L);
        }
    }

    @Override // X.InterfaceC1632290sTA
    public final boolean LIZJ(T t2) throws Throwable {
        if (this.d) {
            return false;
        }
        if (this.e != 0) {
            this.a.onNext(null);
            return true;
        }
        try {
            boolean zTest = this.f.test(t2);
            if (zTest) {
                this.a.onNext(t2);
            }
            return zTest;
        } catch (Throwable th) {
            LIZ(th);
            return true;
        }
    }

    public C1633420sUz(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, Predicate<? super T> predicate) {
        super(interfaceC1631510sRu);
        this.f = predicate;
    }
}
