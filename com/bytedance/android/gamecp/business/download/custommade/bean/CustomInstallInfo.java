package com.bytedance.android.gamecp.business.download.custommade.bean;

import com.bytedance.android.gamecp.business.download.custommade.BeforeInstallGuide;
import java.io.Serializable;

/* loaded from: classes35.dex */
public final class CustomInstallInfo implements Serializable {
    public String appName;
    public final BeforeInstallGuide beforeInstallGuide;
    public final String gameIcon;
    public final String gameName;
    public final InInstallGuide inInstallGuide;
    public final Integer isFromOrder;
    public final String pkgName;
    public final Double pkgSize;
    public String routeOutCertData;
    public final Integer versionCode;
    public final String versionName;

    public final String getAppName() {
        return this.appName;
    }

    public final BeforeInstallGuide getBeforeInstallGuide() {
        return this.beforeInstallGuide;
    }

    public final String getGameIcon() {
        return this.gameIcon;
    }

    public final String getGameName() {
        return this.gameName;
    }

    public final InInstallGuide getInInstallGuide() {
        return this.inInstallGuide;
    }

    public final String getPkgName() {
        return this.pkgName;
    }

    public final Double getPkgSize() {
        return this.pkgSize;
    }

    public final String getRouteOutCertData() {
        return this.routeOutCertData;
    }

    public final Integer getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public final Integer isFromOrder() {
        return this.isFromOrder;
    }

    public CustomInstallInfo() {
        this("", "", "", 0, "", Double.valueOf(0.0d), null, null, "", 0, null);
    }

    public String toString() {
        return "CustomInstallInfo(pkgName = " + this.pkgName + ", gameName = " + this.gameName + ", gameIcon = " + this.gameIcon + ", versionCode = " + this.versionCode + ", versionName = " + this.versionName + ", pkgSize = " + this.pkgSize + ", beforeInstallGuide = " + this.beforeInstallGuide + ", inInstallGuide = " + this.inInstallGuide + ", appName = " + this.appName + ", isFromOrder=" + this.isFromOrder + ", routeOutCertData=" + this.routeOutCertData + ')';
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setRouteOutCertData(String str) {
        this.routeOutCertData = str;
    }

    public CustomInstallInfo(String str, String str2, String str3, Integer num, String str4, Double d, BeforeInstallGuide beforeInstallGuide, InInstallGuide inInstallGuide, String str5, Integer num2, String str6) {
        this.pkgName = str;
        this.gameName = str2;
        this.gameIcon = str3;
        this.versionCode = num;
        this.versionName = str4;
        this.pkgSize = d;
        this.beforeInstallGuide = beforeInstallGuide;
        this.inInstallGuide = inInstallGuide;
        this.appName = str5;
        this.isFromOrder = num2;
        this.routeOutCertData = str6;
    }
}
