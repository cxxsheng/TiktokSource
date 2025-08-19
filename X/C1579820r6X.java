package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.AccessChannelResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579820r6X {
    public static C1579830r6Y LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1579830r6Y c1579830r6Y = new C1579830r6Y();
        AccessChannelResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AccessChannelResponse__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1579830r6Y.LIZJ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AccessChannelResponse__ProtoDecoder.meta_channel_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1579830r6Y.LIZ = (C1579700r6L) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AccessChannelResponse__ProtoDecoder.meta_need_review;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1579830r6Y.LIZIZ = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        return c1579830r6Y;
    }
}
