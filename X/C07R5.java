package X;

import Y.AObjectS143S0100000_3;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.PublishSubject;

/* renamed from: X.07R5, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07R5 {
    public static volatile C07R5 LIZIZ;
    public static volatile int LIZJ;
    public final PublishSubject<Boolean> LIZ;

    public C07R5() {
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        this.LIZ = publishSubjectCreate;
        publishSubjectCreate.observeOn(AndroidSchedulers.mainThread());
        C1866907Cu.LIZIZ().LIZ.observeForever(new AObjectS143S0100000_3(this, 0));
    }

    public static C07R5 LIZ() {
        if (LIZIZ == null) {
            synchronized (C07R5.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C07R5();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZIZ() {
        PublishSubject<Boolean> publishSubject = this.LIZ;
        boolean z = true;
        if (LIZJ <= 0) {
            C1866907Cu.LIZIZ().getClass();
            if (C1866907Cu.LIZJ <= 0) {
                z = false;
            }
        }
        publishSubject.onNext(Boolean.valueOf(z));
    }
}
