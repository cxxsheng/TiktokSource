package com.byted.cast.linkcommon.cybergarage.upnp.ssdp;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.http.HTTP;
import com.byted.cast.linkcommon.cybergarage.http.HTTPResponse;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.InputStream;

/* loaded from: classes43.dex */
public class SSDPResponse extends HTTPResponse {
    public int getBootId() {
        return getIntegerHeaderValue("BOOTID.UPNP.ORG");
    }

    public String getLocation() {
        return getHeaderValue("LOCATION");
    }

    public String getMYNAME() {
        return getHeaderValue("MYNAME");
    }

    public String getST() {
        return getHeaderValue("ST");
    }

    public String getUSN() {
        return getHeaderValue("USN");
    }

    public int getLeaseTime() {
        return SSDP.getLeaseTime(getHeaderValue("CACHE-CONTROL"));
    }

    @Override // com.byted.cast.linkcommon.cybergarage.http.HTTPResponse
    public String getHeader() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getStatusLineString());
        stringBuffer.append(getHeaderString());
        stringBuffer.append("\r\n");
        return stringBuffer.toString();
    }

    public void setBootId(int i) {
        setHeader("BOOTID.UPNP.ORG", i);
    }

    public void setLocation(String str) {
        setHeader("LOCATION", str);
    }

    public void setMYNAME(String str) {
        setHeader("MYNAME", str);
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

    public SSDPResponse(ContextManager.CastContext castContext) {
        super(castContext);
        setVersion(HTTP.VERSION);
    }

    public void setLeaseTime(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("max-age=");
        sb.append(Integer.toString(i));
        setHeader("CACHE-CONTROL", StringBuilderCache.release(sb));
    }

    public SSDPResponse(ContextManager.CastContext castContext, InputStream inputStream) {
        super(castContext, inputStream);
    }
}
