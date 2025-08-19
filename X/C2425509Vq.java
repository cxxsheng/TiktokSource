package X;

import com.bytedance.android.livesdk.message.linker.LinkerCloseContent;
import com.bytedance.android.livesdk.message.linker.LinkerCloseContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Vq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2425509Vq {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerCloseContent__ProtoDecoder.META;
    }

    public static LinkerCloseContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkerCloseContent linkerCloseContent = new LinkerCloseContent();
        ((ReflectiveFlexDataNode) linkerCloseContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkerCloseContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerCloseContent__ProtoDecoder.meta_source;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkerCloseContent.source = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return linkerCloseContent;
    }
}
