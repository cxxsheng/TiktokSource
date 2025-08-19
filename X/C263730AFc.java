package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo;
import com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo_DynamicBorderInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AFc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263730AFc {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomBorderInfo_DynamicBorderInfo__ProtoDecoder.META;
    }

    public static RoomBorderInfo.DynamicBorderInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomBorderInfo.DynamicBorderInfo dynamicBorderInfo = new RoomBorderInfo.DynamicBorderInfo();
        RoomBorderInfo_DynamicBorderInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomBorderInfo_DynamicBorderInfo__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            dynamicBorderInfo.assetId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        return dynamicBorderInfo;
    }
}
