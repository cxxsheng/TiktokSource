package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.interact.model.AnchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBanner__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARM, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ARM {
    public static C0ARN LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ARN c0arn = new C0ARN();
        AnchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBanner__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBanner__ProtoDecoder.meta_action;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0arn.LIZ = (C267060ARx) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBanner__ProtoDecoder.meta_bg_image;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0arn.LIZIZ = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        return c0arn;
    }
}
