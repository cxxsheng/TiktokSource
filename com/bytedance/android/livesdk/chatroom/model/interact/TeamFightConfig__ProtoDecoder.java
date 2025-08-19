package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C0AL7;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TeamFightConfig__ProtoDecoder implements IProtoDecoder<TeamFightConfig> {
    public static final C0AL7 Companion;
    public static final InterfaceC21248117ym<TeamFightConfig> META;
    public static final InterfaceC21252217zR meta_custom_team_config;
    public static final InterfaceC21252217zR meta_duration_list;
    public static final InterfaceC21252217zR meta_finish_fallback_delay_sec;
    public static final InterfaceC21252217zR meta_score_type_info_list;
    public static final InterfaceC21252217zR meta_score_type_list;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_custom_team_config$_anonymous_$0() {
        return C21247217yd.LIZJ(ITeamFightCustomTeamConfig.class);
    }

    public static final Type meta_score_type_info_list$_anonymous_() {
        TeamFightConfig_ScoreInfo__ProtoDecoder.Companion.getClass();
        return TeamFightConfig_ScoreInfo__ProtoDecoder.META;
    }

    static {
        C0AL7 c0al7 = new C0AL7();
        Companion = c0al7;
        C21247917yk c21247917yk = new C21247917yk("score_type_list", 3, new C1607280rop(C260330A2a.LIZJ), null);
        meta_score_type_list = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("finish_fallback_delay_sec", 2, c0a2z, null);
        meta_finish_fallback_delay_sec = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("score_type_info_list", 4, new C1607280rop(new C21247617yh("webcast.api.linkmic_profit.GetTeamfightConfResponse.ScoreType")), new AObjectS15S0000000_5(BuildConfig.VERSION_CODE));
        meta_score_type_info_list = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("custom_team_config", 6, new C21247617yh("webcast.data.TeamfightCustomTeamConfig"), new AObjectS15S0000000_5(123));
        meta_custom_team_config = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("duration_list", 1, new C1607280rop(c0a2z), null);
        meta_duration_list = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk3, c21247917yk, c21247917yk2, c21247917yk4};
        TeamFightConfig__ProtoDecoder$Companion$META$1 teamFightConfig__ProtoDecoder$Companion$META$1 = new TeamFightConfig__ProtoDecoder$Companion$META$1(c0al7);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.GetTeamfightConfResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(TeamFightConfig.class, c21247617yh, arrayList, teamFightConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TeamFightConfig decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AL7.LIZ(flexDataNode);
    }
}
