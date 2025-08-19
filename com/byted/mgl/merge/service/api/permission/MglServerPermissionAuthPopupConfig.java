package com.byted.mgl.merge.service.api.permission;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes44.dex */
public final class MglServerPermissionAuthPopupConfig {
    public static final Companion Companion = new Companion();

    @SerializedName("auth_entity")
    public String authEntity;

    @SerializedName("auth_items")
    public List<MglServerPermissionAuthItem> authItems;

    @SerializedName("auth_popup_desc")
    public String authPopupDesc;

    @SerializedName("auth_popup_icon")
    public String authPopupIcon;

    @SerializedName("auth_popup_image")
    public String authPopupImage;

    @SerializedName("auth_popup_title")
    public String authPopupTitle;

    @SerializedName("popup_type")
    public int authPopupType = 1;

    @SerializedName("footer_config")
    public MglServerPermissionAuthProtocol protocol;

    public static final class Companion {
    }

    public final String getAuthEntity() {
        return this.authEntity;
    }

    public final List<MglServerPermissionAuthItem> getAuthItems() {
        return this.authItems;
    }

    public final String getAuthPopupDesc() {
        return this.authPopupDesc;
    }

    public final String getAuthPopupIcon() {
        return this.authPopupIcon;
    }

    public final String getAuthPopupImage() {
        return this.authPopupImage;
    }

    public final String getAuthPopupTitle() {
        return this.authPopupTitle;
    }

    public final int getAuthPopupType() {
        return this.authPopupType;
    }

    public final MglServerPermissionAuthProtocol getProtocol() {
        return this.protocol;
    }

    public final void setAuthEntity(String str) {
        this.authEntity = str;
    }

    public final void setAuthItems(List<MglServerPermissionAuthItem> list) {
        this.authItems = list;
    }

    public final void setAuthPopupDesc(String str) {
        this.authPopupDesc = str;
    }

    public final void setAuthPopupIcon(String str) {
        this.authPopupIcon = str;
    }

    public final void setAuthPopupImage(String str) {
        this.authPopupImage = str;
    }

    public final void setAuthPopupTitle(String str) {
        this.authPopupTitle = str;
    }

    public final void setAuthPopupType(int i) {
        this.authPopupType = i;
    }

    public final void setProtocol(MglServerPermissionAuthProtocol mglServerPermissionAuthProtocol) {
        this.protocol = mglServerPermissionAuthProtocol;
    }
}
