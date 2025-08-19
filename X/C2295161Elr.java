package X;

import Y.AUListenerS231S0100000_49;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.1Elr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295161Elr extends Drawable implements Animatable {
    public int a;
    public int b;
    public float g;
    public int j;
    public float k;
    public Paint l;
    public Matrix n;
    public Paint p;
    public float q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public Paint f4849t;
    public float v;
    public int x;
    public AnimatorSet y;
    public boolean z;
    public final PointF c = new PointF();
    public final PointF d = new PointF();
    public final RectF e = new RectF();
    public final RectF f = new RectF();
    public int h = 0;

    /* renamed from: m, reason: collision with root package name */
    public float f4848m = 1.0f;
    public final List<C2295191Elu> u = new ArrayList();
    public float w = -1.0f;
    public final C2295171Els A = new C2295171Els(this);
    public final AUListenerS231S0100000_49 B = new AUListenerS231S0100000_49(this, 30);
    public final AUListenerS231S0100000_49 C = new AUListenerS231S0100000_49(this, 31);
    public final int i = 0;
    public Path o = new Path();

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null && animatorSet.isRunning()) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.z = false;
        if (!isRunning()) {
            return;
        }
        this.y.cancel();
        ArrayList<Animator> childAnimations = this.y.getChildAnimations();
        if (childAnimations != null) {
            Iterator<Animator> it = childAnimations.iterator();
            while (it.hasNext()) {
                Animator next = it.next();
                TimonTransmit.android_animation_Animator_removeListener(next, this.A);
                next.removeAllListeners();
                if (next instanceof ValueAnimator) {
                    ((ValueAnimator) next).removeAllUpdateListeners();
                }
            }
        }
        this.y = null;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimatorOfFloat;
        if (this.a > 0) {
            this.z = false;
            this.g = -1.0f;
            LIZLLL(0.0f, true);
            this.h = 2;
            this.w = -1.0f;
            this.x = 0;
            stop();
            if ((this.i & 1) != 1) {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(200L);
            } else {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(1L);
            }
            valueAnimatorOfFloat.addUpdateListener(this.C);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.addUpdateListener(this.B);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, this.A);
            valueAnimatorOfFloat2.setDuration(1700L);
            valueAnimatorOfFloat2.setRepeatCount(-1);
            valueAnimatorOfFloat2.setRepeatMode(1);
            valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(valueAnimatorOfFloat2).after(valueAnimatorOfFloat);
            animatorSet.start();
            this.y = animatorSet;
            return;
        }
        this.z = true;
    }

    public final void LIZ() {
        List<C2295191Elu> list = this.u;
        int i = this.a;
        ((ArrayList) list).add(new C2295191Elu(i * 0.072f, i, this.k, this.x + 0.0f, 315));
        List<C2295191Elu> list2 = this.u;
        int i2 = this.a;
        ((ArrayList) list2).add(new C2295191Elu(i2 * 0.072f, i2, this.k, this.x + 0.0f, 30));
        List<C2295191Elu> list3 = this.u;
        int i3 = this.a;
        ((ArrayList) list3).add(new C2295191Elu(i3 * 0.043f, i3, this.k, this.x + 0.0f, 100));
        List<C2295191Elu> list4 = this.u;
        int i4 = this.a;
        ((ArrayList) list4).add(new C2295191Elu(i4 * 0.072f, i4, this.k, this.x + 0.1f, 180));
        List<C2295191Elu> list5 = this.u;
        int i5 = this.a;
        ((ArrayList) list5).add(new C2295191Elu(i5 * 0.05f, i5, this.k, 0.3f + this.x, 260));
        List<C2295191Elu> list6 = this.u;
        int i6 = this.a;
        ((ArrayList) list6).add(new C2295191Elu(i6 * 0.1f, i6, this.k, 0.4f + this.x, 130));
        List<C2295191Elu> list7 = this.u;
        int i7 = this.a;
        ((ArrayList) list7).add(new C2295191Elu(i7 * 0.072f, i7, this.k, 0.55f + this.x, 50));
        List<C2295191Elu> list8 = this.u;
        int i8 = this.a;
        ((ArrayList) list8).add(new C2295191Elu(i8 * 0.086f, i8, this.k, this.x + 0.7f, 230));
        List<C2295191Elu> list9 = this.u;
        int i9 = this.a;
        ((ArrayList) list9).add(new C2295191Elu(i9 * 0.043f, i9, this.k, this.x + 0.7f, 100));
        List<C2295191Elu> list10 = this.u;
        int i10 = this.a;
        ((ArrayList) list10).add(new C2295191Elu(i10 * 0.057f, i10, this.k, 0.75f + this.x, 0));
        List<C2295191Elu> list11 = this.u;
        int i11 = this.a;
        ((ArrayList) list11).add(new C2295191Elu(i11 * 0.072f, i11, this.k, 0.8f + this.x, BuildConfig.VERSION_CODE));
        List<C2295191Elu> list12 = this.u;
        int i12 = this.a;
        ((ArrayList) list12).add(new C2295191Elu(i12 * 0.05f, i12, this.k, 0.9f + this.x, 270));
        List<C2295191Elu> list13 = this.u;
        int i13 = this.a;
        ((ArrayList) list13).add(new C2295191Elu(i13 * 0.072f, i13, this.k, 0.92f + this.x, 130));
    }

    public final void LIZJ(int i) {
        this.j = i;
        if (this.a > 0) {
            this.l.setColor(i);
            if (this.b > 0) {
                Paint paint = this.f4849t;
                int i2 = this.b;
                float f = i2;
                float fSqrt = (float) (i2 * Math.sqrt(2.0d));
                int i3 = this.j;
                paint.setShader(new RadialGradient(f, f, fSqrt, new int[]{i3, i3, ViewCompat.MEASURED_SIZE_MASK, ViewCompat.MEASURED_SIZE_MASK}, new float[]{0.0f, 0.36f, 0.74f, 1.0f}, Shader.TileMode.CLAMP));
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        if (rect == null) {
            return;
        }
        int iWidth = rect.width();
        int iHeight = rect.height();
        if (iWidth > 0 && iHeight > 0) {
            int iMin = Math.min(iWidth, iHeight);
            this.a = iMin;
            int i = iMin / 2;
            this.b = i;
            this.k = i * 0.5f;
            this.r = iMin * 0.32f;
            this.q = iMin * 0.14f;
            this.f4849t.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            RectF rectF = this.e;
            int i2 = this.a;
            rectF.set(0.0f, 0.0f, i2, i2);
            this.v = (this.b * 1.0f) / 425.0f;
            LIZJ(this.j);
            if (this.z) {
                if (isRunning()) {
                    this.z = false;
                } else {
                    start();
                }
            }
        }
    }

    public C2295161Elr(Context context) {
        Paint paint = new Paint(5);
        this.p = paint;
        paint.setColor(-986896);
        this.l = new Paint(5);
        this.n = new Matrix();
        this.f4849t = new Paint(5);
        LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0614df));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0283  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r29) {
        /*
            Method dump skipped, instructions count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2295161Elr.draw(android.graphics.Canvas):void");
    }

    public final void LIZLLL(float f, boolean z) {
        this.h = z ? 1 : 0;
        float f2 = 1.0f;
        if (f <= 1.0f) {
            if (f < 0.0f) {
                f2 = 0.0f;
            } else {
                f2 = f;
            }
        }
        if (this.g == f2) {
            return;
        }
        this.w = -1.0f;
        if (!((ArrayList) this.u).isEmpty()) {
            ((ArrayList) this.u).clear();
        }
        this.g = f2;
        if (this.a > 0) {
            float f3 = this.q * 2.0f * f2;
            this.s = f3;
            this.o.reset();
            float f4 = 0.5f * f3;
            this.o.moveTo(f4, 0.0f);
            float f5 = 0.3815f * f2;
            float f6 = 0.1936f * f2;
            float f7 = 1.1266f - f6;
            float f8 = 0.0f * f3;
            float f9 = f3 * 0.75f;
            this.o.cubicTo(f3 * (0.8815f - f5), f8, f3 * f7, f3 * ((1.366f - f7) / 0.57733333f), f3 * 0.933f, f9);
            float f10 = (0.19210005f * f2) + 0.7409f;
            float f11 = 0.2591f - (f2 * 0.19209999f);
            this.o.cubicTo(f3 * f10, f3 * ((1.366f - f10) / 0.57733333f), f3 * f11, f3 * (((f11 - 0.067f) / 0.57733333f) + 0.75f), f3 * 0.067f, f9);
            float f12 = f6 - 0.1266f;
            this.o.cubicTo(f3 * f12, f3 * (((f12 - 0.067f) / 0.57733333f) + 0.75f), f3 * (f5 + 0.1185f), f8, f4, f8);
            this.o.close();
            if (isRunning()) {
                stop();
            }
            invalidateSelf();
        }
    }

    public static void LIZIZ(PointF pointF, float f, float f2, float f3, float f4) {
        pointF.x = f;
        pointF.y = f2;
        if (f4 == 0.0f) {
            return;
        }
        double d = f4;
        double d2 = f3;
        pointF.x = (float) (f + (Math.cos(d2) * d));
        pointF.y = (float) (pointF.y + (d * Math.sin(d2)));
    }
}
