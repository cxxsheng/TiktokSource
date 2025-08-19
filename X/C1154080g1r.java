package X;

import com.android.ttcjpaysdk.base.service.ICJExternalEventCenterCallback;
import com.bytedance.caijing.sdk.infra.base.api.container.old_container.CJExternalEventService;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.ies.xbridge.event.Subscriber;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0g1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1154080g1r implements CJExternalEventService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.container.old_container.CJExternalEventService
    public final void unregisterJsEventSubscriber(String eventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (obj instanceof JsEventSubscriber) {
            EventCenter.unregisterJsEventSubscriber(eventName, (JsEventSubscriber) obj);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.old_container.CJExternalEventService
    public final void unregisterSubscriber(Object obj, String str) {
        if (obj instanceof Subscriber) {
            EventCenter.unregisterSubscriber((Subscriber) obj, str);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.old_container.CJExternalEventService
    public final Object registerJsEventSubscriber(String eventName, final ICJExternalEventCenterCallback callback) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: X.0esi
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, ? extends Object> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                ICJExternalEventCenterCallback iCJExternalEventCenterCallback = callback;
                String eventName2 = jsEvent.getEventName();
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                iCJExternalEventCenterCallback.onReceiveEvent(eventName2, map);
            }
        };
        EventCenter.registerJsEventSubscriber(eventName, jsEventSubscriber);
        return jsEventSubscriber;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.old_container.CJExternalEventService
    public final void enqueueEvent(String eventName, long j, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        EventCenter.enqueueEvent(new Event(eventName, j, new DefaultXReadableMapImpl(jSONObject)));
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.old_container.CJExternalEventService
    public final Object registerSubscriber(String containerId, long j, String eventName, final ICJExternalEventCenterCallback callback) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Subscriber subscriber = new Subscriber(containerId, j, new XBridgeMethod.JsEventDelegate() { // from class: X.0g1o
            @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
            public final void sendJsEvent(String eventName2, XReadableMap xReadableMap) {
                Map<String, ? extends Object> map;
                Intrinsics.checkNotNullParameter(eventName2, "eventName");
                ICJExternalEventCenterCallback iCJExternalEventCenterCallback = callback;
                if (xReadableMap != null) {
                    map = xReadableMap.toMap();
                } else {
                    map = null;
                }
                iCJExternalEventCenterCallback.onReceiveEvent(eventName2, map);
            }
        }, null);
        EventCenter.registerSubscriber(subscriber, eventName);
        return subscriber;
    }
}
