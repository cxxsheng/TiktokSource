package X;

import android.content.Context;
import com.bytedance.android.live.browser.jsbridge.newmethods.LiveStopDiscoveryServiceResultModel;
import com.bytedance.android.livesdk.utils.MdnsServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0BpF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304100BpF extends AbstractC304110BpG<C304120BpH, LiveStopDiscoveryServiceResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C304120BpH params = (C304120BpH) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            MdnsServiceManager mdnsServiceManager = MdnsServiceManager.LIZ;
            Context context2 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String strLIZ2 = params.LIZ();
            Intrinsics.checkNotNull(strLIZ2);
            if (mdnsServiceManager.LIZLLL(context2, strLIZ2)) {
                LiveStopDiscoveryServiceResultModel liveStopDiscoveryServiceResultModel = new LiveStopDiscoveryServiceResultModel();
                liveStopDiscoveryServiceResultModel.LIZ(LiveStopDiscoveryServiceResultModel.Code.Success);
                finishWithResult(liveStopDiscoveryServiceResultModel);
                return;
            }
            LiveStopDiscoveryServiceResultModel liveStopDiscoveryServiceResultModel2 = new LiveStopDiscoveryServiceResultModel();
            liveStopDiscoveryServiceResultModel2.LIZ(LiveStopDiscoveryServiceResultModel.Code.Failed);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not found ");
            sb.append(params.LIZ());
            sb.append(" service");
            liveStopDiscoveryServiceResultModel2.LIZIZ(StringBuilderCache.release(sb));
            finishWithResult(liveStopDiscoveryServiceResultModel2);
            return;
        }
        LiveStopDiscoveryServiceResultModel liveStopDiscoveryServiceResultModel3 = new LiveStopDiscoveryServiceResultModel();
        liveStopDiscoveryServiceResultModel3.LIZ(LiveStopDiscoveryServiceResultModel.Code.Failed);
        liveStopDiscoveryServiceResultModel3.LIZIZ("serviceType is null");
        finishWithResult(liveStopDiscoveryServiceResultModel3);
    }
}
