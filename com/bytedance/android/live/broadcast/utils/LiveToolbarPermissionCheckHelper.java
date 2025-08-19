package com.bytedance.android.live.broadcast.utils;

import X.C12M5;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC269820Ab3;
import Y.AConsumerS93S0100000_5;
import android.content.Context;
import com.bytedance.android.live.broadcast.api.ToolbarPermissionAlertApi;
import com.bytedance.android.live.broadcast.api.model.ToolbarPermissionAlertResponse;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiveToolbarPermissionCheckHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static Disposable LIZ(Context context, Long l, String str, InterfaceC269820Ab3 callback) {
        Observable<C12M5<ToolbarPermissionAlertResponse>> observable;
        Observable<C12M5<ToolbarPermissionAlertResponse>> observableTimeout;
        Intrinsics.checkNotNullParameter(callback, "callback");
        ToolbarPermissionAlertApi toolbarPermissionAlertApi = (ToolbarPermissionAlertApi) LiveClient.get().getService(ToolbarPermissionAlertApi.class);
        if (toolbarPermissionAlertApi != null && (observable = toolbarPermissionAlertApi.toolbarPermissionCheck(l, str)) != null && (observableTimeout = observable.timeout(2L, TimeUnit.SECONDS)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableTimeout.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS478S0200000_5(callback, context, 2), 2), new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(callback, 11), 2));
            }
            return null;
        }
        return null;
    }
}
