package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.message.CommentRoleConfig;
import com.bytedance.android.livesdkapi.message.CommentRoleConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A99, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A99 {
    public static InterfaceC21248117ym LIZIZ() {
        return CommentRoleConfig__ProtoDecoder.META;
    }

    public static CommentRoleConfig LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        CommentRoleConfig commentRoleConfig = new CommentRoleConfig();
        ((ReflectiveFlexDataNode) commentRoleConfig.getDataNode()).setupFieldValueMapFrom(dataNode);
        CommentRoleConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CommentRoleConfig__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            commentRoleConfig.charactorName = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CommentRoleConfig__ProtoDecoder.meta_avatar;
        if (dataNode.contains(interfaceC21252217zR2)) {
            commentRoleConfig.charactorAvatar = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CommentRoleConfig__ProtoDecoder.meta_role_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            commentRoleConfig.roleId = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        return commentRoleConfig;
    }
}
