package com.amap.api.mapcore2d;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.os.RemoteException;
import androidx.core.view.ViewCompat;
import com.amap.api.interfaces.IOverlay;
import com.amap.api.maps2d.AMapUtils;
import com.amap.api.maps2d.model.LatLng;

/* loaded from: classes41.dex */
public class o implements z {
    public LatLng a;
    public double b;
    public int e;
    public float f;
    public String h;
    public y i;
    public float c = 10.0f;
    public int d = ViewCompat.MEASURED_STATE_MASK;
    public boolean g = true;

    @Override // com.amap.api.mapcore2d.ad
    public boolean a() {
        return true;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public void destroy() {
        this.a = null;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public int hashCodeRemote() {
        return 0;
    }

    @Override // com.amap.api.interfaces.ICircle
    public LatLng getCenter() {
        return this.a;
    }

    @Override // com.amap.api.interfaces.ICircle
    public int getFillColor() {
        return this.e;
    }

    @Override // com.amap.api.interfaces.ICircle
    public double getRadius() {
        return this.b;
    }

    @Override // com.amap.api.interfaces.ICircle
    public int getStrokeColor() {
        return this.d;
    }

    @Override // com.amap.api.interfaces.ICircle
    public float getStrokeWidth() {
        return this.c;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public float getZIndex() {
        return this.f;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public boolean isVisible() {
        return this.g;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public String getId() {
        if (this.h == null) {
            this.h = v.a("Circle");
        }
        return this.h;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public void remove() {
        this.i.removeGLOverlay(getId());
        this.i.postInvalidate();
    }

    @Override // com.amap.api.interfaces.ICircle
    public void setCenter(LatLng latLng) {
        this.a = latLng;
    }

    @Override // com.amap.api.interfaces.ICircle
    public void setFillColor(int i) {
        this.e = i;
    }

    @Override // com.amap.api.interfaces.ICircle
    public void setRadius(double d) {
        this.b = d;
    }

    @Override // com.amap.api.interfaces.ICircle
    public void setStrokeColor(int i) {
        this.d = i;
    }

    @Override // com.amap.api.interfaces.ICircle
    public void setStrokeWidth(float f) {
        this.c = f;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public void setVisible(boolean z) {
        this.g = z;
        this.i.postInvalidate();
    }

    @Override // com.amap.api.interfaces.IOverlay
    public void setZIndex(float f) {
        this.f = f;
        this.i.postInvalidate();
    }

    public o(y yVar) {
        this.i = yVar;
        try {
            this.h = getId();
        } catch (RemoteException e) {
            cm.a(e, "CircleDelegateImp", "CircleDelegateIme");
        }
    }

    @Override // com.amap.api.interfaces.ICircle
    public boolean contains(LatLng latLng) {
        if (this.b >= AMapUtils.calculateLineDistance(this.a, latLng)) {
            return true;
        }
        return false;
    }

    @Override // com.amap.api.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay) {
        if (!equals(iOverlay) && !iOverlay.getId().equals(getId())) {
            return false;
        }
        return true;
    }

    @Override // com.amap.api.mapcore2d.ad
    public void a(Canvas canvas) {
        if (getCenter() != null && this.b > 0.0d && isVisible()) {
            try {
                float fA = this.i.a().b.a((float) getRadius());
                LatLng latLng = this.a;
                this.i.d().a(new w((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d)), new Point());
                Paint paint = new Paint();
                paint.setColor(getFillColor());
                paint.setAntiAlias(true);
                paint.setStyle(Paint.Style.FILL);
                canvas.drawCircle(r4.x, r4.y, fA, paint);
                paint.setColor(getStrokeColor());
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(getStrokeWidth());
                canvas.drawCircle(r4.x, r4.y, fA, paint);
            } catch (Throwable th) {
                cm.a(th, "CircleDelegateImp", "draw");
            }
        }
    }
}
