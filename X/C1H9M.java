package X;

import java.util.ArrayList;
import rx.Observable;
import rx.exceptions.Exceptions;
import rx.internal.operators.NotificationLite;
import rx.subjects.SubjectSubscriptionManager;

/* renamed from: X.1H9M, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H9M<T> extends C1H4E<T, T> {
    public static final Object[] b = new Object[0];
    public final SubjectSubscriptionManager<T> a;

    public static <T> C1H9M<T> LIZ() {
        final SubjectSubscriptionManager subjectSubscriptionManager = new SubjectSubscriptionManager();
        C1H4I<C1H9N<T>> c1h4i = (C1H4I<C1H9N<T>>) new C1H4I<C1H9N<Object>>() { // from class: X.1H9P
            @Override // X.C1H4I
            public final void call(C1H9N<Object> c1h9n) throws Throwable {
                C1H9N<Object> c1h9n2 = c1h9n;
                Object latest = subjectSubscriptionManager.getLatest();
                synchronized (c1h9n2) {
                    if (c1h9n2.b && !c1h9n2.c) {
                        boolean z = false;
                        c1h9n2.b = false;
                        if (latest != null) {
                            z = true;
                        }
                        c1h9n2.c = z;
                        if (latest != null) {
                            c1h9n2.LIZ(latest);
                        }
                    }
                }
            }
        };
        subjectSubscriptionManager.onAdded = c1h4i;
        subjectSubscriptionManager.onTerminated = c1h4i;
        return new C1H9M<>(subjectSubscriptionManager, subjectSubscriptionManager);
    }

    @Override // X.InterfaceC2355561H2p
    public final void onCompleted() {
        if (this.a.getLatest() == null || this.a.active) {
            Object obj = NotificationLite.LIZ;
            for (C1H9N<T> c1h9n : this.a.terminate(obj)) {
                c1h9n.LIZIZ(obj);
            }
        }
    }

    @Override // X.InterfaceC2355561H2p
    public final void onError(Throwable th) throws Throwable {
        if (this.a.getLatest() == null || this.a.active) {
            Object objLIZIZ = NotificationLite.LIZIZ(th);
            ArrayList arrayList = null;
            for (C1H9N<T> c1h9n : this.a.terminate(objLIZIZ)) {
                try {
                    c1h9n.LIZIZ(objLIZIZ);
                } catch (Throwable th2) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th2);
                }
            }
            Exceptions.throwIfAny(arrayList);
        }
    }

    @Override // X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        if (this.a.getLatest() == null || this.a.active) {
            if (t2 == null) {
                t2 = (T) NotificationLite.LIZIZ;
            }
            for (C1H9N<T> c1h9n : this.a.next(t2)) {
                c1h9n.LIZIZ(t2);
            }
        }
    }

    public C1H9M(Observable.OnSubscribe<T> onSubscribe, SubjectSubscriptionManager<T> subjectSubscriptionManager) {
        super(onSubscribe);
        this.a = subjectSubscriptionManager;
    }
}
