package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.FansclubMessage;
import com.bytedance.android.livesdk.message.model.FansclubMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09jt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2498209jt {
    public static InterfaceC21248117ym LIZIZ() {
        return FansclubMessage__ProtoDecoder.META;
    }

    public static FansclubMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        FansclubMessage fansclubMessage = new FansclubMessage();
        ((ReflectiveFlexDataNode) fansclubMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        FansclubMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FansclubMessage__ProtoDecoder.meta_action;
        if (dataNode.contains(interfaceC21252217zR)) {
            fansclubMessage.action = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FansclubMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            fansclubMessage.content = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = FansclubMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR3)) {
            fansclubMessage.user = (User) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = FansclubMessage__ProtoDecoder.meta_upgrade_privilege;
        if (dataNode.contains(interfaceC21252217zR4)) {
            fansclubMessage.upgradePrivilege = (C09YI) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = FansclubMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            fansclubMessage.publicAreaCommon = (PublicAreaCommon) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = FansclubMessage__ProtoDecoder.meta_left_diamond;
        if (dataNode.contains(interfaceC21252217zR6)) {
            fansclubMessage.leftDiamond = (Long) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = FansclubMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            fansclubMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR7);
        }
        return fansclubMessage;
    }
}
