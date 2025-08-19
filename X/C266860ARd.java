package X;

import com.bytedance.android.livesdk.chatroom.interact.model.RivalsTipBar__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266860ARd {
    public static C266870ARe LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C266870ARe c266870ARe = new C266870ARe();
        RivalsTipBar__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RivalsTipBar__ProtoDecoder.meta_action;
        if (dataNode.contains(interfaceC21252217zR)) {
            c266870ARe.LIZLLL = (C0ASI) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RivalsTipBar__ProtoDecoder.meta_countdown;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c266870ARe.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RivalsTipBar__ProtoDecoder.meta_scheme_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c266870ARe.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RivalsTipBar__ProtoDecoder.meta_info_content_tpl;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c266870ARe.LIZ = (String) dataNode.get(interfaceC21252217zR4);
        }
        return c266870ARe;
    }
}
