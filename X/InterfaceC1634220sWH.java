package X;

import io.reactivex.subjects.ReplaySubject;

/* renamed from: X.0sWH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1634220sWH<T> {
    void add(T t2);

    void addFinal(Object obj);

    boolean compareAndSet(Object obj, Object obj2);

    Object get();

    T getValue();

    void replay(ReplaySubject.ReplayDisposable<T> replayDisposable);

    int size();

    void trimHead();
}
