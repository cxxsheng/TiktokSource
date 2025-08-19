package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.GameBackgroundImageMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09gE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2475509gE {
    public static InterfaceC21248117ym LIZIZ() {
        return GameBackgroundImageMessage__ProtoDecoder.META;
    }

    public static C2475609gF LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2475609gF c2475609gF = new C2475609gF();
        GameBackgroundImageMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GameBackgroundImageMessage__ProtoDecoder.meta_image;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2475609gF.a = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GameBackgroundImageMessage__ProtoDecoder.meta_change_ms;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2475609gF.b = (Long) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GameBackgroundImageMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2475609gF.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c2475609gF;
    }
}
