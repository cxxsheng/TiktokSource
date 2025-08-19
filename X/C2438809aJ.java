package X;

import com.bytedance.android.livesdk.message.model.ag.MatchLive;
import com.bytedance.android.livesdk.message.model.ag.MatchLive__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09aJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2438809aJ {
    public static InterfaceC21248117ym LIZIZ() {
        return MatchLive__ProtoDecoder.META;
    }

    public static MatchLive LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        MatchLive matchLive = new MatchLive();
        MatchLive__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MatchLive__ProtoDecoder.meta_ag_live_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            matchLive.ag_live_status = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MatchLive__ProtoDecoder.meta_appointment_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            matchLive.appointment_id = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = MatchLive__ProtoDecoder.meta_room_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            matchLive.room_id = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = MatchLive__ProtoDecoder.meta_has_subscribe;
        if (dataNode.contains(interfaceC21252217zR4)) {
            matchLive.has_subscribe = ((Boolean) dataNode.get(interfaceC21252217zR4)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = MatchLive__ProtoDecoder.meta_camera_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            matchLive.camera_id = (String) dataNode.get(interfaceC21252217zR5);
        }
        return matchLive;
    }
}
