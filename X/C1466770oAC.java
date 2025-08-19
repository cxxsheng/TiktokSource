package X;

import com.bytedance.android.live.broadcastgame.opengame.network.OpenAudienceStartResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oAC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466770oAC {
    public static C1465910o8o LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1465910o8o c1465910o8o = new C1465910o8o();
        OpenAudienceStartResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OpenAudienceStartResponse__ProtoDecoder.meta_is_adult;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1465910o8o.LIZJ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = OpenAudienceStartResponse__ProtoDecoder.meta_need_verify;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1465910o8o.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = OpenAudienceStartResponse__ProtoDecoder.meta_start_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1465910o8o.LIZ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        return c1465910o8o;
    }
}
