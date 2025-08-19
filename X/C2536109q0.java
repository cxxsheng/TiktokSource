package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.FollowGuideMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09q0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2536109q0 {
    public static InterfaceC21248117ym LIZIZ() {
        return FollowGuideMessage__ProtoDecoder.META;
    }

    public static C2536209q1 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2536209q1 c2536209q1 = new C2536209q1();
        FollowGuideMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FollowGuideMessage__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2536209q1.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FollowGuideMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2536209q1.b = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = FollowGuideMessage__ProtoDecoder.meta_avatarUrl;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2536209q1.c = (ImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = FollowGuideMessage__ProtoDecoder.meta_giftId;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2536209q1.d = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = FollowGuideMessage__ProtoDecoder.meta_hourRankInfo;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2536209q1.e = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = FollowGuideMessage__ProtoDecoder.meta_popupReason;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2536209q1.f = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = FollowGuideMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2536209q1.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR7);
        }
        return c2536209q1;
    }
}
