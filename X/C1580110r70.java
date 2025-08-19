package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelAssetMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r70, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580110r70 {
    public static C1580100r6z LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1580100r6z c1580100r6z = new C1580100r6z();
        RoomChannelAssetMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomChannelAssetMessage__ProtoDecoder.meta_asset_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1580100r6z.b = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomChannelAssetMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1580100r6z.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c1580100r6z;
    }
}
