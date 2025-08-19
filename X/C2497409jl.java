package X;

import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem_HighlightDataVideo__ProtoDecoder;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.PinCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09jl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2497409jl {
    public static InterfaceC21248117ym LIZIZ() {
        return HighlightItem_HighlightDataVideo__ProtoDecoder.META;
    }

    public static C2497509jm LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2497509jm c2497509jm = new C2497509jm();
        HighlightItem_HighlightDataVideo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = HighlightItem_HighlightDataVideo__ProtoDecoder.meta_scene;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2497509jm.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = HighlightItem_HighlightDataVideo__ProtoDecoder.meta_video_pin_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2497509jm.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = HighlightItem_HighlightDataVideo__ProtoDecoder.meta_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2497509jm.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = HighlightItem_HighlightDataVideo__ProtoDecoder.meta_item_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2497509jm.d = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = HighlightItem_HighlightDataVideo__ProtoDecoder.meta_item_type;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2497509jm.e = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = HighlightItem_HighlightDataVideo__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2497509jm.f = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = HighlightItem_HighlightDataVideo__ProtoDecoder.meta_nick_name;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2497509jm.g = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = HighlightItem_HighlightDataVideo__ProtoDecoder.meta_msg_id;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c2497509jm.h = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = HighlightItem_HighlightDataVideo__ProtoDecoder.meta_role;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c2497509jm.i = ((Long) dataNode.get(interfaceC21252217zR9)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = HighlightItem_HighlightDataVideo__ProtoDecoder.meta_pin_common;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c2497509jm.j = (PinCommon) dataNode.get(interfaceC21252217zR10);
        }
        return c2497509jm;
    }
}
