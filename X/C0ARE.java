package X;

import com.bytedance.android.livesdk.chatroom.interact.model.AnchorLinkSettings__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.interact.model.AnchorLinkmicUserSettings;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARE, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ARE {
    public static C0ARH LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ARH c0arh = new C0ARH();
        AnchorLinkSettings__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorLinkSettings__ProtoDecoder.meta_settings;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0arh.LIZ = (AnchorLinkmicUserSettings) dataNode.get(interfaceC21252217zR);
        }
        return c0arh;
    }
}
