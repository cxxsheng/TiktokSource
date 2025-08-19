package com.amap.api.col.s;

import com.amap.api.col.s.bv;
import com.amap.api.services.core.ServiceSettings;

/* loaded from: classes41.dex */
public final class h {
    public static final String[] a = {"com.amap.api.services", "com.amap.api.search.admic"};

    public static String a() {
        if (ServiceSettings.getInstance().getProtocol() == 1) {
            return "http://restsdk.amap.com/v3";
        }
        return "https://restsdk.amap.com/v3";
    }

    public static String b() {
        if (ServiceSettings.getInstance().getProtocol() == 1) {
            return "http://restsdk.amap.com/v4";
        }
        return "https://restsdk.amap.com/v4";
    }

    public static String c() {
        if (ServiceSettings.getInstance().getProtocol() == 1) {
            return "http://restsdk.amap.com/v5";
        }
        return "https://restsdk.amap.com/v5";
    }

    public static String d() {
        if (ServiceSettings.getInstance().getProtocol() == 1) {
            return "http://yuntuapi.amap.com";
        }
        return "https://yuntuapi.amap.com";
    }

    public static String e() {
        if (ServiceSettings.getInstance().getProtocol() == 1) {
            return "http://restsdk.amap.com/rest/me/cpoint";
        }
        return "https://restsdk.amap.com/rest/me/cpoint";
    }

    public static String f() {
        if (ServiceSettings.getInstance().getProtocol() == 1) {
            return "http://m5.amap.com/ws/mapapi/shortaddress/transform";
        }
        return "https://m5.amap.com/ws/mapapi/shortaddress/transform";
    }

    public static bv a(boolean z) {
        try {
            bv.a aVar = new bv.a("sea", "9.3.1", "AMAP SDK Android Search 9.3.1");
            aVar.a(a);
            aVar.a(z);
            aVar.a("9.3.1");
            return aVar.a();
        } catch (bj e) {
            i.a(e, "ConfigableConst", "getSDKInfo");
            return null;
        }
    }
}
