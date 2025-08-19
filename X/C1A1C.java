package X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.CameraUpdateFactory;
import com.amap.api.maps2d.LocationSource;
import com.amap.api.maps2d.MapView;
import com.amap.api.maps2d.UiSettings;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.Circle;
import com.amap.api.maps2d.model.CircleOptions;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import com.amap.api.maps2d.model.Marker;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.maps2d.model.Polygon;
import com.amap.api.maps2d.model.PolygonOptions;
import com.amap.api.maps2d.model.Polyline;
import com.amap.api.maps2d.model.PolylineOptions;
import com.amap.api.maps2d.model.VisibleRegion;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.geocoder.GeocodeQuery;
import com.amap.api.services.geocoder.GeocodeResult;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.amap.api.services.geocoder.RegeocodeQuery;
import com.amap.api.services.geocoder.RegeocodeResult;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.DrivePath;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.DriveStep;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RouteSearch;
import com.amap.api.services.route.WalkRouteResult;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.service.plug.map.listener.BdpMapCallback;
import com.bytedance.bdp.service.plug.map.model.BdpCircleOptions;
import com.bytedance.bdp.service.plug.map.model.BdpCustomInfoWindowOptions;
import com.bytedance.bdp.service.plug.map.model.BdpGroundOverlayOptions;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.bdp.service.plug.map.model.BdpLocatePointStyle;
import com.bytedance.bdp.service.plug.map.model.BdpMap;
import com.bytedance.bdp.service.plug.map.model.BdpMarkerAction;
import com.bytedance.bdp.service.plug.map.model.BdpMarkerOptions;
import com.bytedance.bdp.service.plug.map.model.BdpPolygonOptions;
import com.bytedance.bdp.service.plug.map.model.BdpPolylineOptions;
import com.bytedance.bdp.service.plug.map.model.BdpVisibleRegion;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import t.TimonTransmit;

/* renamed from: X.1A1C, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A1C implements BdpMap, LocationSource, AMapLocationListener, GeocodeSearch.OnGeocodeSearchListener, RouteSearch.OnRouteSearchListener {
    public Context a;
    public MapView b;
    public AMap c;
    public MyLocationStyle d;
    public LocationSource.OnLocationChangedListener j;

    /* renamed from: m, reason: collision with root package name */
    public GeocodeSearch f4548m;
    public RouteSearch n;
    public DriveRouteResult o;
    public C1A1D p;
    public long q;
    public BdpMap.OnLocateChangeListener s;

    /* renamed from: t, reason: collision with root package name */
    public BdpMap.SearchRouteCompleteListener f4549t;
    public BdpMap.OnMapClickListener u;
    public BdpMap.OnMarkerClickListener v;
    public BdpMap.OnInfoWindowClickListener w;
    public BdpMap.OnCameraChangeListener x;
    public BdpMap.RegeocodeSearchedListener y;
    public BdpMap.GeocoderSearchedListener z;
    public final List<Circle> e = new ArrayList();
    public final ConcurrentHashMap<Marker, BdpMarkerOptions> f = new ConcurrentHashMap<>();
    public C1803660wvZ g = null;
    public final List<Polyline> h = new ArrayList();
    public final List<Polygon> i = new ArrayList();
    public AMapLocationClient k = null;
    public AMapLocationClientOption l = null;
    public final C1A1K r = new C1A1K(this);

    public static void LIZ(AMapLocationClient aMapLocationClient) {
        if (HeliosOptimize.shouldSkip(200100, aMapLocationClient)) {
            aMapLocationClient.startLocation();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(200100, aMapLocationClient, objArr)) {
            aMapLocationClient.startLocation();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1013981707);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(200100, "com/amap/api/location/AMapLocationClient", "startLocation", aMapLocationClient, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        aMapLocationClient.startLocation();
    }

    public static void LIZIZ(C1A1C c1a1c) {
        if (HeliosOptimize.shouldSkip(200106, c1a1c)) {
            c1a1c.startLocation();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(200106, c1a1c, objArr)) {
            c1a1c.startLocation();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-510617707);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(200106, "com/bytedance/bdp/service/plug/maplocate/amap/map2d/TmaMapInstance", "startLocation", c1a1c, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        c1a1c.startLocation();
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final boolean addGroundOverlay(BdpGroundOverlayOptions bdpGroundOverlayOptions) {
        return false;
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void enable3D(boolean z) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void enableBuilding(boolean z) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void enableOverLook(boolean z) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void enablePoi(boolean z) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void enableRotate(boolean z) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void enableSatellite(boolean z) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void enableScroll(boolean z) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void enableTraffic(boolean z) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void enableZoom(boolean z) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final boolean moveMarker(BdpMarkerAction bdpMarkerAction, BdpMapCallback bdpMapCallback) {
        return false;
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void removeGroundOverlay(String str) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void setAnchorPointTapListener(BdpMap.OnAnchorPointTapListener onAnchorPointTapListener) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final boolean setCenterOffset(double d, double d2) {
        return false;
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void setHasGrantLocatingPermission(boolean z) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void setMapLoadedListener(BdpMap.OnMapLoadedListener onMapLoadedListener) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void setMaxScale(float f) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void setMinScale(float f) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void setOnLabelClickListener(BdpMap.OnLabelClickListener onLabelClickListener) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void setOnPOIClickListener(BdpMap.OnPOIClickListener onPOIClickListener) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void setRotate(float f) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void setSkew(float f) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void showScale(boolean z) {
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final boolean translateMarker(BdpMarkerAction bdpMarkerAction, BdpMapCallback bdpMapCallback) {
        return false;
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final boolean updateGroundOverlay(BdpGroundOverlayOptions bdpGroundOverlayOptions) {
        return false;
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final BdpMap.MapType getMapType() {
        return BdpMap.MapType.AMAP_2D;
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final boolean isMyLocationShowing() {
        return this.d.isMyLocationShowing();
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final boolean isRouteOverlayShowing() {
        if (this.p != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void onPause() {
        this.b.onPause();
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void onResume() {
        this.b.onResume();
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void stopLocation() {
        AMapLocationClient aMapLocationClient = this.k;
        if (aMapLocationClient != null) {
            aMapLocationClient.stopLocation();
        }
    }

    @Override // com.amap.api.maps2d.LocationSource
    public final void deactivate() {
        this.j = null;
        AMapLocationClient aMapLocationClient = this.k;
        if (aMapLocationClient != null) {
            aMapLocationClient.stopLocation();
            this.k.onDestroy();
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void removeRouteOverlay() {
        this.p.LIZIZ();
        this.o = null;
    }

    public static MyLocationStyle LIZJ() {
        MyLocationStyle myLocationStyle = new MyLocationStyle();
        myLocationStyle.interval(1000L);
        myLocationStyle.myLocationIcon(BitmapDescriptorFactory.fromResource(R.drawable.__res_0x7f080718));
        myLocationStyle.myLocationType(6);
        myLocationStyle.strokeColor(Color.argb(0, 0, 0, 0));
        myLocationStyle.strokeWidth(1.0f);
        myLocationStyle.radiusFillColor(Color.argb(10, 42, 144, 215));
        myLocationStyle.showMyLocation(true);
        return myLocationStyle;
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void cleanCircles() {
        if (((ArrayList) this.e).size() > 0) {
            Iterator it = ((ArrayList) this.e).iterator();
            while (it.hasNext()) {
                ((Circle) it.next()).remove();
            }
            ((ArrayList) this.e).clear();
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void cleanMarkers() {
        if (this.f.size() > 0) {
            Iterator<Marker> it = this.f.keySet().iterator();
            while (it.hasNext()) {
                it.next().remove();
            }
            this.f.clear();
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void cleanPolyLines() {
        if (((ArrayList) this.h).size() > 0) {
            Iterator it = ((ArrayList) this.h).iterator();
            while (it.hasNext()) {
                ((Polyline) it.next()).remove();
            }
            ((ArrayList) this.h).clear();
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void cleanPolygons() {
        if (!((ArrayList) this.i).isEmpty()) {
            Iterator it = ((ArrayList) this.i).iterator();
            while (it.hasNext()) {
                ((Polygon) it.next()).remove();
            }
            ((ArrayList) this.i).clear();
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final BdpLatLng getCenterLocation() {
        try {
            LatLng latLng = this.c.getCameraPosition().target;
            return new BdpLatLng(latLng.latitude, latLng.longitude);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "gceloc1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCenterLocation ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
            return null;
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final float getRotate() {
        try {
            return this.c.getCameraPosition().bearing;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "grot1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getRotate ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
            return 0.0f;
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final float getScale() {
        try {
            return this.c.getCameraPosition().zoom;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "gsca1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getScale ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
            return 0.0f;
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final float getSkew() {
        try {
            return this.c.getCameraPosition().tilt;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "gske1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSkew ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
            return 0.0f;
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final boolean isLocatePointShowing() {
        try {
            return this.c.isMyLocationEnabled();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "isloc3poi1sho5", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isLocatePointShowing ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
            return false;
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final List<BdpMarkerOptions> getMapScreenMarkers() {
        try {
            List<Marker> mapScreenMarkers = this.c.getMapScreenMarkers();
            ArrayList arrayList = new ArrayList(mapScreenMarkers.size());
            Iterator<Marker> it = mapScreenMarkers.iterator();
            while (it.hasNext()) {
                BdpMarkerOptions bdpMarkerOptions = this.f.get(it.next());
                if (bdpMarkerOptions != null) {
                    arrayList.add(bdpMarkerOptions);
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "gmascrmar13", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMapScreenMarkers ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
            return new ArrayList();
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final BdpVisibleRegion getRegion() {
        try {
            VisibleRegion visibleRegion = this.c.getProjection().getVisibleRegion();
            BdpVisibleRegion.Builder builder = BdpVisibleRegion.Builder.builder();
            LatLng latLng = visibleRegion.farLeft;
            builder.leftTop(new BdpLatLng(latLng.latitude, latLng.longitude));
            LatLng latLng2 = visibleRegion.farRight;
            builder.rightTop(new BdpLatLng(latLng2.latitude, latLng2.longitude));
            LatLng latLng3 = visibleRegion.nearRight;
            builder.rightBottom(new BdpLatLng(latLng3.latitude, latLng3.longitude));
            LatLng latLng4 = visibleRegion.nearLeft;
            builder.leftBottom(new BdpLatLng(latLng4.latitude, latLng4.longitude));
            return builder.build();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "greg1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getRegion ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
            return new BdpVisibleRegion.Builder().build();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            r11 = this;
            com.amap.api.location.AMapLocationClient r0 = r11.k
            r2 = 0
            if (r0 == 0) goto Lf
            r0.stopLocation()
            com.amap.api.location.AMapLocationClient r0 = r11.k
            r0.onDestroy()
            r11.k = r2
        Lf:
            com.amap.api.maps2d.MapView r7 = r11.b
            if (r7 == 0) goto L4c
            r3 = 200105(0x30da9, float:2.80407E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto L4f
            r1 = 0
            java.lang.Object[] r8 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L4f
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r10.<init>(r1, r0)
            r0 = -148490023(0xfffffffff72638d9, float:-3.371384E33)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 200105(0x30da9, float:2.80407E-40)
            java.lang.String r5 = "com/amap/api/maps2d/MapView"
            java.lang.String r6 = "onDestroy"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L4f
        L4c:
            r11.a = r2
            return
        L4f:
            r7.onDestroy()
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A1C.onDestroy():void");
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void startLocation() {
        try {
            if (this.k == null) {
                AMapLocationClient.updatePrivacyAgree(this.b.getContext(), true);
                AMapLocationClient.updatePrivacyShow(this.b.getContext(), true, true);
                AMapLocationClient aMapLocationClient = new AMapLocationClient(this.a.getApplicationContext());
                this.k = aMapLocationClient;
                aMapLocationClient.setLocationListener(this);
                AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
                this.l = aMapLocationClientOption;
                aMapLocationClientOption.setSensorEnable(true);
                this.l.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
                this.l.setNeedAddress(true);
                this.l.setOnceLocation(false);
                this.l.setWifiActiveScan(true);
                this.l.setMockEnable(false);
                this.l.setInterval(1000L);
                this.k.setLocationOption(this.l);
            }
            LIZ(this.k);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "stloc1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("TmaMapInstance", "startLocation error: ", e.getMessage());
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void setOnCameraChangeListener(BdpMap.OnCameraChangeListener onCameraChangeListener) {
        this.x = onCameraChangeListener;
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void setOnInfoWindowClickListener(BdpMap.OnInfoWindowClickListener onInfoWindowClickListener) {
        this.w = onInfoWindowClickListener;
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void setOnLocationChangedListener(BdpMap.OnLocateChangeListener onLocateChangeListener) {
        this.s = onLocateChangeListener;
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void setOnMapClickListener(BdpMap.OnMapClickListener onMapClickListener) {
        this.u = onMapClickListener;
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void setOnMarkerClickListener(BdpMap.OnMarkerClickListener onMarkerClickListener) {
        this.v = onMarkerClickListener;
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void onSaveInstanceState(Bundle bundle) {
        this.b.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void showLocateBluePoint(Location location) {
        this.j.onLocationChanged(location);
    }

    @Override // com.amap.api.maps2d.LocationSource
    public final void activate(LocationSource.OnLocationChangedListener onLocationChangedListener) {
        this.j = onLocationChangedListener;
        try {
            LIZIZ(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "act13", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void setScale(float f) {
        try {
            this.c.moveCamera(CameraUpdateFactory.zoomTo(f));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "sesca1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setScale ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void showCompass(boolean z) {
        try {
            this.c.getUiSettings().setCompassEnabled(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "scom35", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showCompass ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void addCircle(BdpCircleOptions bdpCircleOptions) {
        try {
            List<Circle> list = this.e;
            AMap aMap = this.c;
            CircleOptions circleOptions = new CircleOptions();
            BdpLatLng bdpLatLng = bdpCircleOptions.center;
            circleOptions.center(new LatLng(bdpLatLng.latitude, bdpLatLng.longitude));
            circleOptions.radius(bdpCircleOptions.radius);
            circleOptions.fillColor(bdpCircleOptions.fillColor);
            circleOptions.strokeWidth((float) bdpCircleOptions.strokeWidth);
            circleOptions.strokeColor(bdpCircleOptions.strokeColor);
            ((ArrayList) list).add(aMap.addCircle(circleOptions));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "acir", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addCircle ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void addMarker(BdpMarkerOptions bdpMarkerOptions) {
        try {
            AMap aMap = this.c;
            MarkerOptions markerOptions = new MarkerOptions();
            BdpLatLng bdpLatLng = bdpMarkerOptions.position;
            markerOptions.position(new LatLng(bdpLatLng.latitude, bdpLatLng.longitude));
            markerOptions.icon(BitmapDescriptorFactory.fromBitmap(bdpMarkerOptions.icon));
            String str = bdpMarkerOptions.title;
            if (str == null) {
                str = "";
            }
            markerOptions.title(str);
            markerOptions.zIndex(bdpMarkerOptions.zIndex);
            markerOptions.anchor(bdpMarkerOptions.anchorX, bdpMarkerOptions.anchorY);
            Marker markerAddMarker = aMap.addMarker(markerOptions);
            this.g.LIZ(markerAddMarker, bdpMarkerOptions.infoWindowOptions);
            BdpCustomInfoWindowOptions bdpCustomInfoWindowOptions = bdpMarkerOptions.customInfoWindowOptions;
            if (bdpCustomInfoWindowOptions != null) {
                ((HashMap) this.g.c).put(markerAddMarker, bdpCustomInfoWindowOptions);
            }
            this.f.put(markerAddMarker, bdpMarkerOptions);
            markerAddMarker.hideInfoWindow();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "amar5", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addMarker ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final Point mapToScreen(BdpLatLng bdpLatLng) {
        try {
            return this.c.getProjection().toScreenLocation(new LatLng(bdpLatLng.latitude, bdpLatLng.longitude));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "matscr", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mapToScreen ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
            return null;
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void moveCameraToLatLng(BdpLatLng bdpLatLng) {
        try {
            LatLng latLng = new LatLng(bdpLatLng.latitude, bdpLatLng.longitude);
            CameraPosition cameraPosition = this.c.getCameraPosition();
            if (cameraPosition != null) {
                this.c.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, cameraPosition.zoom));
                TimonTransmit.android_view_View_postDelayed(this.b, new Runnable() { // from class: X.1A1M
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CameraPosition cameraPosition2;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C1A1C c1a1c = this.a;
                        if (jCurrentTimeMillis - c1a1c.q >= 300 && (cameraPosition2 = c1a1c.c.getCameraPosition()) != null) {
                            this.a.r.onCameraChange(cameraPosition2);
                            this.a.r.onCameraChangeFinish(cameraPosition2);
                        }
                    }
                }, 300L);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "movcamtlat1ln", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("moveCameraToLatLng ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void onActivityCreated(Bundle bundle) {
        MapView mapView = this.b;
        if (!HeliosOptimize.shouldSkip(200104, mapView)) {
            Object[] objArr = {bundle};
            if (!HeliosOptimize.shouldSkip(200104, mapView, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/os/Bundle;)V");
                extraInfo.setHashTokenValue(-870411134);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(200104, "com/amap/api/maps2d/MapView", "onCreate", mapView, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        mapView.onCreate(bundle);
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final BdpLatLng screenToMap(Point point) {
        try {
            LatLng latLngFromScreenLocation = this.c.getProjection().fromScreenLocation(point);
            return new BdpLatLng(latLngFromScreenLocation.latitude, latLngFromScreenLocation.longitude);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "scrtma", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("screenToMap ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
            return null;
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void setMyLocatePointStyle(BdpLocatePointStyle bdpLocatePointStyle) {
        MyLocationStyle myLocationStyleLIZJ = LIZJ();
        myLocationStyleLIZJ.showMyLocation(bdpLocatePointStyle.showMyLocation);
        myLocationStyleLIZJ.myLocationIcon(BitmapDescriptorFactory.fromBitmap(bdpLocatePointStyle.locationIcon));
        myLocationStyleLIZJ.radiusFillColor(bdpLocatePointStyle.radiusFillColor);
        myLocationStyleLIZJ.strokeColor(bdpLocatePointStyle.strokeColor);
        myLocationStyleLIZJ.strokeWidth(bdpLocatePointStyle.strokeWidth);
        try {
            AMap aMap = this.c;
            this.d = myLocationStyleLIZJ;
            aMap.setMyLocationStyle(myLocationStyleLIZJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "semyloc3poi1sty", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setMyLocatePointStyle ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void addPolygon(BdpPolygonOptions bdpPolygonOptions) {
        if (bdpPolygonOptions.points.size() <= 2) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (BdpLatLng bdpLatLng : bdpPolygonOptions.points) {
            arrayList.add(new LatLng(bdpLatLng.latitude, bdpLatLng.longitude));
        }
        PolygonOptions polygonOptions = new PolygonOptions();
        polygonOptions.addAll(arrayList);
        polygonOptions.strokeWidth(bdpPolygonOptions.strokeWidth);
        polygonOptions.strokeColor(bdpPolygonOptions.strokeColor);
        polygonOptions.fillColor(bdpPolygonOptions.fillColor);
        polygonOptions.zIndex(bdpPolygonOptions.zIndex);
        try {
            ((ArrayList) this.i).add(this.c.addPolygon(polygonOptions));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "apol6", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addPolygon ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void addPolyline(BdpPolylineOptions bdpPolylineOptions) {
        if (bdpPolylineOptions == null) {
            return;
        }
        try {
            List<BdpLatLng> list = bdpPolylineOptions.points;
            ArrayList arrayList = new ArrayList();
            for (BdpLatLng bdpLatLng : list) {
                arrayList.add(new LatLng(bdpLatLng.latitude, bdpLatLng.longitude));
            }
            if (bdpPolylineOptions.borderWidth != 0.0d) {
                List<Polyline> list2 = this.h;
                AMap aMap = this.c;
                PolylineOptions polylineOptions = new PolylineOptions();
                polylineOptions.addAll(arrayList);
                polylineOptions.color(bdpPolylineOptions.borderColor);
                polylineOptions.width((float) (bdpPolylineOptions.width + bdpPolylineOptions.borderWidth));
                polylineOptions.setDottedLine(bdpPolylineOptions.dottedLine);
                ((ArrayList) list2).add(aMap.addPolyline(polylineOptions));
            }
            List<Polyline> list3 = this.h;
            AMap aMap2 = this.c;
            PolylineOptions polylineOptions2 = new PolylineOptions();
            polylineOptions2.addAll(arrayList);
            polylineOptions2.color(bdpPolylineOptions.color);
            polylineOptions2.width((float) bdpPolylineOptions.width);
            polylineOptions2.setDottedLine(bdpPolylineOptions.dottedLine);
            ((ArrayList) list3).add(aMap2.addPolyline(polylineOptions2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "apol4", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addPolyline ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final View createMapView(Context context) {
        MapView mapView = new MapView(context);
        this.b = mapView;
        this.a = context;
        try {
            if (this.c == null) {
                this.c = mapView.getMap();
                this.g = new C1803660wvZ(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication());
                this.c.setInfoWindowAdapter(this.g);
                this.c.setOnMarkerClickListener(new AMap.OnMarkerClickListener() { // from class: X.0wvf
                    @Override // com.amap.api.maps2d.AMap.OnMarkerClickListener
                    public final boolean onMarkerClick(Marker marker) {
                        C1A1C c1a1c = this.a;
                        BdpMap.OnMarkerClickListener onMarkerClickListener = c1a1c.v;
                        if (onMarkerClickListener != null) {
                            onMarkerClickListener.onMarkerClick(c1a1c.f.get(marker));
                        }
                        this.a.g.onMarkerClick(marker);
                        return true;
                    }
                });
                this.c.setOnMapClickListener(new AMap.OnMapClickListener() { // from class: X.0wvg
                    @Override // com.amap.api.maps2d.AMap.OnMapClickListener
                    public final void onMapClick(LatLng latLng) {
                        this.a.g.onMapClick(latLng);
                        BdpMap.OnMapClickListener onMapClickListener = this.a.u;
                        if (onMapClickListener != null) {
                            onMapClickListener.onMapClick(new BdpLatLng(latLng.latitude, latLng.longitude));
                        }
                    }
                });
                this.c.setOnInfoWindowClickListener(new AMap.OnInfoWindowClickListener() { // from class: X.0wvq
                    @Override // com.amap.api.maps2d.AMap.OnInfoWindowClickListener
                    public final void onInfoWindowClick(Marker marker) {
                        C1A1C c1a1c = this.LIZ;
                        BdpMap.OnInfoWindowClickListener onInfoWindowClickListener = c1a1c.w;
                        if (onInfoWindowClickListener != null) {
                            onInfoWindowClickListener.onInfoWindowClick(c1a1c.f.get(marker));
                        }
                    }
                });
                this.c.setOnCameraChangeListener(this.r);
                this.c.setLocationSource(this);
                this.c.setMyLocationEnabled(true);
                AMap aMap = this.c;
                MyLocationStyle myLocationStyleLIZJ = LIZJ();
                this.d = myLocationStyleLIZJ;
                aMap.setMyLocationStyle(myLocationStyleLIZJ);
                UiSettings uiSettings = this.c.getUiSettings();
                uiSettings.setMyLocationButtonEnabled(false);
                uiSettings.setZoomControlsEnabled(false);
                uiSettings.setScaleControlsEnabled(true);
            }
            RouteSearch routeSearch = new RouteSearch(this.a);
            this.n = routeSearch;
            routeSearch.setRouteSearchListener(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "inma", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initMap ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
        }
        try {
            RouteSearch routeSearch2 = new RouteSearch(this.a);
            this.n = routeSearch2;
            routeSearch2.setRouteSearchListener(this);
            return this.b;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.se.plu1.map1.am.map2.tm", "inma", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e2);
        }
    }

    @Override // com.amap.api.location.AMapLocationListener
    public final void onLocationChanged(AMapLocation aMapLocation) {
        Object[] objArr = {aMapLocation};
        if (!(HeliosOptimize.shouldSkip(101329, this, objArr) | HeliosOptimize.shouldSkip(101329, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/amap/api/location/AMapLocation;)V");
            extraInfo.setHashTokenValue(627625150);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(101329, "com/bytedance/bdp/service/plug/maplocate/amap/map2d/TmaMapInstance", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("TmaMapInstance", "onLocationChanged ");
        }
        if (this.j != null && aMapLocation != null && aMapLocation.getErrorCode() == 0) {
            BdpLogger.i("TmaMapInstance", "onLocationChanged ", aMapLocation.getAddress(), " ", aMapLocation.getAoiName());
            BdpLogger.i("TmaMapInstance", "onLocationChanged", "bearing", Float.valueOf(aMapLocation.getBearing()));
            BdpMap.OnLocateChangeListener onLocateChangeListener = this.s;
            if (onLocateChangeListener != null) {
                onLocateChangeListener.onLocationChanged(aMapLocation, aMapLocation.getAddress());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0095, code lost:
    
        r1 = r2.getKey();
        r1.remove();
        r10.f.remove(r1);
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("marker diff removed:");
        r1.append(r7.hashCode());
        com.bytedance.bdp.appbase.base.log.BdpLogger.i("MarkerTest", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateMarkersDiff(java.util.List<com.bytedance.bdp.service.plug.map.model.BdpMarkerOptions> r11) {
        /*
            r10 = this;
            r6 = 1
            java.lang.Object[] r3 = new java.lang.Object[r6]
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "original("
            r2.append(r0)
            java.util.concurrent.ConcurrentHashMap<com.amap.api.maps2d.model.Marker, com.bytedance.bdp.service.plug.map.model.BdpMarkerOptions> r0 = r10.f
            int r0 = r0.size()
            r2.append(r0)
            java.lang.String r1 = "):"
            r2.append(r1)
            java.util.concurrent.ConcurrentHashMap<com.amap.api.maps2d.model.Marker, com.bytedance.bdp.service.plug.map.model.BdpMarkerOptions> r0 = r10.f
            r2.append(r0)
            java.lang.String r0 = "\nnew("
            r2.append(r0)
            int r0 = r11.size()
            r2.append(r0)
            r2.append(r1)
            r2.append(r11)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r9 = 0
            r3[r9] = r0
            java.lang.String r5 = "MarkerTest"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r5, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r11)
            java.util.concurrent.ConcurrentHashMap<com.amap.api.maps2d.model.Marker, com.bytedance.bdp.service.plug.map.model.BdpMarkerOptions> r0 = r10.f
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r8 = r0.iterator()
        L4c:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Lbf
            java.lang.Object r2 = r8.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r7 = r2.getValue()
            com.bytedance.bdp.service.plug.map.model.BdpMarkerOptions r7 = (com.bytedance.bdp.service.plug.map.model.BdpMarkerOptions) r7
            java.util.Iterator r1 = r11.iterator()
        L62:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L95
            java.lang.Object r4 = r1.next()
            com.bytedance.bdp.service.plug.map.model.BdpMarkerOptions r4 = (com.bytedance.bdp.service.plug.map.model.BdpMarkerOptions) r4
            boolean r0 = r7.rawEquals(r4)
            if (r0 == 0) goto L62
            if (r4 == 0) goto L95
            java.lang.Object[] r2 = new java.lang.Object[r6]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "marker still exist:"
            r1.append(r0)
            int r0 = r7.hashCode()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r9] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r5, r2)
            r3.remove(r4)
            goto L4c
        L95:
            java.lang.Object r1 = r2.getKey()
            com.amap.api.maps2d.model.Marker r1 = (com.amap.api.maps2d.model.Marker) r1
            r1.remove()
            java.util.concurrent.ConcurrentHashMap<com.amap.api.maps2d.model.Marker, com.bytedance.bdp.service.plug.map.model.BdpMarkerOptions> r0 = r10.f
            r0.remove(r1)
            java.lang.Object[] r2 = new java.lang.Object[r6]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "marker diff removed:"
            r1.append(r0)
            int r0 = r7.hashCode()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r9] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r5, r2)
            goto L4c
        Lbf:
            java.util.Iterator r4 = r3.iterator()
        Lc3:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lee
            java.lang.Object r3 = r4.next()
            com.bytedance.bdp.service.plug.map.model.BdpMarkerOptions r3 = (com.bytedance.bdp.service.plug.map.model.BdpMarkerOptions) r3
            java.lang.Object[] r2 = new java.lang.Object[r6]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "marker diff add:"
            r1.append(r0)
            int r0 = r3.hashCode()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r9] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r5, r2)
            r10.addMarker(r3)
            goto Lc3
        Lee:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A1C.updateMarkersDiff(java.util.List):void");
    }

    @Override // com.amap.api.services.route.RouteSearch.OnRouteSearchListener
    public final void onBusRouteSearched(BusRouteResult busRouteResult, int i) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("TmaMapInstance", "onBusRouteSearched ", Integer.valueOf(i));
        }
    }

    @Override // com.amap.api.services.route.RouteSearch.OnRouteSearchListener
    public final void onRideRouteSearched(RideRouteResult rideRouteResult, int i) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("TmaMapInstance", "onRideRouteSearched ", Integer.valueOf(i));
        }
    }

    @Override // com.amap.api.services.route.RouteSearch.OnRouteSearchListener
    public final void onWalkRouteSearched(WalkRouteResult walkRouteResult, int i) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("TmaMapInstance", "onWalkRouteSearched ", Integer.valueOf(i));
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void queryAddressNameByLatLng(BdpLatLng bdpLatLng, BdpMap.RegeocodeSearchedListener regeocodeSearchedListener) {
        this.y = regeocodeSearchedListener;
        try {
            GeocodeSearch geocodeSearch = new GeocodeSearch(this.a);
            this.f4548m = geocodeSearch;
            geocodeSearch.setOnGeocodeSearchListener(this);
            this.f4548m.getFromLocationAsyn(new RegeocodeQuery(new LatLonPoint(bdpLatLng.latitude, bdpLatLng.longitude), 200.0f, "autonavi"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "qaddnablat1ln", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void queryLatLngByAddressName(String str, BdpMap.GeocoderSearchedListener geocoderSearchedListener) {
        this.z = geocoderSearchedListener;
        try {
            GeocodeSearch geocodeSearch = new GeocodeSearch(this.a);
            this.f4548m = geocodeSearch;
            geocodeSearch.setOnGeocodeSearchListener(this);
            this.f4548m.getFromLocationNameAsyn(new GeocodeQuery(str, ""));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "qlat1lnbaddna", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    @Override // com.amap.api.services.geocoder.GeocodeSearch.OnGeocodeSearchListener
    public final void onGeocodeSearched(GeocodeResult geocodeResult, int i) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("TmaMapInstance", "onGeocodeSearched ", Integer.valueOf(i));
        }
        if (geocodeResult != null && geocodeResult.getGeocodeAddressList() != null && geocodeResult.getGeocodeAddressList().size() > 0) {
            double latitude = geocodeResult.getGeocodeAddressList().get(0).getLatLonPoint().getLatitude();
            double longitude = geocodeResult.getGeocodeAddressList().get(0).getLatLonPoint().getLongitude();
            BdpMap.GeocoderSearchedListener geocoderSearchedListener = this.z;
            if (geocoderSearchedListener != null) {
                geocoderSearchedListener.onGeocoderSearchedListener(true, new BdpLatLng(latitude, longitude));
                return;
            }
            return;
        }
        this.z.onGeocoderSearchedListener(false, new BdpLatLng(0.0d, 0.0d));
    }

    @Override // com.amap.api.services.geocoder.GeocodeSearch.OnGeocodeSearchListener
    public final void onRegeocodeSearched(RegeocodeResult regeocodeResult, int i) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("TmaMapInstance", "onRegeocodeSearched ", Integer.valueOf(i));
        }
        if (regeocodeResult != null && regeocodeResult.getRegeocodeAddress() != null) {
            BdpMap.RegeocodeSearchedListener regeocodeSearchedListener = this.y;
            if (regeocodeSearchedListener != null) {
                regeocodeSearchedListener.onRegeocodeSearchedListener(true, regeocodeResult.getRegeocodeAddress().getFormatAddress(), regeocodeResult.getRegeocodeAddress().getStreetNumber().getStreet());
                return;
            }
            return;
        }
        this.y.onRegeocodeSearchedListener(false, "", "");
    }

    @Override // com.amap.api.services.route.RouteSearch.OnRouteSearchListener
    public final void onDriveRouteSearched(DriveRouteResult driveRouteResult, int i) {
        Polyline polylineAddPolyline;
        Polyline polylineAddPolyline2;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("TmaMapInstance", "onDriveRouteSearched ", Integer.valueOf(i));
        }
        if (driveRouteResult != null && driveRouteResult.getPaths() != null && driveRouteResult.getPaths().size() > 0) {
            this.o = driveRouteResult;
            DrivePath drivePath = driveRouteResult.getPaths().get(0);
            if (drivePath == null) {
                return;
            }
            C1A1D c1a1d = new C1A1D(this.c, drivePath, this.o.getStartPos(), this.o.getTargetPos());
            this.p = c1a1d;
            try {
                c1a1d.LJII = false;
                List<Marker> list = c1a1d.LIZ;
                if (list != null && ((ArrayList) list).size() > 0) {
                    for (int i2 = 0; i2 < ((ArrayList) c1a1d.LIZ).size(); i2++) {
                        ((Marker) ((ArrayList) c1a1d.LIZ).get(i2)).setVisible(false);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.se.plu1.map1.am.map2.ov.rou6", "setNodeIconVisibility", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.printStacktrace(th);
            }
            C1A1D c1a1d2 = this.p;
            c1a1d2.LJIILL = false;
            c1a1d2.LIZIZ();
            C1A1D c1a1d3 = this.p;
            c1a1d3.LJIILIIL = null;
            PolylineOptions polylineOptions = new PolylineOptions();
            c1a1d3.LJIILIIL = polylineOptions;
            polylineOptions.color(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2a90d7"));
            polylineOptions.width(c1a1d3.LJIILLIIL);
            try {
                if (c1a1d3.LJI != null && c1a1d3.LJIILLIIL != 0.0f && c1a1d3.LJIIIIZZ != null) {
                    c1a1d3.LJIIZILJ = new ArrayList();
                    c1a1d3.LJIIL = new ArrayList();
                    List<DriveStep> steps = c1a1d3.LJIIIIZZ.getSteps();
                    c1a1d3.LJIILIIL.add(c1a1d3.LJ);
                    for (DriveStep driveStep : steps) {
                        List<LatLonPoint> polyline = driveStep.getPolyline();
                        ((ArrayList) c1a1d3.LJIIL).addAll(driveStep.getTMCs());
                        LatLonPoint latLonPoint = polyline.get(0);
                        c1a1d3.LIZJ(driveStep, new LatLng(latLonPoint.getLatitude(), latLonPoint.getLongitude()));
                        for (LatLonPoint latLonPoint2 : polyline) {
                            c1a1d3.LJIILIIL.add(new LatLng(latLonPoint2.getLatitude(), latLonPoint2.getLongitude()));
                            ((ArrayList) c1a1d3.LJIIZILJ).add(new LatLng(latLonPoint2.getLatitude(), latLonPoint2.getLongitude()));
                        }
                    }
                    c1a1d3.LJIILIIL.add(c1a1d3.LJFF);
                    Marker marker = c1a1d3.LIZJ;
                    if (marker != null) {
                        marker.remove();
                        c1a1d3.LIZJ = null;
                    }
                    Marker marker2 = c1a1d3.LIZLLL;
                    if (marker2 != null) {
                        marker2.remove();
                        c1a1d3.LIZLLL = null;
                    }
                    c1a1d3.LIZ();
                    c1a1d3.LIZLLL();
                    if (c1a1d3.LJIILL && ((ArrayList) c1a1d3.LJIIL).size() > 0) {
                        c1a1d3.LJ(c1a1d3.LJIIL);
                        PolylineOptions polylineOptions2 = c1a1d3.LJIILJJIL;
                        if (polylineOptions2 != null && (polylineAddPolyline2 = c1a1d3.LJI.addPolyline(polylineOptions2)) != null) {
                            ((ArrayList) c1a1d3.LIZIZ).add(polylineAddPolyline2);
                        }
                    } else {
                        PolylineOptions polylineOptions3 = c1a1d3.LJIILIIL;
                        if (polylineOptions3 != null && (polylineAddPolyline = c1a1d3.LJI.addPolyline(polylineOptions3)) != null) {
                            ((ArrayList) c1a1d3.LIZIZ).add(polylineAddPolyline);
                        }
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.bd.se.plu1.map1.am.map2.ov.dri", "atma", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.printStacktrace(th2);
            }
            C1A1D c1a1d4 = this.p;
            if (c1a1d4.LJ != null && c1a1d4.LJI != null) {
                try {
                    c1a1d4.LJI.animateCamera(CameraUpdateFactory.newLatLngBounds(c1a1d4.LJFF(), 100));
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.bd.se.plu1.map1.am.map2.ov.rou6", "zoomToSpan", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(th3);
                }
            }
            BdpMap.SearchRouteCompleteListener searchRouteCompleteListener = this.f4549t;
            if (searchRouteCompleteListener != null) {
                searchRouteCompleteListener.onSearchRouteComplete();
                this.f4549t = null;
            }
        }
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void searchRouteAndShowOverlay(BdpLatLng bdpLatLng, BdpLatLng bdpLatLng2, BdpMap.SearchRouteCompleteListener searchRouteCompleteListener) {
        this.f4549t = searchRouteCompleteListener;
        this.n.calculateDriveRouteAsyn(new RouteSearch.DriveRouteQuery(new RouteSearch.FromAndTo(new LatLonPoint(bdpLatLng.latitude, bdpLatLng.longitude), new LatLonPoint(bdpLatLng2.latitude, bdpLatLng2.longitude)), 0, null, null, ""));
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap
    public final void includePoints(List<BdpLatLng> list, int i, int i2, int i3, int i4) {
        if (list == null) {
            return;
        }
        LatLngBounds.Builder builder = LatLngBounds.builder();
        for (int i5 = 0; i5 < list.size(); i5++) {
            BdpLatLng bdpLatLng = list.get(i5);
            builder.include(new LatLng(bdpLatLng.latitude, bdpLatLng.longitude));
        }
        try {
            this.c.moveCamera(CameraUpdateFactory.newLatLngBounds(builder.build(), i3));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.map2.tm", "inc3poi3", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("includePoints ");
            sb.append(e.getMessage());
            BdpLogger.e("TmaMapInstance", StringBuilderCache.release(sb));
        }
    }
}
