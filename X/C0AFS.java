package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomCartV2;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCartV2__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AFS, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AFS {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomCartV2__ProtoDecoder.META;
    }

    public static RoomCartV2 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomCartV2 roomCartV2 = new RoomCartV2();
        ((ReflectiveFlexDataNode) roomCartV2.getDataNode()).setupFieldValueMapFrom(dataNode);
        RoomCartV2__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomCartV2__ProtoDecoder.meta_show_cart;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomCartV2.showCart = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return roomCartV2;
    }
}
