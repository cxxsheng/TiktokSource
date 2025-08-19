package X;

import com.bytedance.android.livesdkapi.depend.model.live.ChannelInfoInRoom__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AMR, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AMR {
    public static InterfaceC21248117ym LIZIZ() {
        return ChannelInfoInRoom__ProtoDecoder.META;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0AMS, X.0AMT] */
    public static C0AMT LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ?? r2 = new C0AMS() { // from class: X.0AMT
        };
        ChannelInfoInRoom__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ChannelInfoInRoom__ProtoDecoder.meta_layout;
        if (dataNode.contains(interfaceC21252217zR)) {
            r2.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ChannelInfoInRoom__ProtoDecoder.meta_vendor;
        if (dataNode.contains(interfaceC21252217zR2)) {
            r2.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ChannelInfoInRoom__ProtoDecoder.meta_dimension;
        if (dataNode.contains(interfaceC21252217zR3)) {
            r2.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return r2;
    }
}
