package X;

import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0brb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993960brb extends AbstractC993990bre {
    public final NearbyPageType b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C993960brb(JsEventSubscriber subscriber) {
        super(subscriber);
        NearbyPageType pageType = NearbyPageType.TAB_NEARBY;
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.b = pageType;
    }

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
        if (C992510bpG.LIZ(iOptInt) == NearbyFeedStyle.FULL && C979750bUg.LJI(this.b) == iLIZIZ) {
            this.a.onReceiveJsEvent(jsEvent);
        }
    }
}
