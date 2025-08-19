package X;

import com.bytedance.android.live.base.model.user.ProfilePotentialCustomerInfo;
import com.bytedance.android.live.base.model.user.ProfilePotentialCustomerInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0avQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957890avQ {
    public static ProfilePotentialCustomerInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfilePotentialCustomerInfo profilePotentialCustomerInfo = new ProfilePotentialCustomerInfo();
        ProfilePotentialCustomerInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfilePotentialCustomerInfo__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            profilePotentialCustomerInfo.text = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfilePotentialCustomerInfo__ProtoDecoder.meta_jump_schema;
        if (dataNode.contains(interfaceC21252217zR2)) {
            profilePotentialCustomerInfo.jumpSchema = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ProfilePotentialCustomerInfo__ProtoDecoder.meta_sub_panel_json;
        if (dataNode.contains(interfaceC21252217zR3)) {
            profilePotentialCustomerInfo.subPanelJson = (String) dataNode.get(interfaceC21252217zR3);
        }
        return profilePotentialCustomerInfo;
    }
}
