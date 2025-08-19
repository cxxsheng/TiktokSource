package X;

import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppIntroPanelFinishedResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263320ADn {
    public static C263330ADo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C263330ADo c263330ADo = new C263330ADo();
        MiniAppIntroPanelFinishedResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MiniAppIntroPanelFinishedResponse__ProtoDecoder.meta_Success;
        if (dataNode.contains(interfaceC21252217zR)) {
            c263330ADo.LIZ = (Boolean) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MiniAppIntroPanelFinishedResponse__ProtoDecoder.meta_Feedback;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c263330ADo.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        return c263330ADo;
    }
}
