package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.amap.api.services.busline.BusLineResult;
import com.amap.api.services.busline.BusLineSearch;
import com.amap.api.services.busline.BusStationResult;
import com.amap.api.services.busline.BusStationSearch;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.cloud.CloudResult;
import com.amap.api.services.cloud.CloudSearch;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.district.DistrictResult;
import com.amap.api.services.district.DistrictSearch;
import com.amap.api.services.geocoder.GeocodeResult;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.amap.api.services.geocoder.RegeocodeResult;
import com.amap.api.services.help.Inputtips;
import com.amap.api.services.nearby.NearbySearch;
import com.amap.api.services.nearby.NearbySearchResult;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiSearch;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.DistanceSearch;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.DriveRouteResultV2;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RouteSearch;
import com.amap.api.services.route.RouteSearchV2;
import com.amap.api.services.route.TruckRouteRestult;
import com.amap.api.services.route.WalkRouteResult;
import com.amap.api.services.routepoisearch.RoutePOISearch;
import com.amap.api.services.routepoisearch.RoutePOISearchResult;
import com.amap.api.services.share.ShareSearch;
import com.amap.api.services.weather.LocalWeatherForecastResult;
import com.amap.api.services.weather.LocalWeatherLiveResult;
import com.amap.api.services.weather.WeatherSearch;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public final class t extends TransmitHandler {
    public static t a;

    public static class a {
        public BusLineResult a;
        public BusLineSearch.OnBusLineSearchListener b;
    }

    public static class b {
        public BusStationResult a;
        public BusStationSearch.OnBusStationSearchListener b;
    }

    public static class c {
        public CloudItemDetail a;
        public CloudSearch.OnCloudSearchListener b;
    }

    public static class d {
        public CloudResult a;
        public CloudSearch.OnCloudSearchListener b;
    }

    public static class e {
        public GeocodeResult a;
        public GeocodeSearch.OnGeocodeSearchListener b;
    }

    public static class f {
        public List<NearbySearch.NearbyListener> a;
        public NearbySearchResult b;
    }

    public static class g {
        public PoiItem a;
        public PoiSearch.OnPoiSearchListener b;
    }

    public static class h {
        public PoiResult a;
        public PoiSearch.OnPoiSearchListener b;
    }

    public static class i {
        public RegeocodeResult a;
        public GeocodeSearch.OnGeocodeSearchListener b;
    }

    public static class j {
        public RoutePOISearchResult a;
        public RoutePOISearch.OnRoutePOISearchListener b;
    }

    public static class k {
        public LocalWeatherForecastResult a;
        public WeatherSearch.OnWeatherSearchListener b;
    }

    public static class l {
        public LocalWeatherLiveResult a;
        public WeatherSearch.OnWeatherSearchListener b;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_amap_api_col_s_t_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public t() {
    }

    public static synchronized t a() {
        if (a == null) {
            if (Looper.myLooper() != null && Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                t tVar = new t();
                QmiHandler.setName2(tVar, "t_a_a");
                a = tVar;
            } else {
                t tVar2 = new t(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(tVar2, "t_a_a");
                a = tVar2;
            }
        }
        return a;
    }

    public t(Looper looper) {
        super(looper);
    }

    public static void e(Message message) {
        BusStationSearch.OnBusStationSearchListener onBusStationSearchListener;
        BusStationResult busStationResult;
        b bVar = (b) message.obj;
        if (bVar == null || (onBusStationSearchListener = bVar.b) == null) {
            return;
        }
        int i2 = message.what;
        if (i2 == 1000) {
            busStationResult = bVar.a;
        } else {
            busStationResult = null;
        }
        onBusStationSearchListener.onBusStationSearched(busStationResult, i2);
    }

    public static void g(Message message) {
        ArrayList parcelableArrayList;
        Inputtips.InputtipsListener inputtipsListener = (Inputtips.InputtipsListener) message.obj;
        if (inputtipsListener == null) {
            return;
        }
        if (message.what == 1000) {
            parcelableArrayList = message.getData().getParcelableArrayList("result");
        } else {
            parcelableArrayList = null;
        }
        inputtipsListener.onGetInputtips(parcelableArrayList, message.what);
    }

    public static void i(Message message) {
        DistrictSearch.OnDistrictSearchListener onDistrictSearchListener = (DistrictSearch.OnDistrictSearchListener) message.obj;
        if (onDistrictSearchListener == null) {
            return;
        }
        onDistrictSearchListener.onDistrictSearched((DistrictResult) message.getData().getParcelable("result"));
    }

    public static void j(Message message) {
        BusLineSearch.OnBusLineSearchListener onBusLineSearchListener;
        BusLineResult busLineResult;
        a aVar = (a) message.obj;
        if (aVar == null || (onBusLineSearchListener = aVar.b) == null) {
            return;
        }
        int i2 = message.what;
        if (i2 == 1000) {
            busLineResult = aVar.a;
        } else {
            busLineResult = null;
        }
        onBusLineSearchListener.onBusLineSearched(busLineResult, i2);
    }

    public static void q(Message message) {
        RoutePOISearch.OnRoutePOISearchListener onRoutePOISearchListener;
        Bundle data;
        j jVar = (j) message.obj;
        if (jVar != null && (onRoutePOISearchListener = jVar.b) != null && (data = message.getData()) != null) {
            onRoutePOISearchListener.onRoutePoiSearched(jVar.a, data.getInt("errorCode"));
        }
    }

    public static void b(Message message) {
        List list = (List) message.obj;
        if (list != null && list.size() != 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((NearbySearch.NearbyListener) it.next()).onNearbyInfoUploaded(message.what);
            }
        }
    }

    public static void c(Message message) {
        List<NearbySearch.NearbyListener> list;
        NearbySearchResult nearbySearchResult;
        f fVar = (f) message.obj;
        if (fVar != null && (list = fVar.a) != null && list.size() != 0) {
            if (message.what == 1000) {
                nearbySearchResult = fVar.b;
            } else {
                nearbySearchResult = null;
            }
            Iterator<NearbySearch.NearbyListener> it = list.iterator();
            while (it.hasNext()) {
                it.next().onNearbyInfoSearched(nearbySearchResult, message.what);
            }
        }
    }

    public static void d(Message message) {
        List list = (List) message.obj;
        if (list != null && list.size() != 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((NearbySearch.NearbyListener) it.next()).onUserInfoCleared(message.what);
            }
        }
    }

    public static void h(Message message) {
        e eVar;
        GeocodeSearch.OnGeocodeSearchListener onGeocodeSearchListener;
        GeocodeSearch.OnGeocodeSearchListener onGeocodeSearchListener2;
        int i2 = message.what;
        if (i2 == 201) {
            i iVar = (i) message.obj;
            if (iVar == null || (onGeocodeSearchListener2 = iVar.b) == null) {
                return;
            }
            onGeocodeSearchListener2.onRegeocodeSearched(iVar.a, message.arg2);
            return;
        }
        if (i2 != 200 || (eVar = (e) message.obj) == null || (onGeocodeSearchListener = eVar.b) == null) {
            return;
        }
        onGeocodeSearchListener.onGeocodeSearched(eVar.a, message.arg2);
    }

    public static void l(Message message) {
        Bundle data;
        RouteSearchV2.OnRouteSearchListener onRouteSearchListener = (RouteSearchV2.OnRouteSearchListener) message.obj;
        if (onRouteSearchListener != null && message.what == 101 && (data = message.getData()) != null) {
            onRouteSearchListener.onDriveRouteSearched((DriveRouteResultV2) message.getData().getParcelable("result"), data.getInt("errorCode"));
        }
    }

    public static void m(Message message) {
        Bundle data;
        RouteSearch.OnTruckRouteSearchListener onTruckRouteSearchListener = (RouteSearch.OnTruckRouteSearchListener) message.obj;
        if (onTruckRouteSearchListener != null && message.what == 104 && (data = message.getData()) != null) {
            onTruckRouteSearchListener.onTruckRouteSearched((TruckRouteRestult) message.getData().getParcelable("result"), data.getInt("errorCode"));
        }
    }

    public static void n(Message message) {
        Bundle data;
        RouteSearch.OnRoutePlanSearchListener onRoutePlanSearchListener = (RouteSearch.OnRoutePlanSearchListener) message.obj;
        if (onRoutePlanSearchListener != null && message.what == 105 && (data = message.getData()) != null) {
            onRoutePlanSearchListener.onDriveRoutePlanSearched((DriveRoutePlanResult) message.getData().getParcelable("result"), data.getInt("errorCode"));
        }
    }

    public static void o(Message message) {
        c cVar;
        int i2 = message.what;
        if (i2 == 700) {
            d dVar = (d) message.obj;
            if (dVar == null) {
                return;
            }
            dVar.b.onCloudSearched(dVar.a, message.arg2);
            return;
        }
        if (i2 != 701 || (cVar = (c) message.obj) == null) {
            return;
        }
        cVar.b.onCloudItemDetailSearched(cVar.a, message.arg2);
    }

    public static void r(Message message) {
        Bundle data;
        DistanceSearch.OnDistanceSearchListener onDistanceSearchListener = (DistanceSearch.OnDistanceSearchListener) message.obj;
        if (onDistanceSearchListener != null && message.what == 400 && (data = message.getData()) != null) {
            onDistanceSearchListener.onDistanceSearched((DistanceResult) message.getData().getParcelable("result"), data.getInt("errorCode"));
        }
    }

    public static void a(Message message) {
        int i2 = message.arg2;
        ShareSearch.OnShareSearchListener onShareSearchListener = (ShareSearch.OnShareSearchListener) message.obj;
        String string = message.getData().getString("shareurlkey");
        if (onShareSearchListener == null) {
        }
        switch (message.what) {
            case 1100:
                onShareSearchListener.onPoiShareUrlSearched(string, i2);
                break;
            case 1101:
                onShareSearchListener.onLocationShareUrlSearched(string, i2);
                break;
            case 1102:
                onShareSearchListener.onNaviShareUrlSearched(string, i2);
                break;
            case 1103:
                onShareSearchListener.onBusRouteShareUrlSearched(string, i2);
                break;
            case 1104:
                onShareSearchListener.onDrivingRouteShareUrlSearched(string, i2);
                break;
            case 1105:
                onShareSearchListener.onWalkRouteShareUrlSearched(string, i2);
                break;
        }
    }

    public static void f(Message message) {
        g gVar;
        PoiSearch.OnPoiSearchListener onPoiSearchListener;
        Bundle data;
        int i2 = message.what;
        if (i2 == 600) {
            h hVar = (h) message.obj;
            if (hVar != null && (onPoiSearchListener = hVar.b) != null && (data = message.getData()) != null) {
                onPoiSearchListener.onPoiSearched(hVar.a, data.getInt("errorCode"));
                return;
            }
            return;
        }
        if (i2 != 602 || (gVar = (g) message.obj) == null) {
            return;
        }
        PoiSearch.OnPoiSearchListener onPoiSearchListener2 = gVar.b;
        Bundle data2 = message.getData();
        if (data2 != null) {
            onPoiSearchListener2.onPoiItemSearched(gVar.a, data2.getInt("errorCode"));
        }
    }

    public static void p(Message message) {
        k kVar;
        WeatherSearch.OnWeatherSearchListener onWeatherSearchListener;
        Bundle data;
        WeatherSearch.OnWeatherSearchListener onWeatherSearchListener2;
        Bundle data2;
        int i2 = message.what;
        if (i2 == 1301) {
            l lVar = (l) message.obj;
            if (lVar != null && (onWeatherSearchListener2 = lVar.b) != null && (data2 = message.getData()) != null) {
                onWeatherSearchListener2.onWeatherLiveSearched(lVar.a, data2.getInt("errorCode"));
                return;
            }
            return;
        }
        if (i2 == 1302 && (kVar = (k) message.obj) != null && (onWeatherSearchListener = kVar.b) != null && (data = message.getData()) != null) {
            onWeatherSearchListener.onWeatherForecastSearched(kVar.a, data.getInt("errorCode"));
        }
    }

    public static void k(Message message) {
        Bundle data;
        RouteSearch.OnRouteSearchListener onRouteSearchListener = (RouteSearch.OnRouteSearchListener) message.obj;
        if (onRouteSearchListener == null) {
            return;
        }
        int i2 = message.what;
        if (i2 == 100) {
            Bundle data2 = message.getData();
            if (data2 != null) {
                onRouteSearchListener.onBusRouteSearched((BusRouteResult) message.getData().getParcelable("result"), data2.getInt("errorCode"));
                return;
            }
            return;
        }
        if (i2 == 101) {
            Bundle data3 = message.getData();
            if (data3 != null) {
                onRouteSearchListener.onDriveRouteSearched((DriveRouteResult) message.getData().getParcelable("result"), data3.getInt("errorCode"));
                return;
            }
            return;
        }
        if (i2 == 102) {
            Bundle data4 = message.getData();
            if (data4 != null) {
                onRouteSearchListener.onWalkRouteSearched((WalkRouteResult) message.getData().getParcelable("result"), data4.getInt("errorCode"));
                return;
            }
            return;
        }
        if (i2 == 103) {
            Bundle data5 = message.getData();
            if (data5 != null) {
                onRouteSearchListener.onRideRouteSearched((RideRouteResult) message.getData().getParcelable("result"), data5.getInt("errorCode"));
                return;
            }
            return;
        }
        if (i2 == 104 && (data = message.getData()) != null) {
            onRouteSearchListener.onRideRouteSearched((RideRouteResult) message.getData().getParcelable("result"), data.getInt("errorCode"));
        }
    }

    public final void com_amap_api_col_s_t_fork_by_async_handleMessage(Message message) {
        try {
            int i2 = message.arg1;
            if (i2 != 101) {
                switch (i2) {
                    case 1:
                        k(message);
                        break;
                    case 2:
                        h(message);
                        break;
                    case 3:
                        j(message);
                        break;
                    case 4:
                        i(message);
                        break;
                    case 5:
                        g(message);
                        break;
                    case 6:
                        f(message);
                        break;
                    case 7:
                        e(message);
                        break;
                    case 8:
                        d(message);
                        break;
                    case 9:
                        c(message);
                        break;
                    case 10:
                        b(message);
                        break;
                    case 11:
                        a(message);
                        break;
                    case 12:
                        o(message);
                        break;
                    case 13:
                        p(message);
                        break;
                    case 14:
                        q(message);
                        break;
                    default:
                        switch (i2) {
                            case 16:
                                r(message);
                                break;
                            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                m(message);
                                break;
                            case 18:
                                n(message);
                                break;
                        }
                }
                return;
            }
            l(message);
        } catch (Throwable th) {
            com.amap.api.col.s.i.a(th, "MessageHandler", "handleMessage");
        }
    }
}
