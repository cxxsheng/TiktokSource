package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class IndustryCertificationProfile extends FlexModelBase<IIndustryCertificationProfile> implements IIndustryCertificationProfile {

    @SerializedName("bg_color")
    public String bgColor;

    @IgnoreProtoFieldCheck
    @SerializedName("cert_type")
    public int certType;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("content_color")
    public String contentColor;

    @SerializedName("icon")
    public ImageModel icon;

    @SerializedName("schema")
    public String schema;

    @Override // com.bytedance.android.live.base.model.user.IIndustryCertificationProfile
    public String getBgColor() {
        return this.bgColor;
    }

    @Override // com.bytedance.android.live.base.model.user.IIndustryCertificationProfile
    public String getContent() {
        return this.content;
    }

    @Override // com.bytedance.android.live.base.model.user.IIndustryCertificationProfile
    public String getContentColor() {
        return this.contentColor;
    }

    @Override // com.bytedance.android.live.base.model.user.IIndustryCertificationProfile
    public ImageModel getIcon() {
        return this.icon;
    }

    @Override // com.bytedance.android.live.base.model.user.IIndustryCertificationProfile
    public String getSchema() {
        return this.schema;
    }

    public IndustryCertificationProfile() {
        super(IIndustryCertificationProfile.class);
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setIcon(ImageModel imageModel) {
        this.icon = imageModel;
    }

    public void setSchema(String str) {
        this.schema = str;
    }
}
