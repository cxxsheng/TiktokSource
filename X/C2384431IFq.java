package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.XiguaParams;
import com.bytedance.android.live.base.model.user.XiguaParams__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384431IFq {
    public static InterfaceC21248117ym LIZIZ() {
        return XiguaParams__ProtoDecoder.META;
    }

    public static XiguaParams LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        XiguaParams xiguaParams = new XiguaParams();
        XiguaParams__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = XiguaParams__ProtoDecoder.meta_avatar_medium;
        if (dataNode.contains(interfaceC21252217zR)) {
            xiguaParams.avatarMedium = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = XiguaParams__ProtoDecoder.meta_xigua_uid;
        if (dataNode.contains(interfaceC21252217zR2)) {
            xiguaParams.xiguaUid = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = XiguaParams__ProtoDecoder.meta_nick_name;
        if (dataNode.contains(interfaceC21252217zR3)) {
            xiguaParams.nickName = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = XiguaParams__ProtoDecoder.meta_avatar_thumb;
        if (dataNode.contains(interfaceC21252217zR4)) {
            xiguaParams.avatarThumb = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = XiguaParams__ProtoDecoder.meta_user_auth_info;
        if (dataNode.contains(interfaceC21252217zR5)) {
            xiguaParams.userAuthInfo = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = XiguaParams__ProtoDecoder.meta_avatar_large;
        if (dataNode.contains(interfaceC21252217zR6)) {
            xiguaParams.avatarLarge = (ImageModel) dataNode.get(interfaceC21252217zR6);
        }
        return xiguaParams;
    }
}
