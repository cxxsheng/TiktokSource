package X;

import com.bytedance.android.livesdk.message.model.FraternityMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Vy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2426309Vy {
    public static InterfaceC21248117ym LIZIZ() {
        return FraternityMessage__ProtoDecoder.META;
    }

    public static C1870607Ef LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1870607Ef c1870607Ef = new C1870607Ef();
        FraternityMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FraternityMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1870607Ef.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FraternityMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1870607Ef.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c1870607Ef;
    }
}
