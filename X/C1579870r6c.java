package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.DisbandChannelResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579870r6c {
    public static C1578880r51 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1578880r51 c1578880r51 = new C1578880r51();
        DisbandChannelResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DisbandChannelResponse__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1578880r51.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return c1578880r51;
    }
}
