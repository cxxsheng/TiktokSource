package X;

import com.bytedance.android.livesdk.message.model.ToastMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09bW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2446309bW {
    public static InterfaceC21248117ym LIZIZ() {
        return ToastMessage__ProtoDecoder.META;
    }

    public static C2446409bX LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2446409bX c2446409bX = new C2446409bX();
        ToastMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ToastMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2446409bX.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ToastMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2446409bX.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c2446409bX;
    }
}
