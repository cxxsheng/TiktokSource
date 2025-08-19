package com.amap.api.mapcore2d;

import X.C0XNL;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;
import java.io.InputStream;

/* loaded from: classes41.dex */
public class cd extends View {
    public Bitmap a;
    public Bitmap b;
    public Bitmap c;
    public Bitmap d;
    public Paint e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5184m;
    public int n;
    public int o;
    public boolean p;
    public float q;
    public float r;
    public boolean s;

    public boolean com_amap_api_mapcore2d_cd__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_amap_api_mapcore2d_cd_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public int a() {
        return this.i;
    }

    public Bitmap c() {
        if (this.f) {
            return this.b;
        }
        return this.a;
    }

    public Point d() {
        return new Point(this.j, this.k - 2);
    }

    public void e() {
        if (getWidth() != 0 && getHeight() != 0) {
            f();
            postInvalidate();
        }
    }

    private void f() {
        int i = this.l;
        if (i != 0) {
            if (i == 2) {
                g();
            }
        } else {
            h();
        }
        this.j = this.f5184m;
        int height = (getHeight() - this.n) - this.g;
        this.k = height;
        if (this.j < 0) {
            this.j = 0;
        }
        if (height < 0) {
            this.k = 0;
        }
    }

    private void g() {
        if (this.s) {
            this.f5184m = (int) (getWidth() * this.q);
        } else {
            this.f5184m = (int) ((getWidth() * this.q) - this.h);
        }
        this.n = (int) (getHeight() * this.r);
    }

    private void h() {
        int i = this.i;
        if (i == 1) {
            this.f5184m = (getWidth() - this.h) / 2;
        } else if (i == 2) {
            this.f5184m = (getWidth() - this.h) - 10;
        } else {
            this.f5184m = 10;
        }
        this.n = 8;
    }

    public void b() {
        try {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                bitmap.recycle();
            }
            Bitmap bitmap2 = this.b;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.a = null;
            this.b = null;
            Bitmap bitmap3 = this.c;
            if (bitmap3 != null) {
                bitmap3.recycle();
                this.c = null;
            }
            Bitmap bitmap4 = this.d;
            if (bitmap4 != null) {
                bitmap4.recycle();
                this.d = null;
            }
            this.e = null;
        } catch (Throwable th) {
            Cdo.c(th, "WaterMarkerView", "destory");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void a(int i) {
        this.l = 0;
        this.i = i;
        e();
    }

    public void b(int i) {
        this.l = 1;
        this.n = i;
        e();
    }

    public void c(int i) {
        this.l = 1;
        this.f5184m = i;
        e();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        try {
            if (getWidth() == 0 || getHeight() == 0 || this.b == null) {
                return;
            }
            if (!this.p) {
                f();
                this.p = true;
            }
            canvas.drawBitmap(c(), this.j, this.k, this.e);
        } catch (Throwable th) {
            Cdo.c(th, "WaterMarkerView", "onDraw");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void a(boolean z) {
        try {
            this.f = z;
            if (!z) {
                this.e.setColor(ViewCompat.MEASURED_STATE_MASK);
            } else {
                this.e.setColor(-1);
            }
            invalidate();
        } catch (Throwable th) {
            Cdo.c(th, "WaterMarkerView", "changeBitmap");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static boolean com_amap_api_mapcore2d_cd_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(cd cdVar, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(cdVar.com_amap_api_mapcore2d_cd__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, cdVar);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public cd(Context context, y yVar) {
        InputStream inputStream;
        super(context);
        this.e = new Paint();
        this.f = false;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 10;
        this.k = 0;
        this.l = 0;
        this.f5184m = 10;
        this.n = 8;
        this.o = 0;
        this.p = false;
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = true;
        AssetManager assets = context.getResources().getAssets();
        InputStream inputStreamOpen = null;
        try {
            try {
                InputStream inputStreamOpen2 = assets.open("ap2d.data");
                try {
                    this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpen2);
                    this.a = cm.a(this.c, q.a);
                    inputStreamOpen2.close();
                    inputStreamOpen = assets.open("ap12d.data");
                    this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpen);
                    this.b = cm.a(this.d, q.a);
                    inputStreamOpen.close();
                    this.h = this.b.getWidth();
                    this.g = this.b.getHeight();
                    this.e.setAntiAlias(true);
                    this.e.setColor(ViewCompat.MEASURED_STATE_MASK);
                    this.e.setStyle(Paint.Style.STROKE);
                    try {
                        inputStreamOpen2.close();
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamOpen;
                    inputStreamOpen = inputStreamOpen2;
                    try {
                        Cdo.c(th, "WaterMarkerView", "create");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (Throwable th3) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                            }
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    } catch (Throwable th4) {
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (Throwable th5) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                                throw th4;
                            } catch (Throwable th6) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th6);
                                throw th4;
                            }
                        }
                        throw th4;
                    }
                }
            } catch (Throwable th7) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th7);
            }
        } catch (Throwable th8) {
            th = th8;
            inputStream = null;
        }
    }

    public void a(int i, int i2, int i3, int i4) {
        int i5 = this.h / 2;
        int i6 = this.g / 2;
        int i7 = i3 - i5;
        if (i > i7) {
            i = i7;
        }
        if (i < i5) {
            i = i5;
        }
        if (i2 < i6) {
            i2 = i6;
        }
        int i8 = i4 - i6;
        if (i2 > i8) {
            i2 = i8;
        }
        c(i - i5);
        b((i4 - i2) - i6);
    }
}
