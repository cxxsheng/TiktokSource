package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.InvitorInfo;
import com.bytedance.android.livesdk.message.model.InvitorInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Zd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2434609Zd {
    public static InterfaceC21248117ym LIZIZ() {
        return InvitorInfo__ProtoDecoder.META;
    }

    public static InvitorInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        InvitorInfo invitorInfo = new InvitorInfo();
        ((ReflectiveFlexDataNode) invitorInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        InvitorInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = InvitorInfo__ProtoDecoder.meta_invitor_nick_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            invitorInfo.invitorNickName = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = InvitorInfo__ProtoDecoder.meta_invitor_avatar;
        if (dataNode.contains(interfaceC21252217zR2)) {
            invitorInfo.invitorAvatar = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        return invitorInfo;
    }
}
