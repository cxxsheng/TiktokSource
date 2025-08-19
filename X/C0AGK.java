package X;

import com.bytedance.android.livesdk.chatroom.model.FastMatchResultTag;
import com.bytedance.android.livesdk.chatroom.model.FastMatchResultTag__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AGK {
    public static InterfaceC21248117ym LIZIZ() {
        return FastMatchResultTag__ProtoDecoder.META;
    }

    public static FastMatchResultTag LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        FastMatchResultTag fastMatchResultTag = new FastMatchResultTag();
        ((ReflectiveFlexDataNode) fastMatchResultTag.getDataNode()).setupFieldValueMapFrom(dataNode);
        FastMatchResultTag__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FastMatchResultTag__ProtoDecoder.meta_value;
        if (dataNode.contains(interfaceC21252217zR)) {
            fastMatchResultTag.value = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FastMatchResultTag__ProtoDecoder.meta_tag_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            fastMatchResultTag.tagName = (String) dataNode.get(interfaceC21252217zR2);
        }
        return fastMatchResultTag;
    }
}
