package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uA0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697290uA0 {
    public final String LIZ;
    public final C877503Og LIZIZ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.03Og] */
    public C1697290uA0(final InterfaceC1697150u9m context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = "updateFETrackerParam";
        this.LIZIZ = new JsEventSubscriber() { // from class: X.03Og
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null && (map = params.toMap()) != null) {
                    InterfaceC1697150u9m interfaceC1697150u9m = context;
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        if (entry.getValue() != null) {
                            interfaceC1697150u9m.LJIJI(entry.getKey(), String.valueOf(entry.getValue()));
                        }
                    }
                }
            }
        };
    }
}
