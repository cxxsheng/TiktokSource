package X;

import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeReplyResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeReplyResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AK6, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AK6 {
    public static InterfaceC21248117ym LIZIZ() {
        return UpdateLinkTypeReplyResponse__ProtoDecoder.META;
    }

    public static UpdateLinkTypeReplyResponse LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        UpdateLinkTypeReplyResponse updateLinkTypeReplyResponse = new UpdateLinkTypeReplyResponse();
        UpdateLinkTypeReplyResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UpdateLinkTypeReplyResponse__ProtoDecoder.meta_live_core_ext_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            updateLinkTypeReplyResponse.liveCoreExtInfo = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = UpdateLinkTypeReplyResponse__ProtoDecoder.meta_rtc_ext_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            updateLinkTypeReplyResponse.rtcExtInfo = (String) dataNode.get(interfaceC21252217zR2);
        }
        return updateLinkTypeReplyResponse;
    }
}
