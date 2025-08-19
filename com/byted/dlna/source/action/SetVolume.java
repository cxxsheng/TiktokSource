package com.byted.dlna.source.action;

import com.byted.cast.linkcommon.cybergarage.upnp.Action;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.cast.linkcommon.cybergarage.upnp.Service;

/* loaded from: classes43.dex */
public class SetVolume extends RenderingControlAction {
    public int volume;

    @Override // com.byted.dlna.source.action.BaseAction
    public Boolean execute(Service service) {
        if (service == null) {
            return Boolean.FALSE;
        }
        Action action = service.getAction("SetVolume");
        if (action == null) {
            return Boolean.FALSE;
        }
        action.setArgumentValue("InstanceID", "0");
        action.setArgumentValue("Channel", "Master");
        action.setArgumentValue("DesiredVolume", this.volume);
        return Boolean.valueOf(action.postControlAction());
    }

    public SetVolume(Device device, int i) {
        super(device);
        this.volume = i;
    }
}
