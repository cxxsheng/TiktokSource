package com.amap.api.mapcore2d;

import android.graphics.Point;
import android.graphics.PointF;
import android.os.Message;
import android.os.RemoteException;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import androidx.core.view.MotionEventCompat;
import com.amap.api.mapcore2d.az;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.LinkedList;

/* loaded from: classes41.dex */
public final class aq implements View.OnKeyListener {
    public float a;
    public float b;
    public az c;
    public boolean d;
    public b e;
    public a f;

    public void e() {
        this.d = true;
    }

    public float a() {
        return this.a;
    }

    public float b() {
        return this.b;
    }

    public float a(float f, int i) {
        int i2 = q.c;
        if (f >= i2) {
            f = i2;
        }
        int i3 = q.d;
        if (f <= i3) {
            f = i3;
        }
        if (!f(f)) {
            return f;
        }
        b(f, i);
        return f;
    }

    public Pair<Float, Boolean> a(float f, float f2, int i, int i2, int i3, int i4) {
        az azVar;
        az.c cVar;
        float f3;
        if (f > 0.0f && f2 > 0.0f && (azVar = this.c) != null && (cVar = azVar.c) != null && azVar.b != null) {
            try {
                cVar.e();
                int iB = this.c.b.b(i, i2, i3);
                int iA = this.c.b.a(i, i2, i4);
                if (iB == 0 && iA == 0) {
                    this.a = f;
                    this.b = f2;
                    return null;
                }
                double d = iB / f2;
                double dMin = Math.min(iA / f, d);
                av avVar = this.c.h;
                double d2 = avVar.k / dMin;
                double d3 = avVar.d;
                int i5 = 0;
                while (true) {
                    d3 /= 2.0d;
                    if (d3 <= d2) {
                        break;
                    }
                    i5++;
                }
                float fD = d((float) (i5 + (Math.log((this.c.h.d / (1 << i5)) / d2) / Math.log(2.0d))));
                float f4 = (int) fD;
                double d4 = fD - f4;
                double d5 = az.a;
                if (d4 > 1.0d - ((1.0d - d5) * 0.4d)) {
                    f3 = (float) d5;
                    fD = f3 + f4;
                } else if (d4 > d5) {
                    d5 -= 9.999999747378752E-5d;
                    f3 = (float) d5;
                    fD = f3 + f4;
                } else if (Math.abs(d4 - d5) <= 9.999999747378752E-5d) {
                    f3 = (float) (az.a - 9.999999747378752E-5d);
                    fD = f3 + f4;
                }
                return new Pair<>(Float.valueOf(fD), Boolean.valueOf(dMin == d));
            } catch (Exception e) {
                cm.a(e, "MapController", "zoomToSpan");
            }
        }
        return null;
    }

    public void a(float f, float f2, int i, int i2, int i3) {
        az azVar;
        az.c cVar;
        float fE;
        int iB;
        int iA;
        float f3;
        float fD = 0.0f;
        if (f <= 0.0f || f2 <= 0.0f || (azVar = this.c) == null || (cVar = azVar.c) == null || azVar.b == null) {
            return;
        }
        try {
            fE = cVar.e();
            iB = this.c.b.b(i, i2, i3);
            iA = this.c.b.a(i, i2, i3);
        } catch (Exception e) {
            e = e;
        }
        if (iB == 0 && iA == 0) {
            this.a = f;
            this.b = f2;
            return;
        }
        try {
            double dMin = Math.min(iA / f, iB / f2);
            av avVar = this.c.h;
            double d = avVar.k / dMin;
            double d2 = avVar.d;
            int i4 = 0;
            while (true) {
                d2 /= 2.0d;
                if (d2 <= d) {
                    break;
                } else {
                    i4++;
                }
            }
            fD = d((float) (i4 + (Math.log((this.c.h.d / (1 << i4)) / d) / Math.log(2.0d))));
            float f4 = (int) fD;
            double d3 = fD - f4;
            double d4 = az.a;
            if (d3 > 1.0d - ((1.0d - d4) * 0.4d)) {
                f3 = (float) d4;
                fD = f4 + f3;
            } else if (d3 > d4) {
                d4 -= 9.999999747378752E-5d;
                f3 = (float) d4;
                fD = f4 + f3;
            } else if (Math.abs(d3 - d4) <= 9.999999747378752E-5d) {
                f3 = (float) (az.a - 9.999999747378752E-5d);
                fD = f4 + f3;
            }
        } catch (Exception e2) {
            e = e2;
            fD = fE;
            cm.a(e, "MapController", "zoomToSpan");
            c(fD);
        }
        c(fD);
    }

    public boolean a(int i, int i2) {
        az.c cVar;
        az azVar = this.c;
        if (azVar == null || (cVar = azVar.c) == null) {
            return false;
        }
        return a(cVar.c() / 2, this.c.c.d() / 2, true, false, i, i2);
    }

    public void a(boolean z) {
        float fE;
        this.c.c.g().r();
        if (z) {
            fE = this.c.c.e() + 1;
        } else {
            fE = this.c.c.e() - 1;
        }
        float fA = this.c.c.g().a(fE);
        if (fA != this.c.c.e()) {
            c(fA);
        }
    }

    public void a(int i, int i2, int i3) {
        if (this.d) {
            this.d = false;
            return;
        }
        if ((i == 0 && i2 == 0) || this.c == null) {
            return;
        }
        try {
            if (q.s) {
                a(this.c.h.a(new PointF(0.0f, 0.0f), new PointF(i, i2)), i3);
            }
            this.c.c.a(false, false);
        } catch (Throwable th) {
            cm.a(th, "MapController", "scrollBy");
        }
    }

    private boolean a(int i, int i2, boolean z, boolean z2, int i3, int i4) {
        az.c cVar;
        az azVar = this.c;
        boolean z3 = false;
        if (azVar != null && (cVar = azVar.c) != null) {
            cVar.g().r();
            az.c cVar2 = this.c.c;
            float fA = this.c.c.g().a(z ? cVar2.e() + i3 : cVar2.e() - i3);
            if (fA != this.c.c.e()) {
                a(i, i2, fA, z, z2, i4);
                z3 = true;
            }
            try {
                if (this.c.g.c().isScaleControlsEnabled()) {
                    this.c.g.s();
                    return z3;
                }
            } catch (RemoteException e) {
                cm.a(e, "MapController", "zoomWithAnimation");
            }
        }
        return z3;
    }

    public boolean a(int i, int i2, float f, int i3) {
        az.c cVar;
        az azVar = this.c;
        boolean z = false;
        if (azVar != null && (cVar = azVar.c) != null) {
            cVar.g().r();
            float fE = this.c.c.e();
            if (f != fE) {
                this.e.a(i, i2, f, fE, i3);
                z = true;
            }
            try {
                if (this.c.g.c().isScaleControlsEnabled()) {
                    this.c.g.s();
                    return z;
                }
            } catch (RemoteException e) {
                cm.a(e, "MapController", "zoomToAnimation");
            }
        }
        return z;
    }

    private boolean a(int i, int i2, boolean z, boolean z2) {
        return a(i, i2, z, z2, 1, 0);
    }

    public class a implements bz {
        public by b;
        public Message c;
        public Runnable d;

        private void d() {
            this.b = null;
            this.c = null;
            this.d = null;
        }

        public void b() {
            by byVar = this.b;
            if (byVar != null) {
                byVar.e();
            }
        }

        public boolean a() {
            by byVar = this.b;
            if (byVar != null) {
                return byVar.f();
            }
            return false;
        }

        @Override // com.amap.api.mapcore2d.bz
        public void c() {
            Message message = this.c;
            if (message != null) {
                message.getTarget().sendMessage(this.c);
            }
            Runnable runnable = this.d;
            if (runnable != null) {
                runnable.run();
            }
            d();
            if (aq.this.c != null && aq.this.c.d != null) {
                aq.this.c.d.a = false;
            }
        }

        public a() {
        }

        @Override // com.amap.api.mapcore2d.bz
        public void a(w wVar) {
            if (wVar != null && aq.this.c != null) {
                if (wVar.d() != Long.MIN_VALUE && wVar.c() != Long.MIN_VALUE) {
                    aq.this.a(wVar);
                } else {
                    aq.this.a(aq.this.c.h.b(wVar));
                }
            }
        }

        private by a(w wVar, int i) {
            int i2 = i;
            if (i2 < 500) {
                i2 = LivePhotoEditExperiments.DEFAULT;
            }
            try {
                return new by(i2, 10, aq.this.c.h.l, wVar, i2, this);
            } catch (Throwable th) {
                cm.a(th, "MapController", "makeTransTool");
                return null;
            }
        }

        public void a(w wVar, Message message, Runnable runnable, int i) {
            if (aq.this.c != null) {
                aq.this.c.d.a = true;
                aq.this.c.h.f5170m = wVar.g();
            }
            by byVarA = a(wVar, i);
            this.b = byVarA;
            this.c = message;
            this.d = runnable;
            if (byVarA != null) {
                byVarA.d();
            }
        }
    }

    public class b implements Animation.AnimationListener {
        public LinkedList<Animation> b;
        public cf c;

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        public void a() {
            this.b.clear();
        }

        public b() {
            this.b = new LinkedList<>();
            this.c = null;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (aq.this.c == null) {
                return;
            }
            if (this.b.size() == 0) {
                aq.this.c.e.b();
            } else {
                aq.this.c.c.g().startAnimation(this.b.remove());
            }
        }

        public void a(int i, int i2, float f, float f2, int i3) {
            boolean z;
            try {
                cf cfVar = this.c;
                if (cfVar == null) {
                    this.c = new cf(aq.this.c.c.g(), this, i3);
                } else {
                    if (i3 <= 160) {
                        i3 = BalanceExecutionNormalLow.ID;
                    }
                    cfVar.a(i3);
                }
                cf cfVar2 = this.c;
                cfVar2.c = f;
                if (f > f2) {
                    z = true;
                } else {
                    z = false;
                }
                cfVar2.a(f, z, i, i2);
            } catch (Throwable th) {
                cm.a(th, "MapController", "zoomTo");
            }
        }

        private void a(float f, int i, int i2, boolean z, int i3) {
            try {
                if (this.c == null && aq.this.c != null && aq.this.c.c != null) {
                    this.c = new cf(aq.this.c.c.g(), this, i3);
                } else {
                    cf cfVar = this.c;
                    if (i3 <= 160) {
                        i3 = BalanceExecutionNormalLow.ID;
                    }
                    cfVar.a(i3);
                }
                cf cfVar2 = this.c;
                if (cfVar2 != null) {
                    cfVar2.d = z;
                    cfVar2.c = f;
                    cfVar2.a(f, false, i, i2);
                }
            } catch (Throwable th) {
                cm.a(th, "MapController", "doZoomOut");
            }
        }

        private void b(float f, int i, int i2, boolean z, int i3) {
            try {
                cf cfVar = this.c;
                if (cfVar == null) {
                    this.c = new cf(aq.this.c.c.g(), this, i3);
                } else {
                    if (i3 <= 160) {
                        i3 = BalanceExecutionNormalLow.ID;
                    }
                    cfVar.a(i3);
                }
                cf cfVar2 = this.c;
                cfVar2.c = f;
                cfVar2.d = z;
                if (z) {
                    Point point = new Point(i, i2);
                    aq.this.c.h.l = aq.this.c.h.a(aq.this.c.c.g().d().a(i, i2));
                    aq.this.c.h.a(point);
                }
                this.c.a(f, true, i, i2);
            } catch (Throwable th) {
                cm.a(th, "MapController", "doZoomIn");
            }
        }

        public void a(int i, int i2, float f, boolean z, boolean z2, int i3) {
            if (!z) {
                a(f, i, i2, z2, i3);
            } else {
                b(f, i, i2, z2, i3);
            }
        }
    }

    public boolean c() {
        return a(0);
    }

    public boolean d() {
        return b(0);
    }

    public boolean f() {
        return this.f.a();
    }

    public void g() {
        this.f.b();
    }

    public void a(float f) {
        this.a = f;
    }

    public void b(float f) {
        this.b = f;
    }

    public boolean b(int i) {
        return b(1, i);
    }

    public aq(az azVar) {
        this.c = azVar;
        this.e = new b();
        this.f = new a();
    }

    private void c(w wVar) {
        az.c cVar;
        com.amap.api.mapcore2d.b bVar;
        az azVar = this.c;
        if (azVar != null && (bVar = azVar.g) != null) {
            bVar.r();
        }
        az azVar2 = this.c;
        if (azVar2 != null && (cVar = azVar2.c) != null) {
            cVar.a(wVar);
        }
    }

    private boolean f(float f) {
        az.c cVar;
        az azVar = this.c;
        if (azVar == null || (cVar = azVar.c) == null || f == cVar.e()) {
            return false;
        }
        return true;
    }

    public void b(boolean z) {
        this.e.a();
        this.f.b();
    }

    private float e(float f) {
        az.c cVar;
        az azVar = this.c;
        if (azVar != null && (cVar = azVar.c) != null) {
            com.amap.api.mapcore2d.b bVarG = cVar.g();
            bVarG.r();
            f = bVarG.a(f);
            this.c.c.a(f);
            try {
                if (this.c.g.c().isScaleControlsEnabled()) {
                    this.c.g.s();
                    return f;
                }
            } catch (RemoteException e) {
                cm.a(e, "MapController", "setZoom");
            }
        }
        return f;
    }

    public boolean a(int i) {
        return a(1, i);
    }

    public float c(float f) {
        if (!f(f)) {
            return f;
        }
        e(f);
        return f;
    }

    public float d(float f) {
        az.c cVar;
        az azVar = this.c;
        if (azVar != null && (cVar = azVar.c) != null) {
            if (f < cVar.b()) {
                f = this.c.c.b();
            }
            if (f > this.c.c.a()) {
                return this.c.c.a();
            }
            return f;
        }
        return f;
    }

    private boolean b(w wVar) {
        az azVar;
        az.c cVar;
        w wVarF;
        if (wVar == null || (azVar = this.c) == null || (cVar = azVar.c) == null || (wVarF = cVar.f()) == null) {
            return false;
        }
        if (wVar.b() == wVarF.b() && wVar.a() == wVarF.a()) {
            return false;
        }
        return true;
    }

    public void a(w wVar) {
        if (b(wVar)) {
            c(wVar);
        }
    }

    public boolean c(int i, int i2) {
        return a(i, i2, true, true);
    }

    public boolean b(float f, int i) {
        return a(this.c.c.c() / 2, this.c.c.d() / 2, f, i);
    }

    public void a(w wVar, int i) {
        this.f.a(wVar, null, null, i);
    }

    public boolean b(int i, int i2) {
        az.c cVar;
        az azVar = this.c;
        if (azVar != null && (cVar = azVar.c) != null) {
            return a(cVar.c() / 2, this.c.c.d() / 2, false, false, i, i2);
        }
        return false;
    }

    public void d(int i, int i2) {
        if (this.d) {
            this.d = false;
            return;
        }
        if ((i == 0 && i2 == 0) || this.c == null) {
            return;
        }
        try {
            if (q.s) {
                PointF pointF = new PointF(0.0f, 0.0f);
                PointF pointF2 = new PointF(i, i2);
                az azVar = this.c;
                azVar.h.a(pointF, pointF2, azVar.c.e());
            }
            this.c.c.a(false, false);
        } catch (Throwable th) {
            cm.a(th, "MapController", "scrollBy");
        }
    }

    public void a(w wVar, float f) {
        if (!b(wVar) && !f(f)) {
            return;
        }
        c(wVar);
        e(f);
    }

    public void a(float f, float f2) {
        a(f, f2, 0, 0, 0);
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        switch (i) {
            case 19:
                d(0, -10);
                break;
            case 20:
                d(0, 10);
                break;
            case 21:
                d(-10, 0);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                d(10, 0);
                break;
        }
        return false;
    }

    public boolean a(float f, int i, int i2, int i3) {
        return a(i, i2, f, i3);
    }

    public void a(int i, int i2, float f, boolean z, boolean z2, int i3) {
        this.e.a(i, i2, f, z, z2, i3);
    }
}
