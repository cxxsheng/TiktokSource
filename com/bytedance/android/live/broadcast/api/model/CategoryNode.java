package com.bytedance.android.live.broadcast.api.model;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

@ProtoMessage("webcast.api.room.ListCategoryResponse.CategoryNode")
/* loaded from: classes25.dex */
public class CategoryNode implements Serializable {

    @SerializedName("can_choose")
    @Expose
    public boolean canChoose = true;

    @SerializedName("category_app_android")
    @Expose
    public List<String> categoryAppAndroid;

    @SerializedName("category_id")
    @Expose
    public Long categoryId;

    @SerializedName("challenge_id")
    @Expose
    public Long challengeId;

    @SerializedName("challenge_id_str")
    @Expose
    public String challengeIdStr;

    @SerializedName("challenge_name")
    @Expose
    public String challengeName;

    @IgnoreProtoDecode
    @Expose
    public boolean isNewCategory;

    @SerializedName("is_other_category")
    @Expose
    public boolean isOtherCategory;

    @IgnoreProtoFieldCheck
    @SerializedName("is_removed")
    @Expose
    public boolean isRemoved;

    @SerializedName("level")
    @Expose
    public Integer level;

    @SerializedName("orientation")
    @Expose
    public int orientation;

    @SerializedName("sub_categorys")
    @Expose
    public List<CategoryNode> subCategories;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @Expose
    public String title;

    @SerializedName("unchoose_msg")
    @Expose
    public String unChooseMsg;

    public static CategoryNode defaultNode() {
        CategoryNode categoryNode = new CategoryNode();
        categoryNode.canChoose = true;
        categoryNode.categoryId = 2657L;
        categoryNode.challengeId = 1665940689890308L;
        categoryNode.challengeIdStr = "1665940689890308";
        categoryNode.challengeName = "综合手游直播";
        categoryNode.isNewCategory = false;
        categoryNode.isOtherCategory = false;
        categoryNode.isRemoved = false;
        categoryNode.level = 2;
        categoryNode.orientation = 1;
        categoryNode.title = "横屏手游";
        return categoryNode;
    }
}
