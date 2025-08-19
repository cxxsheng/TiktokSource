package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.QuitChannelResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579880r6d {
    public static C1578890r52 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1578890r52 c1578890r52 = new C1578890r52();
        QuitChannelResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = QuitChannelResponse__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1578890r52.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return c1578890r52;
    }
}
