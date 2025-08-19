package com.byted.mgl.merge.service.api.permission;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MglServerPermissionAuthItem {

    @SerializedName("auth_item_desc")
    public String authItemDesc;

    @SerializedName("auth_item_icon")
    public String authItemIcon;

    @SerializedName("can_be_checked")
    public boolean canBeChecked;

    @SerializedName("scope_abbreviation")
    public String scope = "";

    public final String getAuthItemDesc() {
        return this.authItemDesc;
    }

    public final String getAuthItemIcon() {
        return this.authItemIcon;
    }

    public final boolean getCanBeChecked() {
        return this.canBeChecked;
    }

    public final String getScope() {
        return this.scope;
    }

    public final void setAuthItemDesc(String str) {
        this.authItemDesc = str;
    }

    public final void setAuthItemIcon(String str) {
        this.authItemIcon = str;
    }

    public final void setCanBeChecked(boolean z) {
        this.canBeChecked = z;
    }

    public final void setScope(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scope = str;
    }
}
