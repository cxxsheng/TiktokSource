package X;

import com.bytedance.android.live.liveinteract.plantform.model.TeamFightJoinTeamInfo;
import com.bytedance.android.live.liveinteract.plantform.model.TeamFightJoinTeamInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AHp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264380AHp {
    public static InterfaceC21248117ym LIZIZ() {
        return TeamFightJoinTeamInfo__ProtoDecoder.META;
    }

    public static TeamFightJoinTeamInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TeamFightJoinTeamInfo teamFightJoinTeamInfo = new TeamFightJoinTeamInfo();
        ((ReflectiveFlexDataNode) teamFightJoinTeamInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        TeamFightJoinTeamInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TeamFightJoinTeamInfo__ProtoDecoder.meta_team_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            teamFightJoinTeamInfo.teamId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        return teamFightJoinTeamInfo;
    }
}
