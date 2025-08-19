package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.SocialMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09kC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2500109kC {
    public static InterfaceC21248117ym LIZIZ() {
        return SocialMessage__ProtoDecoder.META;
    }

    public static C2500209kD LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2500209kD c2500209kD = new C2500209kD();
        SocialMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = SocialMessage__ProtoDecoder.meta_action;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2500209kD.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = SocialMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2500209kD.b = (User) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = SocialMessage__ProtoDecoder.meta_share_target;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2500209kD.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = SocialMessage__ProtoDecoder.meta_share_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2500209kD.d = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = SocialMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2500209kD.e = (PublicAreaCommon) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = SocialMessage__ProtoDecoder.meta_share_total_count;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2500209kD.f = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = SocialMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2500209kD.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR7);
        }
        return c2500209kD;
    }
}
