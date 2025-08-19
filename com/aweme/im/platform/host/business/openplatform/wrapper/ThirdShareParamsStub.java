package com.aweme.im.platform.host.business.openplatform.wrapper;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;

/* loaded from: classes5.dex */
public final class ThirdShareParamsStub implements Serializable {

    @SerializedName("app_icon")
    public final String appIcon;

    @SerializedName("app_name")
    public final String appName;

    @SerializedName("client_key")
    public final String clientKey;

    @SerializedName("cold_start")
    public final String coldStart;

    @SerializedName("extra_msg")
    public final String extraMsg;

    @SerializedName("im_select_number")
    public int imSelectNumber;

    @SerializedName("invite_app_id")
    public final Integer inviteAppId;

    @SerializedName("link_id")
    public final String linkId;

    @SerializedName(Constants.PACKAGE_NAME)
    public final String packageName;

    @SerializedName("sdk_launch_time")
    public final Long sdkLaunchTime;

    @SerializedName("sdk_version")
    public final String sdkVersion;

    @SerializedName("share_launch_time")
    public final Long shareLaunchTime;

    @SerializedName("share_type")
    public final int shareType;

    public final String getAppIcon() {
        return this.appIcon;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getClientKey() {
        return this.clientKey;
    }

    public final String getColdStart() {
        return this.coldStart;
    }

    public final String getExtraMsg() {
        return this.extraMsg;
    }

    public final int getImSelectNumber() {
        return this.imSelectNumber;
    }

    public final Integer getInviteAppId() {
        return this.inviteAppId;
    }

    public final String getLinkId() {
        return this.linkId;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Long getSdkLaunchTime() {
        return this.sdkLaunchTime;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final Long getShareLaunchTime() {
        return this.shareLaunchTime;
    }

    public final int getShareType() {
        return this.shareType;
    }

    public ThirdShareParamsStub() {
        this(0, null, null, null, null, null, null, "0", "", null, null, 0, null);
    }

    public final void setImSelectNumber(int i) {
        this.imSelectNumber = i;
    }

    public ThirdShareParamsStub(int i, String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, Long l, Long l2, int i2, String str8) {
        this.shareType = i;
        this.appName = str;
        this.packageName = str2;
        this.clientKey = str3;
        this.linkId = str4;
        this.inviteAppId = num;
        this.sdkVersion = str5;
        this.coldStart = str6;
        this.appIcon = str7;
        this.sdkLaunchTime = l;
        this.shareLaunchTime = l2;
        this.imSelectNumber = i2;
        this.extraMsg = str8;
    }
}
