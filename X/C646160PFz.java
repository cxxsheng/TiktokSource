package X;

import com.bytedance.android.live.browser.jsbridge.base.GetLiveServiceTimeResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646160PFz extends AbstractC667680Q0t<Object, GetLiveServiceTimeResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext callContext) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("param: ");
        sb.append(params);
        C21223317um.LIZLLL("NotifyPKEventMethod", StringBuilderCache.release(sb));
        GetLiveServiceTimeResultModel getLiveServiceTimeResultModel = new GetLiveServiceTimeResultModel();
        getLiveServiceTimeResultModel.LIZ(GetLiveServiceTimeResultModel.Code.Success);
        getLiveServiceTimeResultModel.LIZIZ(Long.valueOf(C946800adX.LIZIZ()));
        finishWithResult(getLiveServiceTimeResultModel);
    }
}
