package com.byted.dlna.source.action;

import com.byted.cast.linkcommon.cybergarage.upnp.Action;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.cast.linkcommon.cybergarage.upnp.Service;

/* loaded from: classes43.dex */
public class GetVolume extends RenderingControlAction {
    public GetVolume(Device device) {
        super(device);
    }

    @Override // com.byted.dlna.source.action.BaseAction
    public Integer execute(Service service) {
        Action action;
        if (service == null || (action = service.getAction("GetVolume")) == null) {
            return 0;
        }
        action.setArgumentValue("InstanceID", "0");
        action.setArgumentValue("Channel", "Master");
        if (!action.postControlAction()) {
            return 0;
        }
        return Integer.valueOf(action.getArgumentIntegerValue("CurrentVolume"));
    }
}
