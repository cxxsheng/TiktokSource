package X;

import com.bytedance.android.livesdk.message.model.RoomBorderMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09iE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2487909iE {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomBorderMessage__ProtoDecoder.META;
    }

    public static C2488009iF LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2488009iF c2488009iF = new C2488009iF();
        RoomBorderMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomBorderMessage__ProtoDecoder.meta_border_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2488009iF.a = (RoomBorderInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomBorderMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2488009iF.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c2488009iF;
    }
}
