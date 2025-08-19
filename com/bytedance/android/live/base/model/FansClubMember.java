package com.bytedance.android.live.base.model;

import X.C0AR6;
import com.bytedance.android.live.api.IFansClubData;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.data.User.FansClub")
/* loaded from: classes51.dex */
public class FansClubMember implements C0AR6 {

    @SerializedName("data")
    public FansClubData data;

    @SerializedName("prefer_data")
    public Map<Integer, FansClubData> preferData;

    @Override // X.C0AR6
    public FansClubData getData() {
        return this.data;
    }

    @Override // X.C0AR6
    public Map<Integer, FansClubData> getPreferData() {
        return this.preferData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPreferData(Map<Integer, ? extends IFansClubData> map) {
        this.preferData = map;
    }

    public void setData(IFansClubData iFansClubData) {
        this.data = (FansClubData) iFansClubData;
    }
}
