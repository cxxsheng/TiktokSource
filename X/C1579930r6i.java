package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelGiftMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579930r6i {
    public static C1579470r5y LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1579470r5y c1579470r5y = new C1579470r5y();
        RoomChannelGiftMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomChannelGiftMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1579470r5y.b = (User) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomChannelGiftMessage__ProtoDecoder.meta_rtf_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1579470r5y.c = (Text) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomChannelGiftMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1579470r5y.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c1579470r5y;
    }
}
