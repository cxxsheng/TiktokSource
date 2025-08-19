package X;

import com.bytedance.android.livesdk.message.model.VSShowEffectMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ZM, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09ZM {
    public static InterfaceC21248117ym LIZIZ() {
        return VSShowEffectMessage__ProtoDecoder.META;
    }

    public static C09ZN LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C09ZN c09zn = new C09ZN();
        VSShowEffectMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VSShowEffectMessage__ProtoDecoder.meta_flash_operating_place;
        if (dataNode.contains(interfaceC21252217zR)) {
            c09zn.a = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VSShowEffectMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c09zn.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c09zn;
    }
}
