package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.interact.model.AnchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBannerAction__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267070ARy {
    public static C267060ARx LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C267060ARx c267060ARx = new C267060ARx();
        AnchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBannerAction__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBannerAction__ProtoDecoder.meta_action_image;
        if (dataNode.contains(interfaceC21252217zR)) {
            c267060ARx.LIZIZ = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorLinkAutoMatchActivityTime_AnchorLinkAutoMatchBannerAction__ProtoDecoder.meta_scheme_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c267060ARx.LIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        return c267060ARx;
    }
}
