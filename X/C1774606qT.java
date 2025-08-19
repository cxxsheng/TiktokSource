package X;

import Y.AObjectS143S0100000_3;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.PublishSubject;

/* renamed from: X.06qT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1774606qT {
    public static volatile C1774606qT LIZJ;
    public static volatile int LIZLLL;
    public final PublishSubject<Boolean> LIZ;
    public final Observable<Boolean> LIZIZ;

    public static C1774606qT LIZIZ() {
        if (LIZJ == null) {
            synchronized (C1774606qT.class) {
                if (LIZJ == null) {
                    LIZJ = new C1774606qT();
                }
            }
        }
        return LIZJ;
    }

    public static boolean LIZJ() {
        if (LIZLLL <= 0) {
            C07F3.LIZLLL().getClass();
            if (!C07F3.LJ()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void LIZ() {
        LIZLLL++;
        this.LIZ.onNext(Boolean.valueOf(LIZJ()));
    }

    public final void LIZLLL() {
        LIZLLL--;
        if (LIZLLL < 0) {
            LIZLLL = 0;
        }
        if (LIZLLL == 0) {
            this.LIZ.onNext(Boolean.valueOf(LIZJ()));
        }
    }

    public C1774606qT() {
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        this.LIZ = publishSubjectCreate;
        this.LIZIZ = publishSubjectCreate.observeOn(AndroidSchedulers.mainThread());
        C07F3.LIZLLL().LIZ.observeForever(new AObjectS143S0100000_3(this, 18));
    }
}
