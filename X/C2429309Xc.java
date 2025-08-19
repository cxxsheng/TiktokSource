package X;

import com.bytedance.android.livesdk.message.model.GroupShowUserUpdateMessage;
import com.bytedance.android.livesdk.message.model.GroupShowUserUpdateMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Xc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2429309Xc {
    public static InterfaceC21248117ym LIZIZ() {
        return GroupShowUserUpdateMessage__ProtoDecoder.META;
    }

    public static GroupShowUserUpdateMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GroupShowUserUpdateMessage groupShowUserUpdateMessage = new GroupShowUserUpdateMessage();
        ((ReflectiveFlexDataNode) groupShowUserUpdateMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        GroupShowUserUpdateMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GroupShowUserUpdateMessage__ProtoDecoder.meta_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            groupShowUserUpdateMessage.info = (C266510APu) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GroupShowUserUpdateMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            groupShowUserUpdateMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return groupShowUserUpdateMessage;
    }
}
