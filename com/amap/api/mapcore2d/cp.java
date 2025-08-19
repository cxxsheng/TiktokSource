package com.amap.api.mapcore2d;

/* loaded from: classes41.dex */
public class cp extends Exception {
    public String a;
    public String b;
    public String c;
    public String d;
    public int e;

    public String a() {
        return this.a;
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.b;
    }

    public void a(int i) {
        this.e = i;
    }

    public cp(String str) {
        super(str);
        this.b = "";
        this.c = "1900";
        this.d = "UnknownError";
        this.e = -1;
        this.a = str;
        a(str);
    }

    private void a(String str) {
        if ("IO 操作异常 - IOException".equals(str)) {
            this.e = 21;
            this.c = "1902";
            this.d = "IOException";
            return;
        }
        if ("socket 连接异常 - SocketException".equals(str)) {
            this.e = 22;
            return;
        }
        if ("socket 连接超时 - SocketTimeoutException".equals(str)) {
            this.e = 23;
            this.c = "1802";
            this.d = "SocketTimeoutException";
            return;
        }
        if ("无效的参数 - IllegalArgumentException".equals(str)) {
            this.e = 24;
            this.c = "1901";
            this.d = "IllegalArgumentException";
            return;
        }
        if ("空指针异常 - NullPointException".equals(str)) {
            this.e = 25;
            this.c = "1903";
            this.d = "NullPointException";
            return;
        }
        if ("url异常 - MalformedURLException".equals(str)) {
            this.e = 26;
            this.c = "1803";
            this.d = "MalformedURLException";
            return;
        }
        if ("未知主机 - UnKnowHostException".equals(str)) {
            this.e = 27;
            this.c = "1804";
            this.d = "UnknownHostException";
            return;
        }
        if ("服务器连接失败 - UnknownServiceException".equals(str)) {
            this.e = 28;
            this.c = "1805";
            this.d = "CannotConnectToHostException";
            return;
        }
        if ("协议解析错误 - ProtocolException".equals(str)) {
            this.e = 29;
            this.c = "1801";
            this.d = "ProtocolException";
            return;
        }
        if ("http连接失败 - ConnectionException".equals(str)) {
            this.e = 30;
            this.c = "1806";
            this.d = "ConnectionException";
            return;
        }
        if ("未知的错误".equals(str)) {
            this.e = 31;
            return;
        }
        if ("key鉴权失败".equals(str)) {
            this.e = 32;
            return;
        }
        if ("requeust is null".equals(str)) {
            this.e = 1;
            return;
        }
        if ("request url is empty".equals(str)) {
            this.e = 2;
            return;
        }
        if ("response is null".equals(str)) {
            this.e = 3;
            return;
        }
        if ("thread pool has exception".equals(str)) {
            this.e = 4;
            return;
        }
        if ("sdk name is invalid".equals(str)) {
            this.e = 5;
            return;
        }
        if ("sdk info is null".equals(str)) {
            this.e = 6;
            return;
        }
        if ("sdk packages is null".equals(str)) {
            this.e = 7;
            return;
        }
        if ("线程池为空".equals(str)) {
            this.e = 8;
        } else if ("获取对象错误".equals(str)) {
            this.e = 101;
        } else {
            this.e = -1;
        }
    }

    public cp(String str, String str2) {
        this(str);
        this.b = str2;
    }
}
