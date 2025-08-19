package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899150Z9a {
    public static final C899150Z9a LIZ = new C899150Z9a();
    public static final Map<InterfaceC899170Z9c, JsEventSubscriber> LIZIZ = new LinkedHashMap();

    public final void LIZ(final InterfaceC899170Z9c subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: X.0Z9b
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                Object obj;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "ecom.search.add_cart_result")) {
                    XReadableMap params = jsEvent.getParams();
                    Object obj2 = null;
                    if (params != null) {
                        map = params.toMap();
                    } else {
                        map = null;
                    }
                    String str = "";
                    if (map == null || (obj = map.get("cover_image_url")) == null) {
                        obj = "";
                    }
                    String str2 = (String) obj;
                    if (map != null) {
                        obj2 = map.get("response");
                    }
                    if (obj2 instanceof Map) {
                        Map map2 = (Map) obj2;
                        Object obj3 = map2.get("status_code");
                        if (obj3 == null) {
                            obj3 = -1;
                        }
                        int iIntValue = ((Integer) obj3).intValue();
                        Object obj4 = map2.get("status_msg");
                        if (obj4 != 0) {
                            str = obj4;
                        }
                        str = str;
                        if (iIntValue == 0 && !C1020003s3.LIZIZ(str2)) {
                            subscriber.LIZ(str2);
                            return;
                        }
                    }
                    subscriber.LIZIZ(str);
                }
            }
        };
        LIZIZ.put(subscriber, jsEventSubscriber);
        EventCenter.registerJsEventSubscriber("ecom.search.add_cart_result", jsEventSubscriber);
    }

    public final void LIZIZ(InterfaceC899170Z9c subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        JsEventSubscriber jsEventSubscriberRemove = LIZIZ.remove(subscriber);
        if (jsEventSubscriberRemove != null) {
            EventCenter.unregisterJsEventSubscriber("ecom.search.add_cart_result", jsEventSubscriberRemove);
        }
    }
}
