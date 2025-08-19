package com.amap.api.mapcore2d;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.amap.api.interfaces.MapCameraMessage;
import com.amap.api.mapcore2d.au;
import com.amap.api.mapcore2d.az;
import com.amap.api.mapcore2d.bb;
import com.amap.api.mapcore2d.bm;
import com.amap.api.mapcore2d.l;
import com.amap.api.mapcore2d.n;
import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.CameraUpdate;
import com.amap.api.maps2d.LocationSource;
import com.amap.api.maps2d.Projection;
import com.amap.api.maps2d.UiSettings;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.Circle;
import com.amap.api.maps2d.model.CircleOptions;
import com.amap.api.maps2d.model.GroundOverlay;
import com.amap.api.maps2d.model.GroundOverlayOptions;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import com.amap.api.maps2d.model.Marker;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.maps2d.model.Polygon;
import com.amap.api.maps2d.model.PolygonOptions;
import com.amap.api.maps2d.model.Polyline;
import com.amap.api.maps2d.model.PolylineOptions;
import com.amap.api.maps2d.model.Text;
import com.amap.api.maps2d.model.TextOptions;
import com.amap.api.maps2d.model.TileOverlay;
import com.amap.api.maps2d.model.TileOverlayOptions;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes41.dex */
public class b extends View implements GestureDetector.OnDoubleTapListener, GestureDetector.OnGestureListener, bb.b, bm.a, l.a, n.a, y {
    public static int aH = Color.rgb(222, 215, 214);
    public static Paint aI = null;
    public static Bitmap aJ = null;
    public d A;
    public AMap.OnMyLocationChangeListener B;
    public boolean C;
    public bc D;
    public cd E;
    public bk F;
    public LocationSource G;
    public p H;
    public com.amap.api.mapcore2d.a I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f5174J;
    public boolean K;
    public AMap.OnCameraChangeListener L;
    public k M;
    public AMap.CancelableCallback N;

    /* renamed from: O, reason: collision with root package name */
    public av f5175O;
    public boolean P;
    public boolean Q;
    public View R;
    public AMap.OnInfoWindowClickListener S;
    public AMap.InfoWindowAdapter T;
    public ay U;
    public AMap.OnMarkerClickListener V;
    public Drawable W;
    public ah Z;
    public az a;
    public float aA;
    public float aB;
    public int aC;
    public int aD;
    public long aE;
    public int aF;
    public int aG;
    public int aK;
    public boolean aL;
    public a aM;
    public boolean aa;
    public boolean ab;
    public boolean ac;
    public AMap.OnMarkerDragListener ad;
    public AMap.OnMapTouchListener ae;
    public AMap.OnMapLongClickListener af;
    public AMap.OnMapLoadedListener ag;
    public AMap.OnMapClickListener ah;
    public boolean ai;
    public AMap.OnMapScreenShotListener aj;
    public Timer ak;
    public Thread al;
    public TimerTask am;
    public Handler an;
    public Handler ao;
    public Point ap;
    public GestureDetector aq;
    public bb.a ar;
    public ArrayList<GestureDetector.OnGestureListener> as;
    public ArrayList<bb.b> at;
    public Scroller au;
    public int av;
    public int aw;
    public Matrix ax;
    public float ay;
    public boolean az;
    public aq b;
    public float[] c;
    public boolean d;
    public as e;
    public ce f;
    public au g;
    public al h;
    public bu i;
    public at j;
    public final Handler k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public float f5176m;
    public Context n;
    public boolean o;
    public boolean p;
    public Marker q;
    public ab r;
    public final int[] s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5177t;
    public int u;
    public CameraUpdate v;
    public long w;
    public AMap.CancelableCallback x;
    public ap y;
    public Location z;

    public static abstract class a {
        public abstract void a(int i, int i2, int i3, int i4);
    }

    public static void com_amap_api_mapcore2d_ce_fork_by_sceneContext_setId(ce ceVar, int i) {
        ceVar.setId(i);
        SceneContextHookUtil.setViewInvokePoint(ceVar, "com.amap.api.mapcore2d.b.a()");
    }

    @Override // com.amap.api.mapcore2d.bb.b
    public boolean a(Matrix matrix) {
        return false;
    }

    @Override // com.amap.api.interfaces.IAMap
    public LatLngBounds getMapBounds() {
        return null;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_amap_api_mapcore2d_b_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public int q() {
        return 0;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setZOrderOnTop(boolean z) {
    }

    @Override // com.amap.api.mapcore2d.bm.a
    public void u() {
    }

    public static int m() {
        return aH;
    }

    @Override // com.amap.api.mapcore2d.y
    public az a() {
        return this.a;
    }

    public bc b() {
        return this.D;
    }

    public al c() {
        return this.h;
    }

    public boolean g() {
        return this.p;
    }

    @Override // com.amap.api.interfaces.IAMap
    public Handler getMainHandler() {
        return this.k;
    }

    @Override // com.amap.api.interfaces.IAMap
    public int getMapType() {
        return this.u;
    }

    @Override // com.amap.api.interfaces.IAMap
    public AMap.OnCameraChangeListener getOnCameraChangeListener() {
        return this.L;
    }

    @Override // com.amap.api.interfaces.IAMap
    public View getView() {
        return this.g;
    }

    public aq i() {
        return this.b;
    }

    @Override // com.amap.api.interfaces.IAMap
    public boolean isMyLocationEnabled() {
        return this.C;
    }

    public bb l() {
        return this.ar;
    }

    public float o() {
        return this.ay;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public float a(float f) {
        az.c cVar;
        az azVar = this.a;
        if (azVar == null || (cVar = azVar.c) == null) {
            return f;
        }
        if (f < cVar.b()) {
            f = this.a.c.b();
        }
        return f > ((float) this.a.c.a()) ? this.a.c.a() : f;
    }

    public void a(float f, Point point, boolean z, long j) {
        if (this.b == null || this.a == null) {
            return;
        }
        float zoomLevel = getZoomLevel();
        float fB = cm.b(zoomLevel + f);
        if (fB - zoomLevel <= 0.0f) {
            return;
        }
        new ae();
        ae aeVarF = F();
        if (point == null || aeVarF == null) {
            return;
        }
        ae aeVar = new ae();
        a(point.x, point.y, aeVar);
        int i = aeVarF.a - aeVar.a;
        int i2 = aeVarF.b - aeVar.b;
        double d = i;
        double d2 = f;
        int iPow = (int) ((d / Math.pow(2.0d, d2)) - d);
        double d3 = i2;
        int iPow2 = (int) ((d3 / Math.pow(2.0d, d2)) - d3);
        int i3 = aeVar.a + iPow;
        aeVarF.a = i3;
        int i4 = aeVar.b + iPow2;
        aeVarF.b = i4;
        w wVarB = this.a.h.b(new w(i4, i3, false));
        if (z) {
            this.b.a(fB, point.x, point.y, (int) j);
        } else {
            this.b.a(wVarB);
            l.a().b();
        }
    }

    public void a(ab abVar) {
        int i;
        int i2;
        AMap.InfoWindowAdapter infoWindowAdapter;
        if (abVar == null) {
            return;
        }
        if (abVar.getTitle() == null && abVar.getSnippet() == null) {
            return;
        }
        e();
        Marker marker = new Marker(abVar);
        AMap.InfoWindowAdapter infoWindowAdapter2 = this.T;
        if (infoWindowAdapter2 != null) {
            this.R = infoWindowAdapter2.getInfoWindow(marker);
        }
        try {
            if (this.W == null) {
                this.W = bd.a(this.n, "infowindow_bg2d.9.png");
            }
        } catch (Exception e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "showInfoWindow");
        }
        if (this.R == null && (infoWindowAdapter = this.T) != null) {
            this.R = infoWindowAdapter.getInfoContents(marker);
        }
        View view = this.R;
        if (view != null) {
            if (view.getBackground() == null) {
                this.R.setBackgroundDrawable(this.W);
            }
        } else {
            LinearLayout linearLayout = new LinearLayout(this.n);
            linearLayout.setBackgroundDrawable(this.W);
            TextView textView = new TextView(this.n);
            textView.setText(abVar.getTitle());
            textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            TextView textView2 = new TextView(this.n);
            textView2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            textView2.setText(abVar.getSnippet());
            linearLayout.setOrientation(1);
            linearLayout.addView(textView);
            linearLayout.addView(textView2);
            this.R = linearLayout;
        }
        ViewGroup.LayoutParams layoutParams = this.R.getLayoutParams();
        this.R.setDrawingCacheEnabled(true);
        this.R.setDrawingCacheQuality(0);
        s sVarB = abVar.b();
        if (layoutParams != null) {
            i = layoutParams.width;
            i2 = layoutParams.height;
        } else {
            i = -2;
            i2 = -2;
        }
        au.a aVar = new au.a(i, i2, abVar.getRealPosition(), (-((int) sVarB.a)) + (abVar.getWidth() / 2), (-((int) sVarB.b)) + 2, 81);
        this.U = (ay) abVar;
        au auVar = this.g;
        if (auVar != null) {
            auVar.addView(this.R, aVar);
        }
    }

    @Override // com.amap.api.mapcore2d.y
    public void a(int i, int i2) {
        cd cdVar = this.E;
        if (cdVar != null) {
            cdVar.a(i, i2, getMapWidth(), getMapHeight());
            this.E.postInvalidate();
            if (this.F.getVisibility() == 0) {
                this.F.postInvalidate();
            }
        }
    }

    private void a(Context context, AttributeSet attributeSet) {
        q.b = cq.c(context);
        this.n = context;
        try {
            this.al = new g(this.n, this);
            this.Z = new bi(this);
            setBackgroundColor(Color.rgb(222, 215, 214));
            n.a().a(this);
            l.a().a(this);
            this.I = new com.amap.api.mapcore2d.a(this);
            this.A = new d(this);
            this.M = new k(context);
            this.i = new bu(this.n, this);
            this.a = new az(this.n, this, q.j);
            this.i.a(true);
            az azVar = this.a;
            this.f5175O = azVar.h;
            this.b = new aq(azVar);
            this.h = new ca(this);
            this.f = new ce(this.n, this.b, this);
            this.g = new au(this.n, this);
            this.y = new ap(this.n, this.e, this);
            this.E = new cd(this.n, this);
            this.F = new bk(this.n, this);
            this.H = new p(this.n, this.e, this);
            this.j = new at(this.n, attributeSet, this);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            y();
            this.g.addView(this.i, layoutParams);
            this.g.addView(this.E, layoutParams);
            this.g.addView(this.F, layoutParams);
            this.g.addView(this.j, new au.a(layoutParams));
            this.g.addView(this.f, new au.a(-2, -2, new LatLng(0.0d, 0.0d), 0, 0, 83));
            this.g.addView(this.y, new au.a(-2, -2, new LatLng(0.0d, 0.0d), 0, 0, 83));
            try {
                if (!c().isMyLocationButtonEnabled()) {
                    this.y.setVisibility(8);
                }
            } catch (RemoteException e) {
                cm.a(e, "AMapDelegateImpGLSurfaceView", "initEnviornment");
            }
            this.H.setVisibility(8);
            this.g.addView(this.H, new au.a(-2, -2, new LatLng(0.0d, 0.0d), 0, 0, 51));
            this.D = new bc(this, this.n);
            com_amap_api_mapcore2d_ce_fork_by_sceneContext_setId(this.f, h.a);
            ThreadMethodProxy.setName(this.al, "AuthThread");
            ThreadMethodProxy.start(this.al);
            if (this.ak == null) {
                PthreadTimer pthreadTimer = new PthreadTimer("i/mapcore2d/b");
                this.ak = pthreadTimer;
                pthreadTimer.schedule(this.am, ImSdkSlowDbOpCostLimitSettings.DEFAULT, 1000L);
            }
            this.G = new c(this.n);
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "initEnviornment");
        }
    }

    public void a(boolean z) {
        if (j() == z || this.a == null) {
            return;
        }
        if (!z) {
            a().e.a(a().e.h, false);
            a().e.a(a().e.g, true);
            a().c.a(false, false);
            return;
        }
        if (a().e.b(a().e.h) != null) {
            a().e.a(a().e.h, true);
            a().c.a(false, false);
            return;
        }
        an anVar = new an(this.f5175O);
        anVar.q = new bv(this.a, anVar);
        anVar.j = new cb() { // from class: com.amap.api.mapcore2d.b.4
            @Override // com.amap.api.mapcore2d.cb
            public String a(int i, int i2, int i3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(ax.a().e());
                sb.append("/appmaptile?z=");
                sb.append(i3);
                sb.append("&x=");
                sb.append(i);
                sb.append("&y=");
                sb.append(i2);
                sb.append("&lang=zh_cn&size=1&scale=1&style=6");
                return StringBuilderCache.release(sb);
            }
        };
        anVar.b = a().e.h;
        anVar.e = true;
        anVar.a(true);
        anVar.f = true;
        anVar.c = q.c;
        anVar.d = q.d;
        a().e.a(anVar, this.n);
        a().e.a(a().e.h, true);
        a().c.a(false, false);
    }

    public void b(boolean z) {
        if (z == k() || this.a == null) {
            return;
        }
        String str = a().e.i;
        if (!z) {
            a().e.a(str, false);
            a().c.a(false, false);
            return;
        }
        if (a().e.b(str) != null) {
            a().e.a(str, true);
            a().c.a(false, false);
            return;
        }
        an anVar = new an(this.f5175O);
        anVar.q = new bv(this.a, anVar);
        anVar.g = true;
        anVar.i = 120000L;
        anVar.j = new cb() { // from class: com.amap.api.mapcore2d.b.5
            @Override // com.amap.api.mapcore2d.cb
            public String a(int i, int i2, int i3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(ax.a().c());
                sb.append("/trafficengine/mapabc/traffictile?v=w2.61&zoom=");
                sb.append(17 - i3);
                sb.append("&x=");
                sb.append(i);
                sb.append("&y=");
                sb.append(i2);
                return StringBuilderCache.release(sb);
            }
        };
        anVar.b = str;
        anVar.e = false;
        anVar.a(true);
        anVar.f = false;
        anVar.c = 18;
        anVar.d = 9;
        a().e.a(anVar, getContext());
        a().e.a(str, true);
        a().c.a(false, false);
    }

    private void a(MotionEvent motionEvent) {
        if (!this.ab || this.r == null || this.q == null) {
            return;
        }
        int x = (int) motionEvent.getX();
        int y = (int) (motionEvent.getY() - 60.0f);
        s sVar = new s();
        a(x, y, sVar);
        LatLng latLng = new LatLng(sVar.b, sVar.a);
        ab abVar = this.r;
        if (abVar == null || !abVar.isDraggable()) {
            return;
        }
        this.r.a(latLng);
        AMap.OnMarkerDragListener onMarkerDragListener = this.ad;
        if (onMarkerDragListener != null) {
            onMarkerDragListener.onMarkerDrag(this.q);
        }
    }

    private void a(Context context) {
        this.ap = null;
        this.aq = new GestureDetector(context, this);
        this.ar = bb.a(context, this);
        this.au = new Scroller(context);
        new DisplayMetrics();
        DisplayMetrics displayMetrics = context.getApplicationContext().getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        this.aC = i;
        int i2 = displayMetrics.heightPixels;
        this.aD = i2;
        this.av = i / 2;
        this.aw = i2 / 2;
    }

    @Override // com.amap.api.mapcore2d.bb.b
    public boolean a(float f, PointF pointF) {
        az.a aVar;
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "onScale");
        }
        az azVar = this.a;
        if (azVar != null && (aVar = azVar.e) != null) {
            aVar.c = false;
        }
        r();
        a(f, pointF, this.aA, this.aB);
        this.az = false;
        postInvalidateDelayed(8L);
        this.a.a(true);
        return true;
    }

    @Override // com.amap.api.mapcore2d.bb.b
    public boolean b(float f, PointF pointF) {
        this.az = false;
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "endScale");
        }
        l.a().b();
        return true;
    }

    @Override // com.amap.api.mapcore2d.bb.b
    public boolean a(PointF pointF) {
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "startScale");
        }
        try {
            if (!c().isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e2) {
            cm.a(e2, "AMapDelegateImpGLSurfaceView", "startScale");
        }
        az azVar = this.a;
        if (azVar != null && azVar.e != null) {
            azVar.a(this.p);
            this.a.e.a(true);
            this.a.e.c = true;
        }
        this.az = true;
        return true;
    }

    private void a(float f, PointF pointF, float f2, float f3) {
        az.c cVar;
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "doScale");
        }
        az azVar = this.a;
        if (azVar == null || (cVar = azVar.c) == null) {
            return;
        }
        this.aK = 2;
        int iC = cVar.c() / 2;
        int iD = this.a.c.d() / 2;
        float fA = a((float) (this.a.c.e() + (Math.log(f) / Math.log(2.0d))));
        if (fA != this.a.c.e()) {
            float[] fArr = this.c;
            float f4 = fArr[1];
            fArr[0] = f4;
            fArr[1] = fA;
            if (f4 != fA) {
                w wVarA = this.a.b.a(iC, iD);
                this.a.c.a(fA);
                this.a.c.a(wVarA);
                D();
            }
        }
    }

    public PointF b(PointF pointF) {
        PointF pointF2 = new PointF();
        int width = getWidth();
        int height = getHeight();
        int i = width >> 1;
        float f = pointF.x - i;
        int i2 = height >> 1;
        double d = pointF.y - i2;
        double d2 = f;
        double dAtan2 = Math.atan2(d, d2);
        double dSqrt = Math.sqrt(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d));
        double dQ = dAtan2 - ((q() * 3.141592653589793d) / 180.0d);
        pointF2.x = (float) ((Math.cos(dQ) * dSqrt) + i);
        pointF2.y = (float) ((dSqrt * Math.sin(dQ)) + i2);
        return pointF2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, CameraPosition cameraPosition) {
        if (this.L != null && this.M.a() && isEnabled()) {
            if (cameraPosition == null) {
                try {
                    cameraPosition = getCameraPosition();
                } catch (RemoteException e) {
                    cm.a(e, "AMapDelegateImpGLSurfaceView", "cameraChangeFinish");
                }
            }
            try {
                this.L.onCameraChangeFinish(cameraPosition);
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.amap.api.mapcore2d.y
    public void a(int i, int i2, s sVar) {
        PointF pointF = new PointF(i, i2);
        av avVar = this.f5175O;
        w wVarA = avVar.a(pointF, avVar.l, avVar.n, avVar.k, avVar.o);
        if (sVar != null) {
            double dA = r.a(wVarA.b());
            double dA2 = r.a(wVarA.a());
            sVar.b = dA;
            sVar.a = dA2;
        }
    }

    private void a(int i, int i2, ae aeVar) {
        getZoomLevel();
        PointF pointF = new PointF(i, i2);
        av avVar = this.f5175O;
        w wVarA = avVar.a(pointF, avVar.l, avVar.n, avVar.k, avVar.o);
        if (aeVar != null) {
            aeVar.a = (int) wVarA.e();
            aeVar.b = (int) wVarA.f();
        }
    }

    @Override // com.amap.api.mapcore2d.y
    public void a(double d, double d2, s sVar) {
        getZoomLevel();
        w wVar = new w((int) r.a(d), (int) r.a(d2));
        av avVar = this.f5175O;
        PointF pointFB = avVar.b(wVar, avVar.l, avVar.n, avVar.k);
        if (sVar != null) {
            sVar.a = pointFB.x;
            sVar.b = pointFB.y;
        }
    }

    @Override // com.amap.api.mapcore2d.y
    public void a(double d, double d2, ae aeVar) {
        av avVar = this.f5175O;
        if (avVar == null) {
            return;
        }
        w wVarB = avVar.b(new w((int) (d * 1000000.0d), (int) (d2 * 1000000.0d)));
        aeVar.a = wVarB.a();
        aeVar.b = wVarB.b();
    }

    public void a(MapCameraMessage mapCameraMessage, boolean z, long j) {
        int i;
        int i2;
        float fFloatValue;
        if (this.b == null) {
            return;
        }
        try {
            LatLngBounds latLngBounds = mapCameraMessage.bounds;
            if (latLngBounds == null || latLngBounds.northeast == null || latLngBounds.southwest == null) {
                return;
            }
            if (mapCameraMessage.width == 0) {
                mapCameraMessage.width = this.a.c.c();
            }
            if (mapCameraMessage.height == 0) {
                mapCameraMessage.height = this.a.c.d();
            }
            LatLng latLng = latLngBounds.northeast;
            double d = latLng.latitude * 1000000.0d;
            LatLng latLng2 = latLngBounds.southwest;
            float f = (float) (d - (latLng2.latitude * 1000000.0d));
            float f2 = (float) ((latLng.longitude * 1000000.0d) - (latLng2.longitude * 1000000.0d));
            if (f == 0.0f) {
                f = 1.0f;
            }
            if (f2 == 0.0f) {
                f2 = 1.0f;
            }
            float f3 = f;
            Pair<Float, Boolean> pairA = this.b.a(f3, f2, mapCameraMessage.width, mapCameraMessage.height, mapCameraMessage.paddingLeft + mapCameraMessage.paddingRight, mapCameraMessage.paddingTop + mapCameraMessage.paddingBottom);
            if (pairA != null) {
                fFloatValue = ((Float) pairA.first).floatValue();
                ((Boolean) pairA.second).booleanValue();
                ae aeVar = new ae();
                LatLng latLng3 = latLngBounds.northeast;
                b(latLng3.latitude, latLng3.longitude, aeVar);
                ae aeVar2 = new ae();
                LatLng latLng4 = latLngBounds.southwest;
                b(latLng4.latitude, latLng4.longitude, aeVar2);
                int iAbs = Math.abs(aeVar.a - aeVar2.a);
                int iAbs2 = Math.abs(aeVar2.b - aeVar.b);
                if (iAbs2 == 0) {
                    iAbs2 = 1;
                }
                if (iAbs == 0) {
                    iAbs = 1;
                }
                int iA = (int) a(getZoomLevel(), fFloatValue, iAbs);
                int iA2 = (int) a(getZoomLevel(), fFloatValue, iAbs2);
                LatLng latLng5 = latLngBounds.southwest;
                i = (int) ((latLng5.latitude * 1000000.0d) + ((((mapCameraMessage.paddingTop - mapCameraMessage.paddingBottom) + iA2) * f) / (iA2 * 2)));
                i2 = (int) ((latLng5.longitude * 1000000.0d) + ((((mapCameraMessage.paddingRight - mapCameraMessage.paddingLeft) + iA) * f2) / (iA * 2)));
            } else {
                LatLng latLng6 = latLngBounds.northeast;
                double d2 = latLng6.latitude * 1000000.0d;
                LatLng latLng7 = latLngBounds.southwest;
                i = (int) ((d2 + (latLng7.latitude * 1000000.0d)) / 2.0d);
                i2 = (int) (((latLng6.longitude * 1000000.0d) + (latLng7.longitude * 1000000.0d)) / 2.0d);
                fFloatValue = -1.0f;
            }
            w wVar = new w(i, i2);
            if (z) {
                this.b.a(wVar, (int) j);
            } else {
                this.b.a(wVar);
            }
            if (fFloatValue != -1.0f) {
                this.b.c(fFloatValue);
            }
        } catch (Exception e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "newLatLngBoundsWithSize");
        }
    }

    public Point f() {
        return this.E.d();
    }

    @Override // com.amap.api.interfaces.IAMap
    public Projection getAMapProjection() {
        return new Projection(this.Z);
    }

    @Override // com.amap.api.interfaces.IAMap
    public UiSettings getAMapUiSettings() {
        return new UiSettings(this.h);
    }

    @Override // com.amap.api.interfaces.IAMap
    public int getLogoPosition() {
        return this.E.a();
    }

    @Override // com.amap.api.interfaces.IAMap
    public boolean isTrafficEnabled() {
        return k();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return super.onSaveInstanceState();
    }

    public void p() {
        this.aA = 0.0f;
        this.aB = 0.0f;
    }

    public void r() {
        this.k.sendEmptyMessage(10);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void removecache() {
        removecache(null);
    }

    public void s() {
        this.k.sendEmptyMessage(15);
    }

    @Override // com.amap.api.mapcore2d.l.a
    public void v() {
        this.k.sendEmptyMessage(17);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void AMapInvalidate() {
        postInvalidate();
        this.g.postInvalidate();
    }

    @Override // com.amap.api.mapcore2d.y
    public bh d() {
        az azVar = this.a;
        if (azVar == null) {
            return null;
        }
        return azVar.b;
    }

    @Override // com.amap.api.interfaces.IAMap
    public int getMapHeight() {
        az.c cVar;
        az azVar = this.a;
        if (azVar != null && (cVar = azVar.c) != null) {
            return cVar.d();
        }
        return 0;
    }

    @Override // com.amap.api.interfaces.IAMap
    public int getMapWidth() {
        az.c cVar;
        az azVar = this.a;
        if (azVar != null && (cVar = azVar.c) != null) {
            return cVar.c();
        }
        return 0;
    }

    @Override // com.amap.api.interfaces.IAMap
    public Location getMyLocation() {
        d dVar;
        if (this.G != null && (dVar = this.A) != null) {
            return dVar.a;
        }
        return null;
    }

    public w h() {
        az.c cVar;
        az azVar = this.a;
        if (azVar != null && (cVar = azVar.c) != null) {
            return cVar.f();
        }
        return null;
    }

    @Override // com.amap.api.mapcore2d.n.a
    public void t() {
        AMap.CancelableCallback cancelableCallback = this.N;
        if (cancelableCallback != null) {
            cancelableCallback.onCancel();
            this.N = null;
        }
    }

    private void B() {
        Point point = this.ap;
        if (point == null) {
            return;
        }
        int i = point.x;
        int i2 = this.aF;
        int i3 = point.y;
        int i4 = this.aG;
        int i5 = i3 - i4;
        point.x = i2;
        point.y = i4;
        this.b.d(i - i2, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LatLng E() {
        if (h() == null) {
            return null;
        }
        return new LatLng(r.a(r2.b()), r.a(r2.a()));
    }

    private ae F() {
        w wVarH = h();
        if (wVarH == null) {
            return null;
        }
        ae aeVar = new ae();
        aeVar.a = (int) wVarH.e();
        aeVar.b = (int) wVarH.f();
        return aeVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        try {
            if (this.v != null) {
                animateCameraWithDurationAndCallback(this.v, this.w, this.x);
                this.v = null;
                this.w = 0L;
                this.x = null;
            }
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "handleUnHandleMessage");
        }
    }

    private void y() {
        a(this.n);
        this.g.addView(this, 0, new ViewGroup.LayoutParams(-1, -1));
    }

    private void z() {
        this.a.a();
        aq aqVar = this.b;
        if (aqVar != null) {
            aqVar.b(true);
            this.b.e();
        }
        this.b = null;
        this.a = null;
    }

    @Override // com.amap.api.interfaces.IAMap
    public CameraPosition getCameraPosition() {
        LatLng latLngE = E();
        if (latLngE == null) {
            return null;
        }
        float zoomLevel = getZoomLevel();
        CameraPosition.Builder builder = CameraPosition.builder();
        builder.target(latLngE);
        builder.zoom(zoomLevel);
        return builder.build();
    }

    @Override // com.amap.api.interfaces.IAMap
    public List<Marker> getMapScreenMarkers() {
        if (!cm.a(getWidth(), getHeight())) {
            return new ArrayList();
        }
        return this.j.g();
    }

    @Override // com.amap.api.interfaces.IAMap
    public float getMaxZoomLevel() {
        int iA;
        az.c cVar;
        az azVar = this.a;
        if (azVar != null && (cVar = azVar.c) != null) {
            iA = cVar.a();
        } else {
            iA = q.c;
        }
        return iA;
    }

    @Override // com.amap.api.interfaces.IAMap
    public float getMinZoomLevel() {
        int iB;
        az.c cVar;
        az azVar = this.a;
        if (azVar != null && (cVar = azVar.c) != null) {
            iB = cVar.b();
        } else {
            iB = q.d;
        }
        return iB;
    }

    @Override // com.amap.api.interfaces.IAMap
    public float getZoomLevel() {
        az.c cVar;
        az azVar = this.a;
        float fE = 0.0f;
        if (azVar != null && (cVar = azVar.c) != null) {
            try {
                fE = cVar.e();
                return fE;
            } catch (Exception e) {
                cm.a(e, "AMapDelegateImpGLSurfaceView", "getZoomLevel");
            }
        }
        return fE;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void onPause() {
        az.b bVar;
        az azVar = this.a;
        if (azVar != null && (bVar = azVar.d) != null) {
            bVar.d();
        }
        bu buVar = this.i;
        if (buVar != null) {
            buVar.d();
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void onResume() {
        az.b bVar;
        az azVar = this.a;
        if (azVar != null && (bVar = azVar.d) != null) {
            bVar.c();
        }
        bu buVar = this.i;
        if (buVar != null) {
            buVar.e();
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void redrawInfoWindow() {
        View view = this.R;
        if (view != null && this.U != null) {
            au.a aVar = (au.a) view.getLayoutParams();
            if (aVar != null) {
                aVar.b = this.U.getRealPosition();
            }
            this.g.a();
        }
    }

    /* renamed from: com.amap.api.mapcore2d.b$b, reason: collision with other inner class name */
    public class RunnableC0043b implements Runnable {
        public CallbackRunnable _d_p;
        public Context b;
        public AMap.OnCacheRemoveListener c;

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    cm.a(new File(cm.b(this.b)));
                    AMap.OnCacheRemoveListener onCacheRemoveListener = this.c;
                    if (onCacheRemoveListener != null) {
                        onCacheRemoveListener.onRemoveCacheFinish(true);
                    }
                } catch (Throwable th) {
                    try {
                        Cdo.c(th, "AMapDelegateImpGLSurfaceView", "RemoveCacheRunnable");
                        AMap.OnCacheRemoveListener onCacheRemoveListener2 = this.c;
                        if (onCacheRemoveListener2 != null) {
                            onCacheRemoveListener2.onRemoveCacheFinish(false);
                        }
                    } catch (Throwable th2) {
                        try {
                            AMap.OnCacheRemoveListener onCacheRemoveListener3 = this.c;
                            if (onCacheRemoveListener3 != null) {
                                onCacheRemoveListener3.onRemoveCacheFinish(true);
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
            }
        }

        public RunnableC0043b(Context context, AMap.OnCacheRemoveListener onCacheRemoveListener) {
            this.b = context;
            this.c = onCacheRemoveListener;
        }
    }

    private void A() {
        if (this.P) {
            this.P = false;
        }
        if (this.ac) {
            this.ac = false;
            m mVarA = m.a();
            mVarA.isChangeFinished = true;
            this.e.a(mVarA);
        }
        if (this.Q) {
            this.Q = false;
            m mVarA2 = m.a();
            mVarA2.isChangeFinished = true;
            this.e.a(mVarA2);
        }
        this.ab = false;
        Marker marker = this.q;
        if (marker != null) {
            AMap.OnMarkerDragListener onMarkerDragListener = this.ad;
            if (onMarkerDragListener != null) {
                onMarkerDragListener.onMarkerDragEnd(marker);
            }
            this.q = null;
            this.r = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CameraPosition C() {
        if (h() == null) {
            return null;
        }
        return CameraPosition.fromLatLngZoom(new LatLng(r1.b() / 1000000.0d, r1.a() / 1000000.0d), getZoomLevel());
    }

    public static synchronized Paint n() {
        if (aI == null) {
            Paint paint = new Paint();
            aI = paint;
            paint.setColor(-7829368);
            aI.setAlpha(90);
            aI.setPathEffect(new DashPathEffect(new float[]{2.0f, 2.5f}, 1.0f));
        }
        return aI;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void clear() {
        try {
            e();
            az azVar = this.a;
            if (azVar == null) {
                return;
            }
            azVar.f.a();
            this.j.c();
            this.i.b();
            bc bcVar = this.D;
            if (bcVar != null) {
                bcVar.a();
            }
            postInvalidate();
        } catch (Exception e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "clear");
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "clear");
        }
    }

    public void e() {
        View view = this.R;
        if (view != null) {
            view.clearFocus();
            this.R.destroyDrawingCache();
            au auVar = this.g;
            if (auVar != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(auVar, this.R);
            }
            Drawable background = this.R.getBackground();
            if (background != null) {
                background.setCallback(null);
            }
            this.R = null;
        }
        this.U = null;
    }

    @Override // com.amap.api.interfaces.IAMap
    public float getScalePerPixel() {
        int width = getWidth();
        s sVar = new s();
        s sVar2 = new s();
        a(0, 0, sVar);
        a(width, 0, sVar2);
        return (float) (cm.a(new LatLng(sVar.b, sVar.a), new LatLng(sVar2.b, sVar2.a)) / width);
    }

    public boolean j() {
        an anVarB;
        az azVar = this.a;
        if (azVar == null || azVar.e == null || (anVarB = a().e.b(a().e.h)) == null) {
            return false;
        }
        return anVarB.a();
    }

    public boolean k() {
        if (a() == null) {
            return false;
        }
        an anVarB = a().e.b(a().e.i);
        if (anVarB == null) {
            return false;
        }
        return anVarB.a();
    }

    @Override // com.amap.api.interfaces.IAMap
    public void stopAnimation() {
        if (this.b == null) {
            return;
        }
        if (!this.M.a()) {
            this.M.a(true);
            l.a().b();
            AMap.CancelableCallback cancelableCallback = this.N;
            if (cancelableCallback != null) {
                cancelableCallback.onCancel();
            }
            this.N = null;
        }
        this.b.b(true);
    }

    private void x() throws SecurityException {
        for (Method method : View.class.getMethods()) {
            if (method != null && method.getName().equals("setLayerType")) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, new Object[]{Integer.valueOf(View.class.getField("LAYER_TYPE_SOFTWARE").getInt(null)), null});
                    return;
                } catch (Exception e) {
                    cm.a(e, "AMapDelegateImpGLSurfaceView", "setLayerType");
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.au.computeScrollOffset() && this.au.isFinished()) {
            int currX = this.au.getCurrX() - this.av;
            int currY = this.au.getCurrY() - this.aw;
            this.av = this.au.getCurrX();
            this.aw = this.au.getCurrY();
            az azVar = this.a;
            az.d dVar = azVar.b;
            Point point = azVar.h.n;
            w wVarA = dVar.a(point.x + currX, point.y + currY);
            if (this.au.isFinished()) {
                l.a().b();
                if (this.L != null) {
                    a(true, C());
                }
                this.a.c.a(false, false);
                return;
            }
            this.a.c.b(wVarA);
            return;
        }
        super.computeScroll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void D() {
        /*
            r10 = this;
            com.amap.api.mapcore2d.bk r0 = r10.F
            if (r0 != 0) goto L5
            return
        L5:
            float r1 = r10.f5176m
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L37
            int r5 = r10.getWidth()
            int r4 = r10.getHeight()
            android.content.Context r0 = r10.n
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r3 = r0.densityDpi
            r2 = 120(0x78, float:1.68E-43)
            if (r3 <= r2) goto L5b
            r0 = 160(0xa0, float:2.24E-43)
            r1 = 480(0x1e0, float:6.73E-43)
            if (r3 > r0) goto L3e
            int r0 = java.lang.Math.max(r5, r4)
            if (r0 > r1) goto L5b
        L31:
            float r1 = (float) r2
            r0 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 / r0
            r10.f5176m = r1
        L37:
            com.amap.api.maps2d.model.LatLng r0 = r10.E()
            if (r0 != 0) goto L5e
            return
        L3e:
            r0 = 240(0xf0, float:3.36E-43)
            if (r3 > r0) goto L50
            int r1 = java.lang.Math.min(r5, r4)
            r0 = 1000(0x3e8, float:1.401E-42)
            if (r1 < r0) goto L4d
            r2 = 60
            goto L31
        L4d:
            r2 = 70
            goto L31
        L50:
            r0 = 320(0x140, float:4.48E-43)
            r2 = 50
            if (r3 <= r0) goto L31
            if (r3 <= r1) goto L31
            r2 = 40
            goto L31
        L5b:
            r2 = 100
            goto L31
        L5e:
            float r9 = r10.getZoomLevel()
            float r8 = r10.f5176m
            double r2 = r0.latitude
            r6 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r2 = r2 * r6
            r0 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r2 = r2 / r0
            double r2 = java.lang.Math.cos(r2)
            r4 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r2 = r2 * r4
            double r2 = r2 * r6
            r0 = 4708606483430899712(0x415854a640000000, double:6378137.0)
            double r2 = r2 * r0
            double r0 = (double) r9
            double r4 = java.lang.Math.pow(r4, r0)
            r0 = 4643211215818981376(0x4070000000000000, double:256.0)
            double r4 = r4 * r0
            double r2 = r2 / r4
            float r0 = (float) r2
            double r6 = (double) r0
            int[] r1 = r10.s
            int r0 = (int) r9
            r5 = r1[r0]
            double r3 = (double) r5
            double r0 = (double) r8
            double r6 = r6 * r0
            double r3 = r3 / r6
            int r2 = (int) r3
            java.lang.String r1 = com.amap.api.mapcore2d.cm.a(r5)
            com.amap.api.mapcore2d.bk r0 = r10.F
            r0.a(r2)
            com.amap.api.mapcore2d.bk r0 = r10.F
            r0.a(r1)
            com.amap.api.mapcore2d.bk r0 = r10.F
            r0.postInvalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.b.D():void");
    }

    @Override // com.amap.api.interfaces.IAMap
    public void destroy() {
        try {
            Timer timer = this.ak;
            if (timer != null) {
                timer.cancel();
                this.ak = null;
            }
            TimerTask timerTask = this.am;
            if (timerTask != null) {
                timerTask.cancel();
                this.am = null;
            }
            Handler handler = this.ao;
            if (handler != null) {
                QmiHandler.removeCallbacksAndMessages2(handler, null);
            }
            Handler handler2 = this.k;
            if (handler2 != null) {
                QmiHandler.removeCallbacksAndMessages2(handler2, null);
            }
            Thread thread = this.al;
            if (thread != null) {
                thread.interrupt();
                this.al = null;
            }
            LocationSource locationSource = this.G;
            if (locationSource != null) {
                locationSource.deactivate();
                this.G = null;
            }
            n.a().b(this);
            bm.a().a(this);
            l.a().b(this);
            this.f.a();
            this.F.a();
            this.E.b();
            this.y.a();
            this.H.a();
            this.a.f.b();
            this.j.f();
            Drawable drawable = this.W;
            if (drawable != null) {
                drawable.setCallback(null);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.g);
            e();
            bu buVar = this.i;
            if (buVar != null) {
                buVar.f();
            }
            az azVar = this.a;
            if (azVar != null) {
                azVar.d.b();
                z();
            }
            this.G = null;
            this.ah = null;
            q.h = null;
            q.g = null;
            Cdo.b();
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "destroy");
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setInfoWindowAdapter(AMap.InfoWindowAdapter infoWindowAdapter) {
        this.T = infoWindowAdapter;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnCameraChangeListener(AMap.OnCameraChangeListener onCameraChangeListener) {
        this.L = onCameraChangeListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnInfoWindowClickListener(AMap.OnInfoWindowClickListener onInfoWindowClickListener) {
        this.S = onInfoWindowClickListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMapClickListener(AMap.OnMapClickListener onMapClickListener) {
        this.ah = onMapClickListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMapLongClickListener(AMap.OnMapLongClickListener onMapLongClickListener) {
        this.af = onMapLongClickListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMapTouchListener(AMap.OnMapTouchListener onMapTouchListener) {
        this.ae = onMapTouchListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMaploadedListener(AMap.OnMapLoadedListener onMapLoadedListener) {
        this.ag = onMapLoadedListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMarkerClickListener(AMap.OnMarkerClickListener onMarkerClickListener) {
        this.V = onMarkerClickListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMarkerDragListener(AMap.OnMarkerDragListener onMarkerDragListener) {
        this.ad = onMarkerDragListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMyLocationChangeListener(AMap.OnMyLocationChangeListener onMyLocationChangeListener) {
        this.B = onMyLocationChangeListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void animateCamera(CameraUpdate cameraUpdate) {
        if (cameraUpdate == null) {
            return;
        }
        animateCameraWithCallback(cameraUpdate, null);
    }

    public void b(float f) {
        this.ay = f;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void getMapScreenShot(AMap.OnMapScreenShotListener onMapScreenShotListener) {
        this.aj = onMapScreenShotListener;
        this.aa = true;
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        this.o = z;
        super.setClickable(z);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMyLocationRotateAngle(float f) {
        bc bcVar = this.D;
        if (bcVar != null) {
            bcVar.a(f);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMyLocationType(int i) {
        bc bcVar = this.D;
        if (bcVar != null) {
            bcVar.a(i);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setTrafficEnabled(boolean z) {
        b(z);
        postInvalidate();
    }

    @Override // com.amap.api.interfaces.IAMap
    public void moveCamera(CameraUpdate cameraUpdate) {
        if (cameraUpdate == null) {
            return;
        }
        this.I.a(cameraUpdate.getCameraUpdateFactoryDelegate());
    }

    @Override // com.amap.api.interfaces.IAMap
    public boolean removeGLOverlay(String str) {
        az azVar = this.a;
        if (azVar == null) {
            return false;
        }
        try {
            return azVar.f.b(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setZoomPosition(int i) {
        ce ceVar = this.f;
        if (ceVar != null) {
            ceVar.a(i);
            this.f.postInvalidate();
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public Circle addCircle(CircleOptions circleOptions) {
        az azVar;
        try {
            azVar = this.a;
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "addCircle");
        }
        if (azVar == null) {
            return null;
        }
        z zVarA = azVar.f.a(circleOptions);
        postInvalidate();
        if (zVarA != null) {
            return new Circle(zVarA);
        }
        return null;
    }

    @Override // com.amap.api.interfaces.IAMap
    public GroundOverlay addGroundOverlay(GroundOverlayOptions groundOverlayOptions) {
        az azVar;
        try {
            azVar = this.a;
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "addGroundOverlay");
        }
        if (azVar == null) {
            return null;
        }
        aa aaVarA = azVar.f.a(groundOverlayOptions);
        postInvalidate();
        if (aaVarA != null) {
            return new GroundOverlay(aaVarA);
        }
        return null;
    }

    @Override // com.amap.api.interfaces.IAMap
    public Text addText(TextOptions textOptions) {
        bp bpVar = new bp(this, textOptions, this.j);
        this.j.a(bpVar);
        postInvalidate();
        return new Text(bpVar);
    }

    @Override // com.amap.api.interfaces.IAMap
    public TileOverlay addTileOverlay(TileOverlayOptions tileOverlayOptions) {
        az azVar = this.a;
        if (azVar == null) {
            return null;
        }
        bt btVar = new bt(tileOverlayOptions, this.i, azVar.h, azVar, this.n);
        this.i.a(btVar);
        postInvalidate();
        return new TileOverlay(btVar);
    }

    public boolean c(float f) {
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "onScale");
        }
        b(f);
        return false;
    }

    @Override // com.amap.api.interfaces.IAMap
    public boolean removeMarker(String str) {
        try {
            ab abVarA = this.j.a(str);
            if (abVarA != null) {
                return this.j.b(abVarA);
            }
            return false;
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "removeMarker");
            return false;
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setLogoPosition(int i) {
        cd cdVar = this.E;
        if (cdVar != null) {
            cdVar.a(i);
            this.E.postInvalidate();
            if (this.F.getVisibility() == 0) {
                this.F.postInvalidate();
            }
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMapLanguage(String str) {
        az azVar = this.a;
        if (azVar == null || azVar.e == null || j()) {
            return;
        }
        this.a.e.a(str);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMapType(int i) {
        if (i == 2) {
            this.u = 2;
            a(true);
            this.E.a(true);
        } else {
            this.u = 1;
            a(false);
            this.E.a(false);
        }
        postInvalidate();
    }

    @Override // com.amap.api.interfaces.IAMap
    public void showCompassEnabled(boolean z) {
        if (z) {
            this.H.setVisibility(0);
        } else {
            this.H.setVisibility(8);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void showMyLocationButtonEnabled(boolean z) {
        if (z) {
            this.y.setVisibility(0);
        } else {
            this.y.setVisibility(8);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void showScaleEnabled(boolean z) {
        if (z) {
            this.F.setVisibility(0);
            s();
        } else {
            this.F.a("");
            this.F.a(0);
            this.F.setVisibility(8);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void showZoomControlsEnabled(boolean z) {
        if (z) {
            this.f.setVisibility(0);
        } else {
            this.f.setVisibility(8);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public Marker addMarker(MarkerOptions markerOptions) {
        if (markerOptions == null) {
            return null;
        }
        try {
            ay ayVar = new ay(markerOptions, this.j);
            this.j.a(ayVar);
            postInvalidate();
            return new Marker(ayVar);
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "addMarker");
            return null;
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public Polygon addPolygon(PolygonOptions polygonOptions) {
        az azVar;
        try {
            azVar = this.a;
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "addPolygon");
        }
        if (azVar == null || azVar.f == null) {
            return null;
        }
        af afVarA = azVar.f.a(polygonOptions);
        postInvalidate();
        if (afVarA != null) {
            return new Polygon(afVarA);
        }
        return null;
    }

    @Override // com.amap.api.interfaces.IAMap
    public Polyline addPolyline(PolylineOptions polylineOptions) {
        try {
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "addPolyline");
        }
        if (this.a == null) {
            return null;
        }
        ag agVarA = a().f.a(polylineOptions);
        postInvalidate();
        if (agVarA != null) {
            return new Polyline(agVarA);
        }
        return null;
    }

    public boolean com_amap_api_mapcore2d_b__onTouchEvent$___twin___(MotionEvent motionEvent) {
        if (!q.r || this.a == null) {
            return true;
        }
        if (!this.o) {
            return false;
        }
        if (this.ae != null) {
            QmiHandler.removeMessages2(this.ao, 1);
            Message messageObtainMessage = this.ao.obtainMessage();
            messageObtainMessage.what = 1;
            messageObtainMessage.obj = MotionEvent.obtain(motionEvent);
            messageObtainMessage.sendToTarget();
        }
        if (this.a.e.a(motionEvent)) {
            return true;
        }
        b(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void removecache(AMap.OnCacheRemoveListener onCacheRemoveListener) {
        if (this.an != null) {
            try {
                RunnableC0043b runnableC0043b = new RunnableC0043b(this.n, onCacheRemoveListener);
                QmiHandler.removeCallbacks2(this.an, runnableC0043b);
                this.an.post(runnableC0043b);
            } catch (Throwable th) {
                Cdo.c(th, "AMapDelegateImpGLSurfaceView", "removecache");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setLocationSource(LocationSource locationSource) {
        if (this.y == null) {
            return;
        }
        LocationSource locationSource2 = this.G;
        if (locationSource2 != null && (locationSource2 instanceof c)) {
            locationSource2.deactivate();
        }
        this.G = locationSource;
        if (locationSource != null) {
            this.y.a(true);
        } else {
            this.y.a(false);
        }
    }

    private LatLng a(LatLng latLng) {
        ae aeVar = new ae();
        b(latLng.latitude, latLng.longitude, aeVar);
        aeVar.b -= 60;
        s sVar = new s();
        a(aeVar.a, aeVar.b, sVar);
        return new LatLng(sVar.b, sVar.a);
    }

    public PointF c(PointF pointF) {
        PointF pointF2 = new PointF();
        int width = getWidth();
        int height = getHeight();
        int i = width >> 1;
        float f = pointF.x - i;
        int i2 = height >> 1;
        double d = pointF.y - i2;
        double d2 = f;
        double dAtan2 = Math.atan2(d, d2);
        double dSqrt = Math.sqrt(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d));
        double dQ = dAtan2 + ((q() * 3.141592653589793d) / 180.0d);
        pointF2.x = (float) ((Math.cos(dQ) * dSqrt) + i);
        pointF2.y = (float) ((dSqrt * Math.sin(dQ)) + i2);
        return pointF2;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        az.c cVar;
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return true;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "onDoubleTap");
        }
        if (this.f5177t) {
            if (this.h.isZoomInByScreenCenter()) {
                this.b.c();
            } else {
                this.b.c((int) motionEvent.getX(), (int) motionEvent.getY());
            }
        }
        if (this.aK > 1) {
            return true;
        }
        this.aL = true;
        az azVar = this.a;
        if (azVar != null && (cVar = azVar.c) != null) {
            this.f.a(cVar.e() + 1.0f);
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.ac = false;
        if (!this.aL && !this.M.a()) {
            this.M.a(true);
            AMap.CancelableCallback cancelableCallback = this.N;
            if (cancelableCallback != null) {
                cancelableCallback.onCancel();
            }
            this.N = null;
        }
        this.aL = false;
        this.aK = 0;
        Point point = this.ap;
        if (point == null) {
            this.ap = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            return true;
        }
        point.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        try {
            this.ac = false;
            if (this.af != null) {
                s sVar = new s();
                a((int) motionEvent.getX(), (int) motionEvent.getY(), sVar);
                this.af.onMapLongClick(new LatLng(sVar.b, sVar.a));
                this.P = true;
            }
            ab abVarA = this.j.a(motionEvent);
            this.r = abVarA;
            if (abVarA == null) {
                return;
            }
            this.q = new Marker(abVarA);
            ab abVar = this.r;
            if (abVar != null && abVar.isDraggable()) {
                this.r.a(a(this.r.getRealPosition()));
                this.j.c(this.r);
                AMap.OnMarkerDragListener onMarkerDragListener = this.ad;
                if (onMarkerDragListener != null) {
                    onMarkerDragListener.onMarkerDragStart(this.q);
                }
                this.ab = true;
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMyLocationEnabled(boolean z) {
        try {
            LocationSource locationSource = this.G;
            if (locationSource != null) {
                if (z) {
                    locationSource.activate(this.A);
                    this.y.a(true);
                    if (this.D == null) {
                        this.D = new bc(this, this.n);
                    }
                } else {
                    bc bcVar = this.D;
                    if (bcVar != null) {
                        bcVar.a();
                        this.D = null;
                    }
                    this.G.deactivate();
                    this.y.a(false);
                    this.h.setMyLocationButtonEnabled(z);
                }
            } else {
                this.y.a(false);
                if (!z) {
                    this.h.setMyLocationButtonEnabled(z);
                }
            }
            this.C = z;
        } catch (Throwable th) {
            Cdo.c(th, "AMapDelegateImpGLSurfaceView", "setMyLocationEnabled");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMyLocationStyle(MyLocationStyle myLocationStyle) {
        if (b() == null) {
            this.D = new bc(this, this.n);
        }
        if (this.D != null) {
            if (myLocationStyle.getInterval() < 1000) {
                myLocationStyle.interval(1000L);
            }
            LocationSource locationSource = this.G;
            if (locationSource != null && (locationSource instanceof c)) {
                ((c) locationSource).a(myLocationStyle.getInterval());
                ((c) this.G).a(myLocationStyle.getMyLocationType());
            }
            this.D.a(myLocationStyle);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void showMyLocationOverlay(Location location) {
        if (location == null) {
            return;
        }
        try {
            if (isMyLocationEnabled() && this.G != null) {
                if (this.D == null) {
                    this.D = new bc(this, this.n);
                }
                if (this.D != null && location.getLongitude() != 0.0d && location.getLatitude() != 0.0d) {
                    this.D.a(location);
                }
                AMap.OnMyLocationChangeListener onMyLocationChangeListener = this.B;
                if (onMyLocationChangeListener != null) {
                    onMyLocationChangeListener.onMyLocationChange(location);
                }
                this.z = new Location(location);
                return;
            }
            bc bcVar = this.D;
            if (bcVar != null) {
                bcVar.a();
            }
            this.D = null;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public b(Context context) throws SecurityException {
        super(context);
        this.p = true;
        this.s = new int[]{10000000, 5000000, 2000000, 1000000, 500000, 200000, 100000, 50000, 30000, 20000, 10000, 5000, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 1000, LivePhotoEditExperiments.DEFAULT, CameraPositionSearchWaitTime.DEFAULT, 100, 50, 25, 10, 5};
        this.f5177t = true;
        this.u = 1;
        this.c = new float[2];
        this.e = new as(this);
        this.C = true;
        this.I = null;
        this.f5174J = false;
        this.K = false;
        this.N = null;
        this.P = false;
        this.Q = false;
        this.W = null;
        this.aa = false;
        this.ab = false;
        this.ac = false;
        this.ai = false;
        this.aj = null;
        this.ak = null;
        this.al = null;
        this.am = new TransmitTimerTask() { // from class: com.amap.api.mapcore2d.b.1
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    StackCarrier.replay(this);
                    com_amap_api_mapcore2d_b$1_fork_by_async_run();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            public void com_amap_api_mapcore2d_b$1_fork_by_async_run() {
                try {
                    b.this.k.sendEmptyMessage(19);
                } catch (Throwable th) {
                    cm.a(th, "AMapDelegateImpGLSurfaceView", "TimerTask run");
                }
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "b_<init>_an");
        this.an = transmitHandler;
        TransmitHandler transmitHandler2 = new TransmitHandler() { // from class: com.amap.api.mapcore2d.b.2
            public String a = "onTouchHandler";

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_amap_api_mapcore2d_b$2_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_amap_api_mapcore2d_b$2_fork_by_async_handleMessage(Message message) {
                super.handleMessage(message);
                try {
                    if (b.this.ae != null) {
                        b.this.ae.onTouch((MotionEvent) message.obj);
                    }
                } catch (Throwable th) {
                    cm.a(th, "AMapDelegateImpGLSurfaceView", this.a);
                }
            }
        };
        QmiHandler.setName2(transmitHandler2, "b_<init>_ao");
        this.ao = transmitHandler2;
        TransmitHandler transmitHandler3 = new TransmitHandler() { // from class: com.amap.api.mapcore2d.b.3
            public String a = "handleMessage";

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_amap_api_mapcore2d_b$3_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:66:0x012a A[Catch: all -> 0x01f1, TryCatch #0 {all -> 0x01f1, blocks: (B:8:0x000e, B:19:0x0025, B:21:0x0029, B:23:0x0033, B:31:0x0052, B:33:0x005f, B:34:0x0068, B:36:0x0070, B:38:0x0078, B:40:0x0084, B:41:0x00a2, B:43:0x00aa, B:44:0x00b3, B:28:0x0040, B:30:0x0048, B:46:0x00be, B:48:0x00c2, B:50:0x00ce, B:51:0x00d3, B:53:0x00d8, B:60:0x0101, B:62:0x0109, B:63:0x011c, B:65:0x0124, B:68:0x0135, B:55:0x00e2, B:57:0x00ea, B:59:0x00f6, B:66:0x012a, B:27:0x003b, B:70:0x013b, B:72:0x0141, B:73:0x014a, B:75:0x0150, B:77:0x0156, B:79:0x0172, B:81:0x0176, B:83:0x017a, B:85:0x0180, B:87:0x018c, B:89:0x0198, B:91:0x01df, B:92:0x01e1, B:94:0x01e9, B:96:0x01ed), top: B:101:0x000e, inners: #1 }] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void com_amap_api_mapcore2d_b$3_fork_by_async_handleMessage(android.os.Message r9) {
                /*
                    Method dump skipped, instructions count: 514
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.b.AnonymousClass3.com_amap_api_mapcore2d_b$3_fork_by_async_handleMessage(android.os.Message):void");
            }
        };
        QmiHandler.setName2(transmitHandler3, "b_<init>_k");
        this.k = transmitHandler3;
        this.l = 0;
        this.as = new ArrayList<>();
        this.at = new ArrayList<>();
        this.av = 0;
        this.aw = 0;
        this.ax = new Matrix();
        this.ay = 1.0f;
        this.az = false;
        this.aE = 0L;
        this.aF = 0;
        this.aG = 0;
        this.aK = 0;
        this.aL = false;
        this.aM = null;
        this.f5176m = -1.0f;
        x();
        setClickable(true);
        a(context, (AttributeSet) null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        az.c cVar;
        try {
            Paint paintN = n();
            canvas.drawColor(m());
            int width = getWidth();
            int height = getHeight();
            if (width <= height) {
                width = height;
            }
            float left = getLeft();
            float top = getTop();
            for (int i = 0; i < width; i += 256) {
                float f = i;
                canvas.drawLine(left, f, left + getWidth(), f, paintN);
                canvas.drawLine(f, top, f, top + getHeight(), paintN);
            }
            if (this.aa) {
                setDrawingCacheEnabled(true);
                buildDrawingCache();
                Bitmap drawingCache = getDrawingCache();
                Message messageObtainMessage = this.k.obtainMessage();
                messageObtainMessage.what = 16;
                messageObtainMessage.obj = drawingCache;
                this.k.sendMessage(messageObtainMessage);
                this.aa = false;
            }
            az azVar = this.a;
            if (azVar != null && (cVar = azVar.c) != null) {
                cVar.a(getWidth(), getHeight());
            }
            az azVar2 = this.a;
            if (azVar2 != null && azVar2.e != null) {
                azVar2.e.a(canvas, this.ax, this.aA, this.aB);
            }
            if (!this.M.a()) {
                this.k.sendEmptyMessage(13);
            }
            if (!this.ai) {
                this.k.sendEmptyMessage(11);
                this.ai = true;
            }
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "onDraw");
        }
    }

    public boolean b(ab abVar) {
        ay ayVar = this.U;
        if (ayVar != null && this.R != null && abVar != null) {
            return ayVar.getId().equals(abVar.getId());
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        az azVar;
        LatLng realPosition;
        if (this.b == null || (azVar = this.a) == null) {
            return false;
        }
        azVar.e.b(motionEvent);
        Iterator<GestureDetector.OnGestureListener> it = this.as.iterator();
        while (it.hasNext()) {
            it.next().onSingleTapUp(motionEvent);
        }
        this.ac = false;
        if (this.P) {
            this.P = false;
            return true;
        }
        try {
            if (this.R != null) {
                if (this.j.a(new Rect(this.R.getLeft(), this.R.getTop(), this.R.getRight(), this.R.getBottom()), (int) motionEvent.getX(), (int) motionEvent.getY()) && this.S != null) {
                    ab abVarE = this.j.e();
                    if (!abVarE.isVisible()) {
                        return true;
                    }
                    this.S.onInfoWindowClick(new Marker(abVarE));
                    return true;
                }
            }
            if (this.j.b(motionEvent)) {
                ab abVarE2 = this.j.e();
                if (abVarE2 != null && abVarE2.isVisible()) {
                    Marker marker = new Marker(abVarE2);
                    AMap.OnMarkerClickListener onMarkerClickListener = this.V;
                    if (onMarkerClickListener != null) {
                        if (!onMarkerClickListener.onMarkerClick(marker) && this.j.b() > 0) {
                            try {
                                if (this.j.e() != null && !abVarE2.isViewMode() && (realPosition = abVarE2.getRealPosition()) != null) {
                                    this.b.a(cm.a(realPosition));
                                    l.a().b();
                                }
                            } catch (Throwable th) {
                                cm.a(th, "AMapDelegateImpGLSurfaceView", "onSingleTapConfirmed");
                            }
                        } else {
                            this.j.c(abVarE2);
                            return true;
                        }
                    }
                    a(abVarE2);
                    this.j.c(abVarE2);
                }
                return true;
            }
            if (this.ah != null) {
                s sVar = new s();
                a((int) motionEvent.getX(), (int) motionEvent.getY(), sVar);
                this.ah.onMapClick(new LatLng(sVar.b, sVar.a));
            }
            return true;
        } catch (Throwable th2) {
            cm.a(th2, "AMapDelegateImpGLSurfaceView", "onSingleTapConfirmed");
            return true;
        }
    }

    private boolean b(MotionEvent motionEvent) {
        boolean zA = false;
        try {
            zA = this.ar.a(motionEvent, getWidth(), getHeight());
            if (!zA) {
                zA = this.aq.onTouchEvent(motionEvent);
            }
            if (motionEvent.getAction() == 1 && this.ac) {
                l.a().b();
            }
            if (motionEvent.getAction() == 2) {
                a(motionEvent);
            }
            if (motionEvent.getAction() == 1) {
                A();
                return zA;
            }
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "handleTouch");
        }
        return zA;
    }

    public boolean b(Matrix matrix) {
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "onScale");
        }
        this.ax.set(matrix);
        postInvalidate();
        return true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void animateCameraWithCallback(CameraUpdate cameraUpdate, AMap.CancelableCallback cancelableCallback) {
        if (cameraUpdate == null) {
            return;
        }
        try {
            animateCameraWithDurationAndCallback(cameraUpdate, 250L, cancelableCallback);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        az azVar = this.a;
        if (azVar == null) {
            return true;
        }
        if (!this.o) {
            return false;
        }
        if (azVar.e.a(i, keyEvent) || this.b.onKey(this, i, keyEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        az azVar = this.a;
        if (azVar == null) {
            return true;
        }
        if (!this.o) {
            return false;
        }
        if (azVar.e.b(i, keyEvent) || this.b.onKey(this, i, keyEvent)) {
            return true;
        }
        return false;
    }

    public static boolean com_amap_api_mapcore2d_b_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(b bVar, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(bVar.com_amap_api_mapcore2d_b__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, bVar);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void b(int i, int i2) {
        if (this.ap == null) {
            return;
        }
        this.aF = i;
        this.aG = i2;
        B();
    }

    @Override // com.amap.api.mapcore2d.bb.b
    public boolean a(float f, float f2) {
        aq aqVar = this.b;
        if (aqVar != null) {
            aqVar.b(true);
        }
        if (this.az) {
            this.aA += f;
            this.aB += f2;
        }
        postInvalidate();
        return this.az;
    }

    @Override // com.amap.api.mapcore2d.y
    public void b(double d, double d2, ae aeVar) {
        if (this.f5175O == null) {
            return;
        }
        getZoomLevel();
        w wVar = new w((int) r.a(d), (int) r.a(d2));
        av avVar = this.f5175O;
        PointF pointFB = avVar.b(wVar, avVar.l, avVar.n, avVar.k);
        if (aeVar != null) {
            aeVar.a = (int) pointFB.x;
            aeVar.b = (int) pointFB.y;
        }
    }

    @Override // com.amap.api.mapcore2d.y
    public void b(int i, int i2, s sVar) {
        if (sVar != null) {
            sVar.a = r.a(i);
            sVar.b = r.a(i2);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void animateCameraWithDurationAndCallback(CameraUpdate cameraUpdate, long j, AMap.CancelableCallback cancelableCallback) {
        if (cameraUpdate == null) {
            return;
        }
        MapCameraMessage cameraUpdateFactoryDelegate = cameraUpdate.getCameraUpdateFactoryDelegate();
        MapCameraMessage.Type type = cameraUpdateFactoryDelegate.nowType;
        MapCameraMessage.Type type2 = MapCameraMessage.Type.newLatLngBounds;
        if (type == type2 && !cm.a(getWidth(), getHeight())) {
            this.v = cameraUpdate;
            this.w = j;
            this.x = cancelableCallback;
            return;
        }
        aq aqVar = this.b;
        if (aqVar == null) {
            return;
        }
        if (cancelableCallback != null) {
            try {
                this.N = cancelableCallback;
            } catch (Throwable th) {
                cm.a(th, "AMapDelegateImpGLSurfaceView", "animateCameraWithDurationAndCallback");
                return;
            }
        }
        if (aqVar.f()) {
            this.b.g();
        }
        if (cancelableCallback != null) {
            this.N = cancelableCallback;
        }
        if (this.f5174J) {
            this.K = true;
        }
        MapCameraMessage.Type type3 = cameraUpdateFactoryDelegate.nowType;
        if (type3 == MapCameraMessage.Type.scrollBy) {
            r();
            if (this.a == null || !this.o) {
                return;
            }
            this.b.a((int) cameraUpdateFactoryDelegate.xPixel, (int) cameraUpdateFactoryDelegate.yPixel, (int) j);
            postInvalidate();
            return;
        }
        if (type3 == MapCameraMessage.Type.zoomIn) {
            this.b.a((int) j);
            return;
        }
        if (type3 == MapCameraMessage.Type.zoomOut) {
            this.b.b((int) j);
            return;
        }
        if (type3 == MapCameraMessage.Type.zoomTo) {
            this.b.a(cameraUpdateFactoryDelegate.zoom, (int) j);
            return;
        }
        if (type3 == MapCameraMessage.Type.zoomBy) {
            float f = cameraUpdateFactoryDelegate.amount;
            Point point = cameraUpdateFactoryDelegate.focus;
            if (point == null) {
                point = new Point(this.a.c.c() / 2, this.a.c.d() / 2);
            }
            a(f, point, true, j);
            return;
        }
        if (type3 == MapCameraMessage.Type.newCameraPosition) {
            CameraPosition cameraPosition = cameraUpdateFactoryDelegate.cameraPosition;
            this.b.c(cameraPosition.zoom);
            LatLng latLng = cameraPosition.target;
            this.b.a(new w((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d)), (int) j);
            return;
        }
        if (type3 == MapCameraMessage.Type.changeCenter) {
            LatLng latLng2 = cameraUpdateFactoryDelegate.cameraPosition.target;
            this.b.a(new w((int) (latLng2.latitude * 1000000.0d), (int) (latLng2.longitude * 1000000.0d)), (int) j);
            return;
        }
        if (type3 != type2 && type3 != MapCameraMessage.Type.newLatLngBoundsWithSize) {
            cameraUpdateFactoryDelegate.isChangeFinished = true;
            this.e.a((m) cameraUpdateFactoryDelegate);
        } else {
            r();
            a(cameraUpdateFactoryDelegate, true, j);
        }
    }

    public static float a(float f, float f2, double d) {
        return (float) (d / Math.pow(2.0d, f - f2));
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (!this.ar.k && motionEvent.getEventTime() - this.ar.o >= 30) {
            postInvalidate();
            this.ac = false;
            try {
                if (!this.h.isScrollGesturesEnabled()) {
                    return true;
                }
            } catch (RemoteException e) {
                cm.a(e, "AMapDelegateImpGLSurfaceView", "onFling");
            }
            this.N = null;
            int i = this.aC;
            int i2 = this.aD;
            this.au.fling(this.av, this.aw, (((int) (-f)) * 3) / 5, (((int) (-f2)) * 3) / 5, -i, i, -i2, i2);
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (!this.ar.k && motionEvent2.getEventTime() - this.ar.o >= 30) {
            try {
                if (!this.h.isScrollGesturesEnabled()) {
                    this.ac = false;
                    return true;
                }
            } catch (RemoteException e) {
                cm.a(e, "AMapDelegateImpGLSurfaceView", "onScroll");
            }
            if (this.aK > 1) {
                this.ac = false;
                return true;
            }
            this.ac = true;
            b((int) motionEvent2.getX(), (int) motionEvent2.getY());
            postInvalidate();
            r();
        }
        return true;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.h.a(new Point(i / 2, i2 / 2));
        this.a.c.a(i, i2);
        if (this.b.a() != 0.0f && this.b.b() != 0.0f) {
            aq aqVar = this.b;
            aqVar.a(aqVar.a(), this.b.b());
            this.b.a(0.0f);
            this.b.b(0.0f);
        }
        redrawInfoWindow();
        a aVar = this.aM;
        if (aVar != null) {
            aVar.a(i, i2, i3, i4);
        }
    }
}
