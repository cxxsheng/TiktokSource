package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.operators.OnSubscribeJoin;

/* JADX INFO: Add missing generic type declarations: [TLeft] */
/* renamed from: X.1HAC, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HAC<TLeft> extends Subscriber<TLeft> {
    public final /* synthetic */ OnSubscribeJoin.ResultSink a;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        boolean z;
        synchronized (this.a) {
            OnSubscribeJoin.ResultSink resultSink = this.a;
            z = true;
            resultSink.leftDone = true;
            if (!resultSink.rightDone) {
                resultSink.leftMap();
                if (!resultSink.isEmpty()) {
                    z = false;
                }
            }
        }
        if (z) {
            this.a.subscriber.onCompleted();
            this.a.subscriber.unsubscribe();
        } else {
            this.a.group.LIZIZ(this);
        }
    }

    public C1HAC(OnSubscribeJoin.ResultSink resultSink) {
        this.a = resultSink;
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.a.subscriber.onError(th);
        this.a.subscriber.unsubscribe();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(TLeft tleft) {
        final int i;
        OnSubscribeJoin.ResultSink resultSink;
        int i2;
        synchronized (this.a) {
            OnSubscribeJoin.ResultSink resultSink2 = this.a;
            i = resultSink2.leftId;
            resultSink2.leftId = i + 1;
            resultSink2.leftMap();
            resultSink2.put(Integer.valueOf(i), tleft);
            resultSink = this.a;
            i2 = resultSink.rightId;
        }
        try {
            Observable observable = (Observable) OnSubscribeJoin.this.c.call(tleft);
            InterfaceC2356081H4p interfaceC2356081H4p = new Subscriber<TLeftDuration>(i) { // from class: X.1HAE
                public final int a;
                public boolean b = true;

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    if (this.b) {
                        boolean z = false;
                        this.b = false;
                        C1HAC c1hac = this.c;
                        int i3 = this.a;
                        synchronized (c1hac.a) {
                            OnSubscribeJoin.ResultSink resultSink3 = c1hac.a;
                            resultSink3.leftMap();
                            if (resultSink3.remove(Integer.valueOf(i3)) != 0) {
                                OnSubscribeJoin.ResultSink resultSink4 = c1hac.a;
                                resultSink4.leftMap();
                                if (resultSink4.isEmpty() && c1hac.a.leftDone) {
                                    z = true;
                                }
                            }
                        }
                        if (z) {
                            c1hac.a.subscriber.onCompleted();
                            c1hac.a.subscriber.unsubscribe();
                        } else {
                            c1hac.a.group.LIZIZ(this);
                        }
                    }
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(TLeftDuration tleftduration) {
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
                for (Map.Entry entry : this.a.rightMap.entrySet()) {
                    if (((Integer) entry.getKey()).intValue() < i2) {
                        arrayList.add(entry.getValue());
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.a.subscriber.onNext(OnSubscribeJoin.this.e.call(tleft, it.next()));
            }
        } catch (Throwable th) {
            Exceptions.throwOrReport(th, this);
        }
    }
}
