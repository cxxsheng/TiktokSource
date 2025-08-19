package X;

import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicBizExtra;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerGame;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerGame__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGO, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AGO {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerGame__ProtoDecoder.META;
    }

    public static LinkerGame LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkerGame linkerGame = new LinkerGame();
        ((ReflectiveFlexDataNode) linkerGame.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkerGame__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerGame__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkerGame.open_id = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkerGame__ProtoDecoder.meta_game_app_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkerGame.gameAppId = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkerGame__ProtoDecoder.meta_init_param;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkerGame.init_param = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkerGame__ProtoDecoder.meta_link_biz_extra;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkerGame.bizExtra = (LinkmicBizExtra) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkerGame__ProtoDecoder.meta_game_extra;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkerGame.gameExtra = (String) dataNode.get(interfaceC21252217zR5);
        }
        return linkerGame;
    }
}
