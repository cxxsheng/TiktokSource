package X;

import com.bytedance.android.livesdkapi.depend.model.live.HotRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.HotRoomInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A1I, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A1I {
    public static InterfaceC21248117ym LIZIZ() {
        return HotRoomInfo__ProtoDecoder.META;
    }

    public static HotRoomInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        HotRoomInfo hotRoomInfo = new HotRoomInfo();
        HotRoomInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = HotRoomInfo__ProtoDecoder.meta_BitMap;
        if (dataNode.contains(interfaceC21252217zR)) {
            hotRoomInfo.bitMap = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return hotRoomInfo;
    }
}
