package com.amap.api.mapcore2d;

import android.animation.Animator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.location.Location;
import com.GlobalProxyLancet;
import com.amap.api.maps2d.CameraUpdateFactory;
import com.amap.api.maps2d.model.BitmapDescriptor;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.Circle;
import com.amap.api.maps2d.model.CircleOptions;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.Marker;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* loaded from: classes41.dex */
public class bc {
    public a a;
    public ValueAnimator b;
    public y e;
    public Marker f;
    public Circle g;
    public MyLocationStyle h;
    public LatLng i;
    public double j;
    public Context k;
    public bl l;
    public boolean n;
    public BitmapDescriptor q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5181t;
    public boolean u;
    public boolean v;

    /* renamed from: m, reason: collision with root package name */
    public int f5180m = 1;
    public final String o = "location_map_gps_locked.png";
    public final String p = "location_map_gps_3d.png";
    public Animator.AnimatorListener c = new Animator.AnimatorListener() { // from class: com.amap.api.mapcore2d.bc.1
        public DelegateAnimatorListener _d_p;

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            bc.this.c();
        }
    };
    public ValueAnimator.AnimatorUpdateListener d = new ValueAnimator.AnimatorUpdateListener() { // from class: com.amap.api.mapcore2d.bc.2
        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            try {
                if (bc.this.g != null) {
                    LatLng latLng = (LatLng) valueAnimator.getAnimatedValue();
                    bc.this.g.setCenter(latLng);
                    bc.this.f.setPosition(latLng);
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    };

    private void b() {
        this.l.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (!this.r) {
            return;
        }
        if (this.s && this.n) {
            return;
        }
        this.n = true;
        try {
            this.e.animateCamera(CameraUpdateFactory.changeLatLng(this.i));
        } catch (Throwable th) {
            Cdo.c(th, "MyLocationOverlay", "moveMapToLocation");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private void d() {
        MyLocationStyle myLocationStyle = this.h;
        if (myLocationStyle == null) {
            MyLocationStyle myLocationStyle2 = new MyLocationStyle();
            this.h = myLocationStyle2;
            myLocationStyle2.myLocationIcon(BitmapDescriptorFactory.fromAsset("location_map_gps_locked.png"));
            f();
            return;
        }
        if (myLocationStyle.getMyLocationIcon() == null || this.h.getMyLocationIcon().getBitmap() == null) {
            this.h.myLocationIcon(BitmapDescriptorFactory.fromAsset("location_map_gps_locked.png"));
        }
        f();
    }

    private void e() {
        Circle circle = this.g;
        if (circle != null) {
            try {
                this.e.removeGLOverlay(circle.getId());
            } catch (Throwable th) {
                Cdo.c(th, "MyLocationOverlay", "locationIconRemove");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            this.g = null;
        }
        Marker marker = this.f;
        if (marker != null) {
            marker.remove();
            this.f.destroy();
            this.f = null;
            bl blVar = this.l;
            if (blVar != null) {
                blVar.a((Marker) null);
            }
        }
    }

    public void a() {
        e();
        if (this.l != null) {
            b();
            this.l = null;
        }
    }

    private void f() {
        try {
            if (this.g == null) {
                y yVar = this.e;
                CircleOptions circleOptions = new CircleOptions();
                circleOptions.zIndex(1.0f);
                this.g = yVar.addCircle(circleOptions);
            }
            Circle circle = this.g;
            if (circle != null) {
                if (circle.getStrokeWidth() != this.h.getStrokeWidth()) {
                    this.g.setStrokeWidth(this.h.getStrokeWidth());
                }
                if (this.g.getFillColor() != this.h.getRadiusFillColor()) {
                    this.g.setFillColor(this.h.getRadiusFillColor());
                }
                if (this.g.getStrokeColor() != this.h.getStrokeColor()) {
                    this.g.setStrokeColor(this.h.getStrokeColor());
                }
                if (this.i != null) {
                    this.g.setCenter(this.i);
                }
                this.g.setRadius(this.j);
                this.g.setVisible(true);
            }
            if (this.f == null) {
                y yVar2 = this.e;
                MarkerOptions markerOptions = new MarkerOptions();
                markerOptions.visible(false);
                this.f = yVar2.addMarker(markerOptions);
            }
            Marker marker = this.f;
            if (marker != null) {
                marker.setAnchor(this.h.getAnchorU(), this.h.getAnchorV());
                if (this.f.getIcons() != null && this.f.getIcons().size() != 0) {
                    if (this.h.getMyLocationIcon() != null && !this.f.getIcons().get(0).equals(this.h.getMyLocationIcon())) {
                        this.f.setIcon(this.h.getMyLocationIcon());
                    }
                } else {
                    this.f.setIcon(this.h.getMyLocationIcon());
                }
                LatLng latLng = this.i;
                if (latLng != null) {
                    this.f.setPosition(latLng);
                    this.f.setVisible(true);
                }
            }
            c();
            bl blVar = this.l;
            if (blVar != null) {
                blVar.a(this.f);
            }
        } catch (Throwable th) {
            Cdo.c(th, "MyLocationOverlay", "myLocStyle");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public class a implements TypeEvaluator {
        public a() {
        }

        @Override // android.animation.TypeEvaluator
        public Object evaluate(float f, Object obj, Object obj2) {
            LatLng latLng = (LatLng) obj;
            LatLng latLng2 = (LatLng) obj2;
            double d = latLng.latitude;
            double d2 = f;
            double d3 = d + ((latLng2.latitude - d) * d2);
            double d4 = latLng.longitude;
            return new LatLng(d3, d4 + (d2 * (latLng2.longitude - d4)));
        }
    }

    public void a(int i) {
        a(i, false);
    }

    public void a(float f) {
        Marker marker = this.f;
        if (marker != null) {
            marker.setRotateAngle(f);
        }
    }

    private void b(float f) {
        if (!this.f5181t) {
            return;
        }
        float f2 = f % 360.0f;
        if (f2 > 180.0f) {
            f2 -= 360.0f;
        } else if (f2 < -180.0f) {
            f2 += 360.0f;
        }
        Marker marker = this.f;
        if (marker != null) {
            marker.setRotateAngle(-f2);
        }
    }

    public void a(boolean z) {
        Circle circle = this.g;
        if (circle != null && circle.isVisible() != z) {
            this.g.setVisible(z);
        }
        Marker marker = this.f;
        if (marker != null && marker.isVisible() != z) {
            this.f.setVisible(z);
        }
    }

    public void a(Location location) {
        if (location == null) {
            return;
        }
        MyLocationStyle myLocationStyle = this.h;
        if (myLocationStyle != null) {
            a(myLocationStyle.isMyLocationShowing());
            if (!this.h.isMyLocationShowing()) {
                return;
            }
        }
        this.i = new LatLng(location.getLatitude(), location.getLongitude());
        this.j = location.getAccuracy();
        if (this.f == null && this.g == null) {
            d();
        }
        Circle circle = this.g;
        if (circle != null) {
            try {
                double d = this.j;
                if (d != -1.0d) {
                    circle.setRadius(d);
                }
            } catch (Throwable th) {
                Cdo.c(th, "MyLocationOverlay", "setCentAndRadius");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        b(location.getBearing());
        if (!this.i.equals(this.f.getPosition())) {
            a(this.i);
        } else {
            c();
        }
    }

    public void a(MyLocationStyle myLocationStyle) {
        try {
            this.h = myLocationStyle;
            a(myLocationStyle.isMyLocationShowing());
            if (!this.h.isMyLocationShowing()) {
                bl blVar = this.l;
                if (blVar != null) {
                    blVar.a(false);
                }
                this.f5180m = this.h.getMyLocationType();
                return;
            }
            Marker marker = this.f;
            if (marker == null && this.g == null) {
                return;
            }
            bl blVar2 = this.l;
            if (blVar2 != null) {
                blVar2.a(marker);
            }
            d();
            a(this.h.getMyLocationType());
        } catch (Throwable th) {
            Cdo.c(th, "MyLocationOverlay", "setMyLocationStyle");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private void a(LatLng latLng) {
        LatLng position = this.f.getPosition();
        if (position == null) {
            position = new LatLng(0.0d, 0.0d);
        }
        if (this.a == null) {
            this.a = new a();
        }
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator == null) {
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new a(), position, latLng);
            this.b = valueAnimatorOfObject;
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, this.c);
            this.b.addUpdateListener(this.d);
            this.b.setDuration(1000L);
        } else {
            valueAnimator.setObjectValues(position, latLng);
            this.b.setEvaluator(this.a);
        }
        if (position.latitude == 0.0d && position.longitude == 0.0d) {
            this.b.setDuration(1L);
        } else {
            this.b.setDuration(1000L);
        }
        this.b.start();
    }

    public bc(y yVar, Context context) {
        Context applicationContext = context.getApplicationContext();
        this.k = applicationContext;
        this.e = yVar;
        this.l = new bl(applicationContext, yVar);
        a(1, true);
    }

    private void a(int i, boolean z) {
        this.f5180m = i;
        this.n = false;
        this.r = false;
        this.u = false;
        this.v = false;
        if (i != 1) {
            if (i == 2) {
                this.r = true;
                this.s = false;
                this.f5181t = true;
            }
        } else {
            this.r = true;
            this.s = true;
            this.f5181t = true;
        }
        if (this.l != null) {
            b();
        }
    }
}
