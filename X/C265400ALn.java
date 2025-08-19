package X;

import com.bytedance.android.livesdk.chatroom.model.interact.LinkLeaveResult;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkLeaveResult__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265400ALn {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkLeaveResult__ProtoDecoder.META;
    }

    public static LinkLeaveResult LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkLeaveResult linkLeaveResult = new LinkLeaveResult();
        ((ReflectiveFlexDataNode) linkLeaveResult.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkLeaveResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkLeaveResult__ProtoDecoder.meta_diamond_count;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkLeaveResult.mDiamondCount = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        return linkLeaveResult;
    }
}
