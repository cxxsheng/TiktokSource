package X;

import com.bytedance.android.live.base.model.FlexImageStruct;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.ToolbarItemMessage_BubbleConfig__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A10, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A10 {
    public static InterfaceC21248117ym LIZIZ() {
        return ToolbarItemMessage_BubbleConfig__ProtoDecoder.META;
    }

    public static C0A11 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0A11 c0a11 = new C0A11();
        ToolbarItemMessage_BubbleConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ToolbarItemMessage_BubbleConfig__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0a11.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ToolbarItemMessage_BubbleConfig__ProtoDecoder.meta_rich_text;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0a11.LIZIZ = (Text) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ToolbarItemMessage_BubbleConfig__ProtoDecoder.meta_scheme_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0a11.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ToolbarItemMessage_BubbleConfig__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0a11.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ToolbarItemMessage_BubbleConfig__ProtoDecoder.meta_background_image;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0a11.LJ = (FlexImageStruct) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ToolbarItemMessage_BubbleConfig__ProtoDecoder.meta_arrow_image;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0a11.LJFF = (ImageModel) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = ToolbarItemMessage_BubbleConfig__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c0a11.LJI = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = ToolbarItemMessage_BubbleConfig__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c0a11.LJII = (ImageModel) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = ToolbarItemMessage_BubbleConfig__ProtoDecoder.meta_landing_icon;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c0a11.LJIIIIZZ = (ImageModel) dataNode.get(interfaceC21252217zR9);
        }
        return c0a11;
    }
}
