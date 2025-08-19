package com.bytedance.android.live.base.model.vip;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.data.VIPBadge")
/* loaded from: classes51.dex */
public class VipBadge {

    @SerializedName("icons")
    public Map<Long, ImageModel> icons;

    public Map<Long, ImageModel> getIcons() {
        return this.icons;
    }

    public void setIcons(Map<Long, ImageModel> map) {
        this.icons = map;
    }
}
