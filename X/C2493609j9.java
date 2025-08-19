package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.ExhibitionTopLeftMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09j9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2493609j9 {
    public static InterfaceC21248117ym LIZIZ() {
        return ExhibitionTopLeftMessage__ProtoDecoder.META;
    }

    public static C2493709jA LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2493709jA c2493709jA = new C2493709jA();
        ExhibitionTopLeftMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ExhibitionTopLeftMessage__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2493709jA.a = (Text) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ExhibitionTopLeftMessage__ProtoDecoder.meta_top_title;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2493709jA.b = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ExhibitionTopLeftMessage__ProtoDecoder.meta_gift_icon;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2493709jA.c = (ImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ExhibitionTopLeftMessage__ProtoDecoder.meta_exhibition_entrance_url;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2493709jA.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ExhibitionTopLeftMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2493709jA.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR5);
        }
        return c2493709jA;
    }
}
