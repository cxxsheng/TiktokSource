package com.amap.api.mapcore2d;

/* loaded from: classes41.dex */
public class by extends e {
    public w c;
    public w d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public bz l;

    /* renamed from: m, reason: collision with root package name */
    public long f5183m;
    public int n;

    public void g() {
        bm.a().b();
    }

    @Override // com.amap.api.mapcore2d.e
    public void b() {
        this.l.c();
        n.a().b();
    }

    @Override // com.amap.api.mapcore2d.e
    public void c() {
        this.l.c();
        l.a().b();
    }

    @Override // com.amap.api.mapcore2d.e
    public void a() {
        b(this.n);
        int iE = (int) this.d.e();
        int iF = (int) this.d.f();
        if (!f()) {
            this.e = iE;
            this.f = iF;
            this.l.a(new w(iF, iE, false));
            return;
        }
        this.k++;
        this.e = a(this.e, iE, this.g);
        int iA = a(this.f, iF, this.h);
        this.f = iA;
        this.l.a(new w(iA, this.e, false));
        if (this.e != iE || this.f != iF) {
            return;
        }
        a(false);
        b(true);
        g();
    }

    private void b(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = (int) (jCurrentTimeMillis - this.f5183m);
        this.f5183m = jCurrentTimeMillis;
        float f = i2 / i;
        this.g = (int) (this.i * f);
        this.h = (int) (this.j * f);
    }

    private int a(int i, int i2, int i3) {
        int i4;
        if (i2 > i) {
            i4 = i + i3;
            if (i4 >= i2) {
                this.k = 0;
                return i2;
            }
        } else {
            i4 = i - i3;
            if (i4 <= i2) {
                this.k = 0;
                return i2;
            }
        }
        return i4;
    }

    public by(int i, int i2, w wVar, w wVar2, int i3, bz bzVar) {
        super(i, i2);
        this.c = wVar;
        this.d = wVar2;
        this.e = (int) wVar.e();
        this.f = (int) this.c.f();
        this.l = bzVar;
        this.i = (int) Math.abs(wVar2.e() - this.c.e());
        this.j = (int) Math.abs(wVar2.f() - this.c.f());
        this.f5183m = System.currentTimeMillis();
        this.n = i;
    }
}
