package com.byted.mgl.merge.service.api.permission;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* loaded from: classes44.dex */
public final class MglServerPermissionModel {

    @SerializedName("auth_popup")
    public boolean authPopup;

    @SerializedName("auth_records")
    public List<MglServerPermission> authRecords;

    @SerializedName(Constants.APP_ID)
    public String mpId;

    @SerializedName("popup_config")
    public final MglServerPermissionAuthPopupConfig popupConfig;

    public final boolean getAuthPopup() {
        return this.authPopup;
    }

    public final List<MglServerPermission> getAuthRecords() {
        return this.authRecords;
    }

    public final String getMpId() {
        return this.mpId;
    }

    public final MglServerPermissionAuthPopupConfig getPopupConfig() {
        return this.popupConfig;
    }

    public final void setAuthPopup(boolean z) {
        this.authPopup = z;
    }

    public final void setAuthRecords(List<MglServerPermission> list) {
        this.authRecords = list;
    }

    public final void setMpId(String str) {
        this.mpId = str;
    }
}
