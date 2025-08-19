package X;

import com.bytedance.android.livesdk.message.model.ExhibitionChatMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09hM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2482509hM {
    public static InterfaceC21248117ym LIZIZ() {
        return ExhibitionChatMessage__ProtoDecoder.META;
    }

    public static C2482409hL LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2482409hL c2482409hL = new C2482409hL();
        ExhibitionChatMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ExhibitionChatMessage__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2482409hL.a = (Text) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ExhibitionChatMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2482409hL.b = (PublicAreaCommon) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ExhibitionChatMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2482409hL.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c2482409hL;
    }
}
