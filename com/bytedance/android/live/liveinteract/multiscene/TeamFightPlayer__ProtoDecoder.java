package com.bytedance.android.live.liveinteract.multiscene;

import X.C0A2Z;
import X.C0AM9;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TeamFightPlayer__ProtoDecoder implements IProtoDecoder<TeamFightPlayer> {
    public static final C0AM9 Companion;
    public static final InterfaceC21248117ym<TeamFightPlayer> META;
    public static final InterfaceC21252217zR meta_contributors;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_role;
    public static final InterfaceC21252217zR meta_score;
    public static final InterfaceC21252217zR meta_score_fuzzy;
    public static final InterfaceC21252217zR meta_score_str;
    public static final InterfaceC21252217zR meta_title_sponsor;
    public static final InterfaceC21252217zR meta_user_id;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AM9 c0am9 = new C0AM9();
        Companion = c0am9;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, c0a2z, null);
        meta_user_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("open_id", 5000, c260390A2g, null);
        meta_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("score", 2, c0a2z, null);
        meta_score = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("score_str", 3, c260390A2g, null);
        meta_score_str = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("score_fuzzy", 4, c260390A2g, null);
        meta_score_fuzzy = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("contributors", 5, new C21247617yh("webcast.data.LinkmicTeamfightContributors"), AFLambdaS301S0000000_5.get$arr$(608));
        meta_contributors = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("role", 6, C260330A2a.LIZJ, null);
        meta_role = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("title_sponsor", 7, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(609));
        meta_title_sponsor = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk3, c21247917yk7, c21247917yk, c21247917yk2, c21247917yk5, c21247917yk6, c21247917yk4};
        TeamFightPlayer__ProtoDecoder$Companion$META$1 teamFightPlayer__ProtoDecoder$Companion$META$1 = new TeamFightPlayer__ProtoDecoder$Companion$META$1(c0am9);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicTeamfightPlayer");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(TeamFightPlayer.class, c21247617yh, arrayList, arrayList2, teamFightPlayer__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TeamFightPlayer decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AM9.LIZ(flexDataNode);
    }
}
