package com.amap.api.mapcore2d;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* loaded from: classes41.dex */
public class i {
    public Bitmap a;
    public Canvas b;
    public Bitmap.Config c;

    public i(Bitmap.Config config) {
        this.c = config;
    }

    public void a(Bitmap bitmap) {
        this.a = bitmap;
        this.b = new Canvas(this.a);
    }

    public void a(j jVar) {
        this.b.save(1);
        jVar.a(this.b);
        this.b.restore();
    }
}
