package com.amap.api.mapcore2d;

import android.graphics.Point;
import android.graphics.PointF;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import com.amap.api.maps2d.model.VisibleRegion;

/* loaded from: classes41.dex */
public class bi implements ah {
    public String a = "ProjectionDelegateImp";
    public y b;

    @Override // com.amap.api.interfaces.IProjection
    public VisibleRegion getVisibleRegion() {
        LatLng latLngFromScreenLocation;
        LatLng latLngFromScreenLocation2;
        LatLng latLngFromScreenLocation3;
        LatLng latLngFromScreenLocation4;
        int mapWidth;
        int mapHeight;
        LatLngBounds latLngBoundsBuild = null;
        try {
            mapWidth = this.b.getMapWidth();
            mapHeight = this.b.getMapHeight();
            latLngFromScreenLocation2 = fromScreenLocation(new Point(0, 0));
        } catch (Throwable th) {
            th = th;
            latLngFromScreenLocation = null;
            latLngFromScreenLocation2 = null;
            latLngFromScreenLocation3 = null;
        }
        try {
            latLngFromScreenLocation4 = fromScreenLocation(new Point(mapWidth, 0));
            try {
                latLngFromScreenLocation3 = fromScreenLocation(new Point(0, mapHeight));
                try {
                    latLngFromScreenLocation = fromScreenLocation(new Point(mapWidth, mapHeight));
                    try {
                        LatLngBounds.Builder builder = LatLngBounds.builder();
                        builder.include(latLngFromScreenLocation3);
                        builder.include(latLngFromScreenLocation);
                        builder.include(latLngFromScreenLocation2);
                        builder.include(latLngFromScreenLocation4);
                        latLngBoundsBuild = builder.build();
                    } catch (Throwable th2) {
                        th = th2;
                        cm.a(th, this.a, "getVisibleRegion");
                        return new VisibleRegion(latLngFromScreenLocation3, latLngFromScreenLocation, latLngFromScreenLocation2, latLngFromScreenLocation4, latLngBoundsBuild);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    latLngFromScreenLocation = null;
                }
            } catch (Throwable th4) {
                th = th4;
                latLngFromScreenLocation = null;
                latLngFromScreenLocation3 = null;
            }
        } catch (Throwable th5) {
            th = th5;
            latLngFromScreenLocation = null;
            latLngFromScreenLocation3 = null;
            latLngFromScreenLocation4 = null;
            cm.a(th, this.a, "getVisibleRegion");
            return new VisibleRegion(latLngFromScreenLocation3, latLngFromScreenLocation, latLngFromScreenLocation2, latLngFromScreenLocation4, latLngBoundsBuild);
        }
        return new VisibleRegion(latLngFromScreenLocation3, latLngFromScreenLocation, latLngFromScreenLocation2, latLngFromScreenLocation4, latLngBoundsBuild);
    }

    public bi(y yVar) {
        this.b = yVar;
    }

    @Override // com.amap.api.interfaces.IProjection
    public LatLng fromScreenLocation(Point point) {
        s sVar = new s();
        this.b.a(point.x, point.y, sVar);
        return new LatLng(sVar.b, sVar.a);
    }

    @Override // com.amap.api.interfaces.IProjection
    public PointF toMapLocation(LatLng latLng) {
        s sVar = new s();
        this.b.a(latLng.latitude, latLng.longitude, sVar);
        return new PointF((float) sVar.a, (float) sVar.b);
    }

    @Override // com.amap.api.interfaces.IProjection
    public Point toScreenLocation(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        ae aeVar = new ae();
        this.b.b(latLng.latitude, latLng.longitude, aeVar);
        return new Point(aeVar.a, aeVar.b);
    }
}
