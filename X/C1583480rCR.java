package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.OptItem;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.OptItem__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rCR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583480rCR {
    public static OptItem LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        OptItem optItem = new OptItem();
        OptItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OptItem__ProtoDecoder.meta_item_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            optItem.itemId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = OptItem__ProtoDecoder.meta_priority;
        if (dataNode.contains(interfaceC21252217zR2)) {
            optItem.priority = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = OptItem__ProtoDecoder.meta_display_area;
        if (dataNode.contains(interfaceC21252217zR3)) {
            optItem.area = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        return optItem;
    }
}
