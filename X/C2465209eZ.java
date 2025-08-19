package X;

import com.bytedance.android.livesdk.message.model.LinkMicBattleModeMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09eZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2465209eZ {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBattleModeMessage__ProtoDecoder.META;
    }

    public static C2465309ea LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2465309ea c2465309ea = new C2465309ea();
        LinkMicBattleModeMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBattleModeMessage__ProtoDecoder.meta_mode;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2465309ea.a = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicBattleModeMessage__ProtoDecoder.meta_now;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2465309ea.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicBattleModeMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2465309ea.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c2465309ea;
    }
}
