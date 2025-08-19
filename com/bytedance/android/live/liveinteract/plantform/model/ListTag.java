package com.bytedance.android.live.liveinteract.plantform.model;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ListTag extends FlexModelBase<IListTag> implements IListTag {

    @SerializedName("ecom_fans_club_tag")
    public ListTagEcomFansClubContent ecomFansClubTag;

    @SerializedName("ecom_view_tag")
    public ListTagEcomViewContent ecomViewTag;

    @SerializedName("fans_club_tag")
    public ListTagFansClubContent listTagFansClubContent;

    @SerializedName("fans_tag")
    public ListTagFansContent listTagFansContent;

    @SerializedName("friend_tag")
    public ListTagFriendContent listTagFriendContent;

    @SerializedName("honor_level_tag")
    public ListTagHonorLevelContent listTagHonorLevelContent;

    @SerializedName("list_tag_type")
    public int type;

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class ListTagEcomFansClubContent extends FlexModelBase<IListTagEcomFansClubContent> implements IListTagEcomFansClubContent {

        @SerializedName("club_name")
        public String clubName;

        @SerializedName("ecom_fans_club_tag")
        public IImageModel ecomFansClubTag;

        @Override // com.bytedance.android.live.liveinteract.plantform.model.IListTagEcomFansClubContent
        public String getClubName() {
            return this.clubName;
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.model.IListTagEcomFansClubContent
        public IImageModel getEcomFansClubTag() {
            return this.ecomFansClubTag;
        }

        public ListTagEcomFansClubContent() {
            super(IListTagEcomFansClubContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class ListTagEcomViewContent extends FlexModelBase<IListTagEcomViewContent> implements IListTagEcomViewContent {

        @SerializedName("ecom_view_tag")
        public IImageModel ecomViewTag;

        @Override // com.bytedance.android.live.liveinteract.plantform.model.IListTagEcomViewContent
        public IImageModel getEcomViewTag() {
            return this.ecomViewTag;
        }

        public ListTagEcomViewContent() {
            super(IListTagEcomViewContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class ListTagFansClubContent extends FlexModelBase<IListTagFansClubContent> implements IListTagFansClubContent {

        @SerializedName("club_name")
        public String clubName;

        @SerializedName("icons")
        public Map<Integer, IImageModel> icons;

        @Override // com.bytedance.android.live.liveinteract.plantform.model.IListTagFansClubContent
        public String getClubName() {
            return this.clubName;
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.model.IListTagFansClubContent
        public Map<Integer, IImageModel> getIcons() {
            return this.icons;
        }

        public ListTagFansClubContent() {
            super(IListTagFansClubContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class ListTagFansContent extends FlexModelBase<IListTagFansContent> implements IListTagFansContent {

        @SerializedName("fans_tag")
        public IImageModel fansTag;

        @Override // com.bytedance.android.live.liveinteract.plantform.model.IListTagFansContent
        public IImageModel getFansTag() {
            return this.fansTag;
        }

        public ListTagFansContent() {
            super(IListTagFansContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class ListTagFriendContent extends FlexModelBase<IListTagFriendContent> implements IListTagFriendContent {

        @SerializedName("friend_tag")
        public IImageModel friendTag;

        @Override // com.bytedance.android.live.liveinteract.plantform.model.IListTagFriendContent
        public IImageModel getFriendTag() {
            return this.friendTag;
        }

        public ListTagFriendContent() {
            super(IListTagFriendContent.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class ListTagHonorLevelContent extends FlexModelBase<IListTagHonorLevelContent> implements IListTagHonorLevelContent {

        @SerializedName("new_im_icon_with_level")
        public IImageModel newImIconWithLevel;

        @Override // com.bytedance.android.live.liveinteract.plantform.model.IListTagHonorLevelContent
        public IImageModel getNewImIconWithLevel() {
            return this.newImIconWithLevel;
        }

        public ListTagHonorLevelContent() {
            super(IListTagHonorLevelContent.class);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListTag
    public IListTagEcomFansClubContent getEcomFansClubTag() {
        return this.ecomFansClubTag;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListTag
    public IListTagEcomViewContent getEcomViewTag() {
        return this.ecomViewTag;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListTag
    public IListTagFansClubContent getListTagFansClubContent() {
        return this.listTagFansClubContent;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListTag
    public IListTagFansContent getListTagFansContent() {
        return this.listTagFansContent;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListTag
    public IListTagFriendContent getListTagFriendContent() {
        return this.listTagFriendContent;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListTag
    public IListTagHonorLevelContent getListTagHonorLevelContent() {
        return this.listTagHonorLevelContent;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IListTag
    public int getType() {
        return this.type;
    }

    public ListTag() {
        super(IListTag.class);
    }
}
