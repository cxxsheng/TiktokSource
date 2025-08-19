package X;

import com.bytedance.android.livesdkapi.depend.model.live.ChannelInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AMQ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AMQ {
    public static InterfaceC21248117ym LIZIZ() {
        return ChannelInfo__ProtoDecoder.META;
    }

    public static C0AMS LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AMS c0ams = new C0AMS();
        ChannelInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ChannelInfo__ProtoDecoder.meta_layout;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ams.LIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ChannelInfo__ProtoDecoder.meta_vendor;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0ams.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ChannelInfo__ProtoDecoder.meta_dimension;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0ams.LIZJ = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return c0ams;
    }
}
