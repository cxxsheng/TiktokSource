package X;

import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.FansChannelCreateInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266740AQr {
    public static InterfaceC21248117ym LIZIZ() {
        return FansChannelCreateInfo__ProtoDecoder.META;
    }

    public static C266750AQs LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C266750AQs c266750AQs = new C266750AQs();
        FansChannelCreateInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FansChannelCreateInfo__ProtoDecoder.meta_fans_channel_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c266750AQs.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FansChannelCreateInfo__ProtoDecoder.meta_group_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c266750AQs.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = FansChannelCreateInfo__ProtoDecoder.meta_group_id_str;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c266750AQs.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        return c266750AQs;
    }
}
