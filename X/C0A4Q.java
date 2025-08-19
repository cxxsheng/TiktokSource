package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.CommonToastMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A4Q, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A4Q {
    public static InterfaceC21248117ym LIZIZ() {
        return CommonToastMessage__ProtoDecoder.META;
    }

    public static C1924207Yv LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1924207Yv c1924207Yv = new C1924207Yv();
        CommonToastMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CommonToastMessage__ProtoDecoder.meta_discardable;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1924207Yv.a = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CommonToastMessage__ProtoDecoder.meta_immediate;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1924207Yv.b = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CommonToastMessage__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1924207Yv.c = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = CommonToastMessage__ProtoDecoder.meta_background_color_start;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1924207Yv.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = CommonToastMessage__ProtoDecoder.meta_background_color_end;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c1924207Yv.e = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = CommonToastMessage__ProtoDecoder.meta_text_color;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c1924207Yv.f = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = CommonToastMessage__ProtoDecoder.meta_position;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c1924207Yv.g = ((Long) dataNode.get(interfaceC21252217zR7)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = CommonToastMessage__ProtoDecoder.meta_top_img;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c1924207Yv.h = (ImageModel) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = CommonToastMessage__ProtoDecoder.meta_top_img_width;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c1924207Yv.i = ((Long) dataNode.get(interfaceC21252217zR9)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = CommonToastMessage__ProtoDecoder.meta_top_img_height;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c1924207Yv.j = ((Long) dataNode.get(interfaceC21252217zR10)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR11 = CommonToastMessage__ProtoDecoder.meta_show_mongolia_layer;
        if (dataNode.contains(interfaceC21252217zR11)) {
            c1924207Yv.k = ((Boolean) dataNode.get(interfaceC21252217zR11)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR12 = CommonToastMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR12)) {
            c1924207Yv.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR12);
        }
        return c1924207Yv;
    }
}
