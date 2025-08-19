package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0ahg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C949370ahg {
    public static C949630ai6 LIZ(C949360ahf params, final Function2 callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: X.03Oh
                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    LinkedHashMap linkedHashMap;
                    Map<String, Object> map;
                    Map mutableMap;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    Function2<String, Map<String, Object>, Unit> function2 = callback;
                    String eventName = jsEvent.getEventName();
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null && (map = params2.toMap()) != null && (mutableMap = MapsKt__MapsKt.toMutableMap(map)) != null) {
                        linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : mutableMap.entrySet()) {
                            if (entry.getValue() != null) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                    } else {
                        linkedHashMap = null;
                    }
                    Map<String, Object> mapAsMutableMap = TypeIntrinsics.asMutableMap(linkedHashMap);
                    if (mapAsMutableMap == null) {
                        mapAsMutableMap = new LinkedHashMap<>();
                    }
                    function2.invoke(eventName, mapAsMutableMap);
                }
            };
            EventCenter.registerJsEventSubscriber(params.LIZ, jsEventSubscriber, (long) params.LIZIZ);
            return new C949630ai6("Success", jsEventSubscriber);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sal1.br.SubscribeEventImplKt", "subscribeEventImpl", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "Fail";
            }
            return new C949630ai6(message, null);
        }
    }
}
