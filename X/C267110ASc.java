package X;

import com.bytedance.android.livesdk.chatroom.interact.model.AutoMatchBanner__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267110ASc {
    public static C267120ASd LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C267120ASd c267120ASd = new C267120ASd();
        AutoMatchBanner__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AutoMatchBanner__ProtoDecoder.meta_main_guide_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            c267120ASd.LIZ = (Text) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AutoMatchBanner__ProtoDecoder.meta_sub_guide_text;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c267120ASd.LIZIZ = (Text) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AutoMatchBanner__ProtoDecoder.meta_button_text;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c267120ASd.LIZJ = (Text) dataNode.get(interfaceC21252217zR3);
        }
        return c267120ASd;
    }
}
