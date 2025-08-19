package com.byted.cast.linkcommon.cybergarage.upnp.control;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequest;
import com.byted.cast.linkcommon.cybergarage.soap.SOAPRequest;

/* loaded from: classes43.dex */
public class ControlRequest extends SOAPRequest {
    public boolean isActionControl() {
        return !isQueryControl();
    }

    public boolean isQueryControl() {
        return isSOAPAction("urn:schemas-upnp-org:control-1-0#QueryStateVariable");
    }

    public ControlRequest(ContextManager.CastContext castContext) {
        super(castContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058 A[PHI: r4
      0x0058: PHI (r4v6 java.lang.String) = (r4v3 java.lang.String), (r4v7 java.lang.String) binds: [B:18:0x0056, B:16:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setRequestHost(com.byted.cast.linkcommon.cybergarage.upnp.Service r6) {
        /*
            r5 = this;
            java.lang.String r4 = r6.getControlURL()
            com.byted.cast.linkcommon.cybergarage.upnp.Device r0 = r6.getRootDevice()
            java.lang.String r1 = r0.getURLBase()
            r3 = 1
            if (r1 == 0) goto L3d
            int r0 = r1.length()
            if (r0 <= 0) goto L3d
            java.net.URL r0 = new java.net.URL     // Catch: java.net.MalformedURLException -> L3d
            r0.<init>(r1)     // Catch: java.net.MalformedURLException -> L3d
            java.lang.String r2 = r0.getPath()     // Catch: java.net.MalformedURLException -> L3d
            int r0 = r2.length()     // Catch: java.net.MalformedURLException -> L3d
            if (r0 <= 0) goto L3d
            if (r3 < r0) goto L2f
            r0 = 0
            char r1 = r2.charAt(r0)     // Catch: java.net.MalformedURLException -> L3d
            r0 = 47
            if (r1 == r0) goto L3d
        L2f:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.net.MalformedURLException -> L3d
            r0.append(r2)     // Catch: java.net.MalformedURLException -> L3d
            r0.append(r4)     // Catch: java.net.MalformedURLException -> L3d
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r0)     // Catch: java.net.MalformedURLException -> L3d
        L3d:
            r5.setURI(r4, r3)
            boolean r0 = com.byted.cast.linkcommon.cybergarage.http.HTTP.isAbsoluteURL(r4)
            if (r0 != r3) goto L78
            if (r4 == 0) goto L4e
        L48:
            int r0 = r4.length()
            if (r0 > 0) goto L58
        L4e:
            com.byted.cast.linkcommon.cybergarage.upnp.Device r0 = r6.getRootDevice()
            java.lang.String r4 = r0.getURLBase()
            if (r4 == 0) goto L5e
        L58:
            int r0 = r4.length()
            if (r0 > 0) goto L66
        L5e:
            com.byted.cast.linkcommon.cybergarage.upnp.Device r0 = r6.getRootDevice()
            java.lang.String r4 = r0.getLocation()
        L66:
            java.lang.String r1 = com.byted.cast.linkcommon.cybergarage.http.HTTP.getHost(r4)
            int r0 = com.byted.cast.linkcommon.cybergarage.http.HTTP.getPort(r4)
            r5.setHost(r1, r0)
            r5.setRequestHost(r1)
            r5.setRequestPort(r0)
            return
        L78:
            java.lang.String r4 = ""
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.linkcommon.cybergarage.upnp.control.ControlRequest.setRequestHost(com.byted.cast.linkcommon.cybergarage.upnp.Service):void");
    }

    public ControlRequest(ContextManager.CastContext castContext, HTTPRequest hTTPRequest) {
        super(castContext);
        set(hTTPRequest);
    }
}
