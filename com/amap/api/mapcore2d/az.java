package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.amap.api.maps2d.MapsInitializer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes41.dex */
public class az {
    public static double a = 0.6499999761581421d;
    public d b;
    public c c;
    public b d;
    public a e;
    public v f;
    public com.amap.api.mapcore2d.b g;
    public av h;
    public an i;

    public class c {
        public boolean a;
        public com.amap.api.mapcore2d.b c;
        public ArrayList<cc> d;

        public int c() {
            return q.n;
        }

        public int d() {
            return q.o;
        }

        public com.amap.api.mapcore2d.b g() {
            return this.c;
        }

        public float e() {
            try {
                return az.this.h.j;
            } catch (Throwable th) {
                cm.a(th, "Mediator", "getZoomLevel");
                return 0.0f;
            }
        }

        public w f() {
            av avVar = az.this.h;
            w wVarB = avVar.b(avVar.l);
            az azVar = az.this;
            b bVar = azVar.d;
            if (bVar != null && bVar.a) {
                return azVar.h.f5170m;
            }
            return wVarB;
        }

        public int b() {
            try {
                return az.this.h.h;
            } catch (Throwable th) {
                cm.a(th, "Mediator", "getMinZoomLevel");
                return 0;
            }
        }

        public int a() {
            try {
                return az.this.h.i;
            } catch (Throwable th) {
                cm.a(th, "Mediator", "getMaxZoomLevel");
                return 0;
            }
        }

        public void a(cc ccVar) {
            this.d.add(ccVar);
        }

        public void b(cc ccVar) {
            this.d.remove(ccVar);
        }

        public void b(int i) {
            if (i <= 0) {
                return;
            }
            try {
                az.this.h.h = i;
                q.b(i);
            } catch (Throwable th) {
                cm.a(th, "Mediator", "setMinZoomLevel");
            }
        }

        public void a(int i) {
            if (i <= 0) {
                return;
            }
            try {
                az.this.h.i = i;
                q.a(i);
            } catch (Throwable th) {
                cm.a(th, "Mediator", "setMaxZoomLevel");
            }
        }

        public void b(w wVar) {
            w wVarF = az.this.c.f();
            if (wVar != null && !wVar.equals(wVarF)) {
                if (q.s) {
                    az.this.h.l = az.this.h.a(wVar);
                }
                a(false, true);
            }
        }

        public void a(float f) {
            double d;
            az azVar = az.this;
            av avVar = azVar.h;
            if (f != avVar.j) {
                avVar.j = f;
                double d2 = avVar.d / (1 << r2);
                float f2 = f - ((int) f);
                double d3 = f2;
                if (d3 < az.a) {
                    int i = avVar.b;
                    int i2 = (int) (i * ((d3 * 0.4d) + 1.0d));
                    avVar.a = i2;
                    d = d2 / (i2 / i);
                } else {
                    int i3 = avVar.b;
                    int i4 = (int) (i3 / (2.0f / (2.0f - ((1.0f - f2) * 0.4f))));
                    avVar.a = i4;
                    d = (d2 / 2.0d) / (i4 / i3);
                }
                avVar.k = d;
                com.amap.api.mapcore2d.b bVar = azVar.g;
                bVar.c[1] = f;
                bVar.f.a(f);
            }
            a(false, false);
        }

        public void a(w wVar) {
            if (wVar == null) {
                return;
            }
            if (q.s) {
                az.this.h.l = az.this.h.a(wVar);
            }
            a(false, false);
        }

        public c(com.amap.api.mapcore2d.b bVar) {
            this.a = true;
            this.c = bVar;
            this.d = new ArrayList<>();
        }

        public void a(int i, int i2) {
            if (i != q.n || i2 != q.o) {
                q.n = i;
                q.o = i2;
                a(true, false);
            }
        }

        public void a(boolean z, boolean z2) {
            bu buVar;
            Iterator<cc> it = this.d.iterator();
            while (it.hasNext()) {
                it.next().a(z, z2);
            }
            com.amap.api.mapcore2d.b bVar = az.this.g;
            if (bVar != null && (buVar = bVar.i) != null) {
                buVar.a(true);
                az.this.g.postInvalidate();
            }
        }
    }

    public class a {
        public bn<an> a;
        public boolean b;
        public boolean c;
        public String d;
        public int e;
        public int f;
        public String g;
        public String h;
        public String i;
        public String j;
        public boolean l;

        /* renamed from: m, reason: collision with root package name */
        public boolean f5173m;
        public Context n;
        public boolean o;

        private int c() {
            return 3;
        }

        public boolean a(int i, KeyEvent keyEvent) {
            return false;
        }

        public boolean a(MotionEvent motionEvent) {
            return false;
        }

        public boolean b(int i, KeyEvent keyEvent) {
            return false;
        }

        public boolean b(MotionEvent motionEvent) {
            return false;
        }

        public boolean a(an anVar, Context context) {
            boolean zAdd = false;
            if (anVar == null || anVar.b.equals("") || d(anVar.b)) {
                return false;
            }
            anVar.p = new bn<>();
            anVar.n = new ba(this.e, this.f, anVar.g, anVar.i, anVar);
            u uVar = new u(context, az.this.c.c.d, anVar);
            anVar.o = uVar;
            uVar.a(anVar.n);
            int size = this.a.size();
            if (anVar.e && size != 0) {
                int i = size - 1;
                while (true) {
                    if (i >= 0) {
                        an anVar2 = this.a.get(i);
                        if (anVar2 == null || !anVar2.e) {
                            i--;
                        } else {
                            this.a.add(i, anVar);
                            break;
                        }
                    } else {
                        break;
                    }
                }
            } else {
                zAdd = this.a.add(anVar);
            }
            d();
            if (anVar.a()) {
                a(anVar.b, true);
            }
            return zAdd;
        }

        private void d() {
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                an anVar = this.a.get(i);
                if (anVar != null) {
                    anVar.l = i;
                }
            }
        }

        public void a() {
            bn<an> bnVar = az.this.e.a;
            if (bnVar == null) {
                return;
            }
            Iterator<an> it = bnVar.iterator();
            while (it.hasNext()) {
                an next = it.next();
                if (next != null) {
                    next.b();
                }
            }
            az.this.e.a.clear();
            az.this.e.a = null;
        }

        public void b() {
            c cVar = az.this.c;
            if (cVar != null && cVar.c != null) {
                az.this.c.c.postInvalidate();
            }
        }

        public void a(boolean z) {
            this.l = z;
        }

        public void b(boolean z) {
            this.f5173m = z;
        }

        private void c(Canvas canvas) {
            az.this.g.j.a(canvas);
        }

        private void b(Canvas canvas) {
            if (this.f5173m) {
                az.this.f.a(canvas);
            }
        }

        private void c(String str) {
            if (str.equals("")) {
                return;
            }
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                an anVar = this.a.get(i);
                if (anVar != null && !anVar.b.equals(str) && anVar.e && anVar.a()) {
                    anVar.a(false);
                }
            }
        }

        private boolean d(String str) {
            bn<an> bnVar = this.a;
            if (bnVar == null) {
                return false;
            }
            int size = bnVar.size();
            for (int i = 0; i < size; i++) {
                an anVar = this.a.get(i);
                if (anVar != null && anVar.b.equals(str)) {
                    return true;
                }
            }
            return false;
        }

        public an b(String str) {
            bn<an> bnVar;
            if (!str.equals("") && (bnVar = this.a) != null && bnVar.size() != 0) {
                int size = this.a.size();
                for (int i = 0; i < size; i++) {
                    an anVar = this.a.get(i);
                    if (anVar != null && anVar.b.equals(str)) {
                        return anVar;
                    }
                }
            }
            return null;
        }

        public void a(String str) {
            if (str == null || str.equals("") || this.d.equals(str)) {
                return;
            }
            if (!str.equals("zh_cn") && !str.equals("en")) {
                return;
            }
            String str2 = q.g;
            if (str2 != null && !str2.equals("")) {
                this.g = q.g;
            } else if (str.equals("zh_cn")) {
                this.g = "GridMapV3";
            } else if (str.equals("en")) {
                this.g = "GridMapEnV3";
            }
            az.this.i = b(this.g);
            if (az.this.i == null) {
                az azVar = az.this;
                azVar.i = new an(azVar.h);
                an anVar = az.this.i;
                az azVar2 = az.this;
                anVar.q = new bv(azVar2, azVar2.i);
                az.this.i.j = new cb() { // from class: com.amap.api.mapcore2d.az.a.1
                    @Override // com.amap.api.mapcore2d.cb
                    public String a(int i, int i2, int i3) {
                        String str3 = q.h;
                        if (str3 != null && !str3.equals("")) {
                            return String.format(Locale.US, q.h, Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2));
                        }
                        return String.format(Locale.US, ax.a().b(), Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2), a.this.d);
                    }
                };
                String str3 = q.h;
                if (str3 != null && !str3.equals("")) {
                    az.this.i.h = false;
                } else {
                    az.this.i.h = true;
                }
                az.this.i.b = this.g;
                az.this.i.e = true;
                az.this.i.a(true);
                az.this.i.f = true;
                az.this.i.c = q.c;
                az.this.i.d = q.d;
                a(az.this.i, this.n);
            }
            a(this.g, true);
            this.d = str;
        }

        private void a(Canvas canvas) {
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                an anVar = this.a.get(i);
                if (anVar != null && anVar.a()) {
                    anVar.a(canvas);
                }
            }
        }

        public a(Context context) {
            this.f5173m = true;
            this.d = "zh_cn";
            this.h = "SatelliteMap3";
            this.i = "GridTmc3";
            this.j = "SateliteTmc3";
            if (context == null) {
                return;
            }
            this.n = context;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            int iC = (displayMetrics.widthPixels / az.this.h.a) + c();
            int iC2 = (displayMetrics.heightPixels / az.this.h.a) + c();
            int i = (iC * iC2) + iC + iC2;
            this.e = i;
            int i2 = (i / 8) + 1;
            this.f = i2;
            if (i2 == 0) {
                this.f = 1;
            } else if (i2 > 5) {
                this.f = 5;
            }
            a(context, "zh_cn");
        }

        private void a(Context context, String str) {
            if (this.a == null) {
                this.a = new bn<>();
            }
            String str2 = q.g;
            if (str2 != null && !str2.equals("")) {
                this.g = q.g;
            } else if (str.equals("zh_cn")) {
                this.g = "GridMapV3";
            } else if (str.equals("en")) {
                this.g = "GridMapEnV3";
            }
            an anVar = new an(az.this.h);
            anVar.j = new cb() { // from class: com.amap.api.mapcore2d.az.a.2
                @Override // com.amap.api.mapcore2d.cb
                public String a(int i, int i2, int i3) {
                    String str3 = q.h;
                    if (str3 != null && !str3.equals("")) {
                        return String.format(Locale.US, q.h, Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2));
                    }
                    return String.format(Locale.US, ax.a().b(), Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2), a.this.d);
                }
            };
            String str3 = q.h;
            if (str3 != null && !str3.equals("")) {
                anVar.h = false;
            } else {
                anVar.h = true;
            }
            anVar.b = this.g;
            anVar.e = true;
            anVar.f = true;
            anVar.c = q.c;
            anVar.d = q.d;
            anVar.q = new bv(az.this, anVar);
            anVar.a(true);
            a(anVar, context);
        }

        public boolean a(String str, boolean z) {
            if (str.equals("")) {
                return false;
            }
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                an anVar = this.a.get(i);
                if (anVar != null && anVar.b.equals(str)) {
                    anVar.a(z);
                    if (!anVar.e) {
                        return true;
                    }
                    if (z) {
                        int i2 = anVar.c;
                        if (i2 > anVar.d) {
                            az.this.c.a(i2);
                            az.this.c.b(anVar.d);
                        }
                        c(str);
                        az.this.c.a(false, false);
                        return true;
                    }
                }
            }
            return false;
        }

        public void a(Canvas canvas, Matrix matrix, float f, float f2) {
            try {
                if (this.l) {
                    canvas.save();
                    canvas.translate(f, f2);
                    canvas.concat(matrix);
                    a(canvas);
                    if (az.this.g.i.a()) {
                        b(canvas);
                    }
                    az.this.g.i.a(canvas);
                    canvas.restore();
                    if (!az.this.g.i.a()) {
                        b(canvas);
                    }
                    if (!this.b && !this.c) {
                        a(false);
                        az.this.c.c.b(new Matrix());
                        az.this.c.c.c(1.0f);
                        az.this.c.c.p();
                    }
                } else {
                    a(canvas);
                    az.this.g.i.a(canvas);
                    b(canvas);
                }
                c(canvas);
            } catch (Throwable th) {
                cm.a(th, "Mediator", "draw");
            }
        }
    }

    private void c() {
        bg.a();
        String strA = bg.a("cache_path", (String) null);
        if (strA != null) {
            u.a(strA);
        }
        bg.a().b("updateDataPeriodDate", t.a());
    }

    public void a() {
        this.e.a();
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        if (MapsInitializer.getUpdateDataActiveEnable() && q.b()) {
            c();
        }
    }

    public class b {
        public boolean a;
        public int b;

        public void b() {
            az azVar = az.this;
            azVar.c.a = false;
            bn<an> bnVar = azVar.e.a;
            if (bnVar != null && bnVar.size() != 0) {
                int size = az.this.e.a.size();
                for (int i = 0; i < size; i++) {
                    az.this.e.a.get(i).q.b();
                }
            }
        }

        public void c() {
            bn<an> bnVar = az.this.e.a;
            if (bnVar != null && bnVar.size() != 0) {
                try {
                    int size = az.this.e.a.size();
                    for (int i = 0; i < size; i++) {
                        az.this.e.a.get(i).q.d();
                    }
                } catch (Throwable unused) {
                }
            }
        }

        public void d() {
            bv bvVar;
            bn<an> bnVar = az.this.e.a;
            if (bnVar != null && bnVar.size() != 0) {
                int size = az.this.e.a.size();
                for (int i = 0; i < size; i++) {
                    an anVar = az.this.e.a.get(i);
                    if (anVar != null && (bvVar = anVar.q) != null) {
                        bvVar.c();
                    }
                }
            }
        }

        public void e() {
            bv bvVar;
            bn<an> bnVar = az.this.e.a;
            if (bnVar != null && bnVar.size() != 0) {
                int size = az.this.e.a.size();
                for (int i = 0; i < size; i++) {
                    an anVar = az.this.e.a.get(i);
                    if (anVar != null && (bvVar = anVar.q) != null) {
                        bvVar.h();
                    }
                }
            }
        }

        public void a() {
            bn<an> bnVar;
            if (az.this.e.o) {
                az.this.e.b();
            }
            int i = this.b + 1;
            this.b = i;
            if (i >= 20 && i % 20 == 0 && (bnVar = az.this.e.a) != null && bnVar.size() != 0) {
                int size = az.this.e.a.size();
                for (int i2 = 0; i2 < size; i2++) {
                    az.this.e.a.get(i2).q.i();
                }
            }
        }

        public b() {
            e();
        }
    }

    private void b() {
        if (MapsInitializer.getUpdateDataActiveEnable()) {
            bg.a();
            String strA = bg.a("updateDataPeriodDate");
            if (strA != null && !strA.equals("")) {
                if (t.a(strA, t.a()) > bg.a().a("period_day", q.q)) {
                    c();
                    return;
                }
                return;
            }
            bg.a().b("updateDataPeriodDate", t.a());
        }
    }

    public class d implements bh {
        public float b;
        public HashMap<Float, Float> c = new HashMap<>();

        public d() {
        }

        public float a(float f) {
            float fE = az.this.c.e();
            if (this.c.size() > 30 || fE != this.b) {
                this.b = fE;
                this.c.clear();
            }
            if (!this.c.containsKey(Float.valueOf(f))) {
                float fA = az.this.h.a(a(0, 0), a(0, 100));
                if (fA <= 0.0f) {
                    return 0.0f;
                }
                this.c.put(Float.valueOf(f), Float.valueOf((f / fA) * 100.0f));
            }
            return this.c.get(Float.valueOf(f)).floatValue();
        }

        @Override // com.amap.api.mapcore2d.bh
        public w a(int i, int i2) {
            PointF pointF = new PointF(i, i2);
            av avVar = az.this.h;
            return avVar.a(pointF, avVar.l, avVar.n, avVar.k, avVar.o);
        }

        @Override // com.amap.api.mapcore2d.bh
        public Point a(w wVar, Point point) {
            boolean zIsZoomGesturesEnabled;
            int i;
            int i2;
            if (wVar == null) {
                return null;
            }
            av avVar = az.this.h;
            PointF pointFB = avVar.b(wVar, avVar.l, avVar.n, avVar.k);
            bb bbVarL = az.this.c.c.l();
            Point point2 = az.this.c.c.a().h.n;
            if (bbVarL.f5178m) {
                try {
                    zIsZoomGesturesEnabled = az.this.g.h.isZoomGesturesEnabled();
                } catch (RemoteException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    zIsZoomGesturesEnabled = true;
                }
                if (bbVarL.l && zIsZoomGesturesEnabled) {
                    float f = bb.j;
                    float f2 = (int) pointFB.x;
                    PointF pointF = bbVarL.f;
                    float f3 = pointF.x;
                    PointF pointF2 = bbVarL.g;
                    float f4 = ((f2 - f3) * f) + f3 + (pointF2.x - f3);
                    float f5 = (int) pointFB.y;
                    float f6 = pointF.y;
                    float f7 = (f * (f5 - f6)) + f6 + (pointF2.y - f6);
                    i = (int) f4;
                    i2 = (int) f7;
                    if (f4 >= i + 0.5d) {
                        i++;
                    }
                    if (f7 >= i2 + 0.5d) {
                        i2++;
                    }
                } else {
                    i = (int) pointFB.x;
                    i2 = (int) pointFB.y;
                }
            } else {
                float f8 = az.this.h.c;
                int i3 = (int) pointFB.x;
                float f9 = ((i3 - r0) * f8) + point2.x;
                int i4 = (int) pointFB.y;
                float f10 = (f8 * (i4 - r1)) + point2.y;
                i = (int) f9;
                i2 = (int) f10;
                if (f9 >= i + 0.5d) {
                    i++;
                }
                if (f10 >= i2 + 0.5d) {
                    i2++;
                }
            }
            Point point3 = new Point(i, i2);
            if (point != null) {
                point.x = point3.x;
                point.y = point3.y;
            }
            return point3;
        }

        public int a(int i, int i2, int i3) {
            return a(i, i2, i3, false);
        }

        public int b(int i, int i2, int i3) {
            return a(i, i2, i3, true);
        }

        private int a(int i, int i2, int i3, boolean z) {
            if (i <= 0) {
                i = az.this.c.c();
            }
            if (i2 <= 0) {
                i2 = az.this.c.d();
            }
            w wVarA = a(i3, i2 - i3);
            w wVarA2 = a(i - i3, i3);
            if (z) {
                return Math.abs(wVarA.a() - wVarA2.a());
            }
            return Math.abs(wVarA.b() - wVarA2.b());
        }
    }

    public void a(boolean z) {
        this.e.b(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.content.Context r15) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.IllegalArgumentException {
        /*
            r14 = this;
            java.lang.String r11 = "Mediator"
            java.lang.String r10 = "initialize"
            android.util.DisplayMetrics r0 = new android.util.DisplayMetrics
            r0.<init>()
            android.content.Context r0 = r15.getApplicationContext()
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r12 = r0.getDisplayMetrics()
            java.lang.Class r1 = r12.getClass()     // Catch: java.lang.SecurityException -> L20 java.lang.NoSuchFieldException -> L25
            java.lang.String r0 = "densityDpi"
            java.lang.reflect.Field r13 = r1.getField(r0)     // Catch: java.lang.SecurityException -> L20 java.lang.NoSuchFieldException -> L25
            goto L2a
        L20:
            r0 = move-exception
            com.amap.api.mapcore2d.cm.a(r0, r11, r10)
            goto L29
        L25:
            r0 = move-exception
            com.amap.api.mapcore2d.cm.a(r0, r11, r10)
        L29:
            r13 = 0
        L2a:
            r8 = 153600(0x25800, double:7.58885E-319)
            r7 = 3
            r3 = 1
            r6 = 2
            if (r13 == 0) goto L67
            int r1 = r12.widthPixels
            int r0 = r12.heightPixels
            int r1 = r1 * r0
            long r4 = (long) r1
            r2 = 160(0xa0, float:2.24E-43)
            int r1 = r13.getInt(r12)     // Catch: java.lang.IllegalAccessException -> L5b java.lang.IllegalArgumentException -> L60
            r0 = 120(0x78, float:1.68E-43)
            if (r1 > r0) goto L43
            goto L7c
        L43:
            if (r1 <= r2) goto L64
            r0 = 240(0xf0, float:3.36E-43)
            if (r1 > r0) goto L4c
            com.amap.api.mapcore2d.q.f5216m = r6
            goto L7e
        L4c:
            int r0 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r0 <= 0) goto L53
            com.amap.api.mapcore2d.q.f5216m = r6
            goto L7e
        L53:
            if (r0 >= 0) goto L58
            com.amap.api.mapcore2d.q.f5216m = r3
            goto L7e
        L58:
            com.amap.api.mapcore2d.q.f5216m = r7
            goto L7e
        L5b:
            r0 = move-exception
            com.amap.api.mapcore2d.cm.a(r0, r11, r10)
            goto L64
        L60:
            r0 = move-exception
            com.amap.api.mapcore2d.cm.a(r0, r11, r10)
        L64:
            com.amap.api.mapcore2d.q.f5216m = r7
            goto L7e
        L67:
            int r1 = r12.widthPixels
            int r0 = r12.heightPixels
            int r1 = r1 * r0
            long r1 = (long) r1
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r0 <= 0) goto L74
            com.amap.api.mapcore2d.q.f5216m = r6
            goto L7e
        L74:
            if (r0 >= 0) goto L79
            com.amap.api.mapcore2d.q.f5216m = r3
            goto L7e
        L79:
            com.amap.api.mapcore2d.q.f5216m = r7
            goto L7e
        L7c:
            com.amap.api.mapcore2d.q.f5216m = r3
        L7e:
            int r0 = com.amap.api.mapcore2d.q.f5216m
            if (r0 == r6) goto L86
            r0 = 18
            com.amap.api.mapcore2d.q.c = r0
        L86:
            com.amap.api.mapcore2d.bg.a(r15)
            boolean r0 = com.amap.api.maps2d.MapsInitializer.getUpdateDataActiveEnable()
            java.lang.String r1 = "UpdateDataActiveEnable"
            if (r0 == 0) goto L97
            com.amap.api.mapcore2d.bg.a()
            com.amap.api.mapcore2d.bg.b(r1, r3)
        L97:
            com.amap.api.mapcore2d.bg.a()
            r0 = 0
            boolean r0 = com.amap.api.mapcore2d.bg.a(r1, r0)
            com.amap.api.maps2d.MapsInitializer.setUpdateDataActiveEnable(r0)
            r14.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.az.a(android.content.Context):void");
    }

    public az(Context context, com.amap.api.mapcore2d.b bVar, int i) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        this.g = bVar;
        c cVar = new c(bVar);
        this.c = cVar;
        av avVar = new av(cVar);
        this.h = avVar;
        avVar.a = i;
        avVar.b = i;
        avVar.a();
        a(context);
        this.e = new a(context);
        this.b = new d();
        this.d = new b();
        this.f = new v(bVar);
        this.c.a(false, false);
    }
}
