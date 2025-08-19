package com.bytedance.android.live.openplatform.impl.minigamecommon.utils;

import X.C18485075s;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS147S1100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class MiniGameLiveJsBridgeUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static HashMap LIZIZ(C18485075s jsEvent) {
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        HashMap map = new HashMap();
        Map<String, Object> map2 = jsEvent.LIZIZ;
        if (map2 != null) {
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                map.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        return map;
    }

    public static Disposable LIZ(String eventName, Function1 executable) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(executable, "executable");
        Observable<C18485075s> observableObserveOn = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber(eventName).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Disposable disposableLJII = RxUtilKt.LJII(observableObserveOn, new ALambdaS147S1100000_22(eventName, (String) executable, (Function1<? super C18485075s, Unit>) 4));
        Intrinsics.checkNotNullExpressionValue(disposableLJII, "subscribeOnErrorNoOp(...)");
        return disposableLJII;
    }
}
