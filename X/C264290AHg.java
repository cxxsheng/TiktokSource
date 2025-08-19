package X;

import com.bytedance.android.livesdkapi.depend.model.live.LinkMicBattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AHg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264290AHg {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomLinkInfo__ProtoDecoder.META;
    }

    public static RoomLinkInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomLinkInfo roomLinkInfo = new RoomLinkInfo();
        ((ReflectiveFlexDataNode) roomLinkInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        RoomLinkInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomLinkInfo__ProtoDecoder.meta_channel_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomLinkInfo.channelId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomLinkInfo__ProtoDecoder.meta_rival_anchor_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            roomLinkInfo.guestId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomLinkInfo__ProtoDecoder.meta_linkmic_anchor_count;
        if (dataNode.contains(interfaceC21252217zR3)) {
            roomLinkInfo.linkmicAnchorCount = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomLinkInfo__ProtoDecoder.meta_battle_settings;
        if (dataNode.contains(interfaceC21252217zR4)) {
            roomLinkInfo.battleSetting = (LinkMicBattleSetting) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomLinkInfo__ProtoDecoder.meta_rival_anchor_open_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            roomLinkInfo.rivalAnchorOpenId = (String) dataNode.get(interfaceC21252217zR5);
        }
        return roomLinkInfo;
    }
}
