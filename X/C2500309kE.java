package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.UserPrivilegeChangeMessage;
import com.bytedance.android.livesdk.message.model.UserPrivilegeChangeMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09kE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2500309kE {
    public static InterfaceC21248117ym LIZIZ() {
        return UserPrivilegeChangeMessage__ProtoDecoder.META;
    }

    public static UserPrivilegeChangeMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        UserPrivilegeChangeMessage userPrivilegeChangeMessage = new UserPrivilegeChangeMessage();
        UserPrivilegeChangeMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UserPrivilegeChangeMessage__ProtoDecoder.meta_user_privilege_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            userPrivilegeChangeMessage.a = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = UserPrivilegeChangeMessage__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            userPrivilegeChangeMessage.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = UserPrivilegeChangeMessage__ProtoDecoder.meta_user_open_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            userPrivilegeChangeMessage.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = UserPrivilegeChangeMessage__ProtoDecoder.meta_avatar_border;
        if (dataNode.contains(interfaceC21252217zR4)) {
            userPrivilegeChangeMessage.d = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = UserPrivilegeChangeMessage__ProtoDecoder.meta_thumb_avatar_border;
        if (dataNode.contains(interfaceC21252217zR5)) {
            userPrivilegeChangeMessage.e = (ImageModel) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = UserPrivilegeChangeMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            userPrivilegeChangeMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR6);
        }
        return userPrivilegeChangeMessage;
    }
}
