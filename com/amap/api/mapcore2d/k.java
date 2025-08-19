package com.amap.api.mapcore2d;

import android.content.Context;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* loaded from: classes41.dex */
public class k {
    public static float I = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* renamed from: J, reason: collision with root package name */
    public static final float[] f5212J = new float[101];
    public static final float[] K = new float[101];

    /* renamed from: O, reason: collision with root package name */
    public static float f5213O;
    public static float P;
    public float A;
    public float B;
    public boolean C;
    public Interpolator D;
    public boolean E;
    public float F;
    public int G;
    public float H;
    public float L;
    public final float M;
    public float N;
    public int a;
    public int b;
    public int c;
    public float d;
    public float e;
    public float f;
    public int g;
    public int h;
    public float i;
    public float j;
    public float k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5214m;
    public int n;
    public int o;
    public int p;
    public int q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f5215t;
    public long u;
    public long v;
    public float w;
    public float x;
    public float y;
    public float z;

    public final int b() {
        return this.p;
    }

    public final int c() {
        return this.q;
    }

    public final float d() {
        return this.r;
    }

    public final float e() {
        return this.s;
    }

    public final float f() {
        return this.f5215t;
    }

    public final int h() {
        return this.a;
    }

    public final boolean a() {
        return this.C;
    }

    static {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11 = 0.0f;
        float f12 = 0.0f;
        for (int i = 0; i < 100; i++) {
            float f13 = i / 100.0f;
            float f14 = 1.0f;
            while (true) {
                f = 2.0f;
                f2 = ((f14 - f11) / 2.0f) + f11;
                f3 = 3.0f;
                f4 = 1.0f - f2;
                f5 = f2 * 3.0f * f4;
                f6 = f2 * f2 * f2;
                float f15 = (((f4 * 0.175f) + (f2 * 0.35000002f)) * f5) + f6;
                if (Math.abs(f15 - f13) < 1.0E-5d) {
                    break;
                } else if (f15 > f13) {
                    f14 = f2;
                } else {
                    f11 = f2;
                }
            }
            f5212J[i] = (f5 * ((f4 * 0.5f) + f2)) + f6;
            float f16 = 1.0f;
            while (true) {
                f7 = ((f16 - f12) / f) + f12;
                f8 = 1.0f - f7;
                f9 = f7 * f3 * f8;
                f10 = f7 * f7 * f7;
                float f17 = (((f8 * 0.5f) + f7) * f9) + f10;
                if (Math.abs(f17 - f13) < 1.0E-5d) {
                    break;
                }
                if (f17 > f13) {
                    f16 = f7;
                } else {
                    f12 = f7;
                }
                f = 2.0f;
                f3 = 3.0f;
            }
            K[i] = (f9 * ((f8 * 0.175f) + (f7 * 0.35000002f))) + f10;
        }
        float[] fArr = f5212J;
        K[100] = 1.0f;
        fArr[100] = 1.0f;
        f5213O = 8.0f;
        P = 1.0f;
        P = 1.0f / a(1.0f);
    }

    public boolean g() {
        float f;
        float f2;
        float interpolation;
        if (this.C) {
            return false;
        }
        int iCurrentAnimationTimeMillis = (int) (AnimationUtils.currentAnimationTimeMillis() - this.u);
        long j = iCurrentAnimationTimeMillis;
        long j2 = this.v;
        if (j < j2) {
            int i = this.a;
            if (i != 1) {
                if (i == 2) {
                    float f3 = iCurrentAnimationTimeMillis * this.w;
                    Interpolator interpolator = this.D;
                    if (interpolator == null) {
                        interpolation = a(f3);
                    } else {
                        interpolation = interpolator.getInterpolation(f3);
                    }
                    this.p = this.b + Math.round(this.x * interpolation);
                    this.q = this.c + Math.round(this.y * interpolation);
                    this.r = this.d + (this.z * interpolation);
                    this.s = this.e + (this.A * interpolation);
                    this.f5215t = this.f + (interpolation * this.B);
                }
            } else {
                float f4 = iCurrentAnimationTimeMillis / j2;
                int i2 = (int) (f4 * 100.0f);
                if (i2 < 100) {
                    float f5 = i2 / 100.0f;
                    int i3 = i2 + 1;
                    float[] fArr = f5212J;
                    float f6 = fArr[i2];
                    f2 = (fArr[i3] - f6) / ((i3 / 100.0f) - f5);
                    f = f6 + ((f4 - f5) * f2);
                } else {
                    f = 1.0f;
                    f2 = 0.0f;
                }
                this.F = ((f2 * this.G) / j2) * 1000.0f;
                int iRound = this.b + Math.round((this.g - r1) * f);
                this.p = iRound;
                int iMin = Math.min(iRound, this.f5214m);
                this.p = iMin;
                this.p = Math.max(iMin, this.l);
                int iRound2 = this.c + Math.round(f * (this.h - r1));
                this.q = iRound2;
                int iMin2 = Math.min(iRound2, this.o);
                this.q = iMin2;
                int iMax = Math.max(iMin2, this.n);
                this.q = iMax;
                if (this.p == this.g && iMax == this.h) {
                    this.C = true;
                    return true;
                }
            }
            return true;
        }
        this.p = this.g;
        this.q = this.h;
        this.r = this.i;
        this.s = this.j;
        this.f5215t = this.k;
        this.C = true;
        return true;
    }

    public final void a(boolean z) {
        this.C = z;
    }

    public k(Context context) {
        this(context, null);
    }

    private float b(float f) {
        return this.M * 386.0878f * f;
    }

    public static float a(float f) {
        float fExp;
        float f2 = f * f5213O;
        if (f2 < 1.0f) {
            fExp = f2 - (1.0f - ((float) Math.exp(-f2)));
        } else {
            fExp = 0.36787945f + ((1.0f - ((float) Math.exp(1.0f - f2))) * 0.63212055f);
        }
        return fExp * P;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k(Context context, Interpolator interpolator) {
        boolean z;
        if (context.getApplicationInfo().targetSdkVersion >= 11) {
            z = true;
        } else {
            z = false;
        }
        this(context, interpolator, z);
    }

    public k(Context context, Interpolator interpolator, boolean z) {
        this.H = ViewConfiguration.getScrollFriction();
        this.C = true;
        this.D = interpolator;
        this.M = context.getResources().getDisplayMetrics().density * 160.0f;
        this.L = b(ViewConfiguration.getScrollFriction());
        this.E = z;
        this.N = b(0.84f);
    }
}
