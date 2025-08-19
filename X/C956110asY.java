package X;

import com.bytedance.android.live.base.model.user.ProfileStyleParams;
import com.bytedance.android.live.base.model.user.ProfileStyleParams__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0asY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956110asY {
    public static ProfileStyleParams LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileStyleParams profileStyleParams = new ProfileStyleParams();
        ProfileStyleParams__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileStyleParams__ProtoDecoder.meta_profile_style;
        if (dataNode.contains(interfaceC21252217zR)) {
            profileStyleParams.profileStyle = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileStyleParams__ProtoDecoder.meta_profile_head_height;
        if (dataNode.contains(interfaceC21252217zR2)) {
            profileStyleParams.profileDynamicSpaceHeight = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ProfileStyleParams__ProtoDecoder.meta_profile_style_smart_switch;
        if (dataNode.contains(interfaceC21252217zR3)) {
            profileStyleParams.profileStyleSmartSwitch = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        return profileStyleParams;
    }
}
