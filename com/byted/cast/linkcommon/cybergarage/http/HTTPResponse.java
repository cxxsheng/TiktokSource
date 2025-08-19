package com.byted.cast.linkcommon.cybergarage.http;

import com.byted.cast.common.ContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.InputStream;

/* loaded from: classes43.dex */
public class HTTPResponse extends HTTPPacket {
    public int statusCode;

    public boolean isSuccessful() {
        return HTTPStatus.isSuccessful(getStatusCode());
    }

    public void print() {
        System.out.println(toString());
    }

    public String getHeader() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getStatusLineString());
        stringBuffer.append(getHeaderString());
        return stringBuffer.toString();
    }

    public int getStatusCode() {
        int i = this.statusCode;
        if (i != 0) {
            return i;
        }
        return new HTTPStatus(getFirstLine()).getStatusCode();
    }

    public String getStatusLineString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HTTP/");
        sb.append(getVersion());
        sb.append(" ");
        sb.append(getStatusCode());
        sb.append(" ");
        sb.append(HTTPStatus.code2String(this.statusCode));
        sb.append("\r\n");
        return StringBuilderCache.release(sb);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getStatusLineString());
        stringBuffer.append(getHeaderString());
        stringBuffer.append("\r\n");
        stringBuffer.append(getContentString());
        return stringBuffer.toString();
    }

    public void setStatusCode(int i) {
        this.statusCode = i;
    }

    public HTTPResponse(ContextManager.CastContext castContext) {
        super(castContext);
        setVersion(HTTP.VERSION);
        setContentType("text/html; charset=\"utf-8\"");
        setServer(HTTPServer.getName());
        setContent("");
    }

    public HTTPResponse(ContextManager.CastContext castContext, InputStream inputStream) {
        super(castContext, inputStream);
    }

    public HTTPResponse(ContextManager.CastContext castContext, HTTPResponse hTTPResponse) {
        super(castContext);
        set(hTTPResponse);
    }

    public HTTPResponse(ContextManager.CastContext castContext, HTTPSocket hTTPSocket) {
        this(castContext, hTTPSocket.getInputStream());
    }
}
