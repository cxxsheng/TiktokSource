package com.byted.cast.linkcommon.cybergarage.upnp.event;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequest;
import com.byted.cast.linkcommon.cybergarage.http.HTTPResponse;
import com.byted.cast.linkcommon.cybergarage.upnp.Service;

/* loaded from: classes43.dex */
public class SubscriptionRequest extends HTTPRequest {
    public String getNT() {
        return getHeaderValue("NT");
    }

    public int getPrivateService() {
        return getIntegerHeaderValue("PRIVATESERVICE");
    }

    public String getCallback() {
        return getStringHeaderValue("CALLBACK", "<", ">");
    }

    public String getSID() {
        String sid = Subscription.getSID(getHeaderValue("SID"));
        if (sid == null) {
            return "";
        }
        return sid;
    }

    public long getTimeout() {
        return Subscription.getTimeout(getHeaderValue("TIMEOUT"));
    }

    public boolean hasCallback() {
        String callback = getCallback();
        if (callback != null && callback.length() > 0) {
            return true;
        }
        return false;
    }

    public boolean hasNT() {
        String nt = getNT();
        if (nt != null && nt.length() > 0) {
            return true;
        }
        return false;
    }

    public boolean hasSID() {
        String sid = getSID();
        if (sid != null && sid.length() > 0) {
            return true;
        }
        return false;
    }

    public SubscriptionResponse post() {
        return new SubscriptionResponse(this.mCastContext, post(getRequestHost(), getRequestPort()));
    }

    public void post(SubscriptionResponse subscriptionResponse) {
        super.post((HTTPResponse) subscriptionResponse);
    }

    public void setNT(String str) {
        setHeader("NT", str);
    }

    public void setPrivateService(int i) {
        setHeader("PRIVATESERVICE", i);
    }

    public SubscriptionRequest(ContextManager.CastContext castContext) {
        super(castContext);
        setContentLength(0L);
    }

    public void setCallback(String str) {
        setStringHeader("CALLBACK", str, "<", ">");
    }

    public void setSID(String str) {
        setHeader("SID", Subscription.toSIDHeaderString(str));
    }

    public final void setTimeout(long j) {
        setHeader("TIMEOUT", Subscription.toTimeoutHeaderString(j));
    }

    public void setUnsubscribeRequest(Service service) {
        setMethod("UNSUBSCRIBE");
        setService(service);
        setSID(service.getSID());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d A[PHI: r1
      0x001d: PHI (r1v1 java.lang.String) = (r1v12 java.lang.String), (r1v13 java.lang.String) binds: [B:9:0x001b, B:7:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0029 A[PHI: r1
      0x0029: PHI (r1v11 java.lang.String) = (r1v2 java.lang.String), (r1v12 java.lang.String) binds: [B:13:0x0027, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f A[PHI: r1
      0x002f: PHI (r1v8 java.lang.String) = (r1v2 java.lang.String), (r1v11 java.lang.String) binds: [B:13:0x0027, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003b A[PHI: r1
      0x003b: PHI (r1v4 java.lang.String) = (r1v9 java.lang.String), (r1v11 java.lang.String) binds: [B:19:0x0039, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041 A[PHI: r1
      0x0041: PHI (r1v7 java.lang.String) = (r1v4 java.lang.String), (r1v9 java.lang.String) binds: [B:21:0x003f, B:19:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059 A[PHI: r1
      0x0059: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v7 java.lang.String) binds: [B:21:0x003f, B:23:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setService(com.byted.cast.linkcommon.cybergarage.upnp.Service r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L3
            return
        L3:
            java.lang.String r2 = r4.getEventSubURL()
            r0 = 1
            r3.setURI(r2, r0)
            com.byted.cast.linkcommon.cybergarage.upnp.Device r0 = r4.getDevice()
            if (r0 == 0) goto L5b
            java.lang.String r1 = r0.getURLBase()
            if (r1 == 0) goto L1d
        L17:
            int r0 = r1.length()
            if (r0 > 0) goto L29
        L1d:
            com.byted.cast.linkcommon.cybergarage.upnp.Device r0 = r4.getRootDevice()
            if (r0 == 0) goto L27
            java.lang.String r1 = r0.getURLBase()
        L27:
            if (r1 == 0) goto L2f
        L29:
            int r0 = r1.length()
            if (r0 > 0) goto L3b
        L2f:
            com.byted.cast.linkcommon.cybergarage.upnp.Device r0 = r4.getRootDevice()
            if (r0 == 0) goto L39
            java.lang.String r1 = r0.getLocation()
        L39:
            if (r1 == 0) goto L41
        L3b:
            int r0 = r1.length()
            if (r0 > 0) goto L59
        L41:
            boolean r0 = com.byted.cast.linkcommon.cybergarage.http.HTTP.isAbsoluteURL(r2)
            if (r0 == 0) goto L59
        L47:
            java.lang.String r1 = com.byted.cast.linkcommon.cybergarage.http.HTTP.getHost(r2)
            int r0 = com.byted.cast.linkcommon.cybergarage.http.HTTP.getPort(r2)
            r3.setHost(r1, r0)
            r3.setRequestHost(r1)
            r3.setRequestPort(r0)
            return
        L59:
            r2 = r1
            goto L47
        L5b:
            java.lang.String r1 = ""
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.linkcommon.cybergarage.upnp.event.SubscriptionRequest.setService(com.byted.cast.linkcommon.cybergarage.upnp.Service):void");
    }

    public SubscriptionRequest(ContextManager.CastContext castContext, HTTPRequest hTTPRequest) {
        this(castContext);
        set(hTTPRequest);
    }

    public void setRenewRequest(Service service, String str, long j) {
        setMethod("SUBSCRIBE");
        setService(service);
        setSID(str);
        setTimeout(j);
    }

    public void setSubscribeRequest(Service service, String str, long j) {
        setMethod("SUBSCRIBE");
        setService(service);
        setCallback(str);
        setNT("upnp:event");
        setTimeout(j);
    }
}
