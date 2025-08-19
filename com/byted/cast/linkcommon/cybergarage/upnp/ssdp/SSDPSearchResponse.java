package com.byted.cast.linkcommon.cybergarage.upnp.ssdp;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes43.dex */
public class SSDPSearchResponse extends SSDPResponse {
    public SSDPSearchResponse(ContextManager.CastContext castContext) {
        super(castContext);
        setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
        setCacheControl(1800);
        setHeader("SERVER", UPnP.getServerName());
        setHeader("EXT", "");
    }
}
