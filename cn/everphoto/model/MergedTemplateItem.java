package cn.everphoto.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class MergedTemplateItem implements Serializable {

    @SerializedName("ulike_info")
    public final TemplateResponseItem cutSameInfo;

    @SerializedName("mv_info")
    public final MvModel mvInfo;

    @SerializedName("template_id")
    public final long templateId;

    @SerializedName("template_type")
    public final int type;

    @SerializedName("url_prefix")
    public final String[] urlPrefix;

    public final TemplateResponseItem getCutSameInfo() {
        return this.cutSameInfo;
    }

    public final MvModel getMvInfo() {
        return this.mvInfo;
    }

    public final long getTemplateId() {
        return this.templateId;
    }

    public final int getType() {
        return this.type;
    }

    public final String[] getUrlPrefix() {
        return this.urlPrefix;
    }

    public MergedTemplateItem() {
        this(-1L, -1, null, null, null);
    }

    public MergedTemplateItem(long j, int i, TemplateResponseItem templateResponseItem, MvModel mvModel, String[] strArr) {
        this.templateId = j;
        this.type = i;
        this.cutSameInfo = templateResponseItem;
        this.mvInfo = mvModel;
        this.urlPrefix = strArr;
    }
}
