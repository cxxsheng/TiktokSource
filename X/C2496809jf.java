package X;

import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem_HighlightDataComment__ProtoDecoder;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.PinCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2496809jf {
    public static InterfaceC21248117ym LIZIZ() {
        return HighlightItem_HighlightDataComment__ProtoDecoder.META;
    }

    public static C2496909jg LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2496909jg c2496909jg = new C2496909jg();
        HighlightItem_HighlightDataComment__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = HighlightItem_HighlightDataComment__ProtoDecoder.meta_scene;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2496909jg.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = HighlightItem_HighlightDataComment__ProtoDecoder.meta_chat_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2496909jg.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = HighlightItem_HighlightDataComment__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2496909jg.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = HighlightItem_HighlightDataComment__ProtoDecoder.meta_nick_name;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2496909jg.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = HighlightItem_HighlightDataComment__ProtoDecoder.meta_commenter_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2496909jg.e = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = HighlightItem_HighlightDataComment__ProtoDecoder.meta_commenter_open_id;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2496909jg.f = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = HighlightItem_HighlightDataComment__ProtoDecoder.meta_msg_id;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2496909jg.g = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = HighlightItem_HighlightDataComment__ProtoDecoder.meta_pre_id;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c2496909jg.h = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = HighlightItem_HighlightDataComment__ProtoDecoder.meta_pin_common;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c2496909jg.i = (PinCommon) dataNode.get(interfaceC21252217zR9);
        }
        return c2496909jg;
    }
}
