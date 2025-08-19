package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.RitTagTrack;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECRitTag implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("activity_banner")
    public final String activityBanner;

    @SerializedName("activity_banner_landscape")
    public final String activityBannerLandscape;

    @SerializedName("activity_banner_small")
    public final String activityBannerSmall;

    @SerializedName("activity_icon")
    public final String activityIcon;

    @SerializedName("activity_id")
    public final long activityId;

    @SerializedName("activity_type")
    public final long activityType;

    @SerializedName("animation_text")
    public final List<String> animationText;

    @SerializedName("banner_height")
    public final long bannerHeight;

    @SerializedName("banner_width")
    public final long bannerWidth;

    @SerializedName("event_param")
    public final Map<String, String> eventParam;

    @SerializedName("color")
    public final Map<String, String> extraColors;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> extraParams;

    @SerializedName("height")
    public final long height;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("label_name")
    public final String labelName;

    @SerializedName("position")
    public final int position;

    @SerializedName("sub_tag")
    public final List<ECRitTag> subTag;

    @SerializedName("tag_id")
    public final String tagId;

    @SerializedName("tag_track")
    public final RitTagTrack tagTrack;

    @SerializedName("text")
    public final List<String> text;

    @SerializedName("text_header")
    public final String textHeader;

    @SerializedName("text_icon")
    public final ECUrlModel textIcon;

    @SerializedName("track_param")
    public final String trackParam;

    @SerializedName("track_tag")
    public final String trackTag;

    @SerializedName("type")
    public final int type;

    @SerializedName("ui")
    public final RitTagUI ui;

    @SerializedName("ui_config")
    public final ECUIConfig uiConfig;

    @SerializedName("url_doc")
    public final String urlDoc;

    @SerializedName("width")
    public final long width;

    @JvmStatic
    public static final boolean passToUiPromotion(String str) {
        return Companion.passToUiPromotion(str);
    }

    public final ECRitTag copy(String activityIcon, long j, long j2, String str, String str2, String str3, String labelName, long j3, long j4, long j5, long j6, int i, String str4, String str5, String str6, List<String> list, String str7, ECUrlModel eCUrlModel, ECUIConfig eCUIConfig, RitTagUI ritTagUI, List<String> list2, String str8, Map<String, String> map, Map<String, String> map2, List<ECRitTag> list3, int i2, String str9, Map<String, String> map3, RitTagTrack ritTagTrack) {
        Intrinsics.checkNotNullParameter(activityIcon, "activityIcon");
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        return new ECRitTag(activityIcon, j, j2, str, str2, str3, labelName, j3, j4, j5, j6, i, str4, str5, str6, list, str7, eCUrlModel, eCUIConfig, ritTagUI, list2, str8, map, map2, list3, i2, str9, map3, ritTagTrack);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECRitTag)) {
            return false;
        }
        ECRitTag eCRitTag = (ECRitTag) obj;
        return Intrinsics.areEqual(this.activityIcon, eCRitTag.activityIcon) && this.activityType == eCRitTag.activityType && this.activityId == eCRitTag.activityId && Intrinsics.areEqual(this.activityBanner, eCRitTag.activityBanner) && Intrinsics.areEqual(this.activityBannerSmall, eCRitTag.activityBannerSmall) && Intrinsics.areEqual(this.activityBannerLandscape, eCRitTag.activityBannerLandscape) && Intrinsics.areEqual(this.labelName, eCRitTag.labelName) && this.width == eCRitTag.width && this.height == eCRitTag.height && this.bannerWidth == eCRitTag.bannerWidth && this.bannerHeight == eCRitTag.bannerHeight && this.position == eCRitTag.position && Intrinsics.areEqual(this.tagId, eCRitTag.tagId) && Intrinsics.areEqual(this.urlDoc, eCRitTag.urlDoc) && Intrinsics.areEqual(this.jumpUrl, eCRitTag.jumpUrl) && Intrinsics.areEqual(this.text, eCRitTag.text) && Intrinsics.areEqual(this.textHeader, eCRitTag.textHeader) && Intrinsics.areEqual(this.textIcon, eCRitTag.textIcon) && Intrinsics.areEqual(this.uiConfig, eCRitTag.uiConfig) && Intrinsics.areEqual(this.ui, eCRitTag.ui) && Intrinsics.areEqual(this.animationText, eCRitTag.animationText) && Intrinsics.areEqual(this.trackTag, eCRitTag.trackTag) && Intrinsics.areEqual(this.extraColors, eCRitTag.extraColors) && Intrinsics.areEqual(this.extraParams, eCRitTag.extraParams) && Intrinsics.areEqual(this.subTag, eCRitTag.subTag) && this.type == eCRitTag.type && Intrinsics.areEqual(this.trackParam, eCRitTag.trackParam) && Intrinsics.areEqual(this.eventParam, eCRitTag.eventParam) && Intrinsics.areEqual(this.tagTrack, eCRitTag.tagTrack);
    }

    public int hashCode() {
        int iHashCode = this.activityIcon.hashCode() * 31;
        long j = this.activityType;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.activityId;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.activityBanner;
        int iHashCode2 = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.activityBannerSmall;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.activityBannerLandscape;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.labelName.hashCode()) * 31;
        long j3 = this.width;
        int i3 = (iHashCode4 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.height;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.bannerWidth;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.bannerHeight;
        int i6 = (((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + this.position) * 31;
        String str4 = this.tagId;
        int iHashCode5 = (i6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.urlDoc;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.jumpUrl;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<String> list = this.text;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        String str7 = this.textHeader;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.textIcon;
        int iHashCode10 = (iHashCode9 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        ECUIConfig eCUIConfig = this.uiConfig;
        int iHashCode11 = (iHashCode10 + (eCUIConfig == null ? 0 : eCUIConfig.hashCode())) * 31;
        RitTagUI ritTagUI = this.ui;
        int iHashCode12 = (iHashCode11 + (ritTagUI == null ? 0 : ritTagUI.hashCode())) * 31;
        List<String> list2 = this.animationText;
        int iHashCode13 = (iHashCode12 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str8 = this.trackTag;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Map<String, String> map = this.extraColors;
        int iHashCode15 = (iHashCode14 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.extraParams;
        int iHashCode16 = (iHashCode15 + (map2 == null ? 0 : map2.hashCode())) * 31;
        List<ECRitTag> list3 = this.subTag;
        int iHashCode17 = (((iHashCode16 + (list3 == null ? 0 : list3.hashCode())) * 31) + this.type) * 31;
        String str9 = this.trackParam;
        int iHashCode18 = (iHashCode17 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Map<String, String> map3 = this.eventParam;
        int iHashCode19 = (iHashCode18 + (map3 == null ? 0 : map3.hashCode())) * 31;
        RitTagTrack ritTagTrack = this.tagTrack;
        return iHashCode19 + (ritTagTrack != null ? ritTagTrack.hashCode() : 0);
    }

    public String toString() {
        return "ECRitTag(activityIcon=" + this.activityIcon + ", activityType=" + this.activityType + ", activityId=" + this.activityId + ", activityBanner=" + this.activityBanner + ", activityBannerSmall=" + this.activityBannerSmall + ", activityBannerLandscape=" + this.activityBannerLandscape + ", labelName=" + this.labelName + ", width=" + this.width + ", height=" + this.height + ", bannerWidth=" + this.bannerWidth + ", bannerHeight=" + this.bannerHeight + ", position=" + this.position + ", tagId=" + this.tagId + ", urlDoc=" + this.urlDoc + ", jumpUrl=" + this.jumpUrl + ", text=" + this.text + ", textHeader=" + this.textHeader + ", textIcon=" + this.textIcon + ", uiConfig=" + this.uiConfig + ", ui=" + this.ui + ", animationText=" + this.animationText + ", trackTag=" + this.trackTag + ", extraColors=" + this.extraColors + ", extraParams=" + this.extraParams + ", subTag=" + this.subTag + ", type=" + this.type + ", trackParam=" + this.trackParam + ", eventParam=" + this.eventParam + ", tagTrack=" + this.tagTrack + ')';
    }

    public final String getActivityBanner() {
        return this.activityBanner;
    }

    public final String getActivityBannerLandscape() {
        return this.activityBannerLandscape;
    }

    public final String getActivityBannerSmall() {
        return this.activityBannerSmall;
    }

    public final String getActivityIcon() {
        return this.activityIcon;
    }

    public final long getActivityId() {
        return this.activityId;
    }

    public final long getActivityType() {
        return this.activityType;
    }

    public final List<String> getAnimationText() {
        return this.animationText;
    }

    public final long getBannerHeight() {
        return this.bannerHeight;
    }

    public final long getBannerWidth() {
        return this.bannerWidth;
    }

    public final Map<String, String> getEventParam() {
        return this.eventParam;
    }

    public final Map<String, String> getExtraColors() {
        return this.extraColors;
    }

    public final Map<String, String> getExtraParams() {
        return this.extraParams;
    }

    public final long getHeight() {
        return this.height;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getLabelName() {
        return this.labelName;
    }

    public final int getPosition() {
        return this.position;
    }

    public final List<ECRitTag> getSubTag() {
        return this.subTag;
    }

    public final String getTagId() {
        return this.tagId;
    }

    public final RitTagTrack getTagTrack() {
        return this.tagTrack;
    }

    public final List<String> getText() {
        return this.text;
    }

    public final String getTextHeader() {
        return this.textHeader;
    }

    public final ECUrlModel getTextIcon() {
        return this.textIcon;
    }

    public final String getTrackParam() {
        return this.trackParam;
    }

    public final String getTrackTag() {
        return this.trackTag;
    }

    public final int getType() {
        return this.type;
    }

    public final RitTagUI getUi() {
        return this.ui;
    }

    public final ECUIConfig getUiConfig() {
        return this.uiConfig;
    }

    public final String getUrlDoc() {
        return this.urlDoc;
    }

    public final long getWidth() {
        return this.width;
    }

    public final String getFirstText() {
        List<String> list = this.text;
        if (list != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        return null;
    }

    public final int getIconHeight() {
        ECUrlModel eCUrlModel = this.textIcon;
        if (eCUrlModel != null) {
            return eCUrlModel.getHeight();
        }
        return 0;
    }

    public final int getIconWidth() {
        ECUrlModel eCUrlModel = this.textIcon;
        if (eCUrlModel != null) {
            return eCUrlModel.getWidth();
        }
        return 0;
    }

    public final String getFirstIconUrl() {
        List<String> urlList;
        ECUrlModel eCUrlModel = this.textIcon;
        if (eCUrlModel != null && (urlList = eCUrlModel.getUrlList()) != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        return null;
    }

    public ECRitTag() {
        this("", 0L, 0L, null, null, null, "", 0L, 0L, 0L, 0L, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null);
    }

    public final ECUrlModel getIconUrlModel() {
        ECUrlModel eCUrlModel = this.textIcon;
        if (eCUrlModel == null) {
            if (this.activityIcon.length() <= 0 && 0 == 0) {
                return null;
            }
            ECUrlModel eCUrlModel2 = new ECUrlModel();
            eCUrlModel2.setWidth((int) this.width);
            eCUrlModel2.setHeight((int) this.height);
            eCUrlModel2.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(this.activityIcon));
            return eCUrlModel2;
        }
        return eCUrlModel;
    }

    public static final class Companion {
        @JvmStatic
        public final boolean passToUiPromotion(String str) {
            if (!Intrinsics.areEqual(str, "securebuy_room") && !Intrinsics.areEqual(str, "quality_verify")) {
                return false;
            }
            return true;
        }
    }

    public ECRitTag(String activityIcon, long j, long j2, String str, String str2, String str3, String labelName, long j3, long j4, long j5, long j6, int i, String str4, String str5, String str6, List<String> list, String str7, ECUrlModel eCUrlModel, ECUIConfig eCUIConfig, RitTagUI ritTagUI, List<String> list2, String str8, Map<String, String> map, Map<String, String> map2, List<ECRitTag> list3, int i2, String str9, Map<String, String> map3, RitTagTrack ritTagTrack) {
        Intrinsics.checkNotNullParameter(activityIcon, "activityIcon");
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        this.activityIcon = activityIcon;
        this.activityType = j;
        this.activityId = j2;
        this.activityBanner = str;
        this.activityBannerSmall = str2;
        this.activityBannerLandscape = str3;
        this.labelName = labelName;
        this.width = j3;
        this.height = j4;
        this.bannerWidth = j5;
        this.bannerHeight = j6;
        this.position = i;
        this.tagId = str4;
        this.urlDoc = str5;
        this.jumpUrl = str6;
        this.text = list;
        this.textHeader = str7;
        this.textIcon = eCUrlModel;
        this.uiConfig = eCUIConfig;
        this.ui = ritTagUI;
        this.animationText = list2;
        this.trackTag = str8;
        this.extraColors = map;
        this.extraParams = map2;
        this.subTag = list3;
        this.type = i2;
        this.trackParam = str9;
        this.eventParam = map3;
        this.tagTrack = ritTagTrack;
    }
}
