package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.LinkerContributeMessage;
import com.bytedance.android.livesdk.message.model.LinkerContributeMessage_UserContribute__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09fh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2472209fh {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerContributeMessage_UserContribute__ProtoDecoder.META;
    }

    public static LinkerContributeMessage.UserContribute LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkerContributeMessage.UserContribute userContribute = new LinkerContributeMessage.UserContribute();
        ((ReflectiveFlexDataNode) userContribute.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkerContributeMessage_UserContribute__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerContributeMessage_UserContribute__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            userContribute.userId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkerContributeMessage_UserContribute__ProtoDecoder.meta_rank;
        if (dataNode.contains(interfaceC21252217zR2)) {
            userContribute.rank = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkerContributeMessage_UserContribute__ProtoDecoder.meta_score;
        if (dataNode.contains(interfaceC21252217zR3)) {
            userContribute.score = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkerContributeMessage_UserContribute__ProtoDecoder.meta_nickname;
        if (dataNode.contains(interfaceC21252217zR4)) {
            userContribute.nickname = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkerContributeMessage_UserContribute__ProtoDecoder.meta_avatar_thumb;
        if (dataNode.contains(interfaceC21252217zR5)) {
            userContribute.avatarThumb = (ImageModel) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkerContributeMessage_UserContribute__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR6)) {
            userContribute.openId = (String) dataNode.get(interfaceC21252217zR6);
        }
        return userContribute;
    }
}
