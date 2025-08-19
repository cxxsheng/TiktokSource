package com.byted.link.source.bean;

import com.byted.cast.common.bean.DeviceInfo;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class SwapDeviceInfo extends Cmd {
    public DeviceInfo deviceInfo;

    public SwapDeviceInfo() {
        super("SwapDeviceInfo");
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwapDeviceInfo{DeviceInfo=");
        sb.append(this.deviceInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
