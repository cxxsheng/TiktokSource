package com.byted.dlna.source.action;

import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.cast.linkcommon.cybergarage.upnp.Service;

/* loaded from: classes43.dex */
public abstract class CustomizedServiceAction extends BaseAction {
    public CustomizedServiceAction(Device device) {
        super(device);
    }

    @Override // com.byted.dlna.source.action.BaseAction
    public Service getService(Device device) {
        if (device == null) {
            return null;
        }
        return device.getService("urn:schemas-upnp-org:service:CustomizedService");
    }
}
