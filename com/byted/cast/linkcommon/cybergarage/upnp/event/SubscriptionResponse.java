package com.byted.cast.linkcommon.cybergarage.upnp.event;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.http.HTTPResponse;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;

/* loaded from: classes43.dex */
public class SubscriptionResponse extends HTTPResponse {
    public String getSID() {
        return Subscription.getSID(getHeaderValue("SID"));
    }

    public long getTimeout() {
        return Subscription.getTimeout(getHeaderValue("TIMEOUT"));
    }

    public SubscriptionResponse(ContextManager.CastContext castContext) {
        super(castContext);
        setServer(UPnP.getServerName());
    }

    public void setErrorResponse(int i) {
        setStatusCode(i);
        setContentLength(0L);
    }

    public void setResponse(int i) {
        setStatusCode(i);
        setContentLength(0L);
    }

    public void setSID(String str) {
        setHeader("SID", Subscription.toSIDHeaderString(str));
    }

    public void setTimeout(long j) {
        setHeader("TIMEOUT", Subscription.toTimeoutHeaderString(j));
    }

    public SubscriptionResponse(ContextManager.CastContext castContext, HTTPResponse hTTPResponse) {
        super(castContext, hTTPResponse);
    }
}
