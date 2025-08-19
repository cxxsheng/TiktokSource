package com.bytedance.android.ec.core.toolbox.rxanimation;

import android.view.View;
import io.reactivex.Completable;
import io.reactivex.Observable;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class RxAnimation {
    public static final RxAnimation INSTANCE = new RxAnimation();

    public final Observable<View> from(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Observable<View> observableJust = Observable.just(view);
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }

    public final Completable sequentially(Completable... completables) {
        Intrinsics.checkNotNullParameter(completables, "completables");
        Completable completableAndThen = (Completable) ArraysKt___ArraysKt.first(completables);
        if (completables.length > 1) {
            RxAnimation rxAnimation = INSTANCE;
            List mutableList = ArraysKt___ArraysKt.toMutableList(completables);
            mutableList.remove(0);
            Completable[] completableArr = (Completable[]) mutableList.toArray(new Completable[0]);
            completableAndThen = completableAndThen.andThen(rxAnimation.sequentially((Completable[]) Arrays.copyOf(completableArr, completableArr.length)));
        }
        Intrinsics.checkNotNullExpressionValue(completableAndThen, "run(...)");
        return completableAndThen;
    }
}
