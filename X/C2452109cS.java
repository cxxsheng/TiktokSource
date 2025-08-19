package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.RedPacket_UserInfo__ProtoDecoder;
import com.bytedance.common.utility.Lists;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09cS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2452109cS {
    public static InterfaceC21248117ym LIZIZ() {
        return RedPacket_UserInfo__ProtoDecoder.META;
    }

    public static C2452209cT LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2452209cT c2452209cT = new C2452209cT();
        RedPacket_UserInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RedPacket_UserInfo__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RedPacket_UserInfo__ProtoDecoder.meta_user_open_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2452209cT.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RedPacket_UserInfo__ProtoDecoder.meta_nickname;
        if (dataNode.contains(interfaceC21252217zR3)) {
            dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RedPacket_UserInfo__ProtoDecoder.meta_avatar_thumb;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2452209cT.LJ = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        ImageModel imageModel = c2452209cT.LJ;
        if (imageModel != null && !Lists.isEmpty(imageModel.mUrls)) {
            c2452209cT.LIZLLL = c2452209cT.LJ.mUrls.get(0);
        }
        return c2452209cT;
    }
}
