package com.bytedance.android.live.core.utils;

import X.C1634230sWI;
import X.InterfaceC918970Zue;
import Y.AConsumerS119S1100000_3;
import android.os.Handler;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.config.AnchorRoomLoadOptConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AnchorMainPostOptUtils {
    public static final AnchorMainPostOptUtils INSTANCE = new AnchorMainPostOptUtils();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS299S0000000_3.get$arr$(27));

    public final Runnable wrapRunnable(Runnable runnable, String str) {
        return runnable;
    }

    public final boolean isOpen() {
        return AnchorRoomLoadOptConfig.openOpt();
    }

    @JvmStatic
    public static final void clear() {
        setAnchor(false);
        QmiHandler.removeCallbacksAndMessages2(INSTANCE.getSHandler(), null);
    }

    public final Handler getSHandler() {
        return (Handler) LIZ.getValue();
    }

    @JvmStatic
    public static final void setAnchor(boolean z) {
        AnchorRoomLoadOptConfig.INSTANCE.getClass();
        AnchorRoomLoadOptConfig.LIZ = z;
    }

    @JvmStatic
    public static final void post(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        post(runnable, null, false);
    }

    @JvmStatic
    public static final void post(String str, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        post(runnable, str, false);
    }

    @JvmStatic
    public static final void post(Runnable runnable, String str, boolean z) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AnchorMainPostOptUtils anchorMainPostOptUtils = INSTANCE;
        if (anchorMainPostOptUtils.isOpen()) {
            if (str == null) {
                str = "UnKnown";
            }
            anchorMainPostOptUtils.wrapRunnable(runnable, str);
            anchorMainPostOptUtils.getSHandler().post(runnable);
            return;
        }
        if (z) {
            if (str == null) {
                str = "UnKnown";
            }
            anchorMainPostOptUtils.wrapRunnable(runnable, str);
            anchorMainPostOptUtils.getSHandler().post(runnable);
            return;
        }
        runnable.run();
    }

    @JvmStatic
    public static final void postWithConfig(Runnable runnable, String str, boolean z) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AnchorMainPostOptUtils anchorMainPostOptUtils = INSTANCE;
        if (anchorMainPostOptUtils.isOpen() && z) {
            if (str == null) {
                str = "UnKnown";
            }
            anchorMainPostOptUtils.wrapRunnable(runnable, str);
            anchorMainPostOptUtils.getSHandler().post(runnable);
            return;
        }
        runnable.run();
    }

    @JvmStatic
    public static final void postAfterAllWidgetLoad(String methodName, DataCenter dataCenter, LifecycleOwner lifecycle, Runnable runnable) {
        Observable observableAsObservable;
        Observable observableTake;
        Observable observableDelay;
        Observable observableObserveOn;
        InterfaceC918970Zue interfaceC918970Zue;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (INSTANCE.isOpen()) {
            if (dataCenter != null && (observableAsObservable = RxUtilKt.asObservable(dataCenter, "cmd_widget_loaded", true)) != null && (observableTake = observableAsObservable.take(1L)) != null && (observableDelay = observableTake.delay(200L, TimeUnit.MILLISECONDS)) != null && (observableObserveOn = observableDelay.observeOn(AndroidSchedulers.mainThread())) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableObserveOn.as(C1634230sWI.LJFF(lifecycle))) != null) {
                interfaceC918970Zue.LIZ(new AConsumerS119S1100000_3(runnable, methodName, 0));
                return;
            }
            return;
        }
        runnable.run();
    }

    @JvmStatic
    public static final void postAfterP0WidgetLoad(String methodName, DataCenter dataCenter, LifecycleOwner lifecycle, Runnable runnable) {
        Observable observableAsObservable;
        Observable observableTake;
        Observable observableDelay;
        Observable observableObserveOn;
        InterfaceC918970Zue interfaceC918970Zue;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (INSTANCE.isOpen()) {
            if (dataCenter != null && (observableAsObservable = RxUtilKt.asObservable(dataCenter, "cmd_p0_widget_loaded", true)) != null && (observableTake = observableAsObservable.take(1L)) != null && (observableDelay = observableTake.delay(300L, TimeUnit.MILLISECONDS)) != null && (observableObserveOn = observableDelay.observeOn(AndroidSchedulers.mainThread())) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableObserveOn.as(C1634230sWI.LJFF(lifecycle))) != null) {
                interfaceC918970Zue.LIZ(new AConsumerS119S1100000_3(runnable, methodName, 1));
                return;
            }
            return;
        }
        runnable.run();
    }
}
