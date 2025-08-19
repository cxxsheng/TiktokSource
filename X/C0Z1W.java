package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.flowfeed.impl.FlowFeedCommonServiceImpl;
import com.ss.android.ugc.aweme.flowfeed.service.FlowFeedCommonService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z1W, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z1W {
    public static FlowFeedCommonService LIZ() {
        FlowFeedCommonService flowFeedCommonServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(FlowFeedCommonService.class, false);
        if (serviceFromMap != null) {
            flowFeedCommonServiceLIZ = (FlowFeedCommonService) serviceFromMap;
        } else {
            flowFeedCommonServiceLIZ = FlowFeedCommonServiceImpl.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(flowFeedCommonServiceLIZ, "getService(...)");
        return flowFeedCommonServiceLIZ;
    }
}
