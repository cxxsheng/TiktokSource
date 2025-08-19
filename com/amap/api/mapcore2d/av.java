package com.amap.api.mapcore2d;

import android.graphics.Point;
import android.graphics.PointF;
import com.amap.api.mapcore2d.az;
import java.util.ArrayList;

/* loaded from: classes41.dex */
public class av {
    public int e;
    public double k;
    public w l;

    /* renamed from: m, reason: collision with root package name */
    public w f5170m;
    public Point n;
    public a o;
    public az.c p;
    public int a = 256;
    public int b = 256;
    public float c = 1.0f;
    public double q = 116.39716d;
    public double r = 39.91669d;
    public double d = 156543.0339d;
    public double f = -2.003750834E7d;
    public double g = 2.003750834E7d;
    public int h = q.d;
    public int i = q.c;
    public float j = 10.0f;
    public double s = 0.01745329251994329d;

    public static class a {
        public float a;
        public float b;
        public float c;
        public float d;
    }

    public PointF a(w wVar, w wVar2, Point point, double d) {
        PointF pointF;
        PointF pointF2 = null;
        if (wVar == null || wVar2 == null) {
            return null;
        }
        try {
            pointF = new PointF();
        } catch (Throwable th) {
            th = th;
        }
        try {
            pointF.x = (float) (((wVar.e() - wVar2.e()) / d) + point.x);
            pointF.y = (float) (point.y - ((wVar.f() - wVar2.f()) / d));
            return pointF;
        } catch (Throwable th2) {
            th = th2;
            pointF2 = pointF;
            cm.a(th, "MapProjection", "convertProjectionToScreen");
            return pointF2;
        }
    }

    public PointF a(int i, int i2, int i3, int i4, PointF pointF, int i5, int i6) {
        PointF pointF2 = new PointF();
        int i7 = this.a;
        float f = ((i - i3) * i7) + pointF.x;
        pointF2.x = f;
        int i8 = this.e;
        if (i8 == 0) {
            pointF2.y = ((i2 - i4) * i7) + pointF.y;
        } else if (i8 == 1) {
            pointF2.y = pointF.y - ((i2 - i4) * i7);
        }
        if (i7 + f <= 0.0f || f >= i5) {
            return null;
        }
        float f2 = pointF2.y;
        if (i7 + f2 <= 0.0f || f2 >= i6) {
            return null;
        }
        return pointF2;
    }

    public int b() {
        int i = (int) this.j;
        if (r1 - i < az.a) {
            return i;
        }
        return i + 1;
    }

    public void a() {
        double d = (this.g * 2.0d) / this.a;
        this.d = d;
        int i = (int) this.j;
        this.k = (d / (1 << i)) / ((r5 + 1.0f) - i);
        w wVarA = a(new w(this.r, this.q, true));
        this.l = wVarA;
        this.f5170m = wVarA.g();
        this.n = new Point(this.p.c() / 2, this.p.d() / 2);
        a aVar = new a();
        this.o = aVar;
        aVar.a = -2.0037508E7f;
        aVar.b = 2.0037508E7f;
        aVar.c = 2.0037508E7f;
        aVar.d = -2.0037508E7f;
    }

    public void a(Point point) {
        this.n = point;
    }

    public av(az.c cVar) {
        this.p = cVar;
    }

    public w a(w wVar) {
        if (wVar == null) {
            return null;
        }
        return new w(((Math.log(Math.tan((((wVar.b() / 1000000.0d) + 90.0d) * 3.141592653589793d) / 360.0d)) / 0.017453292519943295d) * 2.003750834E7d) / 180.0d, ((wVar.a() / 1000000.0d) * 2.003750834E7d) / 180.0d, false);
    }

    public w b(w wVar) {
        if (wVar == null) {
            return null;
        }
        return new w((int) (((float) (((Math.atan(Math.exp((((float) ((wVar.f() * 180.0d) / 2.003750834E7d)) * 3.141592653589793d) / 180.0d)) * 2.0d) - 1.5707963267948966d) * 57.29577951308232d)) * 1000000.0d), (int) (((float) ((wVar.e() * 180.0d) / 2.003750834E7d)) * 1000000.0d));
    }

    public w a(PointF pointF, PointF pointF2) {
        double[] dArrB = b(pointF, pointF2);
        w wVar = new w(this.l.b(), this.l.a());
        wVar.b(dArrB[1]);
        wVar.a(dArrB[0]);
        return wVar;
    }

    private double[] b(PointF pointF, PointF pointF2) {
        double d = this.k;
        w wVarB = b(pointF, this.l, this.n, d, this.o);
        w wVarB2 = b(pointF2, this.l, this.n, d, this.o);
        double dE = wVarB2.e() - wVarB.e();
        double dF = wVarB2.f() - wVarB.f();
        double dE2 = this.l.e() + dE;
        double dF2 = this.l.f() + dF;
        while (true) {
            if (dE2 >= this.o.a) {
                break;
            }
            dE2 += r4.b - r3;
        }
        while (true) {
            if (dE2 <= this.o.b) {
                break;
            }
            dE2 -= r3 - r4.a;
        }
        while (true) {
            if (dF2 >= this.o.d) {
                break;
            }
            dF2 += r4.c - r3;
        }
        while (true) {
            if (dF2 > this.o.c) {
                dF2 -= r3 - r4.d;
            } else {
                return new double[]{dE2, dF2};
            }
        }
    }

    public float a(w wVar, w wVar2) {
        if (wVar != null && wVar2 != null) {
            double dA = r.a(wVar.c());
            double dA2 = r.a(wVar.d());
            double dA3 = r.a(wVar2.c());
            double dA4 = r.a(wVar2.d());
            double d = this.s;
            double d2 = dA * d;
            double d3 = dA2 * d;
            double d4 = dA3 * d;
            double d5 = dA4 * d;
            double dSin = Math.sin(d2);
            double dSin2 = Math.sin(d3);
            double dCos = Math.cos(d2);
            double dCos2 = Math.cos(d3);
            double dSin3 = Math.sin(d4);
            double dSin4 = Math.sin(d5);
            double dCos3 = Math.cos(d4);
            double dCos4 = Math.cos(d5);
            double[] dArr = {dCos * dCos2, dCos2 * dSin, dSin2};
            double d6 = dCos3 * dCos4;
            double d7 = dCos4 * dSin3;
            double d8 = dArr[0];
            double d9 = dArr[1];
            double d10 = ((d8 - d6) * (d8 - d6)) + ((d9 - d7) * (d9 - d7));
            double d11 = dArr[2];
            return (float) (Math.asin(Math.sqrt(d10 + ((d11 - dSin4) * (d11 - dSin4))) / 2.0d) * 1.27420015798544E7d);
        }
        return 0.0f;
    }

    public PointF a(int i, int i2) {
        double d;
        int i3 = this.a;
        double d2 = this.k;
        double d3 = (i * i3 * d2) + this.f;
        int i4 = this.e;
        if (i4 == 0) {
            d = this.g - ((i2 * i3) * d2);
        } else if (i4 == 1) {
            d = (i2 + 1) * i3 * d2;
        } else {
            d = 0.0d;
        }
        return a(new w(d, d3, false), this.l, this.n, this.k);
    }

    public void a(PointF pointF, PointF pointF2, float f) {
        if (this.l == null) {
            return;
        }
        double[] dArrB = b(pointF, pointF2);
        this.l.b(dArrB[1]);
        this.l.a(dArrB[0]);
    }

    public PointF b(w wVar, w wVar2, Point point, double d) {
        if (this.p != null && wVar != null && wVar2 != null && point != null) {
            return this.p.g().b(a(a(wVar), wVar2, point, d));
        }
        return null;
    }

    public ArrayList<bs> a(w wVar, int i, int i2, int i3) {
        double d;
        int iF;
        int i4;
        int i5;
        int i6;
        av avVar = this;
        double d2 = avVar.k;
        double dE = wVar.e();
        double d3 = avVar.f;
        int i7 = (int) ((dE - d3) / (avVar.a * d2));
        double d4 = (r8 * i7 * d2) + d3;
        int i8 = avVar.e;
        if (i8 == 0) {
            iF = (int) ((avVar.g - wVar.f()) / (avVar.a * d2));
            d = avVar.g - ((r8 * iF) * d2);
        } else if (i8 == 1) {
            iF = (int) ((wVar.f() - avVar.g) / (avVar.a * d2));
            d = (iF + 1) * r8 * d2;
        } else {
            d = 0.0d;
            iF = 0;
        }
        PointF pointFA = avVar.a(new w(d, d4, false), wVar, avVar.n, d2);
        bs bsVar = new bs(i7, iF, avVar.b(), -1);
        bsVar.g = pointFA;
        ArrayList<bs> arrayList = new ArrayList<>();
        arrayList.add(bsVar);
        int i9 = 1;
        while (true) {
            int i10 = i7 - i9;
            int i11 = i10;
            boolean z = false;
            while (true) {
                i4 = i7 + i9;
                i5 = i3;
                i6 = i2;
                if (i11 > i4) {
                    break;
                }
                int i12 = iF + i9;
                try {
                    PointF pointFA2 = avVar.a(i11, i12, i7, iF, pointFA, i6, i5);
                    if (pointFA2 != null) {
                        bs bsVar2 = new bs(i11, i12, avVar.b(), -1);
                        bsVar2.g = pointFA2;
                        arrayList.add(bsVar2);
                        z = true;
                    }
                    int i13 = iF - i9;
                    PointF pointFA3 = avVar.a(i11, i13, i7, iF, pointFA, i6, i5);
                    if (pointFA3 != null) {
                        bs bsVar3 = new bs(i11, i13, avVar.b(), -1);
                        bsVar3.g = pointFA3;
                        arrayList.add(bsVar3);
                        z = true;
                    }
                    i11++;
                } catch (Error e) {
                    cm.a(e, "MapProjection", "getTilesInDomain");
                }
            }
            int i14 = (iF + i9) - 1;
            while (i14 > iF - i9) {
                int i15 = i4;
                av avVar2 = avVar;
                int i16 = i7;
                int i17 = iF;
                PointF pointF = pointFA;
                int i18 = i6;
                int i19 = i5;
                PointF pointFA4 = avVar2.a(i4, i14, i16, i17, pointF, i18, i19);
                if (pointFA4 != null) {
                    bs bsVar4 = new bs(i15, i14, avVar2.b(), -1);
                    bsVar4.g = pointFA4;
                    arrayList.add(bsVar4);
                    z = true;
                }
                avVar = avVar2;
                i7 = i16;
                iF = i17;
                pointFA = pointF;
                i6 = i18;
                i5 = i19;
                PointF pointFA5 = avVar.a(i10, i14, i7, iF, pointFA, i6, i5);
                if (pointFA5 != null) {
                    bs bsVar5 = new bs(i10, i14, avVar.b(), -1);
                    bsVar5.g = pointFA5;
                    arrayList.add(bsVar5);
                    z = true;
                }
                i14--;
                i4 = i15;
            }
            if (!z) {
                break;
            }
            i9++;
        }
        return arrayList;
    }

    public w a(PointF pointF, w wVar, Point point, double d, a aVar) {
        return b(b(pointF, wVar, point, d, aVar));
    }

    public w b(PointF pointF, w wVar, Point point, double d, a aVar) {
        az.c cVar = this.p;
        if (cVar != null && pointF != null && wVar != null && point != null && aVar != null) {
            PointF pointFC = cVar.g().c(pointF);
            float f = pointFC.x - point.x;
            float f2 = pointFC.y - point.y;
            double dE = wVar.e() + (f * d);
            double dF = wVar.f() - (f2 * d);
            while (true) {
                if (dE >= aVar.a) {
                    break;
                }
                dE += aVar.b - r3;
            }
            while (true) {
                if (dE <= aVar.b) {
                    break;
                }
                dE -= r3 - aVar.a;
            }
            while (true) {
                if (dF >= aVar.d) {
                    break;
                }
                dF += aVar.c - r3;
            }
            while (true) {
                if (dF > aVar.c) {
                    dF -= r3 - aVar.d;
                } else {
                    return new w(dF, dE, false);
                }
            }
        } else {
            return null;
        }
    }
}
