package X;

import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem_HighlightDataAnswer__ProtoDecoder;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.PinCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09jj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2497209jj {
    public static InterfaceC21248117ym LIZIZ() {
        return HighlightItem_HighlightDataAnswer__ProtoDecoder.META;
    }

    public static C2497309jk LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2497309jk c2497309jk = new C2497309jk();
        HighlightItem_HighlightDataAnswer__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = HighlightItem_HighlightDataAnswer__ProtoDecoder.meta_scene;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2497309jk.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = HighlightItem_HighlightDataAnswer__ProtoDecoder.meta_answer_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2497309jk.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = HighlightItem_HighlightDataAnswer__ProtoDecoder.meta_question;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2497309jk.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = HighlightItem_HighlightDataAnswer__ProtoDecoder.meta_answer;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2497309jk.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = HighlightItem_HighlightDataAnswer__ProtoDecoder.meta_audience_number;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2497309jk.e = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = HighlightItem_HighlightDataAnswer__ProtoDecoder.meta_audience_number_str;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2497309jk.f = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = HighlightItem_HighlightDataAnswer__ProtoDecoder.meta_nick_name;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2497309jk.g = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = HighlightItem_HighlightDataAnswer__ProtoDecoder.meta_anchor_id;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c2497309jk.h = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = HighlightItem_HighlightDataAnswer__ProtoDecoder.meta_commenter_id;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c2497309jk.i = ((Long) dataNode.get(interfaceC21252217zR9)).toString();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = HighlightItem_HighlightDataAnswer__ProtoDecoder.meta_question_msg_id;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c2497309jk.j = ((Long) dataNode.get(interfaceC21252217zR10)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR11 = HighlightItem_HighlightDataAnswer__ProtoDecoder.meta_answer_msg_id;
        if (dataNode.contains(interfaceC21252217zR11)) {
            c2497309jk.k = ((Long) dataNode.get(interfaceC21252217zR11)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR12 = HighlightItem_HighlightDataAnswer__ProtoDecoder.meta_pin_common;
        if (dataNode.contains(interfaceC21252217zR12)) {
            c2497309jk.l = (PinCommon) dataNode.get(interfaceC21252217zR12);
        }
        InterfaceC21252217zR interfaceC21252217zR13 = HighlightItem_HighlightDataAnswer__ProtoDecoder.meta_answer_open_id;
        if (dataNode.contains(interfaceC21252217zR13)) {
            c2497309jk.f1326m = (String) dataNode.get(interfaceC21252217zR13);
        }
        InterfaceC21252217zR interfaceC21252217zR14 = HighlightItem_HighlightDataAnswer__ProtoDecoder.meta_commenter_open_id;
        if (dataNode.contains(interfaceC21252217zR14)) {
            c2497309jk.n = (String) dataNode.get(interfaceC21252217zR14);
        }
        return c2497309jk;
    }
}
