package X;

import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.CompletableSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C971010bGa<M> {
    public final Completable LIZ;
    public Function1<? super M, Unit> LIZIZ;
    public final Scheduler LIZJ;

    public C971010bGa(CompletableSubject onCleared, Function1 onDestroy) {
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        Intrinsics.checkNotNullParameter(onCleared, "onCleared");
        Intrinsics.checkNotNullParameter(onDestroy, "onDestroy");
        this.LIZ = onCleared;
        this.LIZIZ = onDestroy;
        this.LIZJ = schedulerMainThread;
    }
}
