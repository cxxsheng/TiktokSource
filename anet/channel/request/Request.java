package anet.channel.request;

import anet.channel.util.HttpUrl;
import com.bytedance.memoryx.StringBuilderCache;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
public class Request {
    public final HttpUrl a;
    public HttpUrl b;
    public URL c;

    public int getConnectTimeout() {
        return 10000;
    }

    public String getMethod() {
        return "GET";
    }

    public int getReadTimeout() {
        return 10000;
    }

    public String getSeq() {
        return null;
    }

    public HttpUrl getHttpUrl() {
        return this.a;
    }

    public Map<String, String> getHeaders() {
        return Collections.emptyMap();
    }

    public String getHost() {
        return this.a.host();
    }

    public URL getUrl() {
        if (this.c == null) {
            HttpUrl httpUrl = this.b;
            if (httpUrl == null) {
                httpUrl = this.a;
            }
            this.c = httpUrl.toURL();
        }
        return this.c;
    }

    public void setUrlScheme(boolean z) {
        String str;
        if (this.b == null) {
            this.b = new HttpUrl(this.a);
        }
        HttpUrl httpUrl = this.b;
        if (z) {
            str = "https";
        } else {
            str = "http";
        }
        httpUrl.setScheme(str);
        this.c = null;
    }

    public Request(String str) throws NumberFormatException {
        HttpUrl httpUrl = HttpUrl.parse(str);
        this.a = httpUrl;
        if (httpUrl != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toURL is invalid! toURL = ");
        sb.append(str);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public void setDnsOptimize(String str, int i) {
        if (str != null) {
            if (this.b == null) {
                this.b = new HttpUrl(this.a);
            }
            this.b.replaceIpAndPort(str, i);
        } else {
            this.b = null;
        }
        this.c = null;
    }
}
