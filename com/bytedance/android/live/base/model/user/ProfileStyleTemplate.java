package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class ProfileStyleTemplate {
    public static long TEMPLATE_ECOM = 1;
    public static long TEMPLATE_HONOUR = 0;
    public static long TEMPLATE_LOCAL_LIFE = 3;

    @SerializedName("template_description")
    public String templateDescription;

    @SerializedName("template_id")
    public long templateId;

    @SerializedName("template_name")
    public String templateName;

    @SerializedName("template_url")
    public IImageModel templateUrl;

    public String getTemplateDescription() {
        return this.templateDescription;
    }

    public long getTemplateId() {
        return this.templateId;
    }

    public String getTemplateName() {
        return this.templateName;
    }

    public IImageModel getTemplateUrl() {
        return this.templateUrl;
    }
}
