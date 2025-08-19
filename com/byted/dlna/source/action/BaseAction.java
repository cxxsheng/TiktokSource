package com.byted.dlna.source.action;

import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.cast.linkcommon.cybergarage.upnp.Service;

/* loaded from: classes43.dex */
public abstract class BaseAction {
    public Device device;
    public Service service;

    public abstract <T> T execute(Service service);

    public abstract Service getService(Device device);

    public <T> T execute() {
        return (T) execute(this.service);
    }

    public BaseAction(Device device) {
        this.device = device;
        this.service = getService(device);
    }
}
