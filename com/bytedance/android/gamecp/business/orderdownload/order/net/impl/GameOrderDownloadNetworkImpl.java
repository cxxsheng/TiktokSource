package com.bytedance.android.gamecp.business.orderdownload.order.net.impl;

import X.C11OH;
import X.C12CK;
import X.C1631580sS1;
import X.C19613911hm;
import X.InterfaceC19543511Rm;
import Y.AConsumerS126S0100000_39;
import Y.AConsumerS191S0000000_39;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameOrderDownloadNetworkImpl implements C11OH {
    @Override // X.C11OH
    public final void LIZ(Map<String, ? extends Object> map, InterfaceC19543511Rm<String, Throwable> callback) {
        Object objCreateFailure;
        boolean z;
        HashMap map2;
        String str;
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            GamePromoteApi gamePromoteApi = (GamePromoteApi) C12CK.LIZ().LIZIZ(GamePromoteApi.class);
            if (map == null || map.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            objCreateFailure = null;
            if (z) {
                map2 = null;
            } else {
                map2 = new HashMap();
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        str = (String) value;
                    } else {
                        str = null;
                    }
                    map2.put(key, str);
                }
            }
            Observable<JsonObject> observableAutoDownloadCheck = gamePromoteApi.autoDownloadCheck(map2);
            if (observableAutoDownloadCheck != null) {
                AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
                Observable<R> observableCompose = observableAutoDownloadCheck.compose(new C1631580sS1());
                if (observableCompose != 0) {
                    objCreateFailure = observableCompose.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39((InterfaceC19543511Rm) callback, (InterfaceC19543511Rm<String, Throwable>) this, (GameOrderDownloadNetworkImpl) 105), 63), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(callback, (InterfaceC19543511Rm<String, Throwable>) 288), 63));
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.ord.ne.im.GameOrderDownloadNetworkImpl", "autoDownloadCheck", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("autoDownloadCheck error = ");
            sb.append(thM1869exceptionOrNullimpl);
            GameCPLogger.LIZIZ("GameOrderDownloadNetworkImpl", StringBuilderCache.release(sb));
        }
    }
}
