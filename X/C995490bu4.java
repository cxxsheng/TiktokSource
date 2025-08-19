package X;

import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgePlatform;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.ies.xbridge.platform.lynx.LynxPlatform;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bu4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995490bu4 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(String eventName, JsEventSubscriber subscriber) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        EventCenter.registerJsEventSubscriber(eventName, new C994000brf(subscriber));
    }

    @JvmStatic
    public static final void LJ(String eventName, JsEventSubscriber subscriber) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        EventCenter.unregisterJsEventSubscriber(eventName, new C993970brc(subscriber, NearbyPageType.TAB_NEARBY));
    }

    @JvmStatic
    public static final void LJFF(String eventName, JsEventSubscriber subscriber) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        EventCenter.unregisterJsEventSubscriber(eventName, new C994000brf(subscriber));
    }

    @JvmStatic
    public static final void LJI(String eventName, JsEventSubscriber subscriber) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        EventCenter.unregisterJsEventSubscriber(eventName, new C993980brd(subscriber, NearbyPageType.TAB_NEARBY));
    }

    @JvmStatic
    public static final void LIZLLL(String eventName, Map<String, ? extends Object> params) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        XBridgePlatform platform = XBridge.INSTANCE.getPlatform(LynxPlatform.class);
        if (platform == null) {
            return;
        }
        EventCenter.enqueueEvent(new Event(eventName, System.currentTimeMillis(), platform.createXReadableMap(params)));
    }

    @JvmStatic
    public static final void LIZ(String eventName, JsEventSubscriber subscriber, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        EventCenter.registerJsEventSubscriber(eventName, new C993970brc(subscriber, pageType));
    }

    @JvmStatic
    public static final void LIZJ(String eventName, JsEventSubscriber subscriber, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        EventCenter.registerJsEventSubscriber(eventName, new C993980brd(subscriber, pageType));
    }
}
