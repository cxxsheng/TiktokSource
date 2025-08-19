package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0brd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993980brd extends AbstractC993990bre {
    public final NearbyPageType b;

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        XReadableMap params = jsEvent.getParams();
        if (params != null) {
            numValueOf = Integer.valueOf(params.getInt("page_type"));
        } else {
            numValueOf = null;
        }
        if (C547560LSt.LIZIZ(-1, numValueOf) != C979750bUg.LJI(this.b)) {
            return;
        }
        this.a.onReceiveJsEvent(jsEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C993980brd(JsEventSubscriber subscriber, NearbyPageType pageType) {
        super(subscriber);
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.b = pageType;
    }
}
