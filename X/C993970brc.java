package X;

import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0brc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993970brc extends AbstractC993990bre {
    public final NearbyPageType b;

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        int iOptInt;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        XReadableMap params = jsEvent.getParams();
        if (params != null) {
            iOptInt = XCollectionsKt.optInt(params, "nearby_request_mode", -1);
        } else {
            iOptInt = -1;
        }
        XReadableMap params2 = jsEvent.getParams();
        if (params2 != null) {
            numValueOf = Integer.valueOf(XCollectionsKt.optInt(params2, "page_type", -1));
        } else {
            numValueOf = null;
        }
        int iLIZIZ = C547560LSt.LIZIZ(-1, numValueOf);
        NearbyPageType nearbyPageType = this.b;
        NearbyPageType nearbyPageType2 = NearbyPageType.TAB_NEARBY;
        if (nearbyPageType != nearbyPageType2 && C992510bpG.LIZ(iOptInt) != NearbyFeedStyle.DUAL && C979750bUg.LJI(this.b) != iLIZIZ) {
            return;
        }
        if (this.b == nearbyPageType2 && (C992510bpG.LIZ(iOptInt) != NearbyFeedStyle.DUAL || C979750bUg.LJI(this.b) != iLIZIZ)) {
            return;
        }
        this.a.onReceiveJsEvent(jsEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C993970brc(JsEventSubscriber subscriber, NearbyPageType pageType) {
        super(subscriber);
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.b = pageType;
    }
}
