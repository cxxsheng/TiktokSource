package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class ProfileBasicArea {

    @SerializedName("grade_icon")
    public IImageModel gradeIcon;

    @SerializedName("has_owned_public_groups")
    public int hasOwnedPublicGroups;

    public boolean hasOwnedPublicGroups() {
        if (this.hasOwnedPublicGroups == 1) {
            return true;
        }
        return false;
    }

    public boolean notHasOwnedPublicGroups() {
        if (this.hasOwnedPublicGroups == 2) {
            return true;
        }
        return false;
    }
}
