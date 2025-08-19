package com.bytedance.android.live.room.api.experience.utils;

import X.C1597480rZ1;
import X.C1610960rul;
import Y.AConsumerS119S0100000_32;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeUtils;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PlatformExpUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(27));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(26));
    public static boolean LIZJ;
    public static boolean LIZLLL;

    public static C1610960rul LIZJ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C1610960rul) value;
    }

    public static long LIZLLL() {
        return LIZJ().LJI() * 1000;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZJ().LJIIIZ() && !TopSpeedModeUtils.LIZ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (!LIZJ().LJIIJ() && !C1597480rZ1.LIZ.LIZ() && !LIZIZ() && !TopSpeedModeUtils.LIZ()) {
            return false;
        }
        return true;
    }

    public static Disposable LJ() {
        if (LIZJ) {
            Disposable disposableEmpty = Disposables.empty();
            Intrinsics.checkNotNullExpressionValue(disposableEmpty, "empty(...)");
            return disposableEmpty;
        }
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.04Rn
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Boolean> it) {
                boolean zBooleanValue;
                LiveData<T> factor;
                Boolean bool;
                Intrinsics.checkNotNullParameter(it, "it");
                IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                if (iStrategyService != null && (factor = iStrategyService.getFactor("live_push_consume_advice", (String) Boolean.FALSE, true, true)) != null && (bool = (Boolean) factor.getValue()) != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                it.onNext(Boolean.valueOf(zBooleanValue));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Disposable disposableSubscribe = RxUtilKt.LJ(observableCreate).subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(45), 59));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    static {
        boolean zAreEqual;
        LiveData factor;
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null && (factor = iStrategyService.getFactor("live_push_consume_advice", (String) Boolean.FALSE, true, true)) != null) {
            zAreEqual = Intrinsics.areEqual(factor.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        LIZLLL = zAreEqual;
    }
}
