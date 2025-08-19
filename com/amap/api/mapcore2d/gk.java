package com.amap.api.mapcore2d;

import O.O;
import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.da;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;

/* loaded from: classes41.dex */
public final class gk {
    public static da a;
    public static final String[] b = {"com.amap.api.maps", "com.amap.api.mapcore", "com.autonavi.amap.mapcore", "com.amap.api.3dmap.admic", "com.amap.api.trace", "com.amap.api.trace.core"};
    public static final String[] c = {"com.amap.api.mapcore2d", "com.amap.api.maps2d"};
    public static final String[] d = {"com.amap.trace"};

    public static da a() {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        da.a aVar;
        da daVar = a;
        if (daVar != null) {
            return daVar;
        }
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.amap.api.maps.MapsInitializer");
        } catch (Throwable unused) {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
        }
        try {
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                String str = (String) gw.a((Class<?>) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "getVersion", (Object[]) null, (Class<?>[]) null);
                aVar = new da.a("3dmap", str, O.C("AMAP_SDK_Android_Map_", str));
                aVar.a(b);
            } else {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.amap.api.maps2d.MapsInitializer");
                String str2 = (String) gw.a((Class<?>) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "getVersion", (Object[]) null, (Class<?>[]) null);
                aVar = new da.a("2dmap", str2, O.C("AMAP_SDK_Android_2DMap_", str2));
                aVar.a(c);
            }
            a = aVar.a();
        } catch (Throwable unused2) {
        }
        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.amap.trace.AMapTraceClient");
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 != null) {
                    String str3 = (String) gw.a((Class<?>) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2, "getVersion", (Object[]) null, (Class<?>[]) null);
                    da.a aVar2 = new da.a("trace", str3, O.C("AMAP_TRACE_Android_", str3));
                    aVar2.a(d);
                    a = aVar2.a();
                }
            } catch (Throwable unused3) {
            }
        }
        return a;
    }

    public static boolean a(gg ggVar) {
        if (ggVar == null || ggVar.d().equals("8") || ggVar.d().equals("5") || ggVar.d().equals("6")) {
            return false;
        }
        return a((Inner_3dMap_location) ggVar);
    }

    public static boolean a(Inner_3dMap_location inner_3dMap_location) {
        double longitude = inner_3dMap_location.getLongitude();
        double latitude = inner_3dMap_location.getLatitude();
        return !(longitude == 0.0d && latitude == 0.0d) && longitude <= 180.0d && latitude <= 90.0d && longitude >= -180.0d && latitude >= -90.0d;
    }
}
