package com.bytedance.android.live.base.model.user;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.IndustryCertification")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class IndustryCertification extends FlexModelBase<IIndustryCertification> implements IIndustryCertification {

    @SerializedName("profile")
    public IndustryCertificationProfile profile;

    @SerializedName("room")
    public IndustryCertificationRoom room;

    @Override // com.bytedance.android.live.base.model.user.IIndustryCertification
    public IndustryCertificationProfile getProfile() {
        return this.profile;
    }

    @Override // com.bytedance.android.live.base.model.user.IIndustryCertification
    public IndustryCertificationRoom getRoom() {
        return this.room;
    }

    public IndustryCertification() {
        super(IIndustryCertification.class);
    }

    public void setProfile(IndustryCertificationProfile industryCertificationProfile) {
        this.profile = industryCertificationProfile;
    }

    public void setRoom(IndustryCertificationRoom industryCertificationRoom) {
        this.room = industryCertificationRoom;
    }
}
