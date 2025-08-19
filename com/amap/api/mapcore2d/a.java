package com.amap.api.mapcore2d;

import android.graphics.Point;
import com.amap.api.interfaces.MapCameraMessage;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.LatLng;

/* loaded from: classes41.dex */
public class a {
    public b a;
    public int b;

    public a(b bVar) {
        this.a = bVar;
    }

    public void a(MapCameraMessage mapCameraMessage) {
        try {
            b bVar = this.a;
            if (bVar != null && bVar.i() != null) {
                float zoomLevel = this.a.getZoomLevel();
                MapCameraMessage.Type type = mapCameraMessage.nowType;
                if (type == MapCameraMessage.Type.scrollBy) {
                    aq aqVar = this.a.b;
                    if (aqVar != null) {
                        aqVar.d((int) mapCameraMessage.xPixel, (int) mapCameraMessage.yPixel);
                    }
                    this.a.postInvalidate();
                } else if (type == MapCameraMessage.Type.zoomIn) {
                    this.a.i().a(true);
                } else if (type == MapCameraMessage.Type.zoomOut) {
                    this.a.i().a(false);
                } else if (type == MapCameraMessage.Type.zoomTo) {
                    this.a.i().c(mapCameraMessage.zoom);
                } else if (type == MapCameraMessage.Type.zoomBy) {
                    float fA = this.a.a(mapCameraMessage.amount + zoomLevel);
                    Point point = mapCameraMessage.focus;
                    float f = fA - zoomLevel;
                    if (point != null) {
                        this.a.a(f, point, false, 0L);
                    } else {
                        this.a.i().c(fA);
                    }
                } else if (type == MapCameraMessage.Type.newCameraPosition) {
                    CameraPosition cameraPosition = mapCameraMessage.cameraPosition;
                    if (cameraPosition != null) {
                        LatLng latLng = cameraPosition.target;
                        this.a.i().a(new w((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d)), cameraPosition.zoom);
                    }
                } else if (type == MapCameraMessage.Type.changeCenter) {
                    LatLng latLng2 = mapCameraMessage.cameraPosition.target;
                    this.a.i().a(new w((int) (latLng2.latitude * 1000000.0d), (int) (latLng2.longitude * 1000000.0d)));
                } else if (type != MapCameraMessage.Type.newLatLngBounds && type != MapCameraMessage.Type.newLatLngBoundsWithSize) {
                    mapCameraMessage.isChangeFinished = true;
                } else {
                    this.a.a(mapCameraMessage, false, -1L);
                }
                if (zoomLevel != this.b && this.a.c().isScaleControlsEnabled()) {
                    this.a.s();
                }
                l.a().b();
            }
        } catch (Exception e) {
            cm.a(e, "AMapCallback", "runCameraUpdate");
        }
    }
}
