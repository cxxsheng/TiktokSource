package com.amap.api.mapcore2d;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.os.RemoteException;
import com.amap.api.interfaces.IOverlay;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public class be implements af {
    public y a;
    public float b;
    public String d;
    public float e;
    public int f;
    public int g;
    public List<LatLng> h;
    public boolean c = true;
    public List<ae> i = new ArrayList();
    public LatLngBounds j = null;

    @Override // com.amap.api.interfaces.IOverlay
    public void destroy() {
    }

    @Override // com.amap.api.interfaces.IPolygon
    public int getFillColor() {
        return this.f;
    }

    @Override // com.amap.api.interfaces.IPolygon
    public int getStrokeColor() {
        return this.g;
    }

    @Override // com.amap.api.interfaces.IPolygon
    public float getStrokeWidth() {
        return this.e;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public float getZIndex() {
        return this.b;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public boolean isVisible() {
        return this.c;
    }

    @Override // com.amap.api.interfaces.IPolygon
    public List<LatLng> getPoints() {
        return b();
    }

    @Override // com.amap.api.interfaces.IOverlay
    public int hashCodeRemote() {
        return super.hashCode();
    }

    @Override // com.amap.api.interfaces.IOverlay
    public String getId() {
        if (this.d == null) {
            this.d = v.a("Polygon");
        }
        return this.d;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public void remove() {
        this.a.removeGLOverlay(getId());
    }

    @Override // com.amap.api.mapcore2d.ad
    public boolean a() {
        if (this.j == null) {
            return false;
        }
        LatLngBounds mapBounds = this.a.getMapBounds();
        if (mapBounds != null && !this.j.contains(mapBounds) && !this.j.intersects(mapBounds)) {
            return false;
        }
        return true;
    }

    public List<LatLng> b() {
        if (this.i != null) {
            ArrayList arrayList = new ArrayList();
            for (ae aeVar : this.i) {
                if (aeVar != null) {
                    s sVar = new s();
                    this.a.b(aeVar.a, aeVar.b, sVar);
                    arrayList.add(new LatLng(sVar.b, sVar.a));
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // com.amap.api.interfaces.IPolygon
    public void setFillColor(int i) {
        this.f = i;
    }

    @Override // com.amap.api.interfaces.IPolygon
    public void setStrokeColor(int i) {
        this.g = i;
    }

    @Override // com.amap.api.interfaces.IPolygon
    public void setStrokeWidth(float f) {
        this.e = f;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public void setVisible(boolean z) {
        this.c = z;
    }

    @Override // com.amap.api.interfaces.IPolygon
    public void setPoints(List<LatLng> list) {
        this.h = list;
        a(list);
    }

    @Override // com.amap.api.interfaces.IOverlay
    public void setZIndex(float f) {
        this.b = f;
        this.a.postInvalidate();
    }

    @Override // com.amap.api.interfaces.IPolygon
    public boolean contains(LatLng latLng) {
        return cm.a(latLng, getPoints());
    }

    public be(y yVar) {
        this.a = yVar;
        try {
            this.d = getId();
        } catch (RemoteException e) {
            cm.a(e, "PolygonDelegateImp", "PolygonDelegateImp");
        }
    }

    @Override // com.amap.api.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay) {
        if (!equals(iOverlay) && !iOverlay.getId().equals(getId())) {
            return false;
        }
        return true;
    }

    public void a(List<LatLng> list) {
        LatLngBounds.Builder builder = LatLngBounds.builder();
        this.i.clear();
        if (list != null) {
            Object obj = null;
            for (LatLng latLng : list) {
                if (latLng != null && !latLng.equals(obj)) {
                    ae aeVar = new ae();
                    this.a.a(latLng.latitude, latLng.longitude, aeVar);
                    this.i.add(aeVar);
                    builder.include(latLng);
                    obj = latLng;
                }
            }
            int size = this.i.size();
            if (size > 1) {
                ae aeVar2 = this.i.get(0);
                int i = size - 1;
                ae aeVar3 = this.i.get(i);
                if (aeVar2.a == aeVar3.a && aeVar2.b == aeVar3.b) {
                    this.i.remove(i);
                }
            }
        }
        this.j = builder.build();
    }

    @Override // com.amap.api.mapcore2d.ad
    public void a(Canvas canvas) {
        List<ae> list = this.i;
        if (list != null && list.size() != 0) {
            Path path = new Path();
            Point pointA = this.a.d().a(new w(this.i.get(0).b, this.i.get(0).a), new Point());
            path.moveTo(pointA.x, pointA.y);
            for (int i = 1; i < this.i.size(); i++) {
                Point pointA2 = this.a.d().a(new w(this.i.get(i).b, this.i.get(i).a), new Point());
                path.lineTo(pointA2.x, pointA2.y);
            }
            Paint paint = new Paint();
            paint.setColor(getFillColor());
            paint.setAntiAlias(true);
            path.close();
            paint.setStyle(Paint.Style.FILL);
            canvas.drawPath(path, paint);
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(getStrokeColor());
            paint.setStrokeWidth(getStrokeWidth());
            canvas.drawPath(path, paint);
        }
    }
}
