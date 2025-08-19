package X;

import com.bytedance.android.livesdk.message.model.RoomStreamAdaptationMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09vh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2571409vh {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomStreamAdaptationMessage__ProtoDecoder.META;
    }

    public static C2571509vi LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2571509vi c2571509vi = new C2571509vi();
        RoomStreamAdaptationMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomStreamAdaptationMessage__ProtoDecoder.meta_adaptation_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2571509vi.a = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomStreamAdaptationMessage__ProtoDecoder.meta_adaptation_height_ratio;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2571509vi.b = ((Float) dataNode.get(interfaceC21252217zR2)).floatValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomStreamAdaptationMessage__ProtoDecoder.meta_adaptation_body_center_ratio;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2571509vi.c = ((Float) dataNode.get(interfaceC21252217zR3)).floatValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomStreamAdaptationMessage__ProtoDecoder.meta_adaptation_content_top_ratio;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2571509vi.d = ((Float) dataNode.get(interfaceC21252217zR4)).floatValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomStreamAdaptationMessage__ProtoDecoder.meta_adaptation_content_bottom_ratio;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2571509vi.e = ((Float) dataNode.get(interfaceC21252217zR5)).floatValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomStreamAdaptationMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2571509vi.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR6);
        }
        return c2571509vi;
    }
}
