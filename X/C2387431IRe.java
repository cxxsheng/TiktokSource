package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.monitor.PluginMonitorEntrance;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedane.aweme.map.api.IMarker;
import com.bytedane.aweme.map.api.IPolyline;
import com.bytedane.aweme.map.api.MapViewType;
import com.bytedane.aweme.map.api.OnMapScreenShotListener;
import com.bytedane.aweme.map.api.OnRouteDrawFinishListener;
import com.bytedane.aweme.map.api.OnRouteMarkerReadyListener;
import com.bytedane.aweme.map.api.OnRoutePlannedListener;
import com.bytedane.aweme.map.api.data.AnimationStyle;
import com.bytedane.aweme.map.api.data.HeatMapConfig;
import com.bytedane.aweme.map.api.data.MapStyle;
import com.bytedane.aweme.map.api.data.MyLocationConfig;
import com.bytedane.aweme.map.api.data.RoutePlan;
import com.bytedane.aweme.map.api.data.SimpleLatLng;
import com.bytedane.aweme.map.api.service.CameraChangeListener;
import com.bytedane.aweme.map.api.service.IMapStrategy;
import com.bytedane.aweme.map.api.service.MapBaseConfig;
import com.bytedane.aweme.map.api.service.MapClickListener;
import com.bytedane.aweme.map.api.service.MapLoadedListener;
import com.bytedane.aweme.map.api.service.MapTouchListener;
import com.bytedane.aweme.map.api.service.MarkerClickListener;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.map.MapConfig;
import com.ss.android.ugc.aweme.map.impl.compat.GDMap2DStrategyImpl;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IRe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387431IRe implements IMapStrategy, ByteXGenericLifecycleObserver {
    public final /* synthetic */ IMapStrategy a;

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void addCameraChangeListener(CameraChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.addCameraChangeListener(listener);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void addGCJ02MapClickListener(MapClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.addGCJ02MapClickListener(listener);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void addHeatMap(HeatMapConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a.addHeatMap(config);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void addMapClickListener(MapClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.addMapClickListener(listener);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void addMapTouchListener(MapTouchListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.addMapTouchListener(listener);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final IMarker addMarker(Bitmap bitmap, double d, double d2, float f, float f2, boolean z, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return this.a.addMarker(bitmap, d, d2, f, f2, z, f3, f4, f5);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final IMarker addMarker(Bitmap bitmap, double d, double d2, float f, MarkerClickListener markerClickListener) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return this.a.addMarker(bitmap, d, d2, f, markerClickListener);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final IMarker addMarker(View view, double d, double d2, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(view, "view");
        return this.a.addMarker(view, d, d2, f, f2, f3);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final IMarker addMarker(View view, double d, double d2, float f, MarkerClickListener markerClickListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        return this.a.addMarker(view, d, d2, f, markerClickListener);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void addOnMapLoadedListener(MapLoadedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.addOnMapLoadedListener(listener);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final IPolyline addPolyline(List<SimpleLatLng> latLngList, int i, int i2, boolean z, float f) {
        Intrinsics.checkNotNullParameter(latLngList, "latLngList");
        return this.a.addPolyline(latLngList, i, i2, z, f);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void addRouteDrawFinishListener(OnRouteDrawFinishListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.addRouteDrawFinishListener(listener);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void attachToParentView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a.attachToParentView(parent);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final float calculateLineDistance(SimpleLatLng latLng1, SimpleLatLng latLng2) {
        Intrinsics.checkNotNullParameter(latLng1, "latLng1");
        Intrinsics.checkNotNullParameter(latLng2, "latLng2");
        return this.a.calculateLineDistance(latLng1, latLng2);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final float calculateLineDistanceWithGcj02(SimpleLatLng latLng1, SimpleLatLng latLng2) {
        Intrinsics.checkNotNullParameter(latLng1, "latLng1");
        Intrinsics.checkNotNullParameter(latLng2, "latLng2");
        return this.a.calculateLineDistanceWithGcj02(latLng1, latLng2);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void clear() {
        this.a.clear();
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void clearHeatMap() {
        this.a.clearHeatMap();
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void configMap(MapBaseConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a.configMap(config);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final SimpleLatLng fromScreenLocation(Point point) {
        Intrinsics.checkNotNullParameter(point, "point");
        return this.a.fromScreenLocation(point);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final SimpleLatLng getCenter() {
        return this.a.getCenter();
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final SimpleLatLng getCenterGCJ02() {
        return this.a.getCenterGCJ02();
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final SimpleLatLng getCornerLatLng(int i) {
        return this.a.getCornerLatLng(i);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void getMapScreenShot(OnMapScreenShotListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.getMapScreenShot(listener);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final float getMaxZoomLevel() {
        return this.a.getMaxZoomLevel();
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final float getMinZoomLevel() {
        return this.a.getMinZoomLevel();
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final Point getPointFromLatLng(SimpleLatLng point) {
        Intrinsics.checkNotNullParameter(point, "point");
        return this.a.getPointFromLatLng(point);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final float getScalePerPixel() {
        return this.a.getScalePerPixel();
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final Point getScreenLocation(double d, double d2) {
        return this.a.getScreenLocation(d, d2);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final Map<String, Double> getVisibleRegion() {
        return this.a.getVisibleRegion();
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final float getZoom() {
        return this.a.getZoom();
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    @Deprecated(message = "DO NOT use it", replaceWith = @ReplaceWith(expression = "init(center, zoom, MapViewType.MapView, String?)", imports = {}))
    public final void init(SimpleLatLng simpleLatLng, Float f) {
        this.a.init(simpleLatLng, f);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    @Deprecated(message = "DO NOT use it", replaceWith = @ReplaceWith(expression = "init(center, zoom, MapViewType.MapView, String?)", imports = {}))
    public final void init(SimpleLatLng simpleLatLng, Float f, MapViewType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a.init(simpleLatLng, f, type);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void init(SimpleLatLng simpleLatLng, Float f, MapViewType type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a.init(simpleLatLng, f, type, str);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void initWithGcj02(SimpleLatLng simpleLatLng, Float f, MapViewType type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a.initWithGcj02(simpleLatLng, f, type, str);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final boolean is3DMap() {
        return this.a.is3DMap();
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void moveCamera(double d, double d2, float f, boolean z) {
        this.a.moveCamera(d, d2, f, z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void moveCamera(double d, double d2, long j, boolean z) {
        this.a.moveCamera(d, d2, j, z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void moveCamera(double d, double d2, boolean z) {
        this.a.moveCamera(d, d2, z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void moveCamera(List<SimpleLatLng> list, int i, int i2, int i3, int i4, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.a.moveCamera(list, i, i2, i3, i4, z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void moveCameraToBounds(double d, double d2, double d3, double d4, int i, int i2, int i3, int i4, int i5) {
        this.a.moveCameraToBounds(d, d2, d3, d4, i, i2, i3, i4, i5);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void moveCameraWithGcj02(double d, double d2, boolean z) {
        this.a.moveCameraWithGcj02(d, d2, z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void onCreate(Bundle bundle) {
        this.a.onCreate(bundle);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void onDestroy() {
        this.a.onDestroy();
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void onPause() {
        this.a.onPause();
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void onResume() {
        this.a.onResume();
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void onSaveInstanceState(Bundle bundle) {
        this.a.onSaveInstanceState(bundle);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onLifecycleDestroy();
            return;
        }
        if (event == Lifecycle.Event.ON_CREATE) {
            onLifecycleCreate();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onLifecycleResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onLifecyclePause();
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void removeMarker(double d, double d2) {
        this.a.removeMarker(d, d2);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void removeMarker(IMarker marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        this.a.removeMarker(marker);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void searchRoutes(SimpleLatLng from, SimpleLatLng dest, boolean z, boolean z2, boolean z3, boolean z4, String cityCode, OnRoutePlannedListener onRoutePlannedListener, OnRouteMarkerReadyListener onRouteMarkerReadyListener) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(dest, "dest");
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        this.a.searchRoutes(from, dest, z, z2, z3, z4, cityCode, onRoutePlannedListener, onRouteMarkerReadyListener);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setAllGesturesEnabled(boolean z) {
        this.a.setAllGesturesEnabled(z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setBound(List<SimpleLatLng> latlngs, int i, int i2, int i3, int i4, boolean z) {
        Intrinsics.checkNotNullParameter(latlngs, "latlngs");
        this.a.setBound(latlngs, i, i2, i3, i4, z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setCenterAndZoomGCJ02(double d, double d2, float f, boolean z) {
        this.a.setCenterAndZoomGCJ02(d, d2, f, z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setCenterGCJ02(double d, double d2, boolean z) {
        this.a.setCenterGCJ02(d, d2, z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setCompassEnabled(boolean z) {
        this.a.setCompassEnabled(z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setCustomMapStyle(boolean z, String styleDataId) {
        Intrinsics.checkNotNullParameter(styleDataId, "styleDataId");
        this.a.setCustomMapStyle(z, styleDataId);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setCustomStyle(MapStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.a.setCustomStyle(style);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setGestureScaleByMapCenter(boolean z) {
        this.a.setGestureScaleByMapCenter(z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setLatLngBoundsRect(double d, double d2, double d3, double d4, int i, boolean z) {
        this.a.setLatLngBoundsRect(d, d2, d3, d4, i, z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setLogoBottomMargin(int i) {
        this.a.setLogoBottomMargin(i);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setLogoLeftMargin(int i) {
        this.a.setLogoLeftMargin(i);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setLogoPosition(int i) {
        this.a.setLogoPosition(i);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setMaxZoomLevel(float f) {
        this.a.setMaxZoomLevel(f);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setMinZoomLevel(float f) {
        this.a.setMinZoomLevel(f);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setMyLocationButtonEnabled(boolean z) {
        this.a.setMyLocationButtonEnabled(z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setMyLocationConfig(MyLocationConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a.setMyLocationConfig(config);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setRotateGesturesEnabled(boolean z) {
        this.a.setRotateGesturesEnabled(z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setScrollGesturesEnabled(boolean z) {
        this.a.setScrollGesturesEnabled(z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setTiltGesturesEnabled(boolean z) {
        this.a.setTiltGesturesEnabled(z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setZoom(float f, long j, boolean z) {
        this.a.setZoom(f, j, z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setZoom(float f, boolean z) {
        this.a.setZoom(f, z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setZoomControlsEnabled(boolean z) {
        this.a.setZoomControlsEnabled(z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setZoomGesturesEnabled(boolean z) {
        this.a.setZoomGesturesEnabled(z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void showScale(boolean z) {
        this.a.showScale(z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void startMarkerAnimation(IMarker marker, List<AnimationStyle> animationParams) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(animationParams, "animationParams");
        this.a.startMarkerAnimation(marker, animationParams);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void switchRoute(RoutePlan routePlan, boolean z, boolean z2) {
        this.a.switchRoute(routePlan, z, z2);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onLifecycleDestroy() {
        onDestroy();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onLifecyclePause() {
        onPause();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onLifecycleResume() {
        onResume();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onLifecycleCreate() {
        onCreate(null);
    }

    public C2387431IRe(Context context) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        IMapStrategy gDMap2DStrategyImpl;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zIsUserAgreePrivacyPolicy = PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
        MapConfig mapConfig = C778340UYj.LIZ;
        MapBaseConfig mapBaseConfig = new MapBaseConfig(context, zIsUserAgreePrivacyPolicy, zIsUserAgreePrivacyPolicy, zIsUserAgreePrivacyPolicy, mapConfig.isMapUseHttp(), mapConfig.isServiceUseHttp());
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.aweme.map.impl.GDMap3DStrategyImpl").getConstructor(Context.class).newInstance(context);
            gDMap2DStrategyImpl = (!(objNewInstance instanceof IMapStrategy) || (gDMap2DStrategyImpl = (IMapStrategy) objNewInstance) == null) ? new GDMap2DStrategyImpl(context) : gDMap2DStrategyImpl;
            PluginMonitorEntrance.LIZ("com.bytedance.aweme.map.plugin");
            gDMap2DStrategyImpl.configMap(mapBaseConfig);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.map.im.com10.awe102", "gstr3pro3", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AweMapCompat: ");
            sb.append(e);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            gDMap2DStrategyImpl = new GDMap2DStrategyImpl(context);
            gDMap2DStrategyImpl.configMap(mapBaseConfig);
        }
        this.a = gDMap2DStrategyImpl;
        if (context instanceof LifecycleOwner) {
            ((LifecycleOwner) context).getLifecycle().addObserver(this);
        }
    }
}
