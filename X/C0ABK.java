package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CommentRole;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CommentRole__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ABK {
    public static CommentRole LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        CommentRole commentRole = new CommentRole();
        CommentRole__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CommentRole__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            commentRole.mRoleName = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CommentRole__ProtoDecoder.meta_avatar;
        if (dataNode.contains(interfaceC21252217zR2)) {
            commentRole.mRoleCharactor = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CommentRole__ProtoDecoder.meta_role_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            commentRole.mRoleId = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        return commentRole;
    }
}
