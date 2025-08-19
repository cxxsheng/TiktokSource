package com.byted.cast.linkcommon.cybergarage.upnp.ssdp;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.http.HTTP;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequest;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.InputStream;

/* loaded from: classes43.dex */
public class SSDPRequest extends HTTPRequest {
    public int getBootId() {
        return getIntegerHeaderValue("BOOTID.UPNP.ORG");
    }

    public String getLocation() {
        return getHeaderValue("LOCATION");
    }

    public String getNT() {
        return getHeaderValue("NT");
    }

    public String getNTS() {
        return getHeaderValue("NTS");
    }

    public String getUSN() {
        return getHeaderValue("USN");
    }

    public int getLeaseTime() {
        return SSDP.getLeaseTime(getHeaderValue("CACHE-CONTROL"));
    }

    public void setBootId(int i) {
        setHeader("BOOTID.UPNP.ORG", i);
    }

    public void setLocation(String str) {
        setHeader("LOCATION", str);
    }

    public void setNT(String str) {
        setHeader("NT", str);
    }

    public void setNTS(String str) {
        setHeader("NTS", str);
    }

    public void setPrivateService(int i) {
        setHeader("PRIVATESERVICE", i);
    }

    public void setST(String str) {
        setHeader("ST", str);
    }

    public void setUSN(String str) {
        setHeader("USN", str);
    }

    public SSDPRequest(ContextManager.CastContext castContext) {
        super(castContext);
        setVersion(HTTP.VERSION);
    }

    public void setLeaseTime(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("max-age=");
        sb.append(Integer.toString(i));
        setHeader("CACHE-CONTROL", StringBuilderCache.release(sb));
    }

    public SSDPRequest(ContextManager.CastContext castContext, InputStream inputStream) {
        super(castContext, inputStream);
    }
}
