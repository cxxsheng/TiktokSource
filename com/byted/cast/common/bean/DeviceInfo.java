package com.byted.cast.common.bean;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class DeviceInfo {
    public String appId;
    public String appName;
    public String appVersion;
    public int bdlinkCmdVersion;
    public long bitmap;
    public String connectId = "";
    public String copyright;
    public String data;
    public String deviceBrand;
    public String deviceId;
    public String deviceModel;
    public String encryptVersion;
    public boolean isSupportSubscriber;
    public String name;
    public String osVersion;
    public String packageName;
    public int ping;
    public String platform;
    public String preSharedKey;
    public String privateChannel;
    public String sessionId;
    public boolean supportGetDeviceInfo;
    public String userId;
    public String version;

    public boolean supportPing() {
        if (this.ping == 1) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeviceInfo{name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", privateChannel='");
        sb.append(this.privateChannel);
        sb.append('\'');
        sb.append(", version='");
        sb.append(this.version);
        sb.append('\'');
        sb.append(", data='");
        sb.append(this.data);
        sb.append('\'');
        sb.append(", platform='");
        sb.append(this.platform);
        sb.append('\'');
        sb.append(", ping=");
        sb.append(this.ping);
        sb.append(", supportGetDeviceInfo=");
        sb.append(this.supportGetDeviceInfo);
        sb.append(", appName='");
        sb.append(this.appName);
        sb.append('\'');
        sb.append(", deviceModel='");
        sb.append(this.deviceModel);
        sb.append('\'');
        sb.append(", deviceBrand='");
        sb.append(this.deviceBrand);
        sb.append('\'');
        sb.append(", appId='");
        sb.append(this.appId);
        sb.append('\'');
        sb.append(", userId='");
        sb.append(this.userId);
        sb.append('\'');
        sb.append(", deviceId='");
        sb.append(this.deviceId);
        sb.append('\'');
        sb.append(", sessionId='");
        sb.append(this.sessionId);
        sb.append('\'');
        sb.append(", connectId='");
        sb.append(this.connectId);
        sb.append('\'');
        sb.append(", osVersion='");
        sb.append(this.osVersion);
        sb.append('\'');
        sb.append(", appVersion='");
        sb.append(this.appVersion);
        sb.append('\'');
        sb.append(", bdlinkCmdVersion=");
        sb.append(this.bdlinkCmdVersion);
        sb.append(", copyright=");
        sb.append(this.copyright);
        sb.append(", isSupportSubscriber=");
        sb.append(this.isSupportSubscriber);
        sb.append(", packageName=");
        sb.append(this.packageName);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
