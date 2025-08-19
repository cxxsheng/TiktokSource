package X;

import com.bytedance.android.livesdkapi.depend.model.live.LinkMicBattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.LinkMicBattleSetting__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AHh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264300AHh {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBattleSetting__ProtoDecoder.META;
    }

    public static LinkMicBattleSetting LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBattleSetting linkMicBattleSetting = new LinkMicBattleSetting();
        ((ReflectiveFlexDataNode) linkMicBattleSetting.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBattleSetting__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBattleSetting__ProtoDecoder.meta_battle_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicBattleSetting.battleId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicBattleSetting__ProtoDecoder.meta_theme;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicBattleSetting.theme = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicBattleSetting__ProtoDecoder.meta_activity_mode;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicBattleSetting.activityMode = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicBattleSetting__ProtoDecoder.meta_match_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicBattleSetting.matchType = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkMicBattleSetting__ProtoDecoder.meta_start_time_ms;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkMicBattleSetting.startTimeMs = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkMicBattleSetting__ProtoDecoder.meta_team_mode;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkMicBattleSetting.teamMode = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LinkMicBattleSetting__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR7)) {
            linkMicBattleSetting.duration = ((Long) dataNode.get(interfaceC21252217zR7)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = LinkMicBattleSetting__ProtoDecoder.meta_channel_id;
        if (dataNode.contains(interfaceC21252217zR8)) {
            linkMicBattleSetting.channelId = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = LinkMicBattleSetting__ProtoDecoder.meta_finished;
        if (dataNode.contains(interfaceC21252217zR9)) {
            linkMicBattleSetting.finished = ((Long) dataNode.get(interfaceC21252217zR9)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = LinkMicBattleSetting__ProtoDecoder.meta_play_mode;
        if (dataNode.contains(interfaceC21252217zR10)) {
            linkMicBattleSetting.playMode = ((Long) dataNode.get(interfaceC21252217zR10)).longValue();
        }
        return linkMicBattleSetting;
    }
}
