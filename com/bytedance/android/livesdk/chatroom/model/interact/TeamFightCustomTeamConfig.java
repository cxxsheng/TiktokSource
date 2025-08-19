package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2537509qE;
import X.C260330A2a;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.TeamfightCustomTeamConfig")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class TeamFightCustomTeamConfig extends FlexModelBase<ITeamFightCustomTeamConfig> implements ITeamFightCustomTeamConfig, InterfaceC2508409lX, C07WH {
    public static final C2537509qE Companion = new C2537509qE();
    public static final InterfaceC21248117ym<TeamFightCustomTeamConfig> META;
    public static final InterfaceC21252217zR meta_anchor_info;
    public static final InterfaceC21252217zR meta_anchor_involved;
    public static final InterfaceC21252217zR meta_default_team_type;
    public static final InterfaceC21252217zR meta_team_config_map;

    @SerializedName("anchor_info")
    public final TeamFightTeamConfigUser anchorInfo;
    public NullableCachedModelProperty<TeamFightTeamConfigUser> anchorInfoDelegate;

    @SerializedName("anchor_involved")
    public final boolean anchorInvolved;

    @SerializedName("team_config_map")
    public final Map<Long, TeamFightTeamConfig> teamConfigMap;

    @SerializedName("default_team_type")
    public final int teamFightType;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ITeamFightCustomTeamConfig
    public TeamFightTeamConfigUser getAnchorInfo() {
        return this.anchorInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ITeamFightCustomTeamConfig
    public boolean getAnchorInvolved() {
        return ((Boolean) getDataNode().get(meta_anchor_involved, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ITeamFightCustomTeamConfig
    public int getTeamFightType() {
        return ((Integer) getDataNode().get(meta_default_team_type, 0)).intValue();
    }

    public TeamFightCustomTeamConfig() {
        super(ITeamFightCustomTeamConfig.class);
        this.anchorInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_anchor_info, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ITeamFightCustomTeamConfig
    public Map<Long, TeamFightTeamConfig> getTeamConfigMap() {
        return (Map) getDataNode().get(meta_team_config_map, MapsKt__MapsKt.emptyMap());
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("anchor_involved", 1, C260360A2d.LIZJ, null);
        meta_anchor_involved = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("team_config_map", 2, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.TeamfightTeamConfig")), AFLambdaS301S0000000_5.get$arr$(977));
        meta_team_config_map = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("anchor_info", 3, new C21247617yh("webcast.data.TeamfightTeamConfigUser"), AFLambdaS301S0000000_5.get$arr$(976));
        meta_anchor_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("default_team_type", 4, C260330A2a.LIZJ, null);
        meta_default_team_type = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TeamFightCustomTeamConfig.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TeamfightCustomTeamConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(TeamFightCustomTeamConfig.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeamFightCustomTeamConfig(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.anchorInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_anchor_info, null);
        getDataNode().initWith(reader, META);
    }
}
