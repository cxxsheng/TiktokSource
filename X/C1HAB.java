package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.operators.OnSubscribeJoin;

/* JADX INFO: Add missing generic type declarations: [TRight] */
/* renamed from: X.1HAB, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HAB<TRight> extends Subscriber<TRight> {
    public final /* synthetic */ OnSubscribeJoin.ResultSink a;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        boolean z;
        synchronized (this.a) {
            OnSubscribeJoin.ResultSink resultSink = this.a;
            z = true;
            resultSink.rightDone = true;
            if (!resultSink.leftDone && !resultSink.rightMap.isEmpty()) {
                z = false;
            }
        }
        if (z) {
            this.a.subscriber.onCompleted();
            this.a.subscriber.unsubscribe();
        } else {
            this.a.group.LIZIZ(this);
        }
    }

    public C1HAB(OnSubscribeJoin.ResultSink resultSink) {
        this.a = resultSink;
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.a.subscriber.onError(th);
        this.a.subscriber.unsubscribe();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(TRight tright) {
        final int i;
        int i2;
        synchronized (this.a) {
            OnSubscribeJoin.ResultSink resultSink = this.a;
            i = resultSink.rightId;
            resultSink.rightId = i + 1;
            resultSink.rightMap.put(Integer.valueOf(i), tright);
            i2 = this.a.leftId;
        }
        this.a.group.LIZ(new C2357211H8y());
        try {
            Observable observable = (Observable) OnSubscribeJoin.this.d.call(tright);
            InterfaceC2356081H4p interfaceC2356081H4p = new Subscriber<TRightDuration>(i) { // from class: X.1HAF
                public final int a;
                public boolean b = true;

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    if (this.b) {
                        boolean z = false;
                        this.b = false;
                        C1HAB c1hab = this.c;
                        int i3 = this.a;
                        synchronized (c1hab.a) {
                            if (c1hab.a.rightMap.remove(Integer.valueOf(i3)) != null && c1hab.a.rightMap.isEmpty() && c1hab.a.rightDone) {
                                z = true;
                            }
                        }
                        if (z) {
                            c1hab.a.subscriber.onCompleted();
                            c1hab.a.subscriber.unsubscribe();
                        } else {
                            c1hab.a.group.LIZIZ(this);
                        }
                    }
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(TRightDuration trightduration) {
                    onCompleted();
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th) {
                    this.c.onError(th);
                }

                {
                    this.a = i;
                }
            };
            this.a.group.LIZ(interfaceC2356081H4p);
            observable.unsafeSubscribe(interfaceC2356081H4p);
            ArrayList arrayList = new ArrayList();
            synchronized (this.a) {
                OnSubscribeJoin.ResultSink resultSink2 = this.a;
                resultSink2.leftMap();
                Iterator it = resultSink2.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((Integer) entry.getKey()).intValue() < i2) {
                        arrayList.add(entry.getValue());
                    }
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                this.a.subscriber.onNext(OnSubscribeJoin.this.e.call(it2.next(), tright));
            }
        } catch (Throwable th) {
            Exceptions.throwOrReport(th, this);
        }
    }
}
