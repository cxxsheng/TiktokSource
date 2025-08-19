package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.data.ShareItemStyle;
import com.bytedance.android.live.base.model.data.ShareItemStyle__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09xc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2583309xc {
    public static InterfaceC21248117ym LIZIZ() {
        return ShareItemStyle__ProtoDecoder.META;
    }

    public static ShareItemStyle LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ShareItemStyle shareItemStyle = new ShareItemStyle();
        ShareItemStyle__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShareItemStyle__ProtoDecoder.meta_item_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            shareItemStyle.itemType = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ShareItemStyle__ProtoDecoder.meta_item_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            shareItemStyle.itemId = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ShareItemStyle__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR3)) {
            shareItemStyle.icon = (IImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ShareItemStyle__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR4)) {
            shareItemStyle.name = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ShareItemStyle__ProtoDecoder.meta_name_color;
        if (dataNode.contains(interfaceC21252217zR5)) {
            shareItemStyle.nameColor = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ShareItemStyle__ProtoDecoder.meta_schema;
        if (dataNode.contains(interfaceC21252217zR6)) {
            shareItemStyle.schema = (String) dataNode.get(interfaceC21252217zR6);
        }
        return shareItemStyle;
    }
}
