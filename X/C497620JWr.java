package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiCallbackExecutor;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JWr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C497620JWr implements IAsyncApiCallbackExecutor {
    public final Callback LIZ;

    public C497620JWr(Callback callback) {
        this.LIZ = callback;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiCallbackExecutor
    public final void executeCallback(ApiCallbackData apiCallbackData) {
        Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
        JavaOnlyMap javaOnlyMapLIZIZ = C1516520pSR.LIZIZ(apiCallbackData.getCallbackDataJson());
        Callback callback = this.LIZ;
        if (callback != null) {
            callback.invoke(javaOnlyMapLIZIZ);
        }
    }
}
