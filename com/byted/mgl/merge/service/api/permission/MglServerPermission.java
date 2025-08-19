package com.byted.mgl.merge.service.api.permission;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes4.dex */
public final class MglServerPermission {
    public static final Companion Companion = new Companion();

    @SerializedName("auth_status")
    public int authStatus = 3;

    @SerializedName("popup_config")
    public MglServerPermissionAuthPopupConfig popupConfig;

    @SerializedName("scope_abbreviation")
    public String scope;

    @SerializedName("setting_item_config")
    public MglServerPermissionSettingConfig settingItemConfig;

    @SerializedName("setting_popup")
    public boolean settingPopup;

    public static final class Companion {
    }

    public final int getAuthStatus() {
        return this.authStatus;
    }

    public final MglServerPermissionAuthPopupConfig getPopupConfig() {
        return this.popupConfig;
    }

    public final String getScope() {
        return this.scope;
    }

    public final MglServerPermissionSettingConfig getSettingItemConfig() {
        return this.settingItemConfig;
    }

    public final boolean getSettingPopup() {
        return this.settingPopup;
    }

    public final void setAuthStatus(int i) {
        this.authStatus = i;
    }

    public final void setPopupConfig(MglServerPermissionAuthPopupConfig mglServerPermissionAuthPopupConfig) {
        this.popupConfig = mglServerPermissionAuthPopupConfig;
    }

    public final void setScope(String str) {
        this.scope = str;
    }

    public final void setSettingItemConfig(MglServerPermissionSettingConfig mglServerPermissionSettingConfig) {
        this.settingItemConfig = mglServerPermissionSettingConfig;
    }

    public final void setSettingPopup(boolean z) {
        this.settingPopup = z;
    }
}
