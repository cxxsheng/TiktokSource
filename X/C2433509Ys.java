package X;

import com.bytedance.android.livesdk.message.model.LinkMicBattleCancelMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Ys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2433509Ys {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBattleCancelMessage__ProtoDecoder.META;
    }

    public static C2433609Yt LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2433609Yt c2433609Yt = new C2433609Yt();
        LinkMicBattleCancelMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBattleCancelMessage__ProtoDecoder.meta_channel_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2433609Yt.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicBattleCancelMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2433609Yt.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c2433609Yt;
    }
}
