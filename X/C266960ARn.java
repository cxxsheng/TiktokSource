package X;

import com.bytedance.android.livesdk.chatroom.interact.model.ChangeMultiPkModeTabResponse__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.interact.model.MultiPKModeInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266960ARn {
    public static C266970ARo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C266970ARo c266970ARo = new C266970ARo();
        ChangeMultiPkModeTabResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ChangeMultiPkModeTabResponse__ProtoDecoder.meta_multi_pk_mode_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c266970ARo.LIZ = (MultiPKModeInfo) dataNode.get(interfaceC21252217zR);
        }
        return c266970ARo;
    }
}
