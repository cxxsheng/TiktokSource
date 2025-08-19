package com.amap.api.mapcore2d;

import android.graphics.Matrix;
import android.graphics.Point;
import android.view.animation.Animation;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;

/* loaded from: classes41.dex */
public class cf extends e {
    public float c;
    public boolean d;
    public Animation.AnimationListener e;
    public b f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5185m;

    @Override // com.amap.api.mapcore2d.e
    public void c() {
        b();
    }

    @Override // com.amap.api.mapcore2d.e
    public void a() {
        az azVar;
        try {
            b bVar = this.f;
            if (bVar != null && (azVar = bVar.a) != null) {
                if (this.l) {
                    azVar.h.c += this.k;
                } else {
                    azVar.h.c -= this.k;
                }
                Matrix matrix = new Matrix();
                float f = this.f.a.h.c;
                matrix.setScale(f, f, this.g, this.h);
                b bVar2 = this.f;
                bVar2.c(bVar2.a.h.c);
                this.f.b(matrix);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.amap.api.mapcore2d.e
    public void b() {
        b bVar;
        if (this.f5185m) {
            return;
        }
        try {
            bVar = this.f;
        } catch (Exception e) {
            cm.a(e, "ZoomCtlAnim", "onStop");
        }
        if (bVar != null && bVar.a() != null) {
            this.f.a().e.b = false;
            if (this.d) {
                Point point = new Point((int) this.g, (int) this.h);
                w wVarA = this.f.d().a((int) this.g, (int) this.h);
                this.f.a().h.l = this.f.a().h.a(wVarA);
                this.f.a().h.a(point);
                this.f.a().c.a(false, false);
            }
            this.f.i().c(this.c);
            this.e.onAnimationEnd(null);
            if (this.d) {
                Point point2 = new Point(this.f.a().c.c() / 2, this.f.a().c.d() / 2);
                w wVarA2 = this.f.d().a(this.f.a().c.c() / 2, this.f.a().c.d() / 2);
                this.f.a().h.l = this.f.a().h.a(wVarA2);
                this.f.a().h.a(point2);
                this.f.a().c.a(false, false);
            }
            b bVar2 = this.f;
            bVar2.a.h.c = 1.0f;
            bb.j = 1.0f;
            bVar2.a().a(true);
            l.a().b();
            this.a = BalanceExecutionNormalLow.ID;
        }
    }

    @Override // com.amap.api.mapcore2d.e
    public void a(int i) {
        this.a = i / 2;
    }

    public cf(b bVar, Animation.AnimationListener animationListener, int i) {
        super(i < 160 ? BalanceExecutionNormalLow.ID : i, 40);
        this.f5185m = false;
        this.c = -1.0f;
        this.d = false;
        this.f = bVar;
        this.e = animationListener;
        this.a /= 2;
    }

    public void a(float f, boolean z, float f2, float f3) {
        b bVar = this.f;
        float[] fArr = bVar.c;
        float f4 = fArr[1];
        fArr[0] = f4;
        fArr[1] = f;
        if (f4 == f) {
            return;
        }
        bVar.a().a(this.f.g());
        if (!f()) {
            if (this.a < 160) {
                this.a = BalanceExecutionNormalLow.ID;
            }
            a(this.f.o(), f, z, f2, f3);
            this.f.a().e.a(true);
            this.f.a().e.b = true;
            this.e.onAnimationStart(null);
            super.d();
            return;
        }
        this.f5185m = true;
        e();
        a(this.j, f, z, f2, f3);
        this.f.a().e.a(true);
        this.f.a().e.b = true;
        this.e.onAnimationStart(null);
        super.d();
        this.f5185m = false;
    }

    public void a(float f, float f2, boolean z, float f3, float f4) {
        this.l = z;
        this.g = f3;
        this.h = f4;
        this.i = f;
        this.f.a.h.c = f;
        if (z) {
            this.k = (this.b * f) / this.a;
            this.j = f * 2.0f;
        } else {
            this.k = ((f * 0.5f) * this.b) / this.a;
            this.j = f * 0.5f;
        }
    }
}
