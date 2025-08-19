package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.syncdata.RoomChannelSettingsSyncData;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.syncdata.RoomChannelSettingsSyncData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579770r6S {
    public static RoomChannelSettingsSyncData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomChannelSettingsSyncData roomChannelSettingsSyncData = new RoomChannelSettingsSyncData();
        RoomChannelSettingsSyncData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomChannelSettingsSyncData__ProtoDecoder.meta_link_mic_switch;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomChannelSettingsSyncData.linkMicSwitch = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomChannelSettingsSyncData__ProtoDecoder.meta_member_invite_switch;
        if (dataNode.contains(interfaceC21252217zR2)) {
            roomChannelSettingsSyncData.memberInviteSwitch = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        return roomChannelSettingsSyncData;
    }
}
