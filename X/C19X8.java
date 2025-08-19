package X;

import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.live.ILiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19X8, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19X8 extends AbstractC1762206oT<JsonObject, Object> {
    public final C19XA a = new BaseStatefulMethod.Provider() { // from class: X.19XA
        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
        public final BaseStatefulMethod provideMethod() {
            return this.a;
        }
    };

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        JsonObject params = (JsonObject) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        ILiveHostOuterService iLiveHostOuterServiceLJ = LiveHostOuterService.LJ();
        if (iLiveHostOuterServiceLJ != null) {
            iLiveHostOuterServiceLJ.LJJLIIIJILLIZJL(params);
        }
        finishWithSuccess();
    }
}
