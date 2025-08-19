package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17wu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21236517wu {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public long LJ;
    public Disposable LJFF;
    public boolean LJI;
    public boolean LJII;

    public final void LIZ() {
        this.LJII = false;
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final boolean LIZIZ(MotionEvent event, View v) {
        final int i;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            this.LJ = 0L;
            this.LJI = false;
            if (C1638080scV.LJ()) {
                i = 150;
            } else {
                i = 100;
            }
            ObservableCompat observableCompat = ObservableCompat.LIZ;
            long j = i;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            observableCompat.getClass();
            ObservableCompat.LIZ(j, j, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Long>() { // from class: X.17wv
                @Override // io.reactivex.Observer
                public final void onComplete() {
                    this.a.LIZ();
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.a.LIZ();
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.LJFF = d;
                }

                @Override // io.reactivex.Observer
                public final void onNext(Long l) {
                    l.longValue();
                    C21236517wu c21236517wu = this.a;
                    long j2 = c21236517wu.LJ + i;
                    c21236517wu.LJ = j2;
                    if (j2 >= 500) {
                        if (!c21236517wu.LJII) {
                            c21236517wu.LJII = true;
                            c21236517wu.LIZIZ.invoke();
                        } else {
                            c21236517wu.LIZJ.invoke();
                        }
                    }
                }
            });
            return true;
        }
        if (this.LJI) {
            return false;
        }
        if (event.getAction() == 2 && this.LJ >= 500) {
            float x = event.getX();
            float y = event.getY();
            if (x < 0.0f || x > v.getWidth() || y < 0.0f || y > v.getHeight()) {
                this.LJI = true;
                this.LIZLLL.invoke();
                LIZ();
                return true;
            }
        }
        if (event.getAction() == 1) {
            if (this.LJ < 500) {
                this.LIZ.invoke();
                this.LJI = true;
                LIZ();
                return true;
            }
            this.LJI = true;
            this.LIZLLL.invoke();
            LIZ();
            return true;
        }
        if (event.getAction() == 3) {
            LIZ();
        }
        return false;
    }

    public C21236517wu(Function0 singleClickAction, Function0 longClickAction, Function0 longClickContinueAction, Function0 longClickFinishAction) {
        Intrinsics.checkNotNullParameter(singleClickAction, "singleClickAction");
        Intrinsics.checkNotNullParameter(longClickAction, "longClickAction");
        Intrinsics.checkNotNullParameter(longClickContinueAction, "longClickContinueAction");
        Intrinsics.checkNotNullParameter(longClickFinishAction, "longClickFinishAction");
        this.LIZ = singleClickAction;
        this.LIZIZ = longClickAction;
        this.LIZJ = longClickContinueAction;
        this.LIZLLL = longClickFinishAction;
        this.LJI = true;
    }
}
