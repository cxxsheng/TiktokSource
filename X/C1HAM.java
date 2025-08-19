package X;

import java.util.concurrent.TimeUnit;
import rx.internal.subscriptions.SequentialSubscription;

/* renamed from: X.1HAM, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HAM {
    public static final long LIZ = TimeUnit.MINUTES.toNanos(Long.getLong("rx.scheduler.drift-tolerance", 15).longValue());

    public static SequentialSubscription LIZ(final C1HAL c1hal, final C1H48 c1h48, long j, long j2, TimeUnit timeUnit, final InterfaceC2357701HAv interfaceC2357701HAv) {
        final long nanos;
        final long nanos2 = timeUnit.toNanos(j2);
        if (interfaceC2357701HAv != null) {
            ((C1HAO) interfaceC2357701HAv).b.getClass();
            nanos = 0;
        } else {
            nanos = TimeUnit.MILLISECONDS.toNanos(c1hal.LIZ());
        }
        final long nanos3 = timeUnit.toNanos(j) + nanos;
        SequentialSubscription sequentialSubscription = new SequentialSubscription();
        final SequentialSubscription sequentialSubscription2 = new SequentialSubscription(sequentialSubscription);
        sequentialSubscription.replace(c1hal.LIZJ(new C1H48(nanos, nanos3, c1h48, sequentialSubscription2, interfaceC2357701HAv, c1hal, nanos2) { // from class: X.1HAN
            public long a;
            public long b;
            public long c;
            public final /* synthetic */ C1H48 d;
            public final /* synthetic */ SequentialSubscription e;
            public final /* synthetic */ InterfaceC2357701HAv f;
            public final /* synthetic */ C1HAL g;
            public final /* synthetic */ long h;

            /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
            @Override // X.C1H48
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void call() {
                /*
                    r12 = this;
                    X.1H48 r0 = r12.d
                    r0.call()
                    rx.internal.subscriptions.SequentialSubscription r0 = r12.e
                    boolean r0 = r0.isUnsubscribed()
                    if (r0 != 0) goto L47
                    X.1HAv r0 = r12.f
                    if (r0 == 0) goto L57
                    X.1HAO r0 = (X.C1HAO) r0
                    X.1HAQ r0 = r0.b
                    r0.getClass()
                    r4 = 0
                L1a:
                    long r10 = X.C1HAM.LIZ
                    long r6 = r4 + r10
                    long r1 = r12.b
                    int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                    r8 = 1
                    if (r0 < 0) goto L48
                    long r6 = r12.h
                    long r1 = r1 + r6
                    long r1 = r1 + r10
                    int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                    if (r0 >= 0) goto L48
                    long r2 = r12.c
                    long r0 = r12.a
                    long r0 = r0 + r8
                    r12.a = r0
                    long r0 = r0 * r6
                    long r2 = r2 + r0
                L37:
                    r12.b = r4
                    long r2 = r2 - r4
                    rx.internal.subscriptions.SequentialSubscription r4 = r12.e
                    X.1HAL r1 = r12.g
                    java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.NANOSECONDS
                    X.1H4p r0 = r1.LIZJ(r12, r2, r0)
                    r4.replace(r0)
                L47:
                    return
                L48:
                    long r6 = r12.h
                    long r2 = r4 + r6
                    long r0 = r12.a
                    long r0 = r0 + r8
                    r12.a = r0
                    long r6 = r6 * r0
                    long r0 = r2 - r6
                    r12.c = r0
                    goto L37
                L57:
                    java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
                    X.1HAL r0 = r12.g
                    long r0 = r0.LIZ()
                    long r4 = r2.toNanos(r0)
                    goto L1a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1HAN.call():void");
            }

            {
                this.d = c1h48;
                this.e = sequentialSubscription2;
                this.f = interfaceC2357701HAv;
                this.g = c1hal;
                this.h = nanos2;
                this.b = nanos;
                this.c = nanos3;
            }
        }, j, timeUnit));
        return sequentialSubscription2;
    }
}
