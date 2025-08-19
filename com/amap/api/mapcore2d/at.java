package com.amap.api.mapcore2d;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Handler;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.Marker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes41.dex */
public class at extends View {
    public b a;
    public a b;
    public ArrayList<aj> c;
    public ArrayList<ab> d;
    public volatile int e;
    public Handler f;
    public Runnable g;
    public ae h;
    public ab i;
    public ab j;
    public float k;
    public CopyOnWriteArrayList<Integer> l;

    public boolean com_amap_api_mapcore2d_at__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_amap_api_mapcore2d_at_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public b a() {
        return this.a;
    }

    public ab e() {
        return this.i;
    }

    private int h() {
        int i = this.e;
        this.e = i + 1;
        return i;
    }

    public int b() {
        return this.d.size();
    }

    public void d() {
        QmiHandler.removeCallbacks2(this.f, this.g);
        this.f.postDelayed(this.g, 5L);
    }

    public void f() {
        try {
            Handler handler = this.f;
            if (handler != null) {
                QmiHandler.removeCallbacksAndMessages2(handler, null);
            }
            c();
        } catch (Exception e) {
            cm.a(e, "MapOverlayImageView", "destory");
        }
    }

    public synchronized void c() {
        try {
            ArrayList<ab> arrayList = this.d;
            if (arrayList != null) {
                Iterator<ab> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().destroy();
                }
                this.d.clear();
            }
            ArrayList<aj> arrayList2 = this.c;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            this.a.postInvalidate();
        } catch (Throwable th) {
            cm.a(th, "MapOverlayImageView", "clear");
        }
    }

    private void i() {
        ab abVar;
        Iterator<ab> it = this.d.iterator();
        while (it.hasNext()) {
            ab next = it.next();
            if (next != null && (abVar = this.i) != null && abVar.getId().equals(next.getId())) {
                try {
                    if (this.i.isViewMode()) {
                        return;
                    }
                } catch (RemoteException e) {
                    cm.a(e, "MapOverlayImageView", "redrawInfoWindow");
                }
                Rect rectA = next.a();
                this.h = new ae(rectA.left + (next.getWidth() / 2), rectA.top);
                this.a.redrawInfoWindow();
            }
        }
    }

    public synchronized List<Marker> g() {
        ArrayList arrayList;
        ab next;
        LatLng realPosition;
        arrayList = new ArrayList();
        Rect rect = new Rect(0, 0, this.a.getMapWidth(), this.a.getMapHeight());
        ae aeVar = new ae();
        Iterator<ab> it = this.d.iterator();
        while (it.hasNext() && (realPosition = (next = it.next()).getRealPosition()) != null) {
            this.a.b(realPosition.latitude, realPosition.longitude, aeVar);
            if (a(rect, aeVar.a, aeVar.b)) {
                arrayList.add(new Marker(next));
            }
        }
        return arrayList;
    }

    public boolean f(ab abVar) {
        return this.a.b(abVar);
    }

    public synchronized void b(aj ajVar) {
        this.c.remove(ajVar);
        postInvalidate();
    }

    public void e(ab abVar) {
        if (f(abVar)) {
            this.a.e();
        }
    }

    public synchronized void a(aj ajVar) {
        this.c.remove(ajVar);
        ajVar.setAddIndex(h());
        this.c.add(ajVar);
        Collections.sort(this.c, this.b);
    }

    public synchronized boolean b(ab abVar) {
        boolean zRemove;
        e(abVar);
        zRemove = this.d.remove(abVar);
        postInvalidate();
        this.a.postInvalidate();
        return zRemove;
    }

    public synchronized void a(ab abVar) {
        try {
            e(abVar);
            abVar.setAddIndex(h());
            this.d.remove(abVar);
            this.d.add(abVar);
            Collections.sort(this.d, this.b);
        } catch (Throwable th) {
            cm.a(th, "MapOverlayImageView", "addMarker");
        }
    }

    public void d(ab abVar) {
        if (abVar == null) {
            return;
        }
        if (this.h == null) {
            this.h = new ae();
        }
        Rect rectA = abVar.a();
        this.h = new ae(rectA.left + (abVar.getWidth() / 2), rectA.top);
        this.i = abVar;
        try {
            this.a.getMainHandler().post(new Runnable() { // from class: com.amap.api.mapcore2d.at.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        at atVar = at.this;
                        atVar.a.a(atVar.e());
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            });
        } catch (Throwable th) {
            cm.a(th, "MapOverlayImageView", "showInfoWindow");
        }
    }

    public synchronized ab a(String str) {
        Iterator<ab> it = this.d.iterator();
        while (it.hasNext()) {
            ab next = it.next();
            if (next != null && next.getId().equals(str)) {
                return next;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        r6.h = new com.amap.api.mapcore2d.ae(r4.left + (r5.getWidth() / 2), r4.top);
        r6.i = r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean b(android.view.MotionEvent r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.util.ArrayList<com.amap.api.mapcore2d.ab> r0 = r6.d     // Catch: java.lang.Throwable -> L44
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L44
            int r2 = r0 + (-1)
        L9:
            if (r2 < 0) goto L41
            java.util.ArrayList<com.amap.api.mapcore2d.ab> r0 = r6.d     // Catch: java.lang.Throwable -> L44
            java.lang.Object r5 = r0.get(r2)     // Catch: java.lang.Throwable -> L44
            com.amap.api.mapcore2d.ab r5 = (com.amap.api.mapcore2d.ab) r5     // Catch: java.lang.Throwable -> L44
            if (r5 == 0) goto L3e
            android.graphics.Rect r4 = r5.a()     // Catch: java.lang.Throwable -> L44
            float r0 = r7.getX()     // Catch: java.lang.Throwable -> L44
            int r1 = (int) r0     // Catch: java.lang.Throwable -> L44
            float r0 = r7.getY()     // Catch: java.lang.Throwable -> L44
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L44
            boolean r3 = r6.a(r4, r1, r0)     // Catch: java.lang.Throwable -> L44
            if (r3 == 0) goto L3e
            com.amap.api.mapcore2d.ae r2 = new com.amap.api.mapcore2d.ae     // Catch: java.lang.Throwable -> L44
            int r1 = r4.left     // Catch: java.lang.Throwable -> L44
            int r0 = r5.getWidth()     // Catch: java.lang.Throwable -> L44
            int r0 = r0 / 2
            int r1 = r1 + r0
            int r0 = r4.top     // Catch: java.lang.Throwable -> L44
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L44
            r6.h = r2     // Catch: java.lang.Throwable -> L44
            r6.i = r5     // Catch: java.lang.Throwable -> L44
            goto L42
        L3e:
            int r2 = r2 + (-1)
            goto L9
        L41:
            r3 = 0
        L42:
            monitor-exit(r6)
            return r3
        L44:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.at.b(android.view.MotionEvent):boolean");
    }

    public synchronized void c(ab abVar) {
        if (abVar != null) {
            ab abVar2 = this.j;
            if (abVar2 != abVar) {
                if (abVar2 != null && abVar2.getZIndex() == 2.14748365E9f) {
                    this.j.setZIndex(this.k);
                }
                this.k = abVar.getZIndex();
                this.j = abVar;
                abVar.setZIndex(2.14748365E9f);
                d();
            }
        }
    }

    public synchronized void a(Canvas canvas) {
        i();
        Rect rect = new Rect(0, 0, this.a.getMapWidth(), this.a.getMapHeight());
        ae aeVar = new ae();
        Iterator<ab> it = this.d.iterator();
        Iterator<aj> it2 = this.c.iterator();
        ab abVarB = b(it, rect, aeVar);
        aj ajVarA = a(it2, rect, aeVar);
        while (abVarB != null) {
            while (ajVarA != null) {
                if (abVarB.getZIndex() < ajVarA.getZIndex() || (abVarB.getZIndex() == ajVarA.getZIndex() && abVarB.getAddIndex() < ajVarA.getAddIndex())) {
                    abVarB.a(canvas, this.a);
                    abVarB = b(it, rect, aeVar);
                    break;
                } else {
                    ajVarA.draw(canvas);
                    ajVarA = a(it2, rect, aeVar);
                }
            }
            abVarB.a(canvas, this.a);
            abVarB = b(it, rect, aeVar);
        }
        while (ajVarA != null) {
            ajVarA.draw(canvas);
            ajVarA = a(it2, rect, aeVar);
        }
    }

    public synchronized ab a(MotionEvent motionEvent) {
        for (int size = this.d.size() - 1; size >= 0; size--) {
            ab abVar = this.d.get(size);
            if (abVar != null && a(abVar.a(), (int) motionEvent.getX(), (int) motionEvent.getY())) {
                return abVar;
            }
        }
        return null;
    }

    public static class a implements Serializable, Comparator<ac> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ac acVar, ac acVar2) {
            if (acVar != null && acVar2 != null) {
                try {
                    if (acVar.getZIndex() > acVar2.getZIndex()) {
                        return 1;
                    }
                    if (acVar.getZIndex() < acVar2.getZIndex()) {
                        return -1;
                    }
                    return 0;
                } catch (Throwable th) {
                    cm.a(th, "MapOverlayImageView", "compare");
                    return 0;
                }
            }
            return 0;
        }
    }

    public static boolean com_amap_api_mapcore2d_at_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(at atVar, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(atVar.com_amap_api_mapcore2d_at__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, atVar);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public boolean a(Rect rect, int i, int i2) {
        return rect.contains(i, i2);
    }

    public at(Context context, AttributeSet attributeSet, b bVar) {
        super(context, attributeSet);
        this.c = new ArrayList<>(8);
        this.d = new ArrayList<>(8);
        this.e = 0;
        this.b = new a();
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "at_<init>_f");
        this.f = transmitHandler;
        this.g = new Runnable() { // from class: com.amap.api.mapcore2d.at.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public synchronized void run() {
                try {
                    Collections.sort(at.this.d, at.this.b);
                    Collections.sort(at.this.c, at.this.b);
                    at.this.postInvalidate();
                } catch (Throwable th) {
                    try {
                        Cdo.c(th, "MapOverlayImageView", "changeOverlayIndex");
                    } catch (Throwable unused) {
                    }
                }
            }
        };
        this.j = null;
        this.k = 0.0f;
        this.l = new CopyOnWriteArrayList<>();
        this.a = bVar;
    }

    private ab b(Iterator<ab> it, Rect rect, ae aeVar) {
        while (it.hasNext()) {
            ab next = it.next();
            LatLng realPosition = next.getRealPosition();
            if (realPosition != null) {
                this.a.b(realPosition.latitude, realPosition.longitude, aeVar);
                if (a(rect, aeVar.a, aeVar.b)) {
                    return next;
                }
            }
        }
        return null;
    }

    private aj a(Iterator<aj> it, Rect rect, ae aeVar) {
        while (it.hasNext()) {
            aj next = it.next();
            LatLng position = next.getPosition();
            if (position != null) {
                this.a.b(position.latitude, position.longitude, aeVar);
                if (a(rect, aeVar.a, aeVar.b)) {
                    return next;
                }
            }
        }
        return null;
    }
}
