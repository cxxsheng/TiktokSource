package com.amap.api.mapcore2d;

import android.graphics.Canvas;
import android.os.Handler;
import android.os.RemoteException;
import com.amap.api.interfaces.IOverlay;
import com.amap.api.maps2d.model.CircleOptions;
import com.amap.api.maps2d.model.GroundOverlayOptions;
import com.amap.api.maps2d.model.PolygonOptions;
import com.amap.api.maps2d.model.PolylineOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes41.dex */
public class v {
    public static int b;
    public y a;
    public CopyOnWriteArrayList<ad> c = new CopyOnWriteArrayList<>();
    public a d = new a();
    public Handler e;
    public Runnable f;

    public void a(ad adVar) {
        try {
            b(adVar.getId());
            this.c.add(adVar);
            c();
        } catch (Throwable th) {
            cm.a(th, "GLOverlayLayer", "addOverlay");
        }
    }

    private void c() {
        QmiHandler.removeCallbacks2(this.e, this.f);
        this.e.postDelayed(this.f, 10L);
    }

    public void a() {
        Iterator<ad> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        try {
            Iterator<ad> it2 = this.c.iterator();
            while (it2.hasNext()) {
                it2.next().destroy();
            }
            this.c.clear();
        } catch (Exception e) {
            cm.a(e, "GLOverlayLayer", "clear");
        }
    }

    public void b() {
        try {
            Iterator<ad> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().destroy();
            }
            a();
        } catch (Exception e) {
            cm.a(e, "GLOverlayLayer", "destory");
        }
    }

    public class a implements Comparator<Object> {
        public a() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            IOverlay iOverlay = (IOverlay) obj;
            IOverlay iOverlay2 = (IOverlay) obj2;
            if (iOverlay != null && iOverlay2 != null) {
                try {
                    if (iOverlay.getZIndex() > iOverlay2.getZIndex()) {
                        return 1;
                    }
                    if (iOverlay.getZIndex() < iOverlay2.getZIndex()) {
                        return -1;
                    }
                    return 0;
                } catch (Exception e) {
                    cm.a(e, "GLOverlayLayer", "compare");
                    return 0;
                }
            }
            return 0;
        }
    }

    public static synchronized String a(String str) {
        StringBuilder sb;
        b++;
        sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(b);
        return StringBuilderCache.release(sb);
    }

    public boolean b(String str) {
        try {
            ad adVarC = c(str);
            if (adVarC != null) {
                return this.c.remove(adVarC);
            }
            return false;
        } catch (Throwable th) {
            cm.a(th, "GLOverlayLayer", "removeOverlay");
            return false;
        }
    }

    public v(y yVar) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "v_<init>_e");
        this.e = transmitHandler;
        this.f = new Runnable() { // from class: com.amap.api.mapcore2d.v.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public synchronized void run() {
                try {
                    Object[] array = v.this.c.toArray();
                    Arrays.sort(array, v.this.d);
                    v.this.c.clear();
                    for (Object obj : array) {
                        v.this.c.add((ad) obj);
                    }
                } catch (Throwable th) {
                    Cdo.c(th, "MapOverlayImageView", "changeOverlayIndex");
                }
            }
        };
        this.a = yVar;
    }

    private ad c(String str) {
        Iterator<ad> it = this.c.iterator();
        while (it.hasNext()) {
            ad next = it.next();
            if (next != null && next.getId().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public synchronized ag a(PolylineOptions polylineOptions) {
        if (polylineOptions == null) {
            return null;
        }
        bf bfVar = new bf(this.a);
        bfVar.setColor(polylineOptions.getColor());
        bfVar.setDottedLine(polylineOptions.isDottedLine());
        bfVar.setGeodesic(polylineOptions.isGeodesic());
        bfVar.setPoints(polylineOptions.getPoints());
        bfVar.setVisible(polylineOptions.isVisible());
        bfVar.setWidth(polylineOptions.getWidth());
        bfVar.setZIndex(polylineOptions.getZIndex());
        a(bfVar);
        return bfVar;
    }

    public synchronized af a(PolygonOptions polygonOptions) {
        if (polygonOptions == null) {
            return null;
        }
        be beVar = new be(this.a);
        beVar.setFillColor(polygonOptions.getFillColor());
        beVar.setPoints(polygonOptions.getPoints());
        beVar.setVisible(polygonOptions.isVisible());
        beVar.setStrokeWidth(polygonOptions.getStrokeWidth());
        beVar.setZIndex(polygonOptions.getZIndex());
        beVar.setStrokeColor(polygonOptions.getStrokeColor());
        a(beVar);
        return beVar;
    }

    public synchronized z a(CircleOptions circleOptions) {
        if (circleOptions == null) {
            return null;
        }
        o oVar = new o(this.a);
        oVar.setFillColor(circleOptions.getFillColor());
        oVar.setCenter(circleOptions.getCenter());
        oVar.setVisible(circleOptions.isVisible());
        oVar.setStrokeWidth(circleOptions.getStrokeWidth());
        oVar.setZIndex(circleOptions.getZIndex());
        oVar.setStrokeColor(circleOptions.getStrokeColor());
        oVar.setRadius(circleOptions.getRadius());
        a(oVar);
        return oVar;
    }

    public synchronized aa a(GroundOverlayOptions groundOverlayOptions) {
        if (groundOverlayOptions == null) {
            return null;
        }
        x xVar = new x(this.a);
        xVar.setAnchor(groundOverlayOptions.getAnchorU(), groundOverlayOptions.getAnchorV());
        xVar.setDimensions(groundOverlayOptions.getWidth(), groundOverlayOptions.getHeight());
        xVar.setImage(groundOverlayOptions.getImage());
        xVar.setPosition(groundOverlayOptions.getLocation());
        xVar.setPositionFromBounds(groundOverlayOptions.getBounds());
        xVar.setBearing(groundOverlayOptions.getBearing());
        xVar.setTransparency(groundOverlayOptions.getTransparency());
        xVar.setVisible(groundOverlayOptions.isVisible());
        xVar.setZIndex(groundOverlayOptions.getZIndex());
        a(xVar);
        return xVar;
    }

    public void a(Canvas canvas) {
        Object[] array = this.c.toArray();
        Arrays.sort(array, this.d);
        this.c.clear();
        for (Object obj : array) {
            try {
                this.c.add((ad) obj);
            } catch (Throwable th) {
                cm.a(th, "GLOverlayLayer", "draw");
            }
        }
        int size = this.c.size();
        Iterator<ad> it = this.c.iterator();
        while (it.hasNext()) {
            ad next = it.next();
            try {
                if (next.isVisible()) {
                    if (size > 20) {
                        if (next.a()) {
                            next.a(canvas);
                        }
                    } else {
                        next.a(canvas);
                    }
                }
            } catch (RemoteException e) {
                cm.a(e, "GLOverlayLayer", "draw");
            }
        }
    }
}
