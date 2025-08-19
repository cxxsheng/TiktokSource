package com.bytedance.android.live.liveinteract.plantform.model;

import X.C265450ALs;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.LinkmicAudiencePairUser")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class PairUser extends FlexModelBase<IPairUser> implements IPairUser {

    @SerializedName("guest")
    public C265450ALs guest;

    @SerializedName("investor")
    public C265450ALs investor;
    public ILinkPlayerInfoBridge realGuest;
    public ILinkPlayerInfoBridge realInvestor;

    public PairUser() {
        super(IPairUser.class);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IPairUser
    public ILinkPlayerInfoBridge getGuest() {
        if (this.realGuest == null && this.guest != null) {
            LinkPlayerInfo linkPlayerInfo = new LinkPlayerInfo();
            this.realGuest = linkPlayerInfo;
            linkPlayerInfo.setUser(this.guest.LIZ);
        }
        return this.realGuest;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IPairUser
    public ILinkPlayerInfoBridge getInvestor() {
        if (this.realInvestor == null && this.investor != null) {
            LinkPlayerInfo linkPlayerInfo = new LinkPlayerInfo();
            this.realInvestor = linkPlayerInfo;
            linkPlayerInfo.setUser(this.investor.LIZ);
        }
        return this.realInvestor;
    }
}
