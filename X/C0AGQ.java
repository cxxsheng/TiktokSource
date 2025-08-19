package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.liveinteract.multianchor.model.OpenGameConfig;
import com.bytedance.android.live.liveinteract.multianchor.model.OpenGameConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGQ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AGQ {
    public static InterfaceC21248117ym LIZIZ() {
        return OpenGameConfig__ProtoDecoder.META;
    }

    public static OpenGameConfig LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        OpenGameConfig openGameConfig = new OpenGameConfig();
        ((ReflectiveFlexDataNode) openGameConfig.getDataNode()).setupFieldValueMapFrom(dataNode);
        OpenGameConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OpenGameConfig__ProtoDecoder.meta_app_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            openGameConfig.appId = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = OpenGameConfig__ProtoDecoder.meta_app_extra;
        if (dataNode.contains(interfaceC21252217zR2)) {
            openGameConfig.appExtra = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = OpenGameConfig__ProtoDecoder.meta_icon_image;
        if (dataNode.contains(interfaceC21252217zR3)) {
            openGameConfig.iconImage = (ImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = OpenGameConfig__ProtoDecoder.meta_game_title;
        if (dataNode.contains(interfaceC21252217zR4)) {
            openGameConfig.gameTitle = (String) dataNode.get(interfaceC21252217zR4);
        }
        return openGameConfig;
    }
}
