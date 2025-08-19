package com.bd.im.model.group.dispatch;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class GroupLinkInfo implements Serializable {

    @SerializedName("share_link_desc")
    public String shareLinkDesc;

    @SerializedName("share_link_type")
    public final int shareLinkType = ShareLinkType.ShareLinkTypeUnknown.getValue();

    @SerializedName("show_share_link_button")
    public boolean showShareLinkButton;

    public final String getShareLinkDesc() {
        return this.shareLinkDesc;
    }

    public final int getShareLinkType() {
        return this.shareLinkType;
    }

    public final boolean getShowShareLinkButton() {
        return this.showShareLinkButton;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shareLinkDesc: ");
        sb.append(this.shareLinkDesc);
        sb.append(", shareLinkType: ");
        sb.append(this.shareLinkType);
        sb.append(", showShareLinkButton: ");
        sb.append(this.showShareLinkButton);
        return StringBuilderCache.release(sb);
    }

    public final void setShareLinkDesc(String str) {
        this.shareLinkDesc = str;
    }

    public final void setShowShareLinkButton(boolean z) {
        this.showShareLinkButton = z;
    }
}
