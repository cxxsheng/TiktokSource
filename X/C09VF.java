package X;

import com.bytedance.android.livesdk.message.linker.MultiAnchorExtra;
import com.bytedance.android.livesdk.message.linker.MultiAnchorExtra__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09VF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09VF {
    public static InterfaceC21248117ym LIZIZ() {
        return MultiAnchorExtra__ProtoDecoder.META;
    }

    public static MultiAnchorExtra LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        MultiAnchorExtra multiAnchorExtra = new MultiAnchorExtra();
        ((ReflectiveFlexDataNode) multiAnchorExtra.getDataNode()).setupFieldValueMapFrom(dataNode);
        MultiAnchorExtra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MultiAnchorExtra__ProtoDecoder.meta_invite_role;
        if (dataNode.contains(interfaceC21252217zR)) {
            multiAnchorExtra.mInviteRole = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return multiAnchorExtra;
    }
}
