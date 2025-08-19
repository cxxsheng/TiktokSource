package com.byted.dlna.source.action;

import com.byted.cast.linkcommon.cybergarage.upnp.Action;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.cast.linkcommon.cybergarage.upnp.Service;
import com.byted.dlna.source.bean.MediaInfo;

/* loaded from: classes43.dex */
public class GetMediaInfo extends AVTransportAction {
    public GetMediaInfo(Device device) {
        super(device);
    }

    @Override // com.byted.dlna.source.action.BaseAction
    public MediaInfo execute(Service service) {
        Action action;
        if (service == null || (action = service.getAction("GetMediaInfo")) == null) {
            return null;
        }
        action.setArgumentValue("InstanceID", "0");
        if (!action.postControlAction()) {
            return null;
        }
        MediaInfo mediaInfo = new MediaInfo();
        mediaInfo.instanceID = action.getArgumentValue("InstanceID");
        mediaInfo.nrTracks = action.getArgumentValue("NrTracks");
        mediaInfo.mediaDuration = action.getArgumentValue("MediaDuration");
        mediaInfo.currentURI = action.getArgumentValue("CurrentURI");
        mediaInfo.currentURIMetaData = action.getArgumentValue("CurrentURIMetaData");
        mediaInfo.nextURI = action.getArgumentValue("NextURI");
        mediaInfo.nextURIMetaData = action.getArgumentValue("NextURIMetaData");
        mediaInfo.playMedium = action.getArgumentValue("PlayMedium");
        mediaInfo.recordMedium = action.getArgumentValue("RecordMedium");
        mediaInfo.writeStatus = action.getArgumentValue("WriteStatus");
        return mediaInfo;
    }
}
