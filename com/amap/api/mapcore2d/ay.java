package com.amap.api.mapcore2d;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.amap.api.interfaces.IMarker;
import com.amap.api.maps2d.model.BitmapDescriptor;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.MarkerOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes41.dex */
public class ay implements ab {
    public static int a;
    public int b;
    public float c;
    public CopyOnWriteArrayList<BitmapDescriptor> d;
    public int e;
    public String f;
    public LatLng g;
    public LatLng h;
    public String i;
    public String j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5171m;
    public boolean n;
    public at o;
    public Object p;
    public boolean q;
    public a r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f5172t;
    public int u;
    public float v;
    public int w;

    public float g() {
        return this.k;
    }

    @Override // com.amap.api.mapcore2d.ac
    public int getAddIndex() {
        return this.w;
    }

    @Override // com.amap.api.interfaces.IMarker
    public Object getObject() {
        return this.p;
    }

    @Override // com.amap.api.interfaces.IMarker
    public int getPeriod() {
        return this.e;
    }

    @Override // com.amap.api.interfaces.IMarker
    public String getSnippet() {
        return this.j;
    }

    @Override // com.amap.api.interfaces.IMarker
    public String getTitle() {
        return this.i;
    }

    @Override // com.amap.api.interfaces.IMarker, com.amap.api.mapcore2d.ac
    public float getZIndex() {
        return this.v;
    }

    public float h() {
        return this.l;
    }

    @Override // com.amap.api.interfaces.IMarker
    public boolean isDraggable() {
        return this.f5171m;
    }

    @Override // com.amap.api.interfaces.IMarker
    public boolean isViewMode() {
        return this.s;
    }

    @Override // com.amap.api.interfaces.IMarker
    public boolean isVisible() {
        return this.n;
    }

    public ae e() {
        ae aeVarD = d();
        if (aeVarD == null) {
            return null;
        }
        return aeVarD;
    }

    @Override // com.amap.api.interfaces.IMarker
    public int hashCodeRemote() {
        return super.hashCode();
    }

    @Override // com.amap.api.interfaces.IMarker
    public boolean isInfoWindowShown() {
        return this.o.f(this);
    }

    @Override // com.amap.api.interfaces.IMarker
    public boolean remove() {
        return this.o.b(this);
    }

    public void c() {
        CopyOnWriteArrayList<BitmapDescriptor> copyOnWriteArrayList = this.d;
        if (copyOnWriteArrayList == null) {
            this.d = new CopyOnWriteArrayList<>();
        } else {
            copyOnWriteArrayList.clear();
        }
    }

    @Override // com.amap.api.interfaces.IMarker
    public String getId() {
        if (this.f == null) {
            this.f = a("Marker");
        }
        return this.f;
    }

    @Override // com.amap.api.interfaces.IMarker
    public void hideInfoWindow() {
        if (isInfoWindowShown()) {
            this.o.e(this);
        }
    }

    @Override // com.amap.api.interfaces.IMarker
    public void showInfoWindow() {
        if (!isVisible()) {
            return;
        }
        this.o.d(this);
    }

    @Override // com.amap.api.interfaces.IMarker
    public int getHeight() {
        if (f() != null) {
            return f().getHeight();
        }
        return 0;
    }

    @Override // com.amap.api.interfaces.IMarker
    public int getWidth() {
        if (f() != null) {
            return f().getWidth();
        }
        return 0;
    }

    @Override // com.amap.api.mapcore2d.ab
    public s b() {
        s sVar = new s();
        CopyOnWriteArrayList<BitmapDescriptor> copyOnWriteArrayList = this.d;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() != 0) {
            sVar.a = getWidth() * this.k;
            sVar.b = getHeight() * this.l;
        }
        return sVar;
    }

    public BitmapDescriptor f() {
        CopyOnWriteArrayList<BitmapDescriptor> copyOnWriteArrayList = this.d;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        if (copyOnWriteArrayList.size() == 0) {
            c();
            this.d.add(BitmapDescriptorFactory.defaultMarker());
        } else if (this.d.get(0) == null) {
            this.d.clear();
            return f();
        }
        return this.d.get(0);
    }

    @Override // com.amap.api.interfaces.IMarker
    public ArrayList<BitmapDescriptor> getIcons() {
        CopyOnWriteArrayList<BitmapDescriptor> copyOnWriteArrayList = this.d;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            ArrayList<BitmapDescriptor> arrayList = new ArrayList<>();
            Iterator<BitmapDescriptor> it = this.d.iterator();
            while (it.hasNext()) {
                BitmapDescriptor next = it.next();
                if (next != null) {
                    arrayList.add(next);
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // com.amap.api.interfaces.IMarker
    public LatLng getPosition() {
        if (this.s) {
            s sVar = new s();
            this.o.a.a(this.f5172t, this.u, sVar);
            return new LatLng(sVar.b, sVar.a);
        }
        return this.g;
    }

    @Override // com.amap.api.interfaces.IMarker
    public LatLng getRealPosition() {
        if (this.s) {
            s sVar = new s();
            this.o.a.a(this.f5172t, this.u, sVar);
            return new LatLng(sVar.b, sVar.a);
        }
        if (this.q) {
            return this.h;
        }
        return this.g;
    }

    public class a extends TransmitThread {
        public CallbackRunnable _d_p;

        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_amap_api_mapcore2d_ay$a_fork_by_async_run();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        public void com_amap_api_mapcore2d_ay$a_fork_by_async_run() {
            try {
                ThreadMethodProxy.setName(this, "MarkerThread");
                while (!ThreadMethodProxy.currentThread().isInterrupted() && ay.this.d != null && ay.this.d.size() > 1) {
                    if (ay.this.b != ay.this.d.size() - 1) {
                        ay.c(ay.this);
                    } else {
                        ay.this.b = 0;
                    }
                    ay.this.o.a().postInvalidate();
                    try {
                        Thread.sleep(ay.this.e * 250);
                    } catch (InterruptedException e) {
                        cm.a(e, "MarkerDelegateImp", "run");
                    }
                    if (ay.this.d == null) {
                        ThreadMethodProxy.currentThread().interrupt();
                    }
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }

        public a() {
        }
    }

    public ae d() {
        w wVar;
        if (getPosition() == null) {
            return null;
        }
        ae aeVar = new ae();
        try {
            if (this.q) {
                wVar = new w((int) (getRealPosition().latitude * 1000000.0d), (int) (getRealPosition().longitude * 1000000.0d));
            } else {
                wVar = new w((int) (getPosition().latitude * 1000000.0d), (int) (getPosition().longitude * 1000000.0d));
            }
            Point point = new Point();
            this.o.a().d().a(wVar, point);
            aeVar.a = point.x;
            aeVar.b = point.y;
            return aeVar;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return aeVar;
        }
    }

    @Override // com.amap.api.interfaces.IMarker
    public void destroy() {
        b bVar;
        CopyOnWriteArrayList<BitmapDescriptor> copyOnWriteArrayList;
        Bitmap bitmap;
        try {
            copyOnWriteArrayList = this.d;
        } catch (Exception e) {
            cm.a(e, "MarkerDelegateImp", "destroy");
        }
        if (copyOnWriteArrayList == null) {
            this.g = null;
            this.p = null;
            this.r = null;
            return;
        }
        Iterator<BitmapDescriptor> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            BitmapDescriptor next = it.next();
            if (next != null && (bitmap = next.getBitmap()) != null) {
                bitmap.recycle();
            }
        }
        this.d = null;
        this.g = null;
        this.p = null;
        this.r = null;
        at atVar = this.o;
        if (atVar != null && (bVar = atVar.a) != null) {
            bVar.postInvalidate();
        }
    }

    @Override // com.amap.api.mapcore2d.ab
    public Rect a() {
        ae aeVarE = e();
        if (aeVarE == null) {
            return new Rect(0, 0, 0, 0);
        }
        try {
            int width = getWidth();
            int height = getHeight();
            Rect rect = new Rect();
            if (this.c == 0.0f) {
                int i = aeVarE.b;
                float f = height;
                float f2 = this.l;
                rect.top = (int) (i - (f * f2));
                int i2 = aeVarE.a;
                float f3 = this.k;
                float f4 = width;
                rect.left = (int) (i2 - (f3 * f4));
                rect.bottom = (int) (i + (f * (1.0f - f2)));
                rect.right = (int) (i2 + ((1.0f - f3) * f4));
                return rect;
            }
            float f5 = width;
            float f6 = height;
            ae aeVarA = a((-this.k) * f5, (this.l - 1.0f) * f6);
            ae aeVarA2 = a((-this.k) * f5, this.l * f6);
            ae aeVarA3 = a((1.0f - this.k) * f5, this.l * f6);
            ae aeVarA4 = a((1.0f - this.k) * f5, (this.l - 1.0f) * f6);
            rect.top = aeVarE.b - Math.max(aeVarA.b, Math.max(aeVarA2.b, Math.max(aeVarA3.b, aeVarA4.b)));
            rect.left = aeVarE.a + Math.min(aeVarA.a, Math.min(aeVarA2.a, Math.min(aeVarA3.a, aeVarA4.a)));
            rect.bottom = aeVarE.b - Math.min(aeVarA.b, Math.min(aeVarA2.b, Math.min(aeVarA3.b, aeVarA4.b)));
            rect.right = aeVarE.a + Math.max(aeVarA.a, Math.max(aeVarA2.a, Math.max(aeVarA3.a, aeVarA4.a)));
            return rect;
        } catch (Throwable th) {
            cm.a(th, "MarkerDelegateImp", "getRect");
            return new Rect(0, 0, 0, 0);
        }
    }

    @Override // com.amap.api.mapcore2d.ac
    public void setAddIndex(int i) {
        this.w = i;
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setDraggable(boolean z) {
        this.f5171m = z;
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setObject(Object obj) {
        this.p = obj;
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setSnippet(String str) {
        this.j = str;
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setTitle(String str) {
        this.i = str;
    }

    public static /* synthetic */ int c(ay ayVar) {
        int i = ayVar.b;
        ayVar.b = i + 1;
        return i;
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setZIndex(float f) {
        this.v = f;
        this.o.d();
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setPeriod(int i) {
        if (i <= 1) {
            this.e = 1;
        } else {
            this.e = i;
        }
    }

    public static String a(String str) {
        a++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(a);
        return StringBuilderCache.release(sb);
    }

    @Override // com.amap.api.interfaces.IMarker
    public boolean equalsRemote(IMarker iMarker) {
        if (iMarker != null) {
            if (equals(iMarker) || iMarker.getId().equals(getId())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setVisible(boolean z) {
        this.n = z;
        if (!z && isInfoWindowShown()) {
            this.o.e(this);
        }
        this.o.a().postInvalidate();
    }

    @Override // com.amap.api.mapcore2d.ab
    public void a(LatLng latLng) {
        if (this.q) {
            this.h = latLng;
        } else {
            this.g = latLng;
        }
        try {
            Point screenLocation = this.o.a().getAMapProjection().toScreenLocation(latLng);
            this.f5172t = screenLocation.x;
            this.u = screenLocation.y;
        } catch (Throwable th) {
            cm.a(th, "MarkerDelegateImp", "setOffSetPosition");
        }
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setIcon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor != null) {
            try {
                CopyOnWriteArrayList<BitmapDescriptor> copyOnWriteArrayList = this.d;
                if (copyOnWriteArrayList != null) {
                    copyOnWriteArrayList.clear();
                    this.d.add(bitmapDescriptor);
                    if (isInfoWindowShown()) {
                        this.o.e(this);
                        this.o.d(this);
                    }
                    this.o.a().postInvalidate();
                }
            } catch (Throwable th) {
                cm.a(th, "MarkerDelegateImp", "setIcon");
            }
        }
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setIcons(ArrayList<BitmapDescriptor> arrayList) {
        if (arrayList == null) {
            return;
        }
        a(arrayList);
        if (this.r == null) {
            a aVar = new a();
            this.r = aVar;
            ThreadMethodProxy.start(aVar);
        }
        if (isInfoWindowShown()) {
            this.o.e(this);
            this.o.d(this);
        }
        this.o.a().postInvalidate();
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setPosition(LatLng latLng) {
        if (latLng == null) {
            return;
        }
        if (this.q) {
            try {
                double[] dArrA = fy.a(latLng.longitude, latLng.latitude);
                this.h = new LatLng(dArrA[1], dArrA[0]);
            } catch (Exception e) {
                cm.a(e, "MarkerDelegateImp", "setPosition");
                this.h = latLng;
            }
        }
        this.s = false;
        this.g = latLng;
        this.o.a().postInvalidate();
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setRotateAngle(float f) {
        this.c = (((-f) % 360.0f) + 360.0f) % 360.0f;
        if (isInfoWindowShown()) {
            this.o.e(this);
            this.o.d(this);
        }
        this.o.a().postInvalidate();
    }

    public void a(ArrayList<BitmapDescriptor> arrayList) {
        try {
            c();
            if (arrayList != null) {
                Iterator<BitmapDescriptor> it = arrayList.iterator();
                while (it.hasNext()) {
                    BitmapDescriptor next = it.next();
                    if (next != null) {
                        this.d.add(next.m192clone());
                    }
                }
                if (arrayList.size() > 1 && this.r == null) {
                    a aVar = new a();
                    this.r = aVar;
                    ThreadMethodProxy.start(aVar);
                }
            }
            this.o.a().postInvalidate();
        } catch (Throwable th) {
            cm.a(th, "MarkerDelegateImp", "setBitmapDescriptor");
        }
    }

    private void a(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor != null) {
            c();
            this.d.add(bitmapDescriptor.m192clone());
        }
        this.o.a().postInvalidate();
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setPositionByPixels(int i, int i2) {
        this.f5172t = i;
        this.u = i2;
        this.s = true;
        if (isInfoWindowShown()) {
            showInfoWindow();
        }
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setAnchor(float f, float f2) {
        if (this.k == f && this.l == f2) {
            return;
        }
        this.k = f;
        this.l = f2;
        if (isInfoWindowShown()) {
            this.o.e(this);
            this.o.d(this);
        }
        this.o.a().postInvalidate();
    }

    public ay(MarkerOptions markerOptions, at atVar) {
        this.e = 20;
        this.k = 0.5f;
        this.l = 1.0f;
        this.n = true;
        this.o = atVar;
        this.q = markerOptions.isGps();
        this.v = markerOptions.getZIndex();
        if (markerOptions.getPosition() != null) {
            if (this.q) {
                try {
                    double[] dArrA = fy.a(markerOptions.getPosition().longitude, markerOptions.getPosition().latitude);
                    this.h = new LatLng(dArrA[1], dArrA[0]);
                } catch (Exception e) {
                    cm.a(e, "MarkerDelegateImp", "MarkerDelegateImp");
                    this.h = markerOptions.getPosition();
                }
            }
            this.g = markerOptions.getPosition();
        }
        this.k = markerOptions.getAnchorU();
        this.l = markerOptions.getAnchorV();
        this.n = markerOptions.isVisible();
        this.j = markerOptions.getSnippet();
        this.i = markerOptions.getTitle();
        this.f5171m = markerOptions.isDraggable();
        this.e = markerOptions.getPeriod();
        this.f = getId();
        a(markerOptions.getIcons());
        CopyOnWriteArrayList<BitmapDescriptor> copyOnWriteArrayList = this.d;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() == 0) {
            a(markerOptions.getIcon());
        }
    }

    @Override // com.amap.api.mapcore2d.ab
    public void a(Canvas canvas, y yVar) {
        ae aeVarE;
        Bitmap bitmap;
        if (this.n && getPosition() != null && f() != null) {
            if (isViewMode()) {
                aeVarE = new ae(this.f5172t, this.u);
            } else {
                aeVarE = e();
            }
            ArrayList<BitmapDescriptor> icons = getIcons();
            if (icons == null) {
                return;
            }
            if (icons.size() > 1) {
                bitmap = icons.get(this.b).getBitmap();
            } else if (icons.size() == 1) {
                bitmap = icons.get(0).getBitmap();
            } else {
                return;
            }
            if (bitmap != null && !bitmap.isRecycled()) {
                canvas.save();
                canvas.rotate(this.c, aeVarE.a, aeVarE.b);
                canvas.drawBitmap(bitmap, aeVarE.a - (g() * bitmap.getWidth()), aeVarE.b - (h() * bitmap.getHeight()), (Paint) null);
                canvas.restore();
            }
        }
    }

    private ae a(float f, float f2) {
        ae aeVar = new ae();
        double d = f;
        double d2 = (float) ((this.c * 3.141592653589793d) / 180.0d);
        double d3 = f2;
        aeVar.a = (int) ((Math.cos(d2) * d) + (Math.sin(d2) * d3));
        aeVar.b = (int) ((d3 * Math.cos(d2)) - (d * Math.sin(d2)));
        return aeVar;
    }
}
