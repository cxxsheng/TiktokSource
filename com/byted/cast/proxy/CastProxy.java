package com.byted.cast.proxy;

import android.content.Context;
import com.byted.cast.proxy.impl.CastProxyImpl;

/* loaded from: classes34.dex */
public class CastProxy {
    public CastProxyImpl impl = new CastProxyImpl();

    public String getVersion() {
        return this.impl.getVersion();
    }

    public boolean stop() {
        return this.impl.stop();
    }

    public String getLocalUrl(String str, String str2) {
        return this.impl.getLocalUrl(str, str2);
    }

    public boolean start(Context context, Config config) {
        return this.impl.start(context, config);
    }

    public String proxyUrl(String str, String str2) {
        return proxyUrl(str, str2, (CastProxyMediaType) null);
    }

    public String proxyUrl(String str, String str2, String str3) {
        return proxyUrl(str, str2, str3, (CastProxyMediaType) null);
    }

    public String proxyUrl(String str, String str2, CastProxyMediaType castProxyMediaType) {
        return proxyUrl(str, str2, (String) null, castProxyMediaType);
    }

    public String proxyUrl(String str, String str2, String str3, String str4) {
        return this.impl.proxyUrl(str, str2, str3, str4);
    }

    public String proxyUrl(String str, String str2, String str3, CastProxyMediaType castProxyMediaType) {
        return proxyUrl(str, str2, str3, castProxyMediaType, null);
    }

    public String proxyUrl(String str, String str2, String str3, CastProxyMediaType castProxyMediaType, CastProxyOutputResolution castProxyOutputResolution) {
        return this.impl.proxyUrl(str, str2, str3, castProxyMediaType, castProxyOutputResolution);
    }
}
