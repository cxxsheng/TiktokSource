package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.interact.model.PanelBanner__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AS5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AS5 {
    public static C0AS6 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AS6 c0as6 = new C0AS6();
        PanelBanner__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PanelBanner__ProtoDecoder.meta_scheme_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0as6.LIZIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PanelBanner__ProtoDecoder.meta_bg_image;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0as6.LIZ = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        return c0as6;
    }
}
