package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.gift.platform.core.model.PopupInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0smp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644480smp {
    public static C1644490smq LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1644490smq c1644490smq = new C1644490smq();
        PopupInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PopupInfo__ProtoDecoder.meta_scheme_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1644490smq.LIZLLL = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PopupInfo__ProtoDecoder.meta_pop_up_text;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1644490smq.LIZIZ = (IText) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = PopupInfo__ProtoDecoder.meta_pop_up_button_img;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1644490smq.LIZJ = (IImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = PopupInfo__ProtoDecoder.meta_pop_up_img;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1644490smq.LIZ = (IImageModel) dataNode.get(interfaceC21252217zR4);
        }
        return c1644490smq;
    }
}
