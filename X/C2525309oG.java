package X;

import com.bytedance.android.livesdk.message.model.InteractOpenDevelopMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09oG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2525309oG {
    public static InterfaceC21248117ym LIZIZ() {
        return InteractOpenDevelopMessage__ProtoDecoder.META;
    }

    public static C2525409oH LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2525409oH c2525409oH = new C2525409oH();
        InteractOpenDevelopMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = InteractOpenDevelopMessage__ProtoDecoder.meta_game_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2525409oH.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = InteractOpenDevelopMessage__ProtoDecoder.meta_develop;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2525409oH.b = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = InteractOpenDevelopMessage__ProtoDecoder.meta_app_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2525409oH.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = InteractOpenDevelopMessage__ProtoDecoder.meta_sign;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2525409oH.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = InteractOpenDevelopMessage__ProtoDecoder.meta_app_kind;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2525409oH.e = (Long) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = InteractOpenDevelopMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2525409oH.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR6);
        }
        return c2525409oH;
    }
}
