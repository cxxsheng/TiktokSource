package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybGuestLinkCBEvent;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybLinkCallScene;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybMainLinkCBEvent;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybMediaCBEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PMW, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PMW {
    public static JsonObject LIZ(C0PMX c0pmx) {
        boolean z;
        String eventType;
        MultiLinkHybLinkCallScene multiLinkHybLinkCallSceneLIZ = c0pmx.LIZ();
        MultiLinkHybLinkCallScene multiLinkHybLinkCallScene = MultiLinkHybLinkCallScene.NotDefine;
        if (multiLinkHybLinkCallSceneLIZ != multiLinkHybLinkCallScene && !(c0pmx.LIZJ() instanceof C647730PMa)) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("call_scene", c0pmx.LIZ().getCallSceneType());
            C0PMZ c0pmz = C0PMY.LJJJJ;
            C0PMY event = c0pmx.LIZJ();
            c0pmz.getClass();
            Intrinsics.checkNotNullParameter(event, "event");
            if (event instanceof MultiLinkHybMediaCBEvent) {
                eventType = ((MultiLinkHybMediaCBEvent) event).getEventType();
            } else if (event instanceof MultiLinkHybMainLinkCBEvent) {
                eventType = ((MultiLinkHybMainLinkCBEvent) event).getEventType();
            } else if (event instanceof MultiLinkHybGuestLinkCBEvent) {
                eventType = ((MultiLinkHybGuestLinkCBEvent) event).getEventType();
            } else {
                eventType = "";
            }
            jsonObject.addProperty("event_type", eventType);
            jsonObject.add("event_extra", c0pmx.LIZIZ());
            return jsonObject;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHybLinkEventJson fail callSceneReady=");
        if (c0pmx.LIZ() == multiLinkHybLinkCallScene) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" eventTypeReady=");
        sb.append(c0pmx.LIZJ() instanceof C647730PMa);
        ALogger.i("HybLinkManager-BaseAdapter", StringBuilderCache.release(sb));
        return null;
    }
}
