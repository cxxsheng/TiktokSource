package X;

import com.bytedance.android.livesdk.chatroom.model.InteractListResponse;
import com.bytedance.android.livesdk.chatroom.model.InteractListResponse_OpenPlatformInteractInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AS4, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AS4 {
    public static InteractListResponse.OpenPlatformInteractInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        InteractListResponse.OpenPlatformInteractInfo openPlatformInteractInfo = new InteractListResponse.OpenPlatformInteractInfo();
        ((ReflectiveFlexDataNode) openPlatformInteractInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        InteractListResponse_OpenPlatformInteractInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = InteractListResponse_OpenPlatformInteractInfo__ProtoDecoder.meta_app_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            openPlatformInteractInfo.appId = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = InteractListResponse_OpenPlatformInteractInfo__ProtoDecoder.meta_interactive_screen_cast;
        if (dataNode.contains(interfaceC21252217zR2)) {
            openPlatformInteractInfo.interactiveScreenCast = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = InteractListResponse_OpenPlatformInteractInfo__ProtoDecoder.meta_interact_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            openPlatformInteractInfo.interactType = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return openPlatformInteractInfo;
    }
}
