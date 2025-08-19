package com.bytedance.android.live.broadcast.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes25.dex */
public class Challenge implements Serializable {

    @SerializedName("cha_name")
    public String challengeName;

    @SerializedName("cid")
    public String cid;
    public String creationId;
    public boolean isCategoryBind;

    @SerializedName("is_commerce")
    public boolean isCommerce;
    public boolean isCustom;
    public boolean isRecommend;
    public boolean recommendAutoCancel;
    public String source;

    @SerializedName("sticker_id")
    public String stickerId;

    @SerializedName("type")
    public int type;

    @SerializedName("user_count")
    public int userCount;

    @SerializedName("view_count")
    public long viewCount;

    public String getChallengeName() {
        return this.challengeName;
    }

    public String getCid() {
        return this.cid;
    }

    public String getCreationId() {
        return this.creationId;
    }

    public String getSource() {
        return this.source;
    }

    public String getStickerId() {
        return this.stickerId;
    }

    public int getUserCount() {
        return this.userCount;
    }

    public long getViewCount() {
        return this.viewCount;
    }

    public boolean isCommerce() {
        return this.isCommerce;
    }

    public int hashCode() {
        return this.cid.hashCode();
    }

    public long getDisplayCount() {
        long viewCount = getViewCount();
        if (viewCount < 0) {
            return getUserCount();
        }
        return viewCount;
    }

    public void setCreationId(String str) {
        this.creationId = str;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof Challenge) && TextUtils.equals(((Challenge) obj).cid, this.cid)) {
            return true;
        }
        return false;
    }

    public Challenge(String str, String str2) {
        this.viewCount = -1L;
        this.source = "";
        this.cid = str;
        this.challengeName = str2;
    }

    public Challenge(String str, String str2, String str3) {
        this.viewCount = -1L;
        this.cid = str;
        this.challengeName = str2;
        this.source = str3;
    }
}
