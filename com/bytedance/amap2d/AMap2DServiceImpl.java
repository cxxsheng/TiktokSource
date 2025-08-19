package com.bytedance.amap2d;

import X.C1A1F;
import X.C1A1L;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.AMapOptions;
import com.amap.api.maps2d.CameraUpdate;
import com.amap.api.maps2d.CameraUpdateFactory;
import com.amap.api.maps2d.MapView;
import com.amap.api.maps2d.MapsInitializer;
import com.amap.api.maps2d.model.BitmapDescriptor;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.Circle;
import com.amap.api.maps2d.model.CircleOptions;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import com.amap.api.maps2d.model.Marker;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.Polygon;
import com.amap.api.maps2d.model.PolygonOptions;
import com.amap.api.maps2d.model.Polyline;
import com.amap.api.maps2d.model.PolylineOptions;
import com.amap.api.maps2d.model.VisibleRegion;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.map.api.IMapService;
import com.bytedance.map.api.MapInitConfig;
import com.bytedance.map.api.animation.AnimationStyle;
import com.bytedance.map.api.listener.MapActionListener;
import com.bytedance.map.api.listener.MarkerActionListener;
import com.bytedance.map.api.model.BDCircleOptions;
import com.bytedance.map.api.model.BDLatLng;
import com.bytedance.map.api.model.BDMarkerOptions;
import com.bytedance.map.api.model.BDPolygonOptions;
import com.bytedance.map.api.model.BDPolylineOptions;
import com.bytedance.map.api.model.ICircle;
import com.bytedance.map.api.model.IInfoWindowProvider;
import com.bytedance.map.api.model.IMarker;
import com.bytedance.map.api.model.IPolygon;
import com.bytedance.map.api.model.IPolyline;
import com.bytedance.map.api.monitor.MapMonitor;
import com.bytedance.map.api.monitor.MapMonitorUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes41.dex */
public class AMap2DServiceImpl implements IMapService, AMap.OnMapLoadedListener, AMap.OnCameraChangeListener, AMap.OnMapClickListener, AMap.OnMapTouchListener, AMap.OnMarkerClickListener {
    public static final LatLng DEFAULT_MAP_CENTER = new LatLng(39.90403d, 116.407525d);
    public AMap mAMap;
    public IInfoWindowProvider mInfoWindowProvider;
    public long mMapCreateTime;
    public volatile MapView mMapView;
    public List<MapActionListener> mMapActionListenerList = new ArrayList();
    public List<MarkerActionListener> mMarkerActionListenerList = new ArrayList();
    public List<IMarker> mAliMarkers = new ArrayList();
    public List<IPolyline> mAliPolylines = new ArrayList();
    public List<ICircle> mAliCircles = new ArrayList();
    public List<IPolygon> mAliPolygons = new ArrayList();
    public boolean mIsMapLoad = false;
    public float mLastZoom = -1.0f;
    public float mLastEndZoom = -1.0f;
    public double mLastLat = -1.0d;
    public double mLastLng = -1.0d;
    public double mLastEndLat = -1.0d;
    public double mLastEndLng = -1.0d;

    /* renamed from: com_bytedance_amap2d_AMap2DServiceImpl_-1746761592_com_amap_api_maps2d_MapView_onDestroy, reason: not valid java name */
    public static void m258x48022d2d(MapView mapView) {
        if (HeliosOptimize.shouldSkip(200105, mapView)) {
            mapView.onDestroy();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(200105, mapView, objArr)) {
            mapView.onDestroy();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1746761592);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(200105, "com/amap/api/maps2d/MapView", "onDestroy", mapView, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        mapView.onDestroy();
    }

    public static void com_bytedance_amap2d_AMap2DServiceImpl_1803568348_com_amap_api_maps2d_MapView_onCreate(MapView mapView, Bundle bundle) {
        if (HeliosOptimize.shouldSkip(200104, mapView)) {
            mapView.onCreate(bundle);
            return;
        }
        Object[] objArr = {bundle};
        if (HeliosOptimize.shouldSkip(200104, mapView, objArr)) {
            mapView.onCreate(bundle);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/os/Bundle;)V");
        extraInfo.setHashTokenValue(1803568348);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(200104, "com/amap/api/maps2d/MapView", "onCreate", mapView, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        mapView.onCreate(bundle);
    }

    @Override // com.bytedance.map.api.IMapService
    public int getMapType() {
        return 0;
    }

    @Override // com.bytedance.map.api.IMapService
    public float getRotationDegree() {
        return -1.0f;
    }

    @Override // com.bytedance.map.api.IMapService
    public boolean isAvailable(Context context) {
        return true;
    }

    @Override // com.bytedance.map.api.IMapService
    public boolean isRotateGesturesEnabled() {
        return false;
    }

    @Override // com.bytedance.map.api.IMapService
    public boolean isSupportSetRotation() {
        return false;
    }

    @Override // com.bytedance.map.api.IMapService
    public boolean isTiltGesturesEnabled() {
        return false;
    }

    @Override // com.bytedance.map.api.IMapService
    public void onCreate(Bundle bundle) {
    }

    @Override // com.bytedance.map.api.IMapService
    public void onStart() {
    }

    @Override // com.bytedance.map.api.IMapService
    public void onStop() {
    }

    @Override // com.bytedance.map.api.IMapService
    public void setCustomMapStyle(boolean z, String str) {
    }

    @Override // com.bytedance.map.api.IMapService
    public void setHandleGesture(boolean z) {
    }

    @Override // com.bytedance.map.api.IMapService
    public final /* synthetic */ void setLimitRegion(BDLatLng bDLatLng, BDLatLng bDLatLng2) {
        IMapService.CC.$default$setLimitRegion(this, bDLatLng, bDLatLng2);
    }

    @Override // com.bytedance.map.api.IMapService
    public final /* synthetic */ void setMaxZoomLevel(float f) {
        IMapService.CC.$default$setMaxZoomLevel(this, f);
    }

    @Override // com.bytedance.map.api.IMapService
    public final /* synthetic */ void setMinZoomLevel(float f) {
        IMapService.CC.$default$setMinZoomLevel(this, f);
    }

    @Override // com.bytedance.map.api.IMapService
    public void setRotateGesturesEnabled(boolean z) {
    }

    @Override // com.bytedance.map.api.IMapService
    public void setRotationDegree(float f, boolean z, int i) {
    }

    @Override // com.bytedance.map.api.IMapService
    public void setTiltGesturesEnabled(boolean z) {
    }

    @Override // com.bytedance.map.api.IMapService
    public void startMarkerAnimation(IMarker iMarker, List<AnimationStyle> list) {
    }

    @Override // com.bytedance.map.api.IMapService
    public List<IMarker> getMarkers() {
        return this.mAliMarkers;
    }

    @Override // com.bytedance.map.api.IMapService
    public float getZoom() throws JSONException {
        AMap aMap = this.mAMap;
        if (aMap == null) {
            return 0.0f;
        }
        try {
            return aMap.getCameraPosition().zoom;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "gzo", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
            return 0.0f;
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public boolean isScrollGesturesEnabled() throws JSONException {
        AMap aMap = this.mAMap;
        if (aMap == null) {
            return false;
        }
        try {
            return aMap.getUiSettings().isScrollGesturesEnabled();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "isScrollGesturesEnabled", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
            return false;
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public boolean isZoomGesturesEnabled() throws JSONException {
        AMap aMap = this.mAMap;
        if (aMap == null) {
            return false;
        }
        try {
            return aMap.getUiSettings().isZoomGesturesEnabled();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "isZoomGesturesEnabled", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
            return false;
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void onLowMemory() throws JSONException {
        if (this.mMapView == null) {
            return;
        }
        try {
            this.mMapView.onLowMemory();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "onLowMemory", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void onPause() throws JSONException {
        if (this.mMapView == null) {
            return;
        }
        try {
            this.mMapView.onPause();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "opau", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void onResume() throws JSONException {
        if (this.mMapView == null) {
            return;
        }
        try {
            this.mMapView.onResume();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "ores3", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void removeAllCircles() {
        for (ICircle iCircle : this.mAliCircles) {
            if (iCircle != null) {
                iCircle.remove();
            }
        }
        this.mAliCircles.clear();
    }

    @Override // com.bytedance.map.api.IMapService
    public void removeAllMarkers() {
        Iterator<IMarker> it = this.mAliMarkers.iterator();
        while (it.hasNext()) {
            removeMarker(it.next());
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void removeAllPolylines() {
        for (IPolyline iPolyline : this.mAliPolylines) {
            if (iPolyline != null) {
                iPolyline.remove();
            }
        }
        this.mAliPolylines.clear();
    }

    @Override // com.bytedance.map.api.IMapService
    public BDLatLng getCenter() throws JSONException {
        AMap aMap = this.mAMap;
        if (aMap == null) {
            return new BDLatLng(0.0d, 0.0d);
        }
        try {
            return new BDLatLng(aMap.getCameraPosition().target.latitude, this.mAMap.getCameraPosition().target.longitude);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "gce", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
            return new BDLatLng(0.0d, 0.0d);
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public synchronized void onDestroy() {
        if (this.mMapView == null) {
            return;
        }
        try {
            m258x48022d2d(this.mMapView);
            this.mMapView = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "odes", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.amap.api.maps2d.AMap.OnMapLoadedListener
    public void onMapLoaded() throws JSONException {
        this.mIsMapLoad = true;
        Iterator<MapActionListener> it = this.mMapActionListenerList.iterator();
        while (it.hasNext()) {
            it.next().onMapLoad();
        }
        MapMonitor.loadMap(getMapType(), true, SystemClock.elapsedRealtime() - this.mMapCreateTime);
    }

    @Override // com.bytedance.map.api.IMapService
    public Map<String, Double> getVisibleRegion() throws JSONException {
        if (this.mAMap == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        try {
            VisibleRegion visibleRegion = this.mAMap.getProjection().getVisibleRegion();
            if (visibleRegion != null) {
                map.put("far_left_lat", Double.valueOf(visibleRegion.farLeft.latitude));
                map.put("far_left_lng", Double.valueOf(visibleRegion.farLeft.longitude));
                map.put("far_right_lat", Double.valueOf(visibleRegion.farRight.latitude));
                map.put("far_right_lng", Double.valueOf(visibleRegion.farRight.longitude));
                map.put("near_left_lat", Double.valueOf(visibleRegion.nearLeft.latitude));
                map.put("near_left_lng", Double.valueOf(visibleRegion.nearLeft.longitude));
                map.put("near_right_lat", Double.valueOf(visibleRegion.nearRight.latitude));
                map.put("near_right_lng", Double.valueOf(visibleRegion.nearRight.longitude));
            }
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "gvisreg1", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
            return new HashMap();
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void addMapActionListener(MapActionListener mapActionListener) {
        this.mMapActionListenerList.add(mapActionListener);
    }

    @Override // com.bytedance.map.api.IMapService
    public void addMarkerActionListener(MarkerActionListener markerActionListener) {
        this.mMarkerActionListenerList.add(markerActionListener);
    }

    @Override // com.bytedance.map.api.IMapService
    public void removeCircle(ICircle iCircle) {
        if (iCircle == null) {
            return;
        }
        this.mAliCircles.remove(iCircle);
        iCircle.remove();
    }

    @Override // com.bytedance.map.api.IMapService
    public void removeMarker(IMarker iMarker) {
        if (iMarker == null) {
            return;
        }
        this.mAliMarkers.remove(iMarker);
        iMarker.destroy();
    }

    @Override // com.bytedance.map.api.IMapService
    public void removePolygon(IPolygon iPolygon) {
        if (iPolygon == null) {
            return;
        }
        this.mAliPolygons.remove(iPolygon);
        iPolygon.remove();
    }

    @Override // com.bytedance.map.api.IMapService
    public void removePolyline(IPolyline iPolyline) {
        if (iPolyline == null) {
            return;
        }
        this.mAliPolylines.remove(iPolyline);
        iPolyline.remove();
    }

    @Override // com.bytedance.map.api.IMapService
    public void onSaveInstanceState(Bundle bundle) throws JSONException {
        if (this.mMapView == null) {
            return;
        }
        try {
            this.mMapView.onSaveInstanceState(bundle);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "osains1sta1", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.amap.api.maps2d.AMap.OnMapTouchListener
    public void onTouch(MotionEvent motionEvent) {
        Iterator<MapActionListener> it = this.mMapActionListenerList.iterator();
        while (it.hasNext()) {
            it.next().onMapTouch(motionEvent);
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void setAllGesturesEnabled(boolean z) throws JSONException {
        AMap aMap = this.mAMap;
        if (aMap == null) {
            return;
        }
        try {
            aMap.getUiSettings().setAllGesturesEnabled(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "sealges1ena2", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void setCompassEnabled(boolean z) throws JSONException {
        AMap aMap = this.mAMap;
        if (aMap == null) {
            return;
        }
        try {
            aMap.getUiSettings().setCompassEnabled(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "secom35ena2", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void setMyLocationButtonEnabled(boolean z) throws JSONException {
        AMap aMap = this.mAMap;
        if (aMap == null) {
            return;
        }
        try {
            aMap.getUiSettings().setMyLocationButtonEnabled(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "semyloc1butena2", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void setScaleControlsEnabled(boolean z) throws JSONException {
        AMap aMap = this.mAMap;
        if (aMap == null) {
            return;
        }
        try {
            aMap.getUiSettings().setScaleControlsEnabled(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "setScaleControlsEnabled", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void setScrollGesturesEnabled(boolean z) throws JSONException {
        AMap aMap = this.mAMap;
        if (aMap == null) {
            return;
        }
        try {
            aMap.getUiSettings().setScrollGesturesEnabled(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "sescr1ges1ena2", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void setTrafficEnabled(boolean z) throws JSONException {
        AMap aMap = this.mAMap;
        if (aMap == null) {
            return;
        }
        try {
            aMap.setTrafficEnabled(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "setTrafficEnabled", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void setZoomControlsEnabled(boolean z) throws JSONException {
        AMap aMap = this.mAMap;
        if (aMap == null) {
            return;
        }
        try {
            aMap.getUiSettings().setZoomControlsEnabled(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "sezocon48ena2", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void setZoomGesturesEnabled(boolean z) throws JSONException {
        AMap aMap = this.mAMap;
        if (aMap == null) {
            return;
        }
        try {
            aMap.getUiSettings().setZoomGesturesEnabled(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "sezoges1ena2", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public List<IMarker> addMarkers(List<BDMarkerOptions> list) {
        if (list != null && list.size() != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator<BDMarkerOptions> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(addMarker(it.next()));
            }
            return arrayList;
        }
        return null;
    }

    @Override // com.bytedance.map.api.IMapService
    public void attachToParentView(ViewGroup viewGroup) throws JSONException {
        if (this.mMapView == null) {
            return;
        }
        try {
            viewGroup.addView(this.mMapView, 0, new ViewGroup.LayoutParams(-1, -1));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "atttpar4v", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.amap.api.maps2d.AMap.OnMapClickListener
    public void onMapClick(LatLng latLng) throws JSONException {
        if (latLng == null) {
            return;
        }
        try {
            Iterator<MapActionListener> it = this.mMapActionListenerList.iterator();
            while (it.hasNext()) {
                it.next().onMapClick(new BDLatLng(latLng.latitude, latLng.longitude));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "onMapClick", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public Point transLatLngToPoint(BDLatLng bDLatLng) throws JSONException {
        AMap aMap = this.mAMap;
        if (aMap == null) {
            return null;
        }
        try {
            return aMap.getProjection().toScreenLocation(new LatLng(bDLatLng.getLatitude(), bDLatLng.getLongitude()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "transLatLngToPoint", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
            return null;
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public BDLatLng transPointToLatLng(Point point) throws JSONException {
        AMap aMap = this.mAMap;
        if (aMap == null) {
            return null;
        }
        try {
            LatLng latLngFromScreenLocation = aMap.getProjection().fromScreenLocation(point);
            if (latLngFromScreenLocation == null) {
                return null;
            }
            return new BDLatLng(latLngFromScreenLocation.latitude, latLngFromScreenLocation.longitude);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "transPointToLatLng", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
            return null;
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public ICircle addCircle(BDCircleOptions bDCircleOptions) throws JSONException {
        BDLatLng center;
        if (this.mAMap == null || bDCircleOptions == null || (center = bDCircleOptions.getCenter()) == null) {
            return null;
        }
        try {
            CircleOptions circleOptions = new CircleOptions();
            circleOptions.center(new LatLng(center.getLatitude(), center.getLongitude()));
            circleOptions.radius(bDCircleOptions.getRadius());
            circleOptions.zIndex(bDCircleOptions.getzIndex());
            circleOptions.fillColor(bDCircleOptions.getFillColor());
            circleOptions.strokeColor(bDCircleOptions.getStrokeColor());
            circleOptions.strokeWidth(bDCircleOptions.getStrokeWidth());
            final Circle circleAddCircle = this.mAMap.addCircle(circleOptions);
            bDCircleOptions.getId();
            ICircle iCircle = new ICircle(circleAddCircle) { // from class: X.1A1J
                public final Circle LIZ;

                @Override // com.bytedance.map.api.model.ICircle
                public final double getRadius() throws JSONException {
                    try {
                        return this.LIZ.getRadius();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DCircle", "getRadius", "java/lang/Exception", ProfileManager.VERSION);
                        MapMonitor.amapExceptionMonitor(e);
                        return 0.0d;
                    }
                }

                @Override // com.bytedance.map.api.model.ICircle
                public final void remove() throws JSONException {
                    try {
                        this.LIZ.remove();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DCircle", "rem", "java/lang/Exception", ProfileManager.VERSION);
                        MapMonitor.amapExceptionMonitor(e);
                    }
                }

                {
                    this.LIZ = circleAddCircle;
                }

                @Override // com.bytedance.map.api.model.ICircle
                public final void setFillColor(int i) throws JSONException {
                    try {
                        this.LIZ.setFillColor(i);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DCircle", "setFillColor", "java/lang/Exception", ProfileManager.VERSION);
                        MapMonitor.amapExceptionMonitor(e);
                    }
                }

                @Override // com.bytedance.map.api.model.ICircle
                public final void setLineWidth(float f) throws JSONException {
                    try {
                        this.LIZ.setStrokeWidth(f);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DCircle", "setLineWidth", "java/lang/Exception", ProfileManager.VERSION);
                        MapMonitor.amapExceptionMonitor(e);
                    }
                }

                @Override // com.bytedance.map.api.model.ICircle
                public final void setStrokeColor(int i) throws JSONException {
                    try {
                        this.LIZ.setStrokeColor(i);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DCircle", "setStrokeColor", "java/lang/Exception", ProfileManager.VERSION);
                        MapMonitor.amapExceptionMonitor(e);
                    }
                }

                @Override // com.bytedance.map.api.model.ICircle
                public final void updateRadius(double d) throws JSONException {
                    try {
                        this.LIZ.setRadius(d);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DCircle", "updateRadius", "java/lang/Exception", ProfileManager.VERSION);
                        MapMonitor.amapExceptionMonitor(e);
                    }
                }

                @Override // com.bytedance.map.api.model.ICircle
                public final boolean contains(BDLatLng bDLatLng) throws JSONException {
                    try {
                        return this.LIZ.contains(new LatLng(bDLatLng.getLatitude(), bDLatLng.getLongitude()));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DCircle", "con11", "java/lang/Exception", ProfileManager.VERSION);
                        MapMonitor.amapExceptionMonitor(e);
                        return false;
                    }
                }

                @Override // com.bytedance.map.api.model.ICircle
                public final void updateCenter(BDLatLng bDLatLng) throws JSONException {
                    try {
                        this.LIZ.setCenter(new LatLng(bDLatLng.getLatitude(), bDLatLng.getLongitude()));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DCircle", "updateCenter", "java/lang/Exception", ProfileManager.VERSION);
                        MapMonitor.amapExceptionMonitor(e);
                    }
                }
            };
            this.mAliCircles.add(iCircle);
            return iCircle;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "acir", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
            return null;
        }
    }

    @Override // com.amap.api.maps2d.AMap.OnCameraChangeListener
    public void onCameraChange(CameraPosition cameraPosition) throws JSONException {
        if (cameraPosition != null) {
            try {
                if (cameraPosition.target != null && this.mIsMapLoad) {
                    for (MapActionListener mapActionListener : this.mMapActionListenerList) {
                        LatLng latLng = cameraPosition.target;
                        double d = latLng.latitude;
                        if (d != this.mLastLat || latLng.longitude != this.mLastLng) {
                            mapActionListener.onMapMove(new BDLatLng(d, latLng.longitude));
                            this.mLastEndLat = -1.0d;
                            this.mLastEndLng = -1.0d;
                        }
                        float f = cameraPosition.zoom;
                        if (f != this.mLastZoom) {
                            mapActionListener.onMapZoom(f);
                            this.mLastEndZoom = -1.0f;
                        }
                    }
                    LatLng latLng2 = cameraPosition.target;
                    this.mLastLat = latLng2.latitude;
                    this.mLastLng = latLng2.longitude;
                    this.mLastZoom = cameraPosition.zoom;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "onCameraChange", "java/lang/Exception", ProfileManager.VERSION);
                MapMonitor.amapExceptionMonitor(e);
            }
        }
    }

    @Override // com.amap.api.maps2d.AMap.OnCameraChangeListener
    public void onCameraChangeFinish(CameraPosition cameraPosition) throws JSONException {
        if (cameraPosition != null) {
            try {
                if (cameraPosition.target != null && this.mIsMapLoad) {
                    for (MapActionListener mapActionListener : this.mMapActionListenerList) {
                        float f = cameraPosition.zoom;
                        if (f != this.mLastEndZoom) {
                            mapActionListener.onMapZoomEnd(f);
                        }
                        LatLng latLng = cameraPosition.target;
                        double d = latLng.latitude;
                        if (d != this.mLastEndLat || latLng.longitude != this.mLastEndLng) {
                            mapActionListener.onMapMoveEnd(new BDLatLng(d, latLng.longitude));
                        }
                    }
                    LatLng latLng2 = cameraPosition.target;
                    this.mLastEndLat = latLng2.latitude;
                    this.mLastEndLng = latLng2.longitude;
                    this.mLastEndZoom = cameraPosition.zoom;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "onCameraChangeFinish", "java/lang/Exception", ProfileManager.VERSION);
                MapMonitor.amapExceptionMonitor(e);
            }
        }
    }

    @Override // com.amap.api.maps2d.AMap.OnMarkerClickListener
    public boolean onMarkerClick(Marker marker) throws JSONException {
        try {
            for (IMarker iMarker : this.mAliMarkers) {
                if (((C1A1F) iMarker).LIZ.equals(marker)) {
                    Iterator<MarkerActionListener> it = this.mMarkerActionListenerList.iterator();
                    while (it.hasNext()) {
                        it.next().onMarkerClick(iMarker);
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "onMarkerClick", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
            return false;
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public IMarker addMarker(BDMarkerOptions bDMarkerOptions) throws JSONException {
        BDLatLng latLng;
        BitmapDescriptor bitmapDescriptorFromView;
        if (this.mAMap == null || bDMarkerOptions == null || (latLng = bDMarkerOptions.getLatLng()) == null) {
            return null;
        }
        Bitmap icon = bDMarkerOptions.getIcon();
        View view = bDMarkerOptions.getView();
        try {
            if (icon != null) {
                bitmapDescriptorFromView = BitmapDescriptorFactory.fromBitmap(icon);
            } else {
                if (view != null) {
                    bitmapDescriptorFromView = BitmapDescriptorFactory.fromView(view);
                }
                return null;
            }
            if (bitmapDescriptorFromView != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                MarkerOptions markerOptions = new MarkerOptions();
                markerOptions.position(new LatLng(latLng.getLatitude(), latLng.getLongitude()));
                markerOptions.icon(bitmapDescriptorFromView);
                markerOptions.anchor(bDMarkerOptions.getAnchorX(), bDMarkerOptions.getAnchorY());
                markerOptions.draggable(bDMarkerOptions.isDraggable());
                markerOptions.zIndex(bDMarkerOptions.getZIndex());
                Marker markerAddMarker = this.mAMap.addMarker(markerOptions);
                if (markerAddMarker == null) {
                    MapMonitor.drawAnnotation(getMapType(), false, SystemClock.elapsedRealtime() - jElapsedRealtime);
                    return null;
                }
                MapMonitor.drawAnnotation(getMapType(), true, SystemClock.elapsedRealtime() - jElapsedRealtime);
                C1A1F c1a1f = new C1A1F(markerAddMarker, bDMarkerOptions.getId());
                if (bDMarkerOptions.isShowInfoWindow()) {
                    c1a1f.showInfoWindow();
                }
                this.mAliMarkers.add(c1a1f);
                return c1a1f;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "amar5", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
            return null;
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public IPolygon addPolygon(BDPolygonOptions bDPolygonOptions) throws JSONException {
        List<BDLatLng> latLngs;
        if (this.mAMap != null && bDPolygonOptions != null && (latLngs = bDPolygonOptions.getLatLngs()) != null && latLngs.size() != 0) {
            try {
                ArrayList arrayList = new ArrayList();
                for (BDLatLng bDLatLng : latLngs) {
                    arrayList.add(new LatLng(bDLatLng.getLatitude(), bDLatLng.getLongitude()));
                }
                PolygonOptions polygonOptions = new PolygonOptions();
                polygonOptions.addAll(arrayList);
                polygonOptions.zIndex(bDPolygonOptions.getZIndex());
                polygonOptions.fillColor(bDPolygonOptions.getFillColor());
                polygonOptions.strokeColor(bDPolygonOptions.getStrokeColor());
                polygonOptions.strokeWidth(bDPolygonOptions.getStrokeWidth());
                final Polygon polygonAddPolygon = this.mAMap.addPolygon(polygonOptions);
                final String id = bDPolygonOptions.getId();
                IPolygon iPolygon = new IPolygon(polygonAddPolygon, id) { // from class: X.1A1H
                    public final Polygon LIZ;
                    public final String LIZIZ;

                    @Override // com.bytedance.map.api.model.IPolygon
                    public final String getId() {
                        return this.LIZIZ;
                    }

                    @Override // com.bytedance.map.api.model.IPolygon
                    public final void remove() throws JSONException {
                        try {
                            this.LIZ.remove();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DPolygon", "rem", "java/lang/Exception", ProfileManager.VERSION);
                            MapMonitor.amapExceptionMonitor(e);
                        }
                    }

                    @Override // com.bytedance.map.api.model.IPolygon
                    public final List<BDLatLng> getPoints() throws JSONException {
                        ArrayList arrayList2 = new ArrayList();
                        try {
                            for (LatLng latLng : this.LIZ.getPoints()) {
                                arrayList2.add(new BDLatLng(latLng.latitude, latLng.longitude));
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DPolygon", "getPoints", "java/lang/Exception", ProfileManager.VERSION);
                            MapMonitor.amapExceptionMonitor(e);
                        }
                        return arrayList2;
                    }

                    @Override // com.bytedance.map.api.model.IPolygon
                    public final void setFillColor(int i) throws JSONException {
                        try {
                            this.LIZ.setFillColor(i);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DPolygon", "setFillColor", "java/lang/Exception", ProfileManager.VERSION);
                            MapMonitor.amapExceptionMonitor(e);
                        }
                    }

                    @Override // com.bytedance.map.api.model.IPolygon
                    public final void setLineWidth(float f) throws JSONException {
                        try {
                            this.LIZ.setStrokeWidth(f);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DPolygon", "setLineWidth", "java/lang/Exception", ProfileManager.VERSION);
                            MapMonitor.amapExceptionMonitor(e);
                        }
                    }

                    @Override // com.bytedance.map.api.model.IPolygon
                    public final void setStrokeColor(int i) throws JSONException {
                        try {
                            this.LIZ.setStrokeColor(i);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DPolygon", "setStrokeColor", "java/lang/Exception", ProfileManager.VERSION);
                            MapMonitor.amapExceptionMonitor(e);
                        }
                    }

                    @Override // com.bytedance.map.api.model.IPolygon
                    public final void updatePoints(List<BDLatLng> list) throws JSONException {
                        if (list != null && list.size() != 0) {
                            try {
                                ArrayList arrayList2 = new ArrayList();
                                for (BDLatLng bDLatLng2 : list) {
                                    arrayList2.add(new LatLng(bDLatLng2.getLatitude(), bDLatLng2.getLongitude()));
                                }
                                this.LIZ.setPoints(arrayList2);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DPolygon", "updatePoints", "java/lang/Exception", ProfileManager.VERSION);
                                MapMonitor.amapExceptionMonitor(e);
                            }
                        }
                    }

                    {
                        this.LIZ = polygonAddPolygon;
                        this.LIZIZ = id;
                    }
                };
                this.mAliPolygons.add(iPolygon);
                return iPolygon;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "apol6", "java/lang/Exception", ProfileManager.VERSION);
                MapMonitor.amapExceptionMonitor(e);
            }
        }
        return null;
    }

    @Override // com.bytedance.map.api.IMapService
    public IPolyline addPolyline(BDPolylineOptions bDPolylineOptions) throws JSONException {
        List<BDLatLng> latLngs;
        if (this.mAMap != null && bDPolylineOptions != null && (latLngs = bDPolylineOptions.getLatLngs()) != null && latLngs.size() != 0) {
            try {
                ArrayList arrayList = new ArrayList();
                for (BDLatLng bDLatLng : latLngs) {
                    arrayList.add(new LatLng(bDLatLng.getLatitude(), bDLatLng.getLongitude()));
                }
                PolylineOptions polylineOptions = new PolylineOptions();
                polylineOptions.addAll(arrayList);
                polylineOptions.color(bDPolylineOptions.getColor());
                polylineOptions.width(bDPolylineOptions.getWidth());
                polylineOptions.setDottedLine(bDPolylineOptions.isDottedLine());
                polylineOptions.zIndex(bDPolylineOptions.getZIndex());
                final Polyline polylineAddPolyline = this.mAMap.addPolyline(polylineOptions);
                MapMonitor.drawLine();
                final String id = bDPolylineOptions.getId();
                IPolyline iPolyline = new IPolyline(polylineAddPolyline, id) { // from class: X.1A1G
                    public final Polyline LIZ;
                    public final String LIZIZ;

                    @Override // com.bytedance.map.api.model.IPolyline
                    public final void setAlpha(float f) {
                    }

                    @Override // com.bytedance.map.api.model.IPolyline
                    public final void setCustomTexture(Bitmap bitmap) {
                    }

                    @Override // com.bytedance.map.api.model.IPolyline
                    public final String getId() {
                        return this.LIZIZ;
                    }

                    @Override // com.bytedance.map.api.model.IPolyline
                    public final void remove() throws JSONException {
                        try {
                            this.LIZ.remove();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DPolyline", "rem", "java/lang/Exception", ProfileManager.VERSION);
                            MapMonitor.amapExceptionMonitor(e);
                        }
                    }

                    @Override // com.bytedance.map.api.model.IPolyline
                    public final void setColor(int i) throws JSONException {
                        try {
                            this.LIZ.setColor(i);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DPolyline", "secol", "java/lang/Exception", ProfileManager.VERSION);
                            MapMonitor.amapExceptionMonitor(e);
                        }
                    }

                    @Override // com.bytedance.map.api.model.IPolyline
                    public final void setDottedLine(boolean z) throws JSONException {
                        try {
                            this.LIZ.setDottedLine(z);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DPolyline", "setDottedLine", "java/lang/Exception", ProfileManager.VERSION);
                            MapMonitor.amapExceptionMonitor(e);
                        }
                    }

                    @Override // com.bytedance.map.api.model.IPolyline
                    public final void setWidth(float f) throws JSONException {
                        try {
                            this.LIZ.setWidth(f);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DPolyline", "setWidth", "java/lang/Exception", ProfileManager.VERSION);
                            MapMonitor.amapExceptionMonitor(e);
                        }
                    }

                    @Override // com.bytedance.map.api.model.IPolyline
                    public final void setZIndex(float f) throws JSONException {
                        try {
                            this.LIZ.setZIndex(f);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DPolyline", "setZIndex", "java/lang/Exception", ProfileManager.VERSION);
                            MapMonitor.amapExceptionMonitor(e);
                        }
                    }

                    @Override // com.bytedance.map.api.model.IPolyline
                    public final void setPoints(List<BDLatLng> list) throws JSONException {
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            for (BDLatLng bDLatLng2 : list) {
                                arrayList2.add(new LatLng(bDLatLng2.getLatitude(), bDLatLng2.getLongitude()));
                            }
                            this.LIZ.setPoints(arrayList2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DPolyline", "setPoints", "java/lang/Exception", ProfileManager.VERSION);
                            MapMonitor.amapExceptionMonitor(e);
                        }
                    }

                    {
                        this.LIZ = polylineAddPolyline;
                        this.LIZIZ = id;
                    }
                };
                this.mAliPolylines.add(iPolyline);
                return iPolyline;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "apol4", "java/lang/Exception", ProfileManager.VERSION);
                MapMonitor.amapExceptionMonitor(e);
            }
        }
        return null;
    }

    @Override // com.bytedance.map.api.IMapService
    public void initMap(MapInitConfig mapInitConfig) throws JSONException {
        if (mapInitConfig != null && mapInitConfig.getContext() != null) {
            Context context = mapInitConfig.getContext();
            if (C1A1L.LIZ == null) {
                synchronized (C1A1L.class) {
                    if (C1A1L.LIZ == null) {
                        C1A1L.LIZ = new C1A1L();
                    }
                }
            }
            MapMonitorUtil.init(context, C1A1L.LIZ);
            this.mMapCreateTime = SystemClock.elapsedRealtime();
            try {
                MapsInitializer.loadWorldGridMap(true);
                LatLng latLng = DEFAULT_MAP_CENTER;
                BDLatLng center = mapInitConfig.getCenter();
                if (center != null) {
                    latLng = new LatLng(center.getLatitude(), center.getLongitude());
                }
                AMapOptions aMapOptions = new AMapOptions();
                aMapOptions.camera(CameraPosition.fromLatLngZoom(latLng, mapInitConfig.getZoom()));
                aMapOptions.scaleControlsEnabled(mapInitConfig.isScaleControlsEnabled());
                aMapOptions.zoomControlsEnabled(mapInitConfig.isZoomControlsEnabled());
                aMapOptions.compassEnabled(mapInitConfig.isCompassEnabled());
                aMapOptions.zoomGesturesEnabled(mapInitConfig.isZoomGesturesEnabled());
                aMapOptions.scrollGesturesEnabled(mapInitConfig.isScrollGesturesEnabled());
                this.mMapView = new MapView(mapInitConfig.getContext(), aMapOptions);
                com_bytedance_amap2d_AMap2DServiceImpl_1803568348_com_amap_api_maps2d_MapView_onCreate(this.mMapView, null);
                AMap map = this.mMapView.getMap();
                this.mAMap = map;
                if (map != null) {
                    this.mAMap.setOnMapLoadedListener(this);
                    this.mAMap.setOnMapTouchListener(this);
                    this.mAMap.setOnCameraChangeListener(this);
                    this.mAMap.setOnMapClickListener(this);
                    this.mAMap.setOnMarkerClickListener(this);
                    return;
                }
                MapMonitor.loadMap(getMapType(), false, SystemClock.elapsedRealtime() - this.mMapCreateTime);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "inma", "java/lang/Exception", ProfileManager.VERSION);
                MapMonitor.amapExceptionMonitor(e);
            }
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void setCenter(BDLatLng bDLatLng, boolean z) throws JSONException {
        setCenter(bDLatLng, z, 250);
    }

    @Override // com.bytedance.map.api.IMapService
    public void setZoom(float f, boolean z) throws JSONException {
        setZoom(f, z, 250);
    }

    @Override // com.bytedance.map.api.IMapService
    public boolean setMarkerIcon(IMarker iMarker, Bitmap bitmap) throws JSONException {
        if (this.mMapView == null) {
            return false;
        }
        try {
            ((C1A1F) iMarker).LIZ.setIcon(BitmapDescriptorFactory.fromBitmap(bitmap));
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "setMarkerIcon", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
            return false;
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void setCenterAndZoom(BDLatLng bDLatLng, float f, boolean z) throws JSONException {
        setCenterAndZoom(bDLatLng, f, z, 250);
    }

    @Override // com.bytedance.map.api.IMapService
    public void setZoom(float f, boolean z, int i) throws JSONException {
        if (this.mAMap == null) {
            return;
        }
        try {
            changeCamera(CameraUpdateFactory.zoomTo(f), z, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "sezo", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    private void changeCamera(CameraUpdate cameraUpdate, boolean z, int i) throws JSONException {
        if (this.mAMap == null) {
            return;
        }
        if (i <= 0) {
            i = 250;
        }
        try {
            if (z) {
                this.mAMap.animateCamera(cameraUpdate, i, null);
            } else {
                this.mAMap.moveCamera(cameraUpdate);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "chacam", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void setCenter(BDLatLng bDLatLng, boolean z, int i) throws JSONException {
        if (this.mAMap != null && bDLatLng != null) {
            try {
                changeCamera(CameraUpdateFactory.newLatLng(new LatLng(bDLatLng.getLatitude(), bDLatLng.getLongitude())), z, i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "setCenter", "java/lang/Exception", ProfileManager.VERSION);
                MapMonitor.amapExceptionMonitor(e);
            }
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void setCenterAndZoom(BDLatLng bDLatLng, float f, boolean z, int i) throws JSONException {
        if (this.mAMap == null) {
            return;
        }
        try {
            changeCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(bDLatLng.getLatitude(), bDLatLng.getLongitude()), f), z, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "setCenterAndZoom", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.IMapService
    public void setBound(List<BDLatLng> list, int i, int i2, int i3, int i4, boolean z) throws JSONException {
        setBound(list, i, i2, i3, i4, z, 250);
    }

    @Override // com.bytedance.map.api.IMapService
    public void setBound(List<BDLatLng> list, int i, int i2, int i3, int i4, boolean z, int i5) throws JSONException {
        if (this.mAMap != null && list != null && list.size() != 0) {
            try {
                LatLngBounds.Builder builder = LatLngBounds.builder();
                for (BDLatLng bDLatLng : list) {
                    builder.include(new LatLng(bDLatLng.getLatitude(), bDLatLng.getLongitude()));
                }
                changeCamera(CameraUpdateFactory.newLatLngBounds(builder.build(), i), z, i5);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.amap2d.AMap2DServiceImpl", "sebou3", "java/lang/Exception", ProfileManager.VERSION);
                MapMonitor.amapExceptionMonitor(e);
            }
        }
    }
}
