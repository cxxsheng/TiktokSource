package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes28.dex */
public final class SubscriptionConfig implements Serializable {

    @SerializedName("notice")
    public String noticeTitle = "";

    @SerializedName("service_account_id")
    public String serviceAccountId = "";

    @SerializedName("subcategory_subscribe_infos")
    public List<SubcategorySubscribeInfo> subcategorySubscribeInfos;

    public final String getNoticeTitle() {
        return this.noticeTitle;
    }

    public final String getServiceAccountId() {
        return this.serviceAccountId;
    }

    public final List<SubcategorySubscribeInfo> getSubcategorySubscribeInfos() {
        return this.subcategorySubscribeInfos;
    }

    public final void setNoticeTitle(String str) {
        this.noticeTitle = str;
    }

    public final void setServiceAccountId(String str) {
        this.serviceAccountId = str;
    }

    public final void setSubcategorySubscribeInfos(List<SubcategorySubscribeInfo> list) {
        this.subcategorySubscribeInfos = list;
    }
}
