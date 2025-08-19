package X;

import com.bytedance.android.livesdk.message.model.EcomFansClubMessage;
import com.bytedance.android.livesdk.message.model.EcomFansClubMessage_UserInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09WP, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09WP {
    public static InterfaceC21248117ym LIZIZ() {
        return EcomFansClubMessage_UserInfo__ProtoDecoder.META;
    }

    public static EcomFansClubMessage.UserInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EcomFansClubMessage.UserInfo userInfo = new EcomFansClubMessage.UserInfo();
        ((ReflectiveFlexDataNode) userInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        EcomFansClubMessage_UserInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EcomFansClubMessage_UserInfo__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            userInfo.userId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EcomFansClubMessage_UserInfo__ProtoDecoder.meta_level;
        if (dataNode.contains(interfaceC21252217zR2)) {
            userInfo.level = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return userInfo;
    }
}
