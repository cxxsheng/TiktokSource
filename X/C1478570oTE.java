package X;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.PublishSubject;

/* renamed from: X.0oTE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478570oTE {
    public static volatile C1478570oTE LIZIZ;
    public final AbstractC1633080sUR<Object> LIZ = PublishSubject.create().toSerialized();

    public static C1478570oTE LIZ() {
        if (LIZIZ == null) {
            synchronized (C1478570oTE.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1478570oTE();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZIZ(Object obj) {
        this.LIZ.onNext(obj);
    }

    public final <T> Observable<T> LIZJ(Class<T> cls) {
        return this.LIZ.ofType(cls).observeOn(AndroidSchedulers.mainThread());
    }
}
