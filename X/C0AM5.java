package X;

import com.bytedance.android.livesdk.chatroom.model.interact.AdventureLocation;
import com.bytedance.android.livesdk.chatroom.model.interact.AdventureLocation__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AM5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AM5 {
    public static InterfaceC21248117ym LIZIZ() {
        return AdventureLocation__ProtoDecoder.META;
    }

    public static AdventureLocation LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AdventureLocation adventureLocation = new AdventureLocation();
        AdventureLocation__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AdventureLocation__ProtoDecoder.meta_x;
        if (dataNode.contains(interfaceC21252217zR)) {
            adventureLocation.x = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AdventureLocation__ProtoDecoder.meta_y;
        if (dataNode.contains(interfaceC21252217zR2)) {
            adventureLocation.y = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return adventureLocation;
    }
}
