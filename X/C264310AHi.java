package X;

import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra_SrConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264310AHi {
    public static InterfaceC21248117ym LIZIZ() {
        return StreamUrlExtra_SrConfig__ProtoDecoder.META;
    }

    public static StreamUrlExtra.SrConfig LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        StreamUrlExtra.SrConfig srConfig = new StreamUrlExtra.SrConfig();
        ((ReflectiveFlexDataNode) srConfig.getDataNode()).setupFieldValueMapFrom(dataNode);
        StreamUrlExtra_SrConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = StreamUrlExtra_SrConfig__ProtoDecoder.meta_antialiasing;
        if (dataNode.contains(interfaceC21252217zR)) {
            srConfig.antiAlias = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = StreamUrlExtra_SrConfig__ProtoDecoder.meta_strength;
        if (dataNode.contains(interfaceC21252217zR2)) {
            srConfig.strength = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = StreamUrlExtra_SrConfig__ProtoDecoder.meta_enable;
        if (dataNode.contains(interfaceC21252217zR3)) {
            srConfig.enabled = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        return srConfig;
    }
}
