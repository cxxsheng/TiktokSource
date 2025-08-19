package com.byted.cast.linkcommon.cybergarage.http;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URL;

/* loaded from: classes43.dex */
public class HTTP {
    public static final String VERSION = "1.1";
    public static int chunkSize = 524288;

    public static final int getChunkSize() {
        return chunkSize;
    }

    public static final void setChunkSize(int i) {
        chunkSize = i;
    }

    public static final String toRelativeURL(String str) {
        return toRelativeURL(str, true);
    }

    public static final String getHost(String str) {
        try {
            return new URL(str).getHost();
        } catch (Exception unused) {
            return "";
        }
    }

    public static final int getPort(String str) {
        int port;
        try {
            port = new URL(str).getPort();
        } catch (Exception unused) {
        }
        if (port <= 0) {
            return 80;
        }
        return port;
    }

    public static final boolean isAbsoluteURL(String str) {
        try {
            new URL(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final String getRequestHostURL(String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("http://");
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static final String getAbsoluteURL(String str, String str2) {
        try {
            URL url = new URL(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(url.getProtocol());
            sb.append("://");
            sb.append(url.getHost());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(url.getPort());
            sb.append(toRelativeURL(str2));
            return StringBuilderCache.release(sb);
        } catch (Exception unused) {
            return "";
        }
    }

    public static final String toRelativeURL(String str, boolean z) {
        if (!isAbsoluteURL(str)) {
            if (str.length() > 0 && str.charAt(0) != '/') {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("/");
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
            return str;
        }
        try {
            URL url = new URL(str);
            String path = url.getPath();
            if (z) {
                String query = url.getQuery();
                if (!query.equals("")) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(path);
                    sb2.append("?");
                    sb2.append(query);
                    path = StringBuilderCache.release(sb2);
                }
            }
            if (!path.endsWith("/")) {
                return path;
            }
            str = path.substring(0, path.length() - 1);
            return str;
        } catch (Exception unused) {
            return str;
        }
    }
}
