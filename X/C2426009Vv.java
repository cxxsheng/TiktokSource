package X;

import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem_HighlightDataImCommon__ProtoDecoder;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.PictureTextStyle;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.PinCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2426009Vv {
    public static InterfaceC21248117ym LIZIZ() {
        return HighlightItem_HighlightDataImCommon__ProtoDecoder.META;
    }

    public static C2426109Vw LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2426109Vw c2426109Vw = new C2426109Vw();
        HighlightItem_HighlightDataImCommon__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = HighlightItem_HighlightDataImCommon__ProtoDecoder.meta_scene;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2426109Vw.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = HighlightItem_HighlightDataImCommon__ProtoDecoder.meta_pin_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2426109Vw.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = HighlightItem_HighlightDataImCommon__ProtoDecoder.meta_msg_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2426109Vw.c = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = HighlightItem_HighlightDataImCommon__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2426109Vw.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = HighlightItem_HighlightDataImCommon__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2426109Vw.e = (Text) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = HighlightItem_HighlightDataImCommon__ProtoDecoder.meta_pin_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2426109Vw.f = (PinCommon) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = HighlightItem_HighlightDataImCommon__ProtoDecoder.meta_picture_text_style;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2426109Vw.g = (PictureTextStyle) dataNode.get(interfaceC21252217zR7);
        }
        return c2426109Vw;
    }
}
