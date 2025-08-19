package X;

import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicBizExtra;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicBizExtra__ProtoDecoder;
import com.bytedance.android.live.liveinteract.multianchor.model.OpenGameConfig;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AEN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AEN {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkmicBizExtra__ProtoDecoder.META;
    }

    public static LinkmicBizExtra LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkmicBizExtra linkmicBizExtra = new LinkmicBizExtra();
        ((ReflectiveFlexDataNode) linkmicBizExtra.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkmicBizExtra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkmicBizExtra__ProtoDecoder.meta_open_game_config;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkmicBizExtra.openGameInfo = (OpenGameConfig) dataNode.get(interfaceC21252217zR);
        }
        return linkmicBizExtra;
    }
}
