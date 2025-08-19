package X;

import com.bytedance.android.livesdk.chatroom.interact.model.LinkerChangeMultiPkTabOrTeamInfoContent;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkerChangeMultiPkTabOrTeamInfoContent__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.interact.model.MultiPKModeInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267000ARr {
    public static LinkerChangeMultiPkTabOrTeamInfoContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkerChangeMultiPkTabOrTeamInfoContent linkerChangeMultiPkTabOrTeamInfoContent = new LinkerChangeMultiPkTabOrTeamInfoContent();
        LinkerChangeMultiPkTabOrTeamInfoContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerChangeMultiPkTabOrTeamInfoContent__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkerChangeMultiPkTabOrTeamInfoContent.toast = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkerChangeMultiPkTabOrTeamInfoContent__ProtoDecoder.meta_multi_pk_mode_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkerChangeMultiPkTabOrTeamInfoContent.multiPKModeInfo = (MultiPKModeInfo) dataNode.get(interfaceC21252217zR2);
        }
        return linkerChangeMultiPkTabOrTeamInfoContent;
    }
}
