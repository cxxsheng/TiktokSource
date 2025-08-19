package X;

import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem_HighlightDataMicroAPP__ProtoDecoder;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.PinCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09jh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2497009jh {
    public static InterfaceC21248117ym LIZIZ() {
        return HighlightItem_HighlightDataMicroAPP__ProtoDecoder.META;
    }

    public static C2497109ji LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2497109ji c2497109ji = new C2497109ji();
        HighlightItem_HighlightDataMicroAPP__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = HighlightItem_HighlightDataMicroAPP__ProtoDecoder.meta_scene;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2497109ji.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = HighlightItem_HighlightDataMicroAPP__ProtoDecoder.meta_pin_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2497109ji.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = HighlightItem_HighlightDataMicroAPP__ProtoDecoder.meta_msg_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2497109ji.c = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = HighlightItem_HighlightDataMicroAPP__ProtoDecoder.meta_micro_app_avatar;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2497109ji.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = HighlightItem_HighlightDataMicroAPP__ProtoDecoder.meta_micro_app_name;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2497109ji.e = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = HighlightItem_HighlightDataMicroAPP__ProtoDecoder.meta_micro_app_introduction;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2497109ji.f = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = HighlightItem_HighlightDataMicroAPP__ProtoDecoder.meta_schema;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2497109ji.g = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = HighlightItem_HighlightDataMicroAPP__ProtoDecoder.meta_nick_name;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c2497109ji.h = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = HighlightItem_HighlightDataMicroAPP__ProtoDecoder.meta_micro_app_id;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c2497109ji.i = (String) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = HighlightItem_HighlightDataMicroAPP__ProtoDecoder.meta_pin_common;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c2497109ji.j = (PinCommon) dataNode.get(interfaceC21252217zR10);
        }
        return c2497109ji;
    }
}
