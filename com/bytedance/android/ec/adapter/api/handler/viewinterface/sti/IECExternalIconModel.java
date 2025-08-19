package com.bytedance.android.ec.adapter.api.handler.viewinterface.sti;

import android.view.View;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class IECExternalIconModel<STATE> implements Disposable {
    public Function0<Unit> activateIcon;
    public Function0<Unit> clearCountDown;
    public Function0<Long> countDownMsGetter;
    public Function0<? extends Observable<Long>> countDownObservableGetter;
    public Function0<Long> countDownSecGetter;
    public Function0<Unit> funChangeTempWidth;
    public Function1<? super Integer, Long> funGetTempShowTime;
    public Function2<? super Integer, ? super Long, Integer> funRegisterShowTempState;
    public Function0<Unit> funShowNormalState;
    public Function1<? super Integer, IECExternalEntryView> inflateEntryView;
    public Function1<? super STATE, Unit> moveToState;
    public Function4<? super Long, ? super STATE, ? super Long, ? super Function1<? super Long, String>, Unit> startCountDown;
    public Function0<? extends STATE> stateGetter;

    public abstract void applyState(STATE state, STATE state2, IECExternalIconTemplate iECExternalIconTemplate);

    public abstract IECExternalEntryView getEntryViewForState(STATE state, STATE state2);

    public abstract STATE getInitialState();

    public abstract int getTypeId();

    public abstract IECExternalIconTemplate getViewForState(STATE state);

    public abstract void onClick();

    public void onCreate() {
    }

    public void onDestroy() {
    }

    public void onEntryEvent(View entryView, IECExternalEntryEvent event) {
        Intrinsics.checkNotNullParameter(entryView, "entryView");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void onHideTempState() {
    }

    public void onShowTempState(int i) {
    }

    public final void changeTempWidth() {
        Function0<Unit> function0 = this.funChangeTempWidth;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void showNormalState() {
        Function0<Unit> function0 = this.funShowNormalState;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void activateIcon() {
        Function0<Unit> function0 = this.activateIcon;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activateIcon");
            function0 = null;
        }
        function0.invoke();
    }

    public final void clearCountDown() {
        Function0<Unit> function0 = this.clearCountDown;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearCountDown");
            function0 = null;
        }
        function0.invoke();
    }

    public final STATE getCurrentState() {
        Function0<? extends STATE> function0 = this.stateGetter;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateGetter");
            function0 = null;
        }
        return function0.invoke();
    }

    public final Long getCountDownMs() {
        Function0<Long> function0 = this.countDownMsGetter;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownMsGetter");
            function0 = null;
        }
        return function0.invoke();
    }

    public final Observable<Long> getCountDownObservable() {
        Function0<? extends Observable<Long>> function0 = this.countDownObservableGetter;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownObservableGetter");
            function0 = null;
        }
        return function0.invoke();
    }

    public final Long getCountDownSec() {
        Function0<Long> function0 = this.countDownSecGetter;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownSecGetter");
            function0 = null;
        }
        return function0.invoke();
    }

    public final long getTempShowTime(int i) {
        Function1<? super Integer, Long> function1 = this.funGetTempShowTime;
        if (function1 != null) {
            return function1.invoke(Integer.valueOf(i)).longValue();
        }
        return -1L;
    }

    public final IECExternalEntryView inflateEntryView(int i) {
        Function1<? super Integer, IECExternalEntryView> function1 = this.inflateEntryView;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflateEntryView");
            function1 = null;
        }
        return function1.invoke(Integer.valueOf(i));
    }

    public final void moveToState(STATE state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Function1<? super STATE, Unit> function1 = this.moveToState;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moveToState");
            function1 = null;
        }
        function1.invoke(state);
    }

    public final int registerShowTempState(int i, long j) {
        Function2<? super Integer, ? super Long, Integer> function2 = this.funRegisterShowTempState;
        if (function2 != null) {
            return function2.invoke(Integer.valueOf(i), Long.valueOf(j)).intValue();
        }
        return -1;
    }

    public final void startCountDown(long j, STATE state, long j2, Function1<? super Long, String> function1) {
        Function4<? super Long, ? super STATE, ? super Long, ? super Function1<? super Long, String>, Unit> function4 = this.startCountDown;
        if (function4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startCountDown");
            function4 = null;
        }
        function4.invoke(Long.valueOf(j), state, Long.valueOf(j2), function1);
    }

    public final void injectCallStub(Function0<Unit> activateIcon, Function1<? super STATE, Unit> moveToState, Function1<? super Integer, IECExternalEntryView> inflateEntryView, Function0<? extends STATE> stateGetter, Function0<Long> countDownSecGetter, Function0<Long> countDownMsGetter, Function0<? extends Observable<Long>> countDownObservableGetter, Function0<Unit> clearCountDown, Function4<? super Long, ? super STATE, ? super Long, ? super Function1<? super Long, String>, Unit> startCountDown, Function2<? super Integer, ? super Long, Integer> function2, Function0<Unit> function0, Function0<Unit> function02, Function1<? super Integer, Long> function1) {
        Intrinsics.checkNotNullParameter(activateIcon, "activateIcon");
        Intrinsics.checkNotNullParameter(moveToState, "moveToState");
        Intrinsics.checkNotNullParameter(inflateEntryView, "inflateEntryView");
        Intrinsics.checkNotNullParameter(stateGetter, "stateGetter");
        Intrinsics.checkNotNullParameter(countDownSecGetter, "countDownSecGetter");
        Intrinsics.checkNotNullParameter(countDownMsGetter, "countDownMsGetter");
        Intrinsics.checkNotNullParameter(countDownObservableGetter, "countDownObservableGetter");
        Intrinsics.checkNotNullParameter(clearCountDown, "clearCountDown");
        Intrinsics.checkNotNullParameter(startCountDown, "startCountDown");
        this.activateIcon = activateIcon;
        this.moveToState = moveToState;
        this.inflateEntryView = inflateEntryView;
        this.stateGetter = stateGetter;
        this.countDownSecGetter = countDownSecGetter;
        this.countDownMsGetter = countDownMsGetter;
        this.countDownObservableGetter = countDownObservableGetter;
        this.clearCountDown = clearCountDown;
        this.startCountDown = startCountDown;
        this.funRegisterShowTempState = function2;
        this.funChangeTempWidth = function0;
        this.funShowNormalState = function02;
        this.funGetTempShowTime = function1;
    }
}
