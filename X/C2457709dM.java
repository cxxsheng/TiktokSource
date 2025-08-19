package X;

import com.bytedance.android.livesdk.message.model.GameGiftStatusMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09dM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2457709dM {
    public static InterfaceC21248117ym LIZIZ() {
        return GameGiftStatusMessage__ProtoDecoder.META;
    }

    public static C2457809dN LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2457809dN c2457809dN = new C2457809dN();
        GameGiftStatusMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GameGiftStatusMessage__ProtoDecoder.meta_game_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2457809dN.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GameGiftStatusMessage__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2457809dN.b = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GameGiftStatusMessage__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2457809dN.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GameGiftStatusMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2457809dN.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return c2457809dN;
    }
}
