package com.bytedance.android.gamecp.business.instantplay.utils;

import X.AnonymousClass1208;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameInstantLynxPageHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(17));

    public static HashMap LIZ() {
        return (HashMap) LIZ.getValue();
    }

    public static Disposable LIZJ() {
        Observable<GamecpSubscriberJsEvent> observableObserveOn = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("webcastPageOpenOrCloseEvent").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Disposable disposableLIZJ = AnonymousClass1208.LIZJ(observableObserveOn, AFLambdaS397S0000000_39.get$arr$(137));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ, "subscribeOnErrorNoOp(...)");
        return disposableLIZJ;
    }

    public static boolean LIZIZ(String str) {
        boolean zContainsKey = LIZ().containsKey(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("检查页面: pageName=");
        sb.append(str);
        sb.append(", isOpening=");
        sb.append(zContainsKey);
        GameCPLogger.LIZ("InstantLynxPage", StringBuilderCache.release(sb));
        return zContainsKey;
    }
}
