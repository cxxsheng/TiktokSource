package X;

import com.bytedance.android.gamecp.host_api.model.introducecard.GamePromoteInfo;
import com.bytedance.android.gamecp.live_impl.message.GamePromoteMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09g8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2474909g8 {
    public static C2475009g9 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2475009g9 c2475009g9 = new C2475009g9();
        GamePromoteMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GamePromoteMessage__ProtoDecoder.meta_show_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2475009g9.a = (GamePromoteInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GamePromoteMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2475009g9.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c2475009g9;
    }
}
