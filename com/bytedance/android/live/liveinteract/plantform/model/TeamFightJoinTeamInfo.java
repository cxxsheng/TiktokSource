package com.bytedance.android.live.liveinteract.plantform.model;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class TeamFightJoinTeamInfo extends FlexModelBase<ITeamFightJoinTeamInfo> implements ITeamFightJoinTeamInfo {

    @SerializedName("team_id")
    public long teamId;

    public int hashCode() {
        return (int) this.teamId;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ITeamFightJoinTeamInfo
    public long getTeamId() {
        return this.teamId;
    }

    public TeamFightJoinTeamInfo() {
        super(ITeamFightJoinTeamInfo.class);
    }

    public boolean isEqual(TeamFightJoinTeamInfo teamFightJoinTeamInfo) {
        if (teamFightJoinTeamInfo == null || this.teamId != teamFightJoinTeamInfo.teamId) {
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof TeamFightJoinTeamInfo) && this.teamId == ((TeamFightJoinTeamInfo) obj).teamId) {
            return true;
        }
        return false;
    }
}
