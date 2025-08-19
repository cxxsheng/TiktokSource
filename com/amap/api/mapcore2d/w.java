package com.amap.api.mapcore2d;

/* loaded from: classes41.dex */
public class w {
    public long a;
    public long b;
    public double c;
    public double d;

    public long c() {
        return this.b;
    }

    public long d() {
        return this.a;
    }

    public int a() {
        return (int) this.b;
    }

    public int b() {
        return (int) this.a;
    }

    public w() {
        this.c = Double.MIN_VALUE;
        this.d = Double.MIN_VALUE;
        this.a = 0L;
        this.b = 0L;
    }

    public w g() {
        return new w(this.c, this.d, this.a, this.b);
    }

    public double e() {
        if (Double.doubleToLongBits(this.d) == Double.doubleToLongBits(Double.MIN_VALUE)) {
            this.d = (r.a(this.b) * 2.003750834E7d) / 180.0d;
        }
        return this.d;
    }

    public int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) + 31) * 31;
        long j2 = this.b;
        long jDoubleToLongBits = Double.doubleToLongBits(this.c);
        int i2 = ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.d);
        return (i2 * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public double f() {
        if (Double.doubleToLongBits(this.c) == Double.doubleToLongBits(Double.MIN_VALUE)) {
            this.c = ((Math.log(Math.tan(((r.a(this.a) + 90.0d) * 3.141592653589793d) / 360.0d)) / 0.017453292519943295d) * 2.003750834E7d) / 180.0d;
        }
        return this.c;
    }

    public void a(double d) {
        this.d = d;
    }

    public void b(double d) {
        this.c = d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        w wVar = (w) obj;
        if (this.a == wVar.a && this.b == wVar.b && Double.doubleToLongBits(this.c) == Double.doubleToLongBits(wVar.c) && Double.doubleToLongBits(this.d) == Double.doubleToLongBits(wVar.d)) {
            return true;
        }
        return false;
    }

    public w(int i, int i2) {
        this.c = Double.MIN_VALUE;
        this.d = Double.MIN_VALUE;
        this.a = i;
        this.b = i2;
    }

    public w(double d, double d2, boolean z) {
        this.a = Long.MIN_VALUE;
        this.b = Long.MIN_VALUE;
        this.c = Double.MIN_VALUE;
        this.d = Double.MIN_VALUE;
        if (z) {
            this.a = (long) (d * 1000000.0d);
            this.b = (long) (d2 * 1000000.0d);
        } else {
            this.c = d;
            this.d = d2;
        }
    }

    public w(double d, double d2, long j, long j2) {
        this.c = d;
        this.d = d2;
        this.a = j;
        this.b = j2;
    }
}
