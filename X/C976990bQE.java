package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.C2FullLinkFmpComponent;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bQE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976990bQE {
    public static C2FullLinkFmpComponent LIZIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return C2FullLinkFmpComponent.LJLJL.LIZ(pageType, true);
    }

    public static void LIZ(C978470bSc event, NearbyPageType pageType) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (C990340bll.LIZLLL(pageType)) {
            str = "anniex";
        } else {
            str = "bullet";
        }
        event.LIZIZ("diamond_container_type", str, NearbyMonitorParameterType.METRIC);
        event.LIZIZ("diamond_merge_card", C547560LSt.LIZ(Boolean.valueOf(C990340bll.LIZJ(pageType))), NearbyMonitorParameterType.METRIC);
    }
}
