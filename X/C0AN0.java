package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo_GuestBattleUIInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AN0, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AN0 {
    public static InterfaceC21248117ym LIZIZ() {
        return GuestBattleInfo_GuestBattleUIInfo__ProtoDecoder.META;
    }

    public static GuestBattleInfo.GuestBattleUIInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GuestBattleInfo.GuestBattleUIInfo guestBattleUIInfo = new GuestBattleInfo.GuestBattleUIInfo();
        ((ReflectiveFlexDataNode) guestBattleUIInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        GuestBattleInfo_GuestBattleUIInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GuestBattleInfo_GuestBattleUIInfo__ProtoDecoder.meta_open_animation;
        if (dataNode.contains(interfaceC21252217zR)) {
            guestBattleUIInfo.openAnimation = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GuestBattleInfo_GuestBattleUIInfo__ProtoDecoder.meta_score_icon;
        if (dataNode.contains(interfaceC21252217zR2)) {
            guestBattleUIInfo.scoreIcon = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GuestBattleInfo_GuestBattleUIInfo__ProtoDecoder.meta_hot_battle_open_animation;
        if (dataNode.contains(interfaceC21252217zR3)) {
            guestBattleUIInfo.hotBattleAnimation = (IImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GuestBattleInfo_GuestBattleUIInfo__ProtoDecoder.meta_sprint_open_animation;
        if (dataNode.contains(interfaceC21252217zR4)) {
            guestBattleUIInfo.sprintAnimation = (IImageModel) dataNode.get(interfaceC21252217zR4);
        }
        return guestBattleUIInfo;
    }
}
