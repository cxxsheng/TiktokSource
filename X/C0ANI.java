package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerFollowStrongGuideContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerFollowStrongGuideContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ANI {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerFollowStrongGuideContent__ProtoDecoder.META;
    }

    public static LinkerFollowStrongGuideContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkerFollowStrongGuideContent linkerFollowStrongGuideContent = new LinkerFollowStrongGuideContent();
        ((ReflectiveFlexDataNode) linkerFollowStrongGuideContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkerFollowStrongGuideContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerFollowStrongGuideContent__ProtoDecoder.meta_from_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkerFollowStrongGuideContent.user = (User) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkerFollowStrongGuideContent__ProtoDecoder.meta_to_user_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkerFollowStrongGuideContent.toUserId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkerFollowStrongGuideContent__ProtoDecoder.meta_from_user_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkerFollowStrongGuideContent.fromUserType = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkerFollowStrongGuideContent__ProtoDecoder.meta_to_user_open_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkerFollowStrongGuideContent.toUserOpenId = (String) dataNode.get(interfaceC21252217zR4);
        }
        return linkerFollowStrongGuideContent;
    }
}
