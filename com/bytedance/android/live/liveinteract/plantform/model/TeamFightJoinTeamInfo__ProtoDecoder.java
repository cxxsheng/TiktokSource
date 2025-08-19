package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C264380AHp;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TeamFightJoinTeamInfo__ProtoDecoder implements IProtoDecoder<TeamFightJoinTeamInfo> {
    public static final C264380AHp Companion;
    public static final InterfaceC21248117ym<TeamFightJoinTeamInfo> META;
    public static final InterfaceC21252217zR meta_team_id;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C264380AHp c264380AHp = new C264380AHp();
        Companion = c264380AHp;
        C21247917yk c21247917yk = new C21247917yk("team_id", 1, C0A2Z.LIZJ, null);
        meta_team_id = c21247917yk;
        TeamFightJoinTeamInfo__ProtoDecoder$Companion$META$1 teamFightJoinTeamInfo__ProtoDecoder$Companion$META$1 = new TeamFightJoinTeamInfo__ProtoDecoder$Companion$META$1(c264380AHp);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.JoinTeamfightInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(TeamFightJoinTeamInfo.class, c21247617yh, arrayList, arrayList2, teamFightJoinTeamInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TeamFightJoinTeamInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264380AHp.LIZ(flexDataNode);
    }
}
