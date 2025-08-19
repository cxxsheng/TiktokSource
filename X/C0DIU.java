package X;

import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DIU, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DIU implements InterfaceC341020DIj {
    public final /* synthetic */ C0DIV LIZ;
    public final /* synthetic */ C0DE8 LIZIZ;

    public final void LIZIZ(C340930DIa resourceBarData) {
        Intrinsics.checkNotNullParameter(resourceBarData, "resourceBarData");
        C0DIV c0div = this.LIZ;
        C0DE8 c0de8 = this.LIZIZ;
        c0div.getClass();
        C0DIV.h2(c0de8, resourceBarData, "inflow_low_price_entrance_show");
    }

    @Override // X.InterfaceC341020DIj
    public final void LIZ(C340930DIa resourceBarData) {
        String str;
        C0DIY c0diy;
        String strLIZJ;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(resourceBarData, "resourceBarData");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        C0DE8 c0de8 = this.LIZIZ;
        feedProductEventTracker.getClass();
        String strLJFF = FeedProductEventTracker.LJFF(c0de8, "c12364.d943130");
        PageFinder pageFinderVia = PageFinder.via(this.LIZ.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        C0DE8 c0de82 = this.LIZIZ;
        if (c0de82 != null && (map = c0de82.LJJIJ) != null) {
            str = map.get("request_id");
        } else {
            str = null;
        }
        bcmParams.put("video_guide_search", ECHybridGsonUtilKt.toJSONString(FeedProductEventTracker.LJI(c0de82, str)));
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(strLJFF, pageFinderVia, bcmParams);
        List<C0DIY> listLIZ = resourceBarData.LIZ();
        if (listLIZ != null && (c0diy = (C0DIY) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null && (strLIZJ = c0diy.LIZJ()) != null) {
            ECRouterService.INSTANCE.openSchema(this.LIZ.itemView.getContext(), C0DA5.LIZ(strLIZJ, strCreateJumpSourceBtmToken));
        }
        C0DIV c0div = this.LIZ;
        C0DE8 c0de83 = this.LIZIZ;
        c0div.getClass();
        C0DIV.h2(c0de83, resourceBarData, "inflow_low_price_entrance_click");
    }

    public C0DIU(C0DIV c0div, C0DE8 c0de8) {
        this.LIZ = c0div;
        this.LIZIZ = c0de8;
    }
}
