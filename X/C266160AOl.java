package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo;
import com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo_StaticBorderInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266160AOl {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomBorderInfo_StaticBorderInfo__ProtoDecoder.META;
    }

    public static RoomBorderInfo.StaticBorderInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomBorderInfo.StaticBorderInfo staticBorderInfo = new RoomBorderInfo.StaticBorderInfo();
        RoomBorderInfo_StaticBorderInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomBorderInfo_StaticBorderInfo__ProtoDecoder.meta_bottom;
        if (dataNode.contains(interfaceC21252217zR)) {
            staticBorderInfo.bottom = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomBorderInfo_StaticBorderInfo__ProtoDecoder.meta_right;
        if (dataNode.contains(interfaceC21252217zR2)) {
            staticBorderInfo.right = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomBorderInfo_StaticBorderInfo__ProtoDecoder.meta_left;
        if (dataNode.contains(interfaceC21252217zR3)) {
            staticBorderInfo.left = (ImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomBorderInfo_StaticBorderInfo__ProtoDecoder.meta_top;
        if (dataNode.contains(interfaceC21252217zR4)) {
            staticBorderInfo.top = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        return staticBorderInfo;
    }
}
