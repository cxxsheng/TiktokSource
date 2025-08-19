package X;

import io.reactivex.Scheduler;
import io.reactivex.internal.operators.observable.ObservableReplay;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632710sTq<T> implements InterfaceC1632750sTu<T> {
    public final int LIZ;
    public final long LIZIZ;
    public final TimeUnit LIZJ;
    public final Scheduler LIZLLL;

    @Override // X.InterfaceC1632750sTu
    public final InterfaceC1632720sTr<T> call() {
        return new ObservableReplay.SizeAndTimeBoundReplayBuffer(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
    }

    public C1632710sTq(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = timeUnit;
        this.LIZLLL = scheduler;
    }
}
