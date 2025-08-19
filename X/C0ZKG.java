package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZKG, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZKG {
    public static final C0ZKG LIZ = new C0ZKG();
    public static final Map<C0JYC, JsEventSubscriber> LIZIZ = new LinkedHashMap();

    public final void LIZ(final C0JYC subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: X.0Kyw
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, ? extends Object> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                C0JYC c0jyc = subscriber;
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                c0jyc.onReceiveJsEvent(map);
            }
        };
        LIZIZ.put(subscriber, jsEventSubscriber);
        EventCenter.registerJsEventSubscriber("IESLiveKit_ecom_pendant_close_event", jsEventSubscriber);
    }

    public final void LIZIZ(C0JYC subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        JsEventSubscriber jsEventSubscriberRemove = LIZIZ.remove(subscriber);
        if (jsEventSubscriberRemove != null) {
            EventCenter.unregisterJsEventSubscriber("IESLiveKit_ecom_pendant_close_event", jsEventSubscriberRemove);
        }
    }
}
