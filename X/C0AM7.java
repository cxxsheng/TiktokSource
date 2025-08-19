package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkedUserInfo;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkedUserInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AM7, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AM7 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkedUserInfo__ProtoDecoder.META;
    }

    public static LinkedUserInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkedUserInfo linkedUserInfo = new LinkedUserInfo();
        ((ReflectiveFlexDataNode) linkedUserInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkedUserInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkedUserInfo__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkedUserInfo.userId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkedUserInfo__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkedUserInfo.openUserId = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkedUserInfo__ProtoDecoder.meta_nick_name;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkedUserInfo.nickName = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkedUserInfo__ProtoDecoder.meta_avatar_thumb;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkedUserInfo.avatarThumb = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        return linkedUserInfo;
    }
}
