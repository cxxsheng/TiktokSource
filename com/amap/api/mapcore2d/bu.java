package com.amap.api.mapcore2d;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import com.amap.api.interfaces.ITileOverlay;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes41.dex */
public class bu extends View {
    public CopyOnWriteArrayList<Integer> a;
    public y b;
    public CopyOnWriteArrayList<ak> c;
    public a d;

    public boolean com_amap_api_mapcore2d_bu__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_amap_api_mapcore2d_bu_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public boolean a() {
        if (this.c.size() > 0) {
            return true;
        }
        return false;
    }

    public void b() {
        Iterator<ak> it = this.c.iterator();
        while (it.hasNext()) {
            ak next = it.next();
            if (next != null) {
                next.remove();
            }
        }
        this.c.clear();
    }

    public void d() {
        Iterator<ak> it = this.c.iterator();
        while (it.hasNext()) {
            ak next = it.next();
            if (next != null) {
                next.a();
            }
        }
    }

    public void e() {
        Iterator<ak> it = this.c.iterator();
        while (it.hasNext()) {
            ak next = it.next();
            if (next != null) {
                next.b();
            }
        }
    }

    public void f() {
        Iterator<ak> it = this.c.iterator();
        while (it.hasNext()) {
            ak next = it.next();
            if (next != null) {
                next.c();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c() {
        Object[] array = this.c.toArray();
        Arrays.sort(array, this.d);
        this.c.clear();
        for (Object obj : array) {
            if (obj != null) {
                this.c.add(obj);
            }
        }
    }

    public class a implements Comparator<Object> {
        public a() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            ITileOverlay iTileOverlay = (ITileOverlay) obj;
            ITileOverlay iTileOverlay2 = (ITileOverlay) obj2;
            if (iTileOverlay != null && iTileOverlay2 != null) {
                try {
                    if (iTileOverlay.getZIndex() > iTileOverlay2.getZIndex()) {
                        return 1;
                    }
                    if (iTileOverlay.getZIndex() < iTileOverlay2.getZIndex()) {
                        return -1;
                    }
                    return 0;
                } catch (Exception e) {
                    cm.a(e, "TileOverlayView", "compare");
                    return 0;
                }
            }
            return 0;
        }
    }

    public boolean b(ak akVar) {
        return this.c.remove(akVar);
    }

    public void a(ak akVar) {
        if (akVar != null) {
            b(akVar);
            this.c.add(akVar);
            c();
        }
    }

    public void a(Canvas canvas) {
        Iterator<ak> it = this.c.iterator();
        while (it.hasNext()) {
            ak next = it.next();
            if (next.isVisible()) {
                next.a(canvas);
            }
        }
    }

    public void a(boolean z) {
        Iterator<ak> it = this.c.iterator();
        while (it.hasNext()) {
            ak next = it.next();
            if (next != null && next.isVisible()) {
                next.a(z);
            }
        }
    }

    public bu(Context context, y yVar) {
        super(context);
        this.c = new CopyOnWriteArrayList<>();
        this.d = new a();
        this.a = new CopyOnWriteArrayList<>();
        this.b = yVar;
    }

    public static boolean com_amap_api_mapcore2d_bu_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(bu buVar, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(buVar.com_amap_api_mapcore2d_bu__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, buVar);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
