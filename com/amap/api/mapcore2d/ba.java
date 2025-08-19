package com.amap.api.mapcore2d;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* loaded from: classes41.dex */
public class ba {
    public final a[] a;
    public final int b;
    public final int c;
    public final a[] d;
    public boolean e;
    public long f;
    public an g;
    public Paint h;
    public Path i;

    private long d() {
        return System.nanoTime();
    }

    public int b() {
        int i = -1;
        for (int i2 = 0; i2 < this.b; i2++) {
            a[] aVarArr = this.a;
            a aVar = aVarArr[i2];
            if (aVar == null) {
                aVarArr[i2] = new a();
                this.a[i2].e = i2;
                return i2;
            }
            if (!aVar.c && i < 0) {
                i = i2;
            }
        }
        return i;
    }

    public void c() {
        for (int i = 0; i < this.b; i++) {
            a aVar = this.a[i];
            if (aVar != null) {
                Bitmap bitmap = aVar.a;
                if (bitmap != null && !bitmap.isRecycled()) {
                    this.a[i].a.recycle();
                }
                this.a[i].a = null;
            }
        }
    }

    public int a() {
        for (int i = 0; i < this.c; i++) {
            this.d[i] = null;
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            a aVar = this.a[i2];
            int i3 = 0;
            while (true) {
                if (i3 >= this.c) {
                    break;
                }
                a[] aVarArr = this.d;
                a aVar2 = aVarArr[i3];
                if (aVar2 == null) {
                    aVarArr[i3] = aVar;
                    break;
                }
                if (aVar2.d > aVar.d) {
                    aVarArr[i3] = aVar;
                    aVar = aVar2;
                }
                i3++;
            }
        }
        int i4 = -1;
        for (int i5 = 0; i5 < this.c; i5++) {
            a aVar3 = this.d[i5];
            if (aVar3 != null) {
                aVar3.c = false;
                if (i4 < 0) {
                    i4 = aVar3.e;
                }
            }
        }
        return i4;
    }

    public class a {
        public Bitmap a;
        public boolean c;
        public long d;
        public long f;
        public List<bx> g;
        public String b = "";
        public int e = -1;

        public a() {
        }
    }

    public Bitmap a(int i) {
        a aVar;
        if (i < 0 || i >= this.b || (aVar = this.a[i]) == null) {
            return null;
        }
        return aVar.a;
    }

    public int a(String str) {
        String str2;
        if (str != null && !str.equals("")) {
            for (int i = 0; i < this.b; i++) {
                a aVar = this.a[i];
                if (aVar != null && (str2 = aVar.b) != null && str2.equals(str)) {
                    if (!this.a[i].c) {
                        return -1;
                    }
                    if (this.e) {
                        long jD = d();
                        a aVar2 = this.a[i];
                        if (jD - aVar2.f > this.f) {
                            aVar2.c = false;
                            return -1;
                        }
                    }
                    a aVar3 = this.a[i];
                    if (aVar3.a == null) {
                        return -1;
                    }
                    aVar3.d = d();
                    return i;
                }
            }
        }
        return -1;
    }

    private void a(Bitmap bitmap, final List<bx> list) {
        j jVar = new j() { // from class: com.amap.api.mapcore2d.ba.1
            @Override // com.amap.api.mapcore2d.j
            public void a(Canvas canvas) {
                if (ba.this.h == null) {
                    ba.this.h = new Paint();
                    ba.this.h.setStyle(Paint.Style.STROKE);
                    ba.this.h.setDither(true);
                    ba.this.h.setAntiAlias(true);
                    ba.this.h.setStrokeJoin(Paint.Join.ROUND);
                    ba.this.h.setStrokeCap(Paint.Cap.ROUND);
                }
                if (ba.this.i == null) {
                    ba.this.i = new Path();
                }
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    bx bxVar = (bx) list.get(i);
                    if (bxVar != null) {
                        ba.this.h.setStrokeWidth(3.0f);
                        int iB = bxVar.b();
                        if (iB == 1) {
                            ba.this.h.setColor(-65536);
                        } else if (iB == 2) {
                            ba.this.h.setColor(-256);
                        } else if (iB == 3) {
                            ba.this.h.setColor(-16711936);
                        }
                        List<PointF> listA = bxVar.a();
                        int size2 = listA.size();
                        boolean z = true;
                        for (int i2 = 0; i2 < size2; i2++) {
                            PointF pointF = listA.get(i2);
                            if (pointF != null) {
                                if (z) {
                                    ba.this.i.moveTo(pointF.x, pointF.y);
                                    z = false;
                                } else {
                                    ba.this.i.lineTo(pointF.x, pointF.y);
                                }
                            }
                        }
                        canvas.drawPath(ba.this.i, ba.this.h);
                        ba.this.i.reset();
                    }
                }
            }
        };
        i iVar = new i(null);
        iVar.a(bitmap);
        iVar.a(jVar);
    }

    public ba(int i, int i2, boolean z, long j, an anVar) {
        this.b = i;
        this.c = i2;
        this.g = anVar;
        this.e = z;
        this.f = j * 1000000;
        if (i > 0) {
            this.a = new a[i];
            this.d = new a[i2];
        } else {
            this.a = null;
            this.d = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0080 A[Catch: all -> 0x00c2, TRY_ENTER, TryCatch #1 {all -> 0x00c2, blocks: (B:11:0x0010, B:15:0x0018, B:19:0x001e, B:21:0x0023, B:23:0x0027, B:25:0x002d, B:26:0x003c, B:28:0x0044, B:34:0x0060, B:40:0x0080, B:41:0x009b, B:43:0x00a3, B:47:0x00a9, B:49:0x00b7, B:38:0x0077, B:36:0x006a, B:32:0x0053), top: B:62:0x0010, inners: #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b7 A[Catch: all -> 0x00c2, TRY_LEAVE, TryCatch #1 {all -> 0x00c2, blocks: (B:11:0x0010, B:15:0x0018, B:19:0x001e, B:21:0x0023, B:23:0x0027, B:25:0x002d, B:26:0x003c, B:28:0x0044, B:34:0x0060, B:40:0x0080, B:41:0x009b, B:43:0x00a3, B:47:0x00a9, B:49:0x00b7, B:38:0x0077, B:36:0x006a, B:32:0x0053), top: B:62:0x0010, inners: #3, #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized int a(byte[] r7, byte[] r8, boolean r9, java.util.List<com.amap.api.mapcore2d.bx> r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.ba.a(byte[], byte[], boolean, java.util.List, java.lang.String):int");
    }
}
