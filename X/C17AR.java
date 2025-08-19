package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS144S0100000_4;
import Y.AObjectS146S0100000_6;
import Y.AObjectS325S0200000_6;
import Y.AObjectS332S0100000_43;
import Y.AObjectS345S0200000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17AR, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17AR {
    public static final <T> Observable<T> LIZ(Observable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        Observable<T> observableSubscribeOn = observable.subscribeOn(schedulerIo);
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        Observable<T> observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static final <T> Disposable LJIIIIZZ(NextLiveData<T> nextLiveData, Function1<? super T, Unit> onChange) {
        Intrinsics.checkNotNullParameter(nextLiveData, "<this>");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        return LIZJ(nextLiveData, onChange);
    }

    public static final <T> T LIZIZ(List<? extends T> list, int i) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i >= 0 && i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    public static final <T> Disposable LIZLLL(LiveData<T> liveData, final Function1<? super T, Unit> onChange) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        Observer<T> observer = new Observer<T>() { // from class: X.022A
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t2) {
                onChange.invoke(t2);
            }
        };
        liveData.observeForever(observer);
        return Disposables.INSTANCE.fromAction(new AObjectS345S0200000_43(liveData, observer, 30));
    }

    public static Disposable LJII(NextLiveData nextLiveData, Function0 onChange) {
        Intrinsics.checkNotNullParameter(nextLiveData, "<this>");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        return LJ(nextLiveData, false, new AObjectS332S0100000_43(onChange, (Function0<Unit>) 277));
    }

    public static final Disposable LIZJ(NextLiveData nextLiveData, Function1 onChange) {
        Intrinsics.checkNotNullParameter(nextLiveData, "<this>");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        AObjectS144S0100000_4 aObjectS144S0100000_4 = new AObjectS144S0100000_4(onChange, 282);
        nextLiveData.observeForever(aObjectS144S0100000_4, true);
        return Disposables.INSTANCE.fromAction(new AObjectS345S0200000_43(nextLiveData, aObjectS144S0100000_4, 31));
    }

    public static final <T> Disposable LJFF(LiveData<T> liveData, Function0<Unit> onChange) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        AObjectS146S0100000_6 aObjectS146S0100000_6 = new AObjectS146S0100000_6(onChange, 142);
        liveData.observeForever(aObjectS146S0100000_6);
        return Disposables.INSTANCE.fromAction(new AObjectS325S0200000_6(liveData, aObjectS146S0100000_6, 2));
    }

    public static final <T> Disposable LJI(PublishSubject<T> publishSubject, Function0<Unit> onChange) {
        Intrinsics.checkNotNullParameter(publishSubject, "<this>");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        Disposable disposableSubscribe = publishSubject.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(onChange, (Function0<Unit>) 276), 541));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public static final <T> Disposable LJ(MutableLiveData<T> mutableLiveData, boolean z, Function1<? super T, Unit> onChange) {
        T value;
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        AObjectS146S0100000_6 aObjectS146S0100000_6 = new AObjectS146S0100000_6(onChange, 141);
        mutableLiveData.observeForever(aObjectS146S0100000_6);
        if (z && (value = mutableLiveData.getValue()) != null) {
            aObjectS146S0100000_6.onChanged(value);
        }
        return Disposables.INSTANCE.fromAction(new AObjectS325S0200000_6(mutableLiveData, aObjectS146S0100000_6, 1));
    }
}
