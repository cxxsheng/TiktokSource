package com.amap.api.mapcore2d;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.amap.api.maps2d.model.TileProvider;
import java.util.Iterator;

/* loaded from: classes41.dex */
public class an extends ao {
    public av a;
    public boolean f;
    public boolean g;
    public long i;
    public cb j;
    public TileProvider k;
    public ba n;
    public u o;
    public bn<bs> p;
    public boolean s;
    public String r = "LayerPropertys";
    public String b = "";
    public int c = 19;
    public int d = 3;
    public boolean e = true;
    public boolean h = true;
    public int l = -1;

    /* renamed from: m, reason: collision with root package name */
    public String f5169m = "";

    public boolean a() {
        return this.s;
    }

    public int hashCode() {
        return this.l;
    }

    public String toString() {
        return this.b;
    }

    public void b() {
        this.q.e();
        this.o.a((ba) null);
        this.n.c();
        this.p.clear();
    }

    public an(av avVar) {
        this.a = avVar;
    }

    public void a(boolean z) {
        this.s = z;
        if (z) {
            this.q.d();
        } else {
            this.n.c();
            this.q.c();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof an)) {
            return false;
        }
        return this.b.equals(((an) obj).b);
    }

    public void a(Canvas canvas) {
        int i;
        try {
            bn<bs> bnVar = this.p;
            if (bnVar == null) {
                return;
            }
            Iterator<bs> it = bnVar.iterator();
            while (it.hasNext()) {
                bs next = it.next();
                if (next != null && (i = next.h) >= 0) {
                    Bitmap bitmapA = this.n.a(i);
                    PointF pointFA = this.a.a(next.b, next.c);
                    if (bitmapA != null && pointFA != null) {
                        float f = pointFA.x;
                        int i2 = this.a.a;
                        canvas.drawBitmap(bitmapA, (Rect) null, new RectF(pointFA.x, pointFA.y, f + i2, pointFA.y + i2), (Paint) null);
                    }
                }
            }
        } catch (Throwable th) {
            cm.a(th, this.r, "drawLayer");
        }
    }
}
