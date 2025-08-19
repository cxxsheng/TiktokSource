package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HGj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359141HGj extends FrameLayout {
    public final C0SVW a;
    public final float b;
    public final float c;
    public final C2359171HGm d;
    public final C2359151HGk e;
    public final C2359131HGi f;
    public final C2359161HGl g;
    public final boolean h;
    public final boolean i;
    public final int j;

    public final C0SVW getBean() {
        return this.a;
    }

    private final int getOffsetY() {
        return (-getMeasuredHeight()) / 2;
    }

    private final int getOffsetX() {
        return -((int) this.d.LIZ());
    }

    public final int LIZIZ(int i) {
        return (int) ((this.a.LIZ * i) + getOffsetX());
    }

    public final int LIZJ(int i) {
        return (int) ((this.a.LIZIZ * i) + getOffsetY());
    }

    public final float LIZ(float f) {
        return getContext().getResources().getDisplayMetrics().density * f * this.c;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.tag.TagView", "com_ss_android_ugc_aweme_shortvideo_tag_TagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C2359151HGk c2359151HGk = this.e;
        c2359151HGk.getClass();
        if (c2359151HGk.LJIIIIZZ.f.LIZJ.getLineCount() == 1) {
            RectF rectF = c2359151HGk.LIZ;
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, c2359151HGk.LIZ.height() / 2.0f, c2359151HGk.LIZIZ);
            RectF rectF2 = c2359151HGk.LIZJ;
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, c2359151HGk.LIZJ.height() / 2.0f, c2359151HGk.LJ);
        } else {
            RectF rectF3 = c2359151HGk.LIZ;
            float f = c2359151HGk.LJFF;
            canvas.drawRoundRect(rectF3, f, f, c2359151HGk.LIZIZ);
            RectF rectF4 = c2359151HGk.LIZJ;
            float f2 = c2359151HGk.LJI;
            canvas.drawRoundRect(rectF4, f2, f2, c2359151HGk.LJ);
        }
        C2359171HGm c2359171HGm = this.d;
        c2359171HGm.getClass();
        float f3 = 2;
        canvas.drawCircle(c2359171HGm.LIZ(), c2359171HGm.LJFF.getHeight() / 2.0f, (c2359171HGm.LIZLLL * c2359171HGm.LIZJ) / f3, c2359171HGm.LJ);
        canvas.drawCircle(c2359171HGm.LIZ(), c2359171HGm.LJFF.getHeight() / 2.0f, c2359171HGm.LIZ / f3, c2359171HGm.LIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2359141HGj(Context context, C0SVW bean) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.a = bean;
        this.b = 12.0f;
        this.c = TypedValue.applyDimension(2, 12.0f, context.getResources().getDisplayMetrics()) / TypedValue.applyDimension(1, 12.0f, context.getResources().getDisplayMetrics());
        this.d = new C2359171HGm(this);
        this.e = new C2359151HGk(this);
        this.f = new C2359131HGi(this);
        this.g = new C2359161HGl(this);
        this.h = bean.LJ;
        this.i = bean.LIZLLL > 1;
        this.j = (int) LIZ(5.0f);
        setWillNotDraw(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Number numberValueOf;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i);
        C2359161HGl c2359161HGl = this.g;
        c2359161HGl.LIZ.measure(View.MeasureSpec.makeMeasureSpec(c2359161HGl.LIZIZ, 1073741824), View.MeasureSpec.makeMeasureSpec(c2359161HGl.LIZIZ, 1073741824));
        c2359161HGl.LIZLLL.measure(View.MeasureSpec.makeMeasureSpec(c2359161HGl.LJ, 1073741824), View.MeasureSpec.makeMeasureSpec(c2359161HGl.LIZIZ, 1073741824));
        C2359131HGi c2359131HGi = this.f;
        int iMeasureText = (int) c2359131HGi.LIZJ.getPaint().measureText(c2359131HGi.LJI.getBean().LIZJ);
        int iLIZ = (int) c2359131HGi.LJI.LIZ(180.0f);
        C2359141HGj c2359141HGj = c2359131HGi.LJI;
        if (c2359141HGj.i) {
            if (c2359141HGj.h) {
                numberValueOf = Float.valueOf((((c2359141HGj.getBean().LIZ * size) - (c2359131HGi.LJI.e.LJII / 2)) - c2359131HGi.LJ) - c2359131HGi.LJFF);
            } else {
                numberValueOf = Integer.valueOf(size - (((c2359141HGj.LIZIZ(size) + c2359131HGi.LJI.e.LJII) + c2359131HGi.LJ) + c2359131HGi.LJFF));
            }
        } else if (c2359141HGj.h) {
            numberValueOf = Float.valueOf(((c2359141HGj.getBean().LIZ * size) - (c2359131HGi.LJI.e.LJII / 2)) - (c2359131HGi.LIZLLL * 2));
        } else {
            numberValueOf = Integer.valueOf(size - ((c2359141HGj.LIZIZ(size) + c2359131HGi.LJI.e.LJII) + (c2359131HGi.LIZLLL * 2)));
        }
        int iMin = Math.min(Math.min(iMeasureText, iLIZ), numberValueOf.intValue());
        this.f.LIZJ.measure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        if (this.i) {
            int i4 = this.e.LJII;
            C2359131HGi c2359131HGi2 = this.f;
            i3 = i4 + c2359131HGi2.LJ + iMin + c2359131HGi2.LJFF;
        } else {
            int i5 = this.e.LJII;
            int i6 = this.f.LIZLLL;
            i3 = i5 + i6 + iMin + i6;
        }
        C2359131HGi c2359131HGi3 = this.f;
        setMeasuredDimension(i3, (c2359131HGi3.LIZ * 2) + c2359131HGi3.LIZJ.getMeasuredHeight() + (this.j * 2));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        C2359151HGk c2359151HGk = this.e;
        if (c2359151HGk.LJIIIIZZ.h) {
            RectF rectF = c2359151HGk.LIZ;
            rectF.left = c2359151HGk.LIZLLL;
            rectF.right = (r3.getWidth() - c2359151HGk.LJII) - c2359151HGk.LIZLLL;
        } else {
            RectF rectF2 = c2359151HGk.LIZ;
            rectF2.left = c2359151HGk.LJII + c2359151HGk.LIZLLL;
            rectF2.right = r3.getWidth() - c2359151HGk.LIZLLL;
        }
        RectF rectF3 = c2359151HGk.LIZ;
        float f = c2359151HGk.LIZLLL;
        C2359141HGj c2359141HGj = c2359151HGk.LJIIIIZZ;
        rectF3.top = f + c2359141HGj.j;
        float height = c2359141HGj.getHeight();
        float f2 = c2359151HGk.LIZLLL;
        C2359141HGj c2359141HGj2 = c2359151HGk.LJIIIIZZ;
        rectF3.bottom = (height - f2) - c2359141HGj2.j;
        if (c2359141HGj2.h) {
            RectF rectF4 = c2359151HGk.LIZJ;
            float f3 = 2;
            rectF4.left = f2 / f3;
            rectF4.right = (c2359141HGj2.getWidth() - c2359151HGk.LJII) - (c2359151HGk.LIZLLL / f3);
        } else {
            RectF rectF5 = c2359151HGk.LIZJ;
            float f4 = 2;
            rectF5.left = c2359151HGk.LJII + (f2 / f4);
            rectF5.right = c2359141HGj2.getWidth() - (c2359151HGk.LIZLLL / f4);
        }
        RectF rectF6 = c2359151HGk.LIZJ;
        float f5 = 2;
        float f6 = c2359151HGk.LIZLLL / f5;
        C2359141HGj c2359141HGj3 = c2359151HGk.LJIIIIZZ;
        rectF6.top = f6 + c2359141HGj3.j;
        rectF6.bottom = (c2359141HGj3.getHeight() - (c2359151HGk.LIZLLL / f5)) - c2359151HGk.LJIIIIZZ.j;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        C2359131HGi c2359131HGi = this.f;
        C2359141HGj c2359141HGj = c2359131HGi.LJI;
        if (c2359141HGj.h) {
            if (c2359141HGj.i) {
                i7 = c2359131HGi.LJ;
            } else {
                i7 = c2359131HGi.LIZLLL;
            }
            c2359131HGi.LIZJ.layout(i7, ((c2359141HGj.getHeight() - c2359131HGi.LIZJ.getMeasuredHeight()) / 2) - c2359131HGi.LIZIZ, c2359131HGi.LIZJ.getMeasuredWidth() + i7, ((c2359131HGi.LJI.getHeight() + c2359131HGi.LIZJ.getMeasuredHeight()) / 2) - c2359131HGi.LIZIZ);
        } else {
            if (c2359141HGj.i) {
                i5 = c2359141HGj.e.LJII;
                i6 = c2359131HGi.LJ;
            } else {
                i5 = c2359141HGj.e.LJII;
                i6 = c2359131HGi.LIZLLL;
            }
            int i8 = i5 + i6;
            c2359131HGi.LIZJ.layout(i8, ((c2359141HGj.getHeight() - c2359131HGi.LIZJ.getMeasuredHeight()) / 2) - c2359131HGi.LIZIZ, c2359131HGi.LIZJ.getMeasuredWidth() + i8, ((c2359131HGi.LJI.getHeight() + c2359131HGi.LIZJ.getMeasuredHeight()) / 2) - c2359131HGi.LIZIZ);
        }
        C2359161HGl c2359161HGl = this.g;
        C2359141HGj c2359141HGj2 = c2359161HGl.LJI;
        if (c2359141HGj2.i) {
            if (c2359141HGj2.h) {
                int i9 = c2359161HGl.LIZJ;
                ImageView imageView = c2359161HGl.LIZ;
                int height = c2359141HGj2.getHeight();
                int i10 = c2359161HGl.LIZIZ;
                imageView.layout(i9, (height - i10) / 2, i10 + i9, (c2359161HGl.LJI.getHeight() + c2359161HGl.LIZIZ) / 2);
            } else {
                int i11 = c2359141HGj2.e.LJII + c2359161HGl.LIZJ;
                ImageView imageView2 = c2359161HGl.LIZ;
                int height2 = c2359141HGj2.getHeight();
                int i12 = c2359161HGl.LIZIZ;
                imageView2.layout(i11, (height2 - i12) / 2, i12 + i11, (c2359161HGl.LJI.getHeight() + c2359161HGl.LIZIZ) / 2);
            }
            int right = c2359161HGl.LJI.f.LIZJ.getRight() + c2359161HGl.LJFF;
            ImageView imageView3 = c2359161HGl.LIZLLL;
            int height3 = c2359161HGl.LJI.getHeight();
            int i13 = c2359161HGl.LJ;
            imageView3.layout(right, (height3 - i13) / 2, i13 + right, (c2359161HGl.LJI.getHeight() + c2359161HGl.LJ) / 2);
            return;
        }
        c2359161HGl.LIZ.layout(0, 0, 0, 0);
        c2359161HGl.LIZLLL.layout(0, 0, 0, 0);
    }
}
