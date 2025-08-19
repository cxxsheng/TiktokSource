package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.VSShowChatMessageCommentRoleConfig;
import com.bytedance.android.livesdk.message.model.VSShowChatMessageCommentRoleConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Vd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2424209Vd {
    public static InterfaceC21248117ym LIZIZ() {
        return VSShowChatMessageCommentRoleConfig__ProtoDecoder.META;
    }

    public static VSShowChatMessageCommentRoleConfig LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VSShowChatMessageCommentRoleConfig vSShowChatMessageCommentRoleConfig = new VSShowChatMessageCommentRoleConfig();
        VSShowChatMessageCommentRoleConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VSShowChatMessageCommentRoleConfig__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            vSShowChatMessageCommentRoleConfig.charactorName = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VSShowChatMessageCommentRoleConfig__ProtoDecoder.meta_avatar;
        if (dataNode.contains(interfaceC21252217zR2)) {
            vSShowChatMessageCommentRoleConfig.charactorAvatar = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        return vSShowChatMessageCommentRoleConfig;
    }
}
