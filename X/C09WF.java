package X;

import com.bytedance.android.livesdk.message.model.EcomFansClubMessage;
import com.bytedance.android.livesdk.message.model.EcomFansClubMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09WF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09WF {
    public static InterfaceC21248117ym LIZIZ() {
        return EcomFansClubMessage__ProtoDecoder.META;
    }

    public static EcomFansClubMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EcomFansClubMessage ecomFansClubMessage = new EcomFansClubMessage();
        ((ReflectiveFlexDataNode) ecomFansClubMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        EcomFansClubMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EcomFansClubMessage__ProtoDecoder.meta_action;
        if (dataNode.contains(interfaceC21252217zR)) {
            ecomFansClubMessage.action = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EcomFansClubMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR2)) {
            ecomFansClubMessage.user = (EcomFansClubMessage.UserInfo) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = EcomFansClubMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            ecomFansClubMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return ecomFansClubMessage;
    }
}
