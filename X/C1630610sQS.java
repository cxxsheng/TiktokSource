package X;

import io.reactivex.CompletableSource;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import io.reactivex.internal.operators.single.SingleToObservable;
import java.util.concurrent.Callable;

/* renamed from: X.0sQS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630610sQS {
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZ(Observable observable, Function function, InterfaceC1629260sOH interfaceC1629260sOH) throws Throwable {
        if (observable instanceof Callable) {
            try {
                Object objCall = ((Callable) observable).call();
                if (objCall != null) {
                    Object objApply = function.apply(objCall);
                    ObjectHelper.requireNonNull(objApply, "The mapper returned a null CompletableSource");
                    CompletableSource completableSource = (CompletableSource) objApply;
                    if (completableSource != null) {
                        completableSource.subscribe(interfaceC1629260sOH);
                        return true;
                    }
                }
                EmptyDisposable.complete(interfaceC1629260sOH);
                return true;
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                EmptyDisposable.error(th, interfaceC1629260sOH);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZIZ(Observable observable, Function function, Observer observer) throws Throwable {
        if (observable instanceof Callable) {
            try {
                Object objCall = ((Callable) observable).call();
                if (objCall != null) {
                    Object objApply = function.apply(objCall);
                    ObjectHelper.requireNonNull(objApply, "The mapper returned a null MaybeSource");
                    MaybeSource maybeSource = (MaybeSource) objApply;
                    if (maybeSource != null) {
                        maybeSource.LIZLLL(MaybeToObservable.LIZJ(observer));
                        return true;
                    }
                }
                EmptyDisposable.complete((Observer<?>) observer);
                return true;
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                EmptyDisposable.error(th, (Observer<?>) observer);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZJ(Observable observable, Function function, Observer observer) throws Throwable {
        if (observable instanceof Callable) {
            try {
                Object objCall = ((Callable) observable).call();
                if (objCall != null) {
                    Object objApply = function.apply(objCall);
                    ObjectHelper.requireNonNull(objApply, "The mapper returned a null SingleSource");
                    SingleSource singleSource = (SingleSource) objApply;
                    if (singleSource != null) {
                        singleSource.subscribe(SingleToObservable.LIZJ(observer));
                        return true;
                    }
                }
                EmptyDisposable.complete((Observer<?>) observer);
                return true;
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                EmptyDisposable.error(th, (Observer<?>) observer);
                return true;
            }
        }
        return false;
    }
}
