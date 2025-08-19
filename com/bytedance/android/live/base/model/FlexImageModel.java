package com.bytedance.android.live.base.model;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@IgnoreProtoFieldCheck
@ProtoMessage("webcast.im.FlexImageStruct")
/* loaded from: classes51.dex */
public class FlexImageModel extends ImageModel implements IImageModelExt {

    @SerializedName("top_border_height")
    public long topBorderHeight;

    @Override // com.bytedance.android.live.base.model.IImageModelExt
    public long flexImageTopBorderHeight() {
        return this.topBorderHeight;
    }

    public long getTopBorderHeight() {
        return this.topBorderHeight;
    }

    public void setTopBorderHeight(long j) {
        this.topBorderHeight = j;
    }
}
