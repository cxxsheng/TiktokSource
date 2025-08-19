package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes16.dex */
public class ProfileBusinessArea {

    @SerializedName("bottom_banner_list")
    public List<HonorWallElement> bottomBannerList;

    @SerializedName("bottom_element_list")
    public List<HonorWallElement> bottomElementList;

    @SerializedName("exhibition_banner")
    public ProfileGiftExhibitionBanner exhibitionBanner;

    @SerializedName("group_live_banner")
    public GroupLiveBanner groupLiveBanner;

    @SerializedName("resident_guest_banner")
    public ResidentGuestBanner residentGuestBanner;

    @SerializedName("top_element_list")
    public List<HonorWallElement> topElementList;
}
