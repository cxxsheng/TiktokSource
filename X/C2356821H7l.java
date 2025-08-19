package X;

import rx.Scheduler;
import rx.functions.Func0;
import rx.internal.operators.OperatorReplay;

/* renamed from: X.1H7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356821H7l implements Func0<InterfaceC2357091H8m<Object>> {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Scheduler c;

    @Override // rx.functions.Func0, java.util.concurrent.Callable
    public final Object call() {
        return new OperatorReplay.SizeAndTimeBoundReplayBuffer(this.a, this.b, this.c);
    }

    public C2356821H7l(int i, long j, Scheduler scheduler) {
        this.a = i;
        this.b = j;
        this.c = scheduler;
    }
}
