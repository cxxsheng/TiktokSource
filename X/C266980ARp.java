package X;

import com.bytedance.android.livesdk.chatroom.interact.model.ChangeMultiPkTeamResponse__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.interact.model.MultiPKModeInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266980ARp {
    public static C266990ARq LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C266990ARq c266990ARq = new C266990ARq();
        ChangeMultiPkTeamResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ChangeMultiPkTeamResponse__ProtoDecoder.meta_multi_pk_mode_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c266990ARq.LIZ = (MultiPKModeInfo) dataNode.get(interfaceC21252217zR);
        }
        return c266990ARq;
    }
}
