package com.bytedance.android.live.liveinteract.multiscene;

import X.C0A2Z;
import X.C0AM8;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.liveinteract.multiscene.TeamFightPlayer;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TeamFightPlayer_TeamFightContributors__ProtoDecoder implements IProtoDecoder<TeamFightPlayer.TeamFightContributors> {
    public static final C0AM8 Companion;
    public static final InterfaceC21248117ym<TeamFightPlayer.TeamFightContributors> META;
    public static final InterfaceC21252217zR meta_open_ids;
    public static final InterfaceC21252217zR meta_user_ids;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AM8 c0am8 = new C0AM8();
        Companion = c0am8;
        C21247917yk c21247917yk = new C21247917yk("user_ids", 1, new C1607280rop(C0A2Z.LIZJ), null);
        meta_user_ids = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("open_ids", 5000, new C1607280rop(C260390A2g.LIZJ), null);
        meta_open_ids = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        TeamFightPlayer_TeamFightContributors__ProtoDecoder$Companion$META$1 teamFightPlayer_TeamFightContributors__ProtoDecoder$Companion$META$1 = new TeamFightPlayer_TeamFightContributors__ProtoDecoder$Companion$META$1(c0am8);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicTeamfightContributors");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(TeamFightPlayer.TeamFightContributors.class, c21247617yh, arrayList, arrayList2, teamFightPlayer_TeamFightContributors__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TeamFightPlayer.TeamFightContributors decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AM8.LIZ(flexDataNode);
    }
}
