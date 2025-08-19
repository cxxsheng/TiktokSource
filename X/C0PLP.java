package X;

import android.content.Context;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PLP, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PLP extends C0Q0K<C0PLQ, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String asString;
        JsonElement jsonElement;
        C0PLW liveByteCastSinkService;
        C0PLQ params = (C0PLQ) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(params.LIZJ(), "dis_connect")) {
            IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
                liveByteCastSinkService.disconnect("operateExternalCameraApp");
            }
            finishWithSuccess();
            return;
        }
        JsonObject jsonObjectLIZLLL = params.LIZLLL();
        if (jsonObjectLIZLLL == null || (jsonElement = jsonObjectLIZLLL.get("selectResolution")) == null || (asString = jsonElement.getAsString()) == null) {
            AnchorVideoResolutionManager.LIZ.getClass();
            asString = AnchorVideoResolutionManager.LJII;
        }
        AnchorVideoResolutionManager.LIZ.getClass();
        AnchorVideoResolutionManager.LJIL(asString);
        C0PLK c0plk = (C0PLK) ServiceManager.getService(C0PLK.class);
        if (c0plk == null) {
            return;
        }
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        c0plk.LLLIIIL(context2, asString, params.LIZ(), new ALambdaS488S0200000_15(this, params, 10));
    }
}
