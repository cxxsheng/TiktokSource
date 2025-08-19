package com.amap.api.mapcore2d;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.os.RemoteException;
import androidx.core.view.ViewCompat;
import com.amap.api.interfaces.IOverlay;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public class bf implements ag {
    public y a;
    public float d;
    public boolean f;
    public boolean g;
    public String h;
    public float b = 10.0f;
    public int c = ViewCompat.MEASURED_STATE_MASK;
    public boolean e = true;
    public List<ae> i = new ArrayList();
    public List<LatLng> j = new ArrayList();
    public LatLngBounds k = null;

    @Override // com.amap.api.interfaces.IOverlay
    public void destroy() {
    }

    @Override // com.amap.api.interfaces.IPolyline
    public int getColor() {
        return this.c;
    }

    @Override // com.amap.api.interfaces.IPolyline
    public float getWidth() {
        return this.b;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public float getZIndex() {
        return this.d;
    }

    @Override // com.amap.api.interfaces.IPolyline
    public boolean isDottedLine() {
        return this.f;
    }

    @Override // com.amap.api.interfaces.IPolyline
    public boolean isGeodesic() {
        return this.g;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public boolean isVisible() {
        return this.e;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public int hashCodeRemote() {
        return super.hashCode();
    }

    @Override // com.amap.api.interfaces.IOverlay
    public String getId() {
        if (this.h == null) {
            this.h = v.a("Polyline");
        }
        return this.h;
    }

    @Override // com.amap.api.interfaces.IPolyline
    public List<LatLng> getPoints() {
        if (!this.g && !this.f) {
            return b();
        }
        return this.j;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public void remove() {
        this.a.removeGLOverlay(getId());
    }

    private List<LatLng> b() {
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

    @Override // com.amap.api.mapcore2d.ad
    public boolean a() {
        if (this.k == null) {
            return false;
        }
        LatLngBounds mapBounds = this.a.getMapBounds();
        if (mapBounds != null && !mapBounds.contains(this.k) && !this.k.intersects(mapBounds)) {
            return false;
        }
        return true;
    }

    @Override // com.amap.api.interfaces.IPolyline
    public void setColor(int i) {
        this.c = i;
    }

    @Override // com.amap.api.interfaces.IPolyline
    public void setDottedLine(boolean z) {
        this.f = z;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public void setVisible(boolean z) {
        this.e = z;
    }

    @Override // com.amap.api.interfaces.IPolyline
    public void setWidth(float f) {
        this.b = f;
    }

    @Override // com.amap.api.interfaces.IPolyline
    public void setGeodesic(boolean z) {
        if (this.g != z) {
            this.g = z;
        }
    }

    @Override // com.amap.api.interfaces.IOverlay
    public void setZIndex(float f) {
        this.d = f;
        this.a.postInvalidate();
    }

    @Override // com.amap.api.interfaces.IPolyline
    public void setPoints(List<LatLng> list) {
        if (this.g || this.f) {
            this.j = list;
        }
        a(list);
    }

    @Override // com.amap.api.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay) {
        if (!equals(iOverlay) && !iOverlay.getId().equals(getId())) {
            return false;
        }
        return true;
    }

    public bf(y yVar) {
        this.a = yVar;
        try {
            this.h = getId();
        } catch (RemoteException e) {
            cm.a(e, "PolylineDelegateImp", "PolylineDelegateImp");
        }
    }

    public void a(List<LatLng> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    LatLngBounds.Builder builder = LatLngBounds.builder();
                    this.i.clear();
                    LatLng latLng = null;
                    for (int i = 0; i < list.size(); i++) {
                        LatLng latLng2 = list.get(i);
                        if (latLng2 != null && !latLng2.equals(latLng)) {
                            if (!this.g) {
                                ae aeVar = new ae();
                                this.a.a(latLng2.latitude, latLng2.longitude, aeVar);
                                this.i.add(aeVar);
                                builder.include(latLng2);
                            } else if (latLng != null) {
                                if (Math.abs(latLng2.longitude - latLng.longitude) < 0.01d) {
                                    ae aeVar2 = new ae();
                                    this.a.a(latLng.latitude, latLng.longitude, aeVar2);
                                    this.i.add(aeVar2);
                                    builder.include(latLng);
                                    ae aeVar3 = new ae();
                                    this.a.a(latLng2.latitude, latLng2.longitude, aeVar3);
                                    this.i.add(aeVar3);
                                    builder.include(latLng2);
                                } else {
                                    a(latLng, latLng2, this.i, builder);
                                }
                            }
                            latLng = latLng2;
                        }
                    }
                    if (this.i.size() > 0) {
                        this.k = builder.build();
                    }
                }
            } catch (Throwable th) {
                cm.a(th, "PolylineDelegateImp", "calLatLng2Geo");
            }
        }
    }

    @Override // com.amap.api.mapcore2d.ad
    public void a(Canvas canvas) {
        List<ae> list = this.i;
        if (list != null && list.size() != 0 && this.b > 0.0f) {
            try {
                Path path = new Path();
                Point pointA = this.a.d().a(new w(this.i.get(0).b, this.i.get(0).a), new Point());
                path.moveTo(pointA.x, pointA.y);
                for (int i = 1; i < this.i.size(); i++) {
                    Point pointA2 = this.a.d().a(new w(this.i.get(i).b, this.i.get(i).a), new Point());
                    path.lineTo(pointA2.x, pointA2.y);
                }
                Paint paint = new Paint();
                paint.setColor(getColor());
                paint.setAntiAlias(true);
                paint.setStrokeWidth(getWidth());
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeJoin(Paint.Join.ROUND);
                if (this.f) {
                    int width = (int) getWidth();
                    float f = width * 3;
                    float f2 = width;
                    paint.setPathEffect(new DashPathEffect(new float[]{f, f2, f, f2}, 1.0f));
                }
                canvas.drawPath(path, paint);
            } catch (Throwable th) {
                cm.a(th, "PolylineDelegateImp", "draw");
            }
        }
    }

    public void a(List<ae> list, List<ae> list2, double d) {
        if (list.size() != 3) {
            return;
        }
        int i = 0;
        int i2 = 0;
        do {
            float f = i2;
            float f2 = f / 10.0f;
            ae aeVar = new ae();
            double d2 = 1.0d - f2;
            double d3 = d2 * d2;
            double d4 = 2.0f * f2 * d2;
            double d5 = (list.get(i).a * d3) + (list.get(1).a * d4 * d) + (list.get(2).a * r8);
            double d6 = (list.get(i).b * d3) + (list.get(1).b * d4 * d) + (list.get(2).b * r8);
            double d7 = d3 + (d4 * d) + (f2 * f2);
            aeVar.a = (int) (d5 / d7);
            aeVar.b = (int) (d6 / d7);
            list2.add(aeVar);
            i2 = (int) (1.0f + f);
            i = 0;
        } while (i2 <= 10);
    }

    public void a(LatLng latLng, LatLng latLng2, List<ae> list, LatLngBounds.Builder builder) {
        int i;
        double dAbs = (Math.abs(latLng.longitude - latLng2.longitude) * 3.141592653589793d) / 180.0d;
        LatLng latLng3 = new LatLng((latLng2.latitude + latLng.latitude) / 2.0d, (latLng2.longitude + latLng.longitude) / 2.0d);
        builder.include(latLng);
        builder.include(latLng3);
        builder.include(latLng2);
        if (latLng3.latitude > 0.0d) {
            i = 1;
        } else {
            i = -1;
        }
        ae aeVar = new ae();
        this.a.a(latLng.latitude, latLng.longitude, aeVar);
        ae aeVar2 = new ae();
        this.a.a(latLng2.latitude, latLng2.longitude, aeVar2);
        ae aeVar3 = new ae();
        this.a.a(latLng3.latitude, latLng3.longitude, aeVar3);
        double d = dAbs * 0.5d;
        double dCos = Math.cos(d);
        ae aeVarA = a(aeVar, aeVar2, aeVar3, Math.hypot(aeVar.a - aeVar2.a, aeVar.b - aeVar2.b) * 0.5d * Math.tan(d), i);
        ArrayList arrayList = new ArrayList();
        arrayList.add(aeVar);
        arrayList.add(aeVarA);
        arrayList.add(aeVar2);
        a(arrayList, list, dCos);
    }

    public ae a(ae aeVar, ae aeVar2, ae aeVar3, double d, int i) {
        ae aeVar4 = new ae();
        double d2 = aeVar2.a - aeVar.a;
        double d3 = aeVar2.b - aeVar.b;
        aeVar4.b = (int) (((i * d) / Math.sqrt(((d3 * d3) / (d2 * d2)) + 1.0d)) + aeVar3.b);
        aeVar4.a = (int) ((((aeVar3.b - r7) * d3) / d2) + aeVar3.a);
        return aeVar4;
    }
}
