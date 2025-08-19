package X;

import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.live.base.model.live.RoomViewStats__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOP, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AOP {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomViewStats__ProtoDecoder.META;
    }

    public static RoomViewStats LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomViewStats roomViewStats = new RoomViewStats();
        RoomViewStats__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomViewStats__ProtoDecoder.meta_display_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomViewStats.displayType = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomViewStats__ProtoDecoder.meta_display_middle;
        if (dataNode.contains(interfaceC21252217zR2)) {
            roomViewStats.displayMiddle = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomViewStats__ProtoDecoder.meta_is_hidden;
        if (dataNode.contains(interfaceC21252217zR3)) {
            roomViewStats.isHidden = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomViewStats__ProtoDecoder.meta_display_long;
        if (dataNode.contains(interfaceC21252217zR4)) {
            roomViewStats.displayLong = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomViewStats__ProtoDecoder.meta_incremental;
        if (dataNode.contains(interfaceC21252217zR5)) {
            roomViewStats.incremental = ((Boolean) dataNode.get(interfaceC21252217zR5)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomViewStats__ProtoDecoder.meta_display_short;
        if (dataNode.contains(interfaceC21252217zR6)) {
            roomViewStats.displayShort = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RoomViewStats__ProtoDecoder.meta_display_value;
        if (dataNode.contains(interfaceC21252217zR7)) {
            roomViewStats.displayValue = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = RoomViewStats__ProtoDecoder.meta_display_version;
        if (dataNode.contains(interfaceC21252217zR8)) {
            roomViewStats.displayVersion = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        return roomViewStats;
    }
}
