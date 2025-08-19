package X;

import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0anq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953190anq {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(LiveWebShareParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"));
        Map<String, String> mapLJIJI = params.LJIJI();
        if (mapLJIJI != null) {
            mapMutableMapOf.putAll(mapLJIJI);
        }
        mapMutableMapOf.put("click_area", "friends");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_share_coupon_share_page_click", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.refactor.douyin.live.share.ShareCoupon", "com.ss.android.ugc.aweme.refactor.douyin.live.share.ShareCoupon", "logSharePageClick", "(Lcom/bytedance/android/livehostapi/business/depend/share/LiveWebShareParams;Ljava/lang/String;)V", "0");
    }
}
