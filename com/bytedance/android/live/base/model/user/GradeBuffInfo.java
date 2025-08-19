package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.GradeBuffInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class GradeBuffInfo extends FlexModelBase<IGradeBuffInfo> implements IGradeBuffInfo {

    @SerializedName("buff_badge")
    public ImageModel buffBadge;

    @SerializedName("buff_level")
    public int buffLevel;

    @SerializedName("end_time")
    public int endTime;

    @SerializedName("status")
    public int status;

    @Override // com.bytedance.android.live.base.model.user.IGradeBuffInfo
    public ImageModel getBuffBadge() {
        return this.buffBadge;
    }

    @Override // com.bytedance.android.live.base.model.user.IGradeBuffInfo
    public int getBuffLevel() {
        return this.buffLevel;
    }

    @Override // com.bytedance.android.live.base.model.user.IGradeBuffInfo
    public int getEndTime() {
        return this.endTime;
    }

    @Override // com.bytedance.android.live.base.model.user.IGradeBuffInfo
    public int getStatus() {
        return this.status;
    }

    public GradeBuffInfo() {
        super(IGradeBuffInfo.class);
    }

    @Override // com.bytedance.android.live.base.model.user.IGradeBuffInfo
    public void setBuffLevel(int i) {
        this.buffLevel = i;
    }

    @Override // com.bytedance.android.live.base.model.user.IGradeBuffInfo
    public void setEndTime(int i) {
        this.endTime = i;
    }

    @Override // com.bytedance.android.live.base.model.user.IGradeBuffInfo
    public void setStatus(int i) {
        this.status = i;
    }

    @Override // com.bytedance.android.live.base.model.user.IGradeBuffInfo
    public void setBuffBadge(IImageModel iImageModel) {
        this.buffBadge = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel);
    }
}
