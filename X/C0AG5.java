package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus_OffReason__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AG5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AG5 {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomAuthStatus_OffReason__ProtoDecoder.META;
    }

    public static RoomAuthStatus.OffReason LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomAuthStatus.OffReason offReason = new RoomAuthStatus.OffReason();
        ((ReflectiveFlexDataNode) offReason.getDataNode()).setupFieldValueMapFrom(dataNode);
        RoomAuthStatus_OffReason__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomAuthStatus_OffReason__ProtoDecoder.meta_gift;
        if (dataNode.contains(interfaceC21252217zR)) {
            offReason.gift = (String) dataNode.get(interfaceC21252217zR);
        }
        return offReason;
    }
}
