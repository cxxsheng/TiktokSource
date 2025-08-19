package X;

import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0boS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992010boS {
    public final Map<String, JsEventSubscriber> LIZ = new LinkedHashMap();

    public final void LIZIZ() {
        for (Map.Entry entry : ((LinkedHashMap) this.LIZ).entrySet()) {
            EventCenter.unregisterJsEventSubscriber((String) entry.getKey(), (JsEventSubscriber) entry.getValue());
        }
        ((LinkedHashMap) this.LIZ).clear();
    }

    public final void LIZ(final InterfaceC992870bpq eventListener) {
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: X.0bp4
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(final Js2NativeEvent jsEvent) {
                JSONObject jSONObject;
                Map<String, Object> objectMap;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lynx received ");
                sb.append(jsEvent.getEventName());
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("lynx params toJSONObject ");
                XReadableMap params = jsEvent.getParams();
                if (params != null && (objectMap = XCollectionsKt.toObjectMap(params)) != null) {
                    jSONObject = FormatExtensionKtKt.toJSONObject(objectMap);
                } else {
                    jSONObject = null;
                }
                sb2.append(jSONObject);
                StringBuilderCache.release(sb2);
                eventListener.onEvent(new InterfaceC978770bT6(jsEvent) { // from class: X.0bpB
                    public final String LIZ;
                    public final Object LIZIZ;

                    @Override // X.InterfaceC978770bT6
                    public final String getName() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC978770bT6
                    public final Object getParams() {
                        return this.LIZIZ;
                    }

                    {
                        JSONObject jSONObject2;
                        Map<String, Object> objectMap2;
                        this.LIZ = jsEvent.getEventName();
                        XReadableMap params2 = jsEvent.getParams();
                        if (params2 != null && (objectMap2 = XCollectionsKt.toObjectMap(params2)) != null) {
                            jSONObject2 = FormatExtensionKtKt.toJSONObject(objectMap2);
                        } else {
                            jSONObject2 = null;
                        }
                        this.LIZIZ = jSONObject2;
                    }
                });
            }
        };
        EventCenter.registerJsEventSubscriber(eventListener.getName(), jsEventSubscriber);
        this.LIZ.put(eventListener.getName(), jsEventSubscriber);
    }
}
