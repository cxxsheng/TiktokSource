package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.CommonMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09hZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2483809hZ {
    public static InterfaceC21248117ym LIZIZ() {
        return CommonMessage__ProtoDecoder.META;
    }

    public static C2483709hY LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2483709hY c2483709hY = new C2483709hY();
        CommonMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CommonMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2483709hY.a = (User) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CommonMessage__ProtoDecoder.meta_scene;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2483709hY.b = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CommonMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2483709hY.c = (PublicAreaCommon) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = CommonMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2483709hY.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return c2483709hY;
    }
}
