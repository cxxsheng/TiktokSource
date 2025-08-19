package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel;
import com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266710AQo {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomIntroLabel__ProtoDecoder.META;
    }

    public static RoomIntroLabel LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomIntroLabel roomIntroLabel = new RoomIntroLabel();
        RoomIntroLabel__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomIntroLabel__ProtoDecoder.meta_label_icon;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomIntroLabel.labelIcon = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomIntroLabel__ProtoDecoder.meta_type_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            roomIntroLabel.typeName = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomIntroLabel__ProtoDecoder.meta_label_text;
        if (dataNode.contains(interfaceC21252217zR3)) {
            roomIntroLabel.labelText = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomIntroLabel__ProtoDecoder.meta_label_name;
        if (dataNode.contains(interfaceC21252217zR4)) {
            roomIntroLabel.labelName = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomIntroLabel__ProtoDecoder.meta_show_order;
        if (dataNode.contains(interfaceC21252217zR5)) {
            roomIntroLabel.showOrder = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomIntroLabel__ProtoDecoder.meta_label_tag;
        if (dataNode.contains(interfaceC21252217zR6)) {
            roomIntroLabel.type = ((Integer) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RoomIntroLabel__ProtoDecoder.meta_show_text;
        if (dataNode.contains(interfaceC21252217zR7)) {
            roomIntroLabel.showText = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = RoomIntroLabel__ProtoDecoder.meta_selected;
        if (dataNode.contains(interfaceC21252217zR8)) {
            roomIntroLabel.selected = ((Boolean) dataNode.get(interfaceC21252217zR8)).booleanValue();
        }
        return roomIntroLabel;
    }
}
