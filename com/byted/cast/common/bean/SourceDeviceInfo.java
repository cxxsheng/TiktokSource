package com.byted.cast.common.bean;

import com.byted.cast.common.api.DisPlayType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* loaded from: classes43.dex */
public class SourceDeviceInfo extends DeviceInfo {
    public String browseId;
    public String clientId;
    public DisPlayType[] codecsDetection;
    public String wsUrl;

    @Override // com.byted.cast.common.bean.DeviceInfo
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SourceDeviceInfo{codecsDetection=");
        sb.append(Arrays.toString(this.codecsDetection));
        sb.append(", ping=");
        sb.append(this.ping);
        sb.append(", supportGetDeviceInfo=");
        sb.append(this.supportGetDeviceInfo);
        sb.append(", bdlinkCmdVersion=");
        sb.append(this.bdlinkCmdVersion);
        sb.append(", isSupportSubscriber=");
        sb.append(this.isSupportSubscriber);
        sb.append(", name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", platform='");
        sb.append(this.platform);
        sb.append('\'');
        sb.append(", version='");
        sb.append(this.version);
        sb.append('\'');
        sb.append(", osVersion='");
        sb.append(this.osVersion);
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
        sb.append(", appName='");
        sb.append(this.appName);
        sb.append('\'');
        sb.append(", appVersion='");
        sb.append(this.appVersion);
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
        sb.append(", privateChannel='");
        sb.append(this.privateChannel);
        sb.append('\'');
        sb.append(", data='");
        sb.append(this.data);
        sb.append('\'');
        sb.append(", bitmap=");
        sb.append(this.bitmap);
        sb.append(", encryptVersion='");
        sb.append(this.encryptVersion);
        sb.append('\'');
        sb.append(", preSharedKey='");
        sb.append(this.preSharedKey);
        sb.append('\'');
        sb.append(", packageName='");
        sb.append(this.packageName);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
