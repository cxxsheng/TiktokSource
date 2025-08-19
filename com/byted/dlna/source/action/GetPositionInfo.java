package com.byted.dlna.source.action;

import com.byted.cast.linkcommon.cybergarage.upnp.Action;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.cast.linkcommon.cybergarage.upnp.Service;
import com.byted.dlna.source.bean.PositionInfo;

/* loaded from: classes43.dex */
public class GetPositionInfo extends AVTransportAction {
    public GetPositionInfo(Device device) {
        super(device);
    }

    @Override // com.byted.dlna.source.action.BaseAction
    public PositionInfo execute(Service service) {
        Action action;
        if (service == null || (action = service.getAction("GetPositionInfo")) == null) {
            return null;
        }
        action.setArgumentValue("InstanceID", "0");
        if (!action.postControlAction()) {
            return null;
        }
        PositionInfo positionInfo = new PositionInfo();
        positionInfo.trackDuration = action.getArgumentValue("TrackDuration");
        positionInfo.relTime = action.getArgumentValue("RelTime");
        return positionInfo;
    }
}
