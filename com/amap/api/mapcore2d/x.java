package com.amap.api.mapcore2d;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.amap.api.interfaces.IOverlay;
import com.amap.api.maps2d.model.BitmapDescriptor;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;

/* loaded from: classes41.dex */
public class x implements aa {
    public y c;
    public BitmapDescriptor d;
    public LatLng e;
    public float f;
    public float g;
    public LatLngBounds h;
    public float i;
    public float j;
    public float l;
    public String o;
    public Bitmap p;
    public final double a = 0.01745329251994329d;
    public final double b = 6371000.79d;
    public boolean k = true;

    /* renamed from: m, reason: collision with root package name */
    public float f5218m = 0.5f;
    public float n = 0.5f;

    @Override // com.amap.api.interfaces.IGroundOverlay
    public float getBearing() {
        return this.i;
    }

    @Override // com.amap.api.interfaces.IGroundOverlay
    public LatLngBounds getBounds() {
        return this.h;
    }

    @Override // com.amap.api.interfaces.IGroundOverlay
    public float getHeight() {
        return this.g;
    }

    @Override // com.amap.api.interfaces.IGroundOverlay
    public LatLng getPosition() {
        return this.e;
    }

    @Override // com.amap.api.interfaces.IGroundOverlay
    public float getTransparency() {
        return this.l;
    }

    @Override // com.amap.api.interfaces.IGroundOverlay
    public float getWidth() {
        return this.f;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public float getZIndex() {
        return this.j;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public boolean isVisible() {
        return this.k;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public int hashCodeRemote() {
        return super.hashCode();
    }

    public void b() {
        if (this.e == null) {
            d();
        } else {
            if (this.h != null) {
                return;
            }
            c();
        }
    }

    @Override // com.amap.api.interfaces.IOverlay
    public String getId() {
        if (this.o == null) {
            this.o = v.a("GroundOverlay");
        }
        return this.o;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public void remove() {
        this.c.removeGLOverlay(getId());
    }

    @Override // com.amap.api.mapcore2d.ad
    public boolean a() {
        if (this.h == null) {
            return false;
        }
        LatLngBounds mapBounds = this.c.getMapBounds();
        if (mapBounds != null && !mapBounds.contains(this.h) && !this.h.intersects(mapBounds)) {
            return false;
        }
        return true;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public void destroy() {
        Bitmap bitmap;
        try {
            remove();
            BitmapDescriptor bitmapDescriptor = this.d;
            if (bitmapDescriptor != null && (bitmap = bitmapDescriptor.getBitmap()) != null) {
                bitmap.recycle();
                this.d = null;
            }
            this.e = null;
            this.h = null;
        } catch (Exception e) {
            cm.a(e, "GroundOverlayDelegateImp", "destroy");
        }
    }

    private void c() {
        double dCos = this.f / ((Math.cos(this.e.latitude * 0.01745329251994329d) * 6371000.79d) * 0.01745329251994329d);
        double d = this.g / 111194.94043265979d;
        try {
            LatLng latLng = this.e;
            LatLng latLng2 = new LatLng(latLng.latitude - ((1.0f - this.n) * d), latLng.longitude - (this.f5218m * dCos));
            LatLng latLng3 = this.e;
            this.h = new LatLngBounds(latLng2, new LatLng(latLng3.latitude + (this.n * d), latLng3.longitude + ((1.0f - this.f5218m) * dCos)));
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private void d() {
        LatLngBounds latLngBounds = this.h;
        LatLng latLng = latLngBounds.southwest;
        LatLng latLng2 = latLngBounds.northeast;
        double d = latLng.latitude;
        double d2 = d + ((1.0f - this.n) * (latLng2.latitude - d));
        double d3 = latLng.longitude;
        LatLng latLng3 = new LatLng(d2, d3 + (this.f5218m * (latLng2.longitude - d3)));
        this.e = latLng3;
        this.f = (float) (Math.cos(latLng3.latitude * 0.01745329251994329d) * 6371000.79d * (latLng2.longitude - latLng.longitude) * 0.01745329251994329d);
        this.g = (float) ((latLng2.latitude - latLng.latitude) * 6371000.79d * 0.01745329251994329d);
    }

    @Override // com.amap.api.interfaces.IGroundOverlay
    public void setImage(BitmapDescriptor bitmapDescriptor) {
        this.d = bitmapDescriptor;
    }

    @Override // com.amap.api.interfaces.IGroundOverlay
    public void setTransparency(float f) {
        this.l = f;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public void setVisible(boolean z) {
        this.k = z;
        this.c.postInvalidate();
    }

    @Override // com.amap.api.interfaces.IOverlay
    public void setZIndex(float f) {
        this.j = f;
        this.c.postInvalidate();
    }

    @Override // com.amap.api.interfaces.IGroundOverlay
    public void setDimensions(float f) {
        if (this.f != f) {
            this.f = f;
            this.g = f;
        } else {
            this.f = f;
            this.g = f;
        }
    }

    private w a(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        return new w((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d));
    }

    @Override // com.amap.api.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay) {
        if (!equals(iOverlay) && !iOverlay.getId().equals(getId())) {
            return false;
        }
        return true;
    }

    @Override // com.amap.api.interfaces.IGroundOverlay
    public void setBearing(float f) {
        float f2 = (((-f) % 360.0f) + 360.0f) % 360.0f;
        if (Double.doubleToLongBits(this.i) != Double.doubleToLongBits(f2)) {
            this.i = f2;
        } else {
            this.i = f2;
        }
    }

    @Override // com.amap.api.interfaces.IGroundOverlay
    public void setPosition(LatLng latLng) {
        LatLng latLng2 = this.e;
        if (latLng2 != null && !latLng2.equals(latLng)) {
            this.e = latLng;
            c();
        } else {
            this.e = latLng;
        }
    }

    @Override // com.amap.api.interfaces.IGroundOverlay
    public void setPositionFromBounds(LatLngBounds latLngBounds) {
        LatLngBounds latLngBounds2 = this.h;
        if (latLngBounds2 != null && !latLngBounds2.equals(latLngBounds)) {
            this.h = latLngBounds;
            d();
        } else {
            this.h = latLngBounds;
        }
    }

    public x(y yVar) {
        this.c = yVar;
        try {
            this.o = getId();
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlayDelegateImp", "GroundOverlayDelegateImp");
        }
    }

    @Override // com.amap.api.mapcore2d.ad
    public void a(Canvas canvas) {
        if (this.k) {
            if ((this.e != null || this.h != null) && this.d != null) {
                b();
                if (this.f == 0.0f && this.g == 0.0f) {
                    return;
                }
                Bitmap bitmap = this.d.getBitmap();
                this.p = bitmap;
                if (bitmap != null && !bitmap.isRecycled()) {
                    LatLngBounds latLngBounds = this.h;
                    LatLng latLng = latLngBounds.southwest;
                    LatLng latLng2 = latLngBounds.northeast;
                    LatLng latLng3 = this.e;
                    w wVarA = a(latLng);
                    w wVarA2 = a(latLng2);
                    w wVarA3 = a(latLng3);
                    Point point = new Point();
                    Point point2 = new Point();
                    Point point3 = new Point();
                    this.c.d().a(wVarA, point);
                    this.c.d().a(wVarA2, point2);
                    this.c.d().a(wVarA3, point3);
                    Paint paint = new Paint();
                    RectF rectF = new RectF(point.x, point2.y, point2.x, point.y);
                    paint.setAlpha((int) (255.0f - (this.l * 255.0f)));
                    paint.setFilterBitmap(true);
                    canvas.save();
                    canvas.rotate(this.i, point3.x, point3.y);
                    canvas.drawBitmap(this.p, (Rect) null, rectF, paint);
                    canvas.restore();
                }
            }
        }
    }

    @Override // com.amap.api.interfaces.IGroundOverlay
    public void setAnchor(float f, float f2) {
        this.f5218m = f;
        this.n = f2;
    }

    @Override // com.amap.api.interfaces.IGroundOverlay
    public void setDimensions(float f, float f2) {
        if (this.f != f && this.g != f2) {
            this.f = f;
            this.g = f2;
        } else {
            this.f = f;
            this.g = f2;
        }
    }
}
