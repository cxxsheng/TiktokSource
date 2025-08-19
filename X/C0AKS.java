package X;

import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.RoomLinkMicAnchorSettings;
import com.bytedance.android.livesdk.chatroom.model.interact.RoomLinkMicAnchorSettings__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AKS, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AKS {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomLinkMicAnchorSettings__ProtoDecoder.META;
    }

    public static RoomLinkMicAnchorSettings LIZ(FlexDataNode dataNode) {
        List<ILinkmicSetting> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomLinkMicAnchorSettings roomLinkMicAnchorSettings = new RoomLinkMicAnchorSettings();
        RoomLinkMicAnchorSettings__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomLinkMicAnchorSettings__ProtoDecoder.meta_settings;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (roomLinkMicAnchorSettings.settings == null) {
                arrayList = new ArrayList<>();
            }
            return roomLinkMicAnchorSettings;
        }
        roomLinkMicAnchorSettings.settings = arrayList;
        return roomLinkMicAnchorSettings;
    }
}
