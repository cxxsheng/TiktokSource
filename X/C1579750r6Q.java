package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.CreateChannelResponse__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579750r6Q {
    public static C1579400r5r LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1579400r5r c1579400r5r = new C1579400r5r();
        CreateChannelResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CreateChannelResponse__ProtoDecoder.meta_guide_toast;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1579400r5r.LIZJ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CreateChannelResponse__ProtoDecoder.meta_create_tips;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1579400r5r.LIZIZ = (Text) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CreateChannelResponse__ProtoDecoder.meta_channel_info;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1579400r5r.LIZ = (C1579700r6L) dataNode.get(interfaceC21252217zR3);
        }
        return c1579400r5r;
    }
}
