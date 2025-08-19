package com.bytedance.android.livesdk.interactivity.utils;

import X.C1599310rby;
import Y.AConsumerS119S0100000_32;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;

/* loaded from: classes27.dex */
public final class CarnivalStatistics {
    public static final CarnivalStatistics LIZ = new CarnivalStatistics();
    public static int LIZIZ;
    public static int LIZJ;
    public static Disposable LIZLLL;
    public static Function0<String> LJ;
    public static Function0<String> LJFF;

    public static void LIZ() {
        if (!C1599310rby.LIZ.getValue().booleanValue()) {
            return;
        }
        Disposable disposable = LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        LIZLLL = null;
        LIZIZ = 0;
        LIZJ = 0;
        LIZLLL = Observable.interval(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(309), 407));
    }
}
