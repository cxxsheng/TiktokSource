package com.amap.api.maps2d;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.cp;
import com.amap.api.mapcore2d.cq;
import com.amap.api.mapcore2d.cs;
import com.amap.api.mapcore2d.da;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.NaviPara;
import com.amap.api.maps2d.model.PoiPara;
import com.amap.api.maps2d.model.RoutePara;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Locale;

/* loaded from: classes41.dex */
public class AMapUtils {

    public static class a extends TransmitThread {
        public CallbackRunnable _d_p;
        public String a;
        public Context b;

        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_amap_api_maps2d_AMapUtils$a_fork_by_async_run();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        public void com_amap_api_maps2d_AMapUtils$a_fork_by_async_run() {
            if (this.b != null) {
                try {
                    da.a aVar = new da.a(this.a, "6.0.0", "AMAP_SDK_Android_2DMap_6.0.0");
                    aVar.a(new String[]{"com.amap.api.maps"});
                    cs.a(this.b, aVar.a());
                    interrupt();
                } catch (cp e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }

        public a(String str, Context context) {
            this.a = str;
            if (context != null) {
                this.b = context.getApplicationContext();
            }
        }
    }

    public static boolean a(Context context) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.autonavi.minimap", 0) == null) {
            return false;
        }
        return true;
    }

    public static boolean a(RoutePara routePara) {
        if (routePara.getStartPoint() != null && routePara.getEndPoint() != null && routePara.getStartName() != null && routePara.getStartName().trim().length() > 0 && routePara.getEndName() != null && routePara.getEndName().trim().length() > 0) {
            return true;
        }
        return false;
    }

    public static void getLatestAMapApp(Context context) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(276824064);
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setData(Uri.parse("http://wap.amap.com/"));
            ThreadMethodProxy.start(new a("glaa", context));
            AppJumpProxy.startActivity(context, intent, TokenCert.with("bpea-auto_create_com_amap_api_maps2d_AMapUtils_getLatestAMapApp_android_content_Context_startActivity"));
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void openAMapDrivingRoute(RoutePara routePara, Context context) throws AMapException {
        b(routePara, context, 2);
    }

    public static void openAMapTransitRoute(RoutePara routePara, Context context) throws AMapException {
        b(routePara, context, 1);
    }

    public static void openAMapWalkingRoute(RoutePara routePara, Context context) throws AMapException {
        b(routePara, context, 4);
    }

    public static String a(PoiPara poiPara, Context context) {
        String str = String.format(Locale.US, "androidamap://arroundpoi?sourceApplication=%s&keywords=%s&dev=0", cq.b(context), poiPara.getKeywords());
        if (poiPara.getCenter() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("&lat=");
            sb.append(poiPara.getCenter().latitude);
            sb.append("&lon=");
            sb.append(poiPara.getCenter().longitude);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public static float calculateArea(LatLng latLng, LatLng latLng2) throws AMapException {
        if (latLng != null && latLng2 != null) {
            double dSin = Math.sin((latLng.latitude * 3.141592653589793d) / 180.0d) - Math.sin((latLng2.latitude * 3.141592653589793d) / 180.0d);
            double d = (latLng2.longitude - latLng.longitude) / 360.0d;
            if (d < 0.0d) {
                d += 1.0d;
            }
            return (float) (2.5560394669790553E14d * dSin * d);
        }
        try {
            throw new AMapException("非法坐标值");
        } catch (AMapException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0.0f;
        }
    }

    public static float calculateLineDistance(LatLng latLng, LatLng latLng2) throws AMapException {
        if (latLng != null && latLng2 != null) {
            double d = latLng.longitude;
            double d2 = d * 0.01745329251994329d;
            double d3 = latLng.latitude * 0.01745329251994329d;
            double d4 = latLng2.longitude * 0.01745329251994329d;
            double d5 = latLng2.latitude * 0.01745329251994329d;
            double dSin = Math.sin(d2);
            double dSin2 = Math.sin(d3);
            double dCos = Math.cos(d2);
            double dCos2 = Math.cos(d3);
            double dSin3 = Math.sin(d4);
            double dSin4 = Math.sin(d5);
            double dCos3 = Math.cos(d4);
            double dCos4 = Math.cos(d5);
            double[] dArr = {dCos * dCos2, dCos2 * dSin, dSin2};
            double d6 = dCos3 * dCos4;
            double d7 = dCos4 * dSin3;
            double d8 = dArr[0];
            double d9 = dArr[1];
            double d10 = ((d8 - d6) * (d8 - d6)) + ((d9 - d7) * (d9 - d7));
            double d11 = dArr[2];
            return (float) (Math.asin(Math.sqrt(d10 + ((d11 - dSin4) * (d11 - dSin4))) / 2.0d) * 1.27420015798544E7d);
        }
        try {
            throw new AMapException("非法坐标值");
        } catch (AMapException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0.0f;
        }
    }

    public static void openAMapNavi(NaviPara naviPara, Context context) throws AMapException {
        if (a(context)) {
            if (naviPara.getTargetPoint() != null) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addFlags(276824064);
                intent.addCategory("android.intent.category.DEFAULT");
                intent.setData(Uri.parse(a(naviPara, context)));
                intent.setPackage("com.autonavi.minimap");
                ThreadMethodProxy.start(new a("oan", context));
                AppJumpProxy.startActivity(context, intent, TokenCert.with("bpea-auto_create_com_amap_api_maps2d_AMapUtils_openAMapNavi_android_content_Context_startActivity"));
                return;
            }
            throw new AMapException("非法导航参数");
        }
        throw new AMapException("移动设备上未安装高德地图或高德地图版本较旧");
    }

    public static void openAMapPoiNearbySearch(PoiPara poiPara, Context context) throws AMapException {
        if (a(context)) {
            if (poiPara.getKeywords() != null && poiPara.getKeywords().trim().length() > 0) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addFlags(276824064);
                intent.addCategory("android.intent.category.DEFAULT");
                intent.setData(Uri.parse(a(poiPara, context)));
                intent.setPackage("com.autonavi.minimap");
                ThreadMethodProxy.start(new a("oan", context));
                AppJumpProxy.startActivity(context, intent, TokenCert.with("bpea-auto_create_com_amap_api_maps2d_AMapUtils_openAMapPoiNearbySearch_android_content_Context_startActivity"));
                return;
            }
            throw new AMapException("非法导航参数");
        }
        throw new AMapException("移动设备上未安装高德地图或高德地图版本较旧");
    }

    public static String a(NaviPara naviPara, Context context) {
        return String.format(Locale.US, "androidamap://navi?sourceApplication=%s&lat=%f&lon=%f&dev=0&style=%d", cq.b(context), Double.valueOf(naviPara.getTargetPoint().latitude), Double.valueOf(naviPara.getTargetPoint().longitude), Integer.valueOf(naviPara.getNaviStyle()));
    }

    public static void b(RoutePara routePara, Context context, int i) throws AMapException {
        if (a(context)) {
            if (a(routePara)) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addFlags(276824064);
                intent.addCategory("android.intent.category.DEFAULT");
                intent.setData(Uri.parse(a(routePara, context, i)));
                intent.setPackage("com.autonavi.minimap");
                ThreadMethodProxy.start(new a("oan", context));
                AppJumpProxy.startActivity(context, intent, TokenCert.with("bpea-auto_create_com_amap_api_maps2d_AMapUtils_b_android_content_Context_startActivity"));
                return;
            }
            throw new AMapException("非法导航参数");
        }
        throw new AMapException("移动设备上未安装高德地图或高德地图版本较旧");
    }

    public static String a(RoutePara routePara, Context context, int i) {
        String str = String.format(Locale.US, "androidamap://route?sourceApplication=%s&slat=%f&slon=%f&sname=%s&dlat=%f&dlon=%f&dname=%s&dev=0&t=%d", cq.b(context), Double.valueOf(routePara.getStartPoint().latitude), Double.valueOf(routePara.getStartPoint().longitude), routePara.getStartName(), Double.valueOf(routePara.getEndPoint().latitude), Double.valueOf(routePara.getEndPoint().longitude), routePara.getEndName(), Integer.valueOf(i));
        if (i == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("&m=");
            sb.append(routePara.getTransitRouteStyle());
            return StringBuilderCache.release(sb);
        }
        if (i != 2) {
            return str;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("&m=");
        sb2.append(routePara.getDrivingRouteStyle());
        return StringBuilderCache.release(sb2);
    }
}
