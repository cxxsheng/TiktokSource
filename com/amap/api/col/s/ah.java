package com.amap.api.col.s;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.route.RouteSearch;
import com.ss.android.ugc.aweme.lego.experiment.EnvDetectWindow;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public class ah {
    public static volatile ah r;
    public boolean a = true;
    public boolean b = true;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public boolean f = true;
    public boolean g = true;
    public int h = 25;
    public int i = 100;
    public int j = 100;
    public int k = 100;
    public int l = 6;

    /* renamed from: m, reason: collision with root package name */
    public int f5142m = 100;
    public int n = 5000;
    public int o = 1200;
    public int p = EnvDetectWindow.WINDOW_MASK;
    public int q = 16;

    public static ah a() {
        if (r == null) {
            synchronized (ah.class) {
                if (r == null) {
                    r = new ah();
                }
            }
        }
        return r;
    }

    public final void a(int i) {
        this.h = i;
    }

    public final void b(int i) {
        this.i = i;
    }

    public final void c(int i) {
        this.j = i;
    }

    public final void d(int i) {
        this.k = i;
    }

    public final void e(int i) {
        this.l = i;
    }

    public final void f(int i) {
        this.f5142m = i;
    }

    public final void g(int i) {
        this.n = i;
    }

    public final void h(int i) {
        this.o = i;
    }

    public final void i(int i) {
        this.p = i;
    }

    public final void j(int i) {
        this.q = i;
    }

    public final void a(boolean z) {
        this.a = z;
    }

    public final void b(boolean z) {
        this.c = z;
    }

    public final void c(boolean z) {
        this.d = z;
    }

    public final void d(boolean z) {
        this.e = z;
    }

    public final void e(boolean z) {
        this.f = z;
    }

    public final void f(boolean z) {
        this.g = z;
    }

    public final void g(boolean z) {
        this.b = z;
    }

    public final int k(int i) {
        int i2;
        if (this.d && (i2 = this.f5142m) < i) {
            return i2;
        }
        return i;
    }

    public final int l(int i) {
        int i2;
        if (this.d && (i2 = this.h) < i) {
            return i2;
        }
        return i;
    }

    public final void a(RouteSearch.FromAndTo fromAndTo) {
        if (this.e && fromAndTo != null && fromAndTo.getFrom() != null && fromAndTo.getTo() != null) {
            if (this.o >= i.a(fromAndTo.getFrom(), fromAndTo.getTo()) / 1000.0d) {
            } else {
                throw new AMapException("起点终点距离过长");
            }
        }
    }

    public final void b(RouteSearch.FromAndTo fromAndTo) {
        if (this.f && fromAndTo != null && fromAndTo.getFrom() != null && fromAndTo.getTo() != null) {
            if (this.k >= i.a(fromAndTo.getFrom(), fromAndTo.getTo()) / 1000.0d) {
            } else {
                throw new AMapException("起点终点距离过长");
            }
        }
    }

    public final void b(List<List<LatLonPoint>> list) {
        if (!this.a || list == null) {
            return;
        }
        if (this.j >= list.size()) {
            for (List<LatLonPoint> list2 : list) {
                double dB = i.b(list2);
                if (this.q >= list2.size()) {
                    if (this.p < dB) {
                        throw new AMapException("避让区域大小超限");
                    }
                } else {
                    throw new AMapException("避让区域点个数超限");
                }
            }
            return;
        }
        throw new AMapException("避让区域个数超限");
    }

    public final void a(List<LatLonPoint> list) {
        if (!this.g || list == null) {
            return;
        }
        if (this.l >= list.size()) {
        } else {
            throw new AMapException("途经点个数超限");
        }
    }

    public final void a(String str) {
        if (str == null || !this.b || str.length() <= this.i) {
        } else {
            throw new AMapException("关键字过长");
        }
    }

    public final void a(RouteSearch.FromAndTo fromAndTo, List<LatLonPoint> list) {
        double dA;
        if (this.c && fromAndTo != null && fromAndTo.getFrom() != null && fromAndTo.getTo() != null) {
            if (list != null && list.size() != 0) {
                LatLonPoint from = fromAndTo.getFrom();
                LatLonPoint to = fromAndTo.getTo();
                Iterator<LatLonPoint> it = list.iterator();
                double dA2 = 0.0d;
                while (it.hasNext()) {
                    dA2 += i.a(from, r2);
                    from = it.next();
                }
                dA = dA2 + i.a(from, to);
            } else {
                dA = i.a(fromAndTo.getFrom(), fromAndTo.getTo());
            }
            if (this.n >= dA / 1000.0d) {
            } else {
                throw new AMapException("起点终点距离过长");
            }
        }
    }
}
