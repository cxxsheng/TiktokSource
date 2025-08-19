package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.chatroom.model.BannerCollapseInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AXa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268390AXa {
    public static InterfaceC21248117ym LIZIZ() {
        return BannerCollapseInfo__ProtoDecoder.META;
    }

    public static C268400AXb LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C268400AXb c268400AXb = new C268400AXb();
        BannerCollapseInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BannerCollapseInfo__ProtoDecoder.meta_collapse_title;
        if (dataNode.contains(interfaceC21252217zR)) {
            c268400AXb.LIZ = (IText) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BannerCollapseInfo__ProtoDecoder.meta_background_color;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c268400AXb.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BannerCollapseInfo__ProtoDecoder.meta_enable;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c268400AXb.LIZLLL = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BannerCollapseInfo__ProtoDecoder.meta_collapse_image;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c268400AXb.LIZJ = (IImageModel) dataNode.get(interfaceC21252217zR4);
        }
        return c268400AXb;
    }
}
