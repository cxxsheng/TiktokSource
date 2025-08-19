package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes51.dex */
public class PublicAreaBadgeInfo implements IPublicAreaBadgeInfo {

    @SerializedName("badge_info_map")
    public Map<Long, IImageModel> badgeInfoMap;

    @SerializedName("badge_list")
    public List<Long> badgeList;
    public transient List<PublicAreaBadge> publicAreaBadgeList;

    @SerializedName("webcast_dsl_badge_list")
    public List<WebcastDslBadgeList> webcastDslBadgeList;

    public static class DslRule implements IDslRule {

        @SerializedName("ab_params")
        public Map<String, String> abParams;

        @SerializedName(Constants.APP_ID)
        public List<Long> appId;

        @SerializedName("version_code")
        public List<Long> versionCode;

        @Override // com.bytedance.android.live.base.model.user.IDslRule
        public Map<String, String> abParams() {
            return this.abParams;
        }

        @Override // com.bytedance.android.live.base.model.user.IDslRule
        public List<Long> appId() {
            return this.appId;
        }

        @Override // com.bytedance.android.live.base.model.user.IDslRule
        public List<Long> versionCode() {
            return this.versionCode;
        }
    }

    public static class WebcastDslBadgeList implements IDslBadgeList {

        @SerializedName("badge_list")
        public List<Long> badgeList;

        @SerializedName("filter_dsl_rule")
        public DslRule filterDslRule;

        @SerializedName("target_dsl_rule")
        public DslRule targetDslRule;

        @Override // com.bytedance.android.live.base.model.user.IDslBadgeList
        public List<Long> badgeList() {
            return this.badgeList;
        }

        @Override // com.bytedance.android.live.base.model.user.IDslBadgeList
        public IDslRule filterDslRule() {
            return this.filterDslRule;
        }

        @Override // com.bytedance.android.live.base.model.user.IDslBadgeList
        public IDslRule targetDslRule() {
            return this.targetDslRule;
        }
    }

    @Override // com.bytedance.android.live.base.model.user.IPublicAreaBadgeInfo
    public List<Long> badgeList() {
        return this.badgeList;
    }

    @Override // com.bytedance.android.live.base.model.user.IPublicAreaBadgeInfo
    public List<PublicAreaBadge> getPublicAreaBadgeList() {
        return this.publicAreaBadgeList;
    }

    @Override // com.bytedance.android.live.base.model.user.IPublicAreaBadgeInfo
    public Map<Long, IImageModel> badgeInfoMap() {
        return new HashMap(this.badgeInfoMap);
    }

    @Override // com.bytedance.android.live.base.model.user.IPublicAreaBadgeInfo
    public List<IDslBadgeList> dslBadgeList() {
        return new ArrayList(this.webcastDslBadgeList);
    }

    @Override // com.bytedance.android.live.base.model.user.IPublicAreaBadgeInfo
    public void setPublicAreaBadgeList(List<PublicAreaBadge> list) {
        if (list != null) {
            this.publicAreaBadgeList = new ArrayList(list);
        } else {
            this.publicAreaBadgeList = null;
        }
    }
}
