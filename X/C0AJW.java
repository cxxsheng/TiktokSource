package X;

import com.bytedance.android.live.base.model.user.IndustryCertificationRoom;
import com.bytedance.android.live.base.model.user.IndustryCertificationRoom__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJW, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJW {
    public static InterfaceC21248117ym LIZIZ() {
        return IndustryCertificationRoom__ProtoDecoder.META;
    }

    public static IndustryCertificationRoom LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        IndustryCertificationRoom industryCertificationRoom = new IndustryCertificationRoom();
        IndustryCertificationRoom__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = IndustryCertificationRoom__ProtoDecoder.meta_room_owner;
        if (dataNode.contains(interfaceC21252217zR)) {
            industryCertificationRoom.mRoomOwner = (C266480APr) dataNode.get(interfaceC21252217zR);
        }
        return industryCertificationRoom;
    }
}
