package X;

import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Function;

/* renamed from: X.0sUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633410sUy<T, K> extends AbstractC1633390sUw<T, T> implements InterfaceC1632290sTA<T> {
    public final Function<? super T, K> f;
    public final BiPredicate<? super K, ? super K> g;
    public K h;
    public boolean i;

    @Override // X.InterfaceC1630070sPa
    public final T poll() {
        while (true) {
            T tPoll = this.c.poll();
            if (tPoll == null) {
                return null;
            }
            K kApply = this.f.apply(tPoll);
            if (!this.i) {
                this.i = true;
                this.h = kApply;
                return tPoll;
            }
            if (!this.g.test(this.h, kApply)) {
                this.h = kApply;
                return tPoll;
            }
            this.h = kApply;
            if (this.e != 1) {
                this.b.request(1L);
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
            this.a.onNext(t2);
            return true;
        }
        try {
            K kApply = this.f.apply(t2);
            if (this.i) {
                boolean zTest = this.g.test(this.h, kApply);
                this.h = kApply;
                if (zTest) {
                    return false;
                }
            } else {
                this.i = true;
                this.h = kApply;
            }
            this.a.onNext(t2);
            return true;
        } catch (Throwable th) {
            LIZ(th);
            return true;
        }
    }

    public C1633410sUy(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, Function<? super T, K> function, BiPredicate<? super K, ? super K> biPredicate) {
        super(interfaceC1631510sRu);
        this.f = function;
        this.g = biPredicate;
    }
}
