package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.GiftIMPriority;
import com.bytedance.android.livesdk.message.model.NobleUpgradeMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A03, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A03 {
    public static InterfaceC21248117ym LIZIZ() {
        return NobleUpgradeMessage__ProtoDecoder.META;
    }

    public static C0A02 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0A02 c0a02 = new C0A02();
        NobleUpgradeMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = NobleUpgradeMessage__ProtoDecoder.meta_open_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0a02.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = NobleUpgradeMessage__ProtoDecoder.meta_background_pop;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0a02.b = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = NobleUpgradeMessage__ProtoDecoder.meta_background_normal;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0a02.c = (ImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = NobleUpgradeMessage__ProtoDecoder.meta_display_style;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0a02.d = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = NobleUpgradeMessage__ProtoDecoder.meta_priority;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0a02.e = (GiftIMPriority) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = NobleUpgradeMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0a02.mFromUser = (User) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = NobleUpgradeMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c0a02.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR7);
        }
        return c0a02;
    }
}
