package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ShopBindAuthorStruct implements Serializable {

    @SerializedName("author_avatar")
    public final ECUrlModel authorAvatar;

    @SerializedName("author_id")
    public final String authorId;

    @SerializedName("author_name")
    public final String authorName;

    @SerializedName("nav_link")
    public final String navLink;

    public final ECUrlModel getAuthorAvatar() {
        return this.authorAvatar;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAuthorName() {
        return this.authorName;
    }

    public final String getNavLink() {
        return this.navLink;
    }
}
