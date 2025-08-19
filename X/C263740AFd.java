package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo;
import com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AFd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263740AFd {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomBorderInfo__ProtoDecoder.META;
    }

    public static RoomBorderInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomBorderInfo roomBorderInfo = new RoomBorderInfo();
        RoomBorderInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomBorderInfo__ProtoDecoder.meta_border_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomBorderInfo.borderType = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomBorderInfo__ProtoDecoder.meta_static_border;
        if (dataNode.contains(interfaceC21252217zR2)) {
            roomBorderInfo.staticBorderInfo = (RoomBorderInfo.StaticBorderInfo) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomBorderInfo__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR3)) {
            roomBorderInfo.duration = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomBorderInfo__ProtoDecoder.meta_dynamic_border;
        if (dataNode.contains(interfaceC21252217zR4)) {
            roomBorderInfo.dynamicBorderInfo = (RoomBorderInfo.DynamicBorderInfo) dataNode.get(interfaceC21252217zR4);
        }
        return roomBorderInfo;
    }
}
