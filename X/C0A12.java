package X;

import com.bytedance.android.livesdk.chatroom.interact.model.GuestBattleConfigContent;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleUpdateSettingResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleUpdateSettingResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A12, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A12 {
    public static GuestBattleUpdateSettingResponse LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GuestBattleUpdateSettingResponse guestBattleUpdateSettingResponse = new GuestBattleUpdateSettingResponse();
        ((ReflectiveFlexDataNode) guestBattleUpdateSettingResponse.getDataNode()).setupFieldValueMapFrom(dataNode);
        GuestBattleUpdateSettingResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GuestBattleUpdateSettingResponse__ProtoDecoder.meta_config_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            guestBattleUpdateSettingResponse.configContent = (GuestBattleConfigContent) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GuestBattleUpdateSettingResponse__ProtoDecoder.meta_guest_battle_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            guestBattleUpdateSettingResponse.guestBattleInfo = (GuestBattleInfo) dataNode.get(interfaceC21252217zR2);
        }
        return guestBattleUpdateSettingResponse;
    }
}
