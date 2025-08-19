package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelInfoData;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelInfoResponse;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelInfoResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09mu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2516909mu {
    public static MorePanelInfoResponse LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        MorePanelInfoResponse morePanelInfoResponse = new MorePanelInfoResponse();
        MorePanelInfoResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MorePanelInfoResponse__ProtoDecoder.meta_data;
        if (dataNode.contains(interfaceC21252217zR)) {
            morePanelInfoResponse.data = (MorePanelInfoData) dataNode.get(interfaceC21252217zR);
        }
        return morePanelInfoResponse;
    }
}
