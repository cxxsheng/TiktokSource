package X;

import com.bytedance.android.livesdk.gift.model.ShowStatusLabel__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266690AQm {
    public static InterfaceC21248117ym LIZIZ() {
        return ShowStatusLabel__ProtoDecoder.META;
    }

    public static C266700AQn LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C266700AQn c266700AQn = new C266700AQn();
        ShowStatusLabel__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShowStatusLabel__ProtoDecoder.meta_show_status_label_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            c266700AQn.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ShowStatusLabel__ProtoDecoder.meta_show_status_label_text_transparency;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c266700AQn.LIZIZ = ((Float) dataNode.get(interfaceC21252217zR2)).floatValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ShowStatusLabel__ProtoDecoder.meta_show_status_label_bg_color;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c266700AQn.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        return c266700AQn;
    }
}
