package com.amap.api.mapcore2d;

import android.graphics.Point;
import com.amap.api.interfaces.MapCameraMessage;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;

/* loaded from: classes41.dex */
public class m extends MapCameraMessage {
    public float a;
    public float b;
    public ae c;

    public static m a(LatLng latLng) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage.Type.changeCenter;
        mVarA.cameraPosition = new CameraPosition(latLng, 0.0f, 0.0f, 0.0f);
        return mVarA;
    }

    public static m a(LatLng latLng, float f) {
        CameraPosition.Builder builder = CameraPosition.builder();
        builder.target(latLng);
        builder.zoom(f);
        return a(builder.build());
    }

    public static m a(LatLng latLng, float f, float f2, float f3) {
        CameraPosition.Builder builder = CameraPosition.builder();
        builder.target(latLng);
        builder.zoom(f);
        builder.bearing(f2);
        builder.tilt(f3);
        return a(builder.build());
    }

    public static m a() {
        return new m();
    }

    public static m b() {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage.Type.zoomIn;
        return mVarA;
    }

    public static m c() {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage.Type.zoomOut;
        return mVarA;
    }

    public static m b(float f) {
        return a(f, (Point) null);
    }

    public static m a(float f) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage.Type.zoomTo;
        mVarA.zoom = f;
        return mVarA;
    }

    public static m a(CameraPosition cameraPosition) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage.Type.newCameraPosition;
        mVarA.cameraPosition = cameraPosition;
        return mVarA;
    }

    public static m b(LatLng latLng) {
        CameraPosition.Builder builder = CameraPosition.builder();
        builder.target(latLng);
        return a(builder.build());
    }

    public static m a(LatLngBounds latLngBounds, int i) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage.Type.newLatLngBounds;
        mVarA.bounds = latLngBounds;
        mVarA.paddingLeft = i;
        mVarA.paddingRight = i;
        mVarA.paddingTop = i;
        mVarA.paddingBottom = i;
        return mVarA;
    }

    public static m a(float f, float f2) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage.Type.scrollBy;
        mVarA.xPixel = f;
        mVarA.yPixel = f2;
        return mVarA;
    }

    public static m a(float f, Point point) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage.Type.zoomBy;
        mVarA.amount = f;
        mVarA.focus = point;
        return mVarA;
    }

    public static m a(ae aeVar, float f, float f2, float f3) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage.Type.changeGeoCenterZoomTiltBearing;
        mVarA.c = aeVar;
        mVarA.zoom = f;
        mVarA.b = f2;
        mVarA.a = f3;
        return mVarA;
    }

    public static m a(LatLngBounds latLngBounds, int i, int i2, int i3) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage.Type.newLatLngBoundsWithSize;
        mVarA.bounds = latLngBounds;
        mVarA.paddingLeft = i3;
        mVarA.paddingRight = i3;
        mVarA.paddingTop = i3;
        mVarA.paddingBottom = i3;
        mVarA.width = i;
        mVarA.height = i2;
        return mVarA;
    }

    public static MapCameraMessage a(LatLngBounds latLngBounds, int i, int i2, int i3, int i4) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage.Type.newLatLngBounds;
        mVarA.bounds = latLngBounds;
        mVarA.paddingLeft = i;
        mVarA.paddingRight = i2;
        mVarA.paddingTop = i3;
        mVarA.paddingBottom = i4;
        return mVarA;
    }
}
