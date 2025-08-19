package X;

import com.bytedance.android.livesdkapi.depend.model.live.VipData;
import com.bytedance.android.livesdkapi.depend.model.live.VipData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGA, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AGA {
    public static InterfaceC21248117ym LIZIZ() {
        return VipData__ProtoDecoder.META;
    }

    public static VipData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VipData vipData = new VipData();
        VipData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VipData__ProtoDecoder.meta_vip_room;
        if (dataNode.contains(interfaceC21252217zR)) {
            vipData.vipRoom = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return vipData;
    }
}
