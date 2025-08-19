package com.bytedance.android.live.browser.jsbridge.state;

import X.AbstractC1428660nAj;
import X.C04WI;
import Y.AFunctionS463S0100000_30;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.google.gson.JsonElement;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class BaseObservableState<T> extends AbstractC1428660nAj<T> implements IStateObservingService.IObservableState {
    public final boolean c;
    public final Lazy d;

    public abstract void LJIIIZ();

    public BaseObservableState() {
        this(false);
    }

    public BaseObservableState(boolean z) {
        this.c = z;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(261));
    }

    public final void LJIIIIZZ(T t2) {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((PublishSubject) value).onNext(new C04WI(t2));
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IStateObservingService.IObservableState
    public Observable<JsonElement> LIZ(String keyParam) {
        Intrinsics.checkNotNullParameter(keyParam, "keyParam");
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Observable<JsonElement> observableSubscribeOn = ((Observable) value).map(new AFunctionS463S0100000_30((Function1) new ALambdaS914S0100000_30((BaseObservableState) this, 774), 22)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }
}
