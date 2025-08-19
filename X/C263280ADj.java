package X;

import com.bytedance.android.live.broadcastgame.api.model.response.EntranceInfoResponse_EntranceInfo__ProtoDecoder;
import com.bytedance.android.livesdk.message.model.AudienceEntranceInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263280ADj {
    public static C263290ADk LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C263290ADk c263290ADk = new C263290ADk();
        EntranceInfoResponse_EntranceInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EntranceInfoResponse_EntranceInfo__ProtoDecoder.meta_entrances;
        if (dataNode.contains(interfaceC21252217zR)) {
            c263290ADk.LIZ = (AudienceEntranceInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EntranceInfoResponse_EntranceInfo__ProtoDecoder.meta_disable_entrance;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c263290ADk.LIZIZ = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        return c263290ADk;
    }
}
