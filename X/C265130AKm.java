package X;

import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeApplyResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeApplyResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AKm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265130AKm {
    public static InterfaceC21248117ym LIZIZ() {
        return UpdateLinkTypeApplyResponse__ProtoDecoder.META;
    }

    public static UpdateLinkTypeApplyResponse LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        UpdateLinkTypeApplyResponse updateLinkTypeApplyResponse = new UpdateLinkTypeApplyResponse();
        UpdateLinkTypeApplyResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UpdateLinkTypeApplyResponse__ProtoDecoder.meta_ack_message;
        if (dataNode.contains(interfaceC21252217zR)) {
            updateLinkTypeApplyResponse.ackMessage = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = UpdateLinkTypeApplyResponse__ProtoDecoder.meta_live_core_ext_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            updateLinkTypeApplyResponse.liveCoreExtInfo = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = UpdateLinkTypeApplyResponse__ProtoDecoder.meta_rtc_ext_info;
        if (dataNode.contains(interfaceC21252217zR3)) {
            updateLinkTypeApplyResponse.rtcExtInfo = (String) dataNode.get(interfaceC21252217zR3);
        }
        return updateLinkTypeApplyResponse;
    }
}
