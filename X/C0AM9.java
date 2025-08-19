package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.multiscene.TeamFightPlayer;
import com.bytedance.android.live.liveinteract.multiscene.TeamFightPlayer__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AM9, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AM9 {
    public static InterfaceC21248117ym LIZIZ() {
        return TeamFightPlayer__ProtoDecoder.META;
    }

    public static TeamFightPlayer LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TeamFightPlayer teamFightPlayer = new TeamFightPlayer();
        ((ReflectiveFlexDataNode) teamFightPlayer.getDataNode()).setupFieldValueMapFrom(dataNode);
        TeamFightPlayer__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TeamFightPlayer__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            teamFightPlayer.userId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TeamFightPlayer__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            teamFightPlayer.userOpenId = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TeamFightPlayer__ProtoDecoder.meta_score;
        if (dataNode.contains(interfaceC21252217zR3)) {
            teamFightPlayer.score = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TeamFightPlayer__ProtoDecoder.meta_score_str;
        if (dataNode.contains(interfaceC21252217zR4)) {
            teamFightPlayer.scoreStr = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = TeamFightPlayer__ProtoDecoder.meta_score_fuzzy;
        if (dataNode.contains(interfaceC21252217zR5)) {
            teamFightPlayer.scoreFuzzy = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = TeamFightPlayer__ProtoDecoder.meta_contributors;
        if (dataNode.contains(interfaceC21252217zR6)) {
            teamFightPlayer.contributors = (TeamFightPlayer.TeamFightContributors) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = TeamFightPlayer__ProtoDecoder.meta_role;
        if (dataNode.contains(interfaceC21252217zR7)) {
            teamFightPlayer.role = ((Integer) dataNode.get(interfaceC21252217zR7)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = TeamFightPlayer__ProtoDecoder.meta_title_sponsor;
        if (dataNode.contains(interfaceC21252217zR8)) {
            teamFightPlayer.titleSponsor = (User) dataNode.get(interfaceC21252217zR8);
        }
        return teamFightPlayer;
    }
}
