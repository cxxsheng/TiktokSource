package com.byted.dlna.source.action;

import com.byted.cast.linkcommon.cybergarage.upnp.Action;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.cast.linkcommon.cybergarage.upnp.Service;

/* loaded from: classes43.dex */
public class Pause extends AVTransportAction {
    public Pause(Device device) {
        super(device);
    }

    @Override // com.byted.dlna.source.action.BaseAction
    public Boolean execute(Service service) {
        if (service == null) {
            return Boolean.FALSE;
        }
        Action action = service.getAction("Pause");
        if (action == null) {
            return Boolean.FALSE;
        }
        action.setArgumentValue("InstanceID", "0");
        return Boolean.valueOf(action.postControlAction());
    }
}
