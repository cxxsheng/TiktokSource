package X;

import Y.AUListenerS233S0100000_51;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.DraweeHolder;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.1HDy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2358511HDy extends C1HWW {
    public int H0;
    public int L0;
    public long P0;
    public DraweeHolder<GenericDraweeHierarchy> R;
    public int S;
    public int T;
    public final int U;
    public int V;
    public boolean V0;
    public int W;
    public Paint b1;
    public Matrix g1;
    public C1HEC p1;
    public C1HEL u1;

    public C2358511HDy() {
        throw null;
    }

    public long getDuration() {
        return this.P0;
    }

    public int getState() {
        return this.S;
    }

    public DraweeController getController() {
        return this.R.getController();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.R.onAttach();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.R.onDetach();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        this.R.onAttach();
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        this.R.onDetach();
    }

    public void setDuration(long j) {
        this.P0 = j;
    }

    public void setOnTransferListener(C1HEL c1hel) {
        this.u1 = c1hel;
    }

    public void setState(int i) {
        this.S = i;
    }

    public void setController(DraweeController draweeController) {
        this.R.setController(draweeController);
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        if (drawable == ((GenericDraweeHierarchy) this.R.getHierarchy()).getTopLevelDrawable()) {
            return true;
        }
        return false;
    }

    @Override // X.C1HWW, androidx.appcompat.widget.AppCompatImageView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!this.R.onTouchEvent(motionEvent) && !super.onTouchEvent(motionEvent)) {
            z = false;
        } else {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.gal.v.ima.tra40", "com_ss_android_ugc_aweme_commerce_sdk_gallery_view_image_TransferImage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        PropertyValuesHolder propertyValuesHolderOfFloat;
        PropertyValuesHolder propertyValuesHolderOfFloat2;
        PropertyValuesHolder propertyValuesHolderOfFloat3;
        PropertyValuesHolder propertyValuesHolderOfFloat4;
        PropertyValuesHolder propertyValuesHolderOfFloat5;
        C1HEC c1hec;
        Drawable drawable;
        if (getDrawable() == null) {
            return;
        }
        if (this.S != 0) {
            if (this.V0 && (drawable = getDrawable()) != null && getWidth() != 0 && getHeight() != 0) {
                this.p1 = new C1HEC();
                float intrinsicWidth = this.V / drawable.getIntrinsicWidth();
                float intrinsicHeight = this.W / drawable.getIntrinsicHeight();
                if (intrinsicWidth <= intrinsicHeight) {
                    intrinsicWidth = intrinsicHeight;
                }
                this.p1.LIZ = intrinsicWidth;
                float width = getWidth() / drawable.getIntrinsicWidth();
                float height = getHeight() / drawable.getIntrinsicHeight();
                if (width >= height) {
                    width = height;
                }
                if (this.T == 200 && this.U == 201) {
                    this.p1.LIZIZ = intrinsicWidth;
                } else {
                    this.p1.LIZIZ = width;
                }
                C1HEC c1hec2 = this.p1;
                C1HE7 c1he7 = new C1HE7();
                c1hec2.LIZLLL = c1he7;
                c1he7.a = this.H0;
                c1he7.b = this.L0;
                c1he7.c = this.V;
                c1he7.d = this.W;
                c1hec2.LJ = new C1HE7();
                float intrinsicWidth2 = drawable.getIntrinsicWidth() * this.p1.LIZIZ;
                float intrinsicHeight2 = drawable.getIntrinsicHeight();
                C1HEC c1hec3 = this.p1;
                float f = intrinsicHeight2 * c1hec3.LIZIZ;
                c1hec3.LJ.a = (getWidth() - intrinsicWidth2) / 2.0f;
                this.p1.LJ.b = (getHeight() - f) / 2.0f;
                C1HEC c1hec4 = this.p1;
                C1HE7 c1he72 = c1hec4.LJ;
                c1he72.c = intrinsicWidth2;
                c1he72.d = f;
                c1hec4.LJFF = new C1HE7();
            }
            C1HEC c1hec5 = this.p1;
            if (c1hec5 == null) {
                super.onDraw(canvas);
                return;
            }
            if (this.V0) {
                int i = this.S;
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            c1hec5.LIZJ = c1hec5.LIZ;
                            try {
                                c1hec5.LJFF = (C1HE7) c1hec5.LJ.clone();
                            } catch (CloneNotSupportedException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.gal.v.ima.tra20", "instcli1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    } else {
                        c1hec5.LIZJ = c1hec5.LIZIZ;
                        try {
                            c1hec5.LJFF = (C1HE7) c1hec5.LJ.clone();
                        } catch (CloneNotSupportedException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.gal.v.ima.tra20", "instou", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                } else {
                    c1hec5.LIZJ = c1hec5.LIZ;
                    try {
                        c1hec5.LJFF = (C1HE7) c1hec5.LIZLLL.clone();
                    } catch (CloneNotSupportedException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.gal.v.ima.tra20", "instin", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                }
            }
            canvas.drawPaint(this.b1);
            int saveCount = canvas.getSaveCount();
            canvas.save();
            if (getDrawable() != null && (c1hec = this.p1) != null) {
                Matrix matrix = this.g1;
                float f2 = c1hec.LIZJ;
                matrix.setScale(f2, f2);
                Matrix matrix2 = this.g1;
                float intrinsicWidth3 = (this.p1.LIZJ * r10.getIntrinsicWidth()) / 2.0f;
                C1HEC c1hec6 = this.p1;
                matrix2.postTranslate(-(intrinsicWidth3 - (c1hec6.LJFF.c / 2.0f)), -(((c1hec6.LIZJ * r10.getIntrinsicHeight()) / 2.0f) - (this.p1.LJFF.d / 2.0f)));
            }
            C1HE7 c1he73 = this.p1.LJFF;
            canvas.translate(c1he73.a, c1he73.b);
            C1HE7 c1he74 = this.p1.LJFF;
            canvas.clipRect(0.0f, 0.0f, c1he74.c, c1he74.d);
            canvas.concat(this.g1);
            getDrawable().draw(canvas);
            canvas.restoreToCount(saveCount);
            if (this.V0 && this.S != 3) {
                this.V0 = false;
                int i2 = this.T;
                if (i2 != 100) {
                    if (i2 == 200 && this.p1 != null) {
                        ValueAnimator valueAnimator = new ValueAnimator();
                        valueAnimator.setDuration(this.P0);
                        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                        if (this.U == 201) {
                            C1HEC c1hec7 = this.p1;
                            PropertyValuesHolder propertyValuesHolderOfFloat6 = PropertyValuesHolder.ofFloat("left", c1hec7.LIZLLL.a, c1hec7.LJ.a);
                            C1HEC c1hec8 = this.p1;
                            PropertyValuesHolder propertyValuesHolderOfFloat7 = PropertyValuesHolder.ofFloat("top", c1hec8.LIZLLL.b, c1hec8.LJ.b);
                            C1HEC c1hec9 = this.p1;
                            PropertyValuesHolder propertyValuesHolderOfFloat8 = PropertyValuesHolder.ofFloat("width", c1hec9.LIZLLL.c, c1hec9.LJ.c);
                            C1HEC c1hec10 = this.p1;
                            valueAnimator.setValues(propertyValuesHolderOfFloat6, propertyValuesHolderOfFloat7, propertyValuesHolderOfFloat8, PropertyValuesHolder.ofFloat("height", c1hec10.LIZLLL.d, c1hec10.LJ.d));
                            valueAnimator.addUpdateListener(new AUListenerS233S0100000_51(this, 14));
                        } else {
                            C1HEC c1hec11 = this.p1;
                            PropertyValuesHolder propertyValuesHolderOfFloat9 = PropertyValuesHolder.ofFloat("left", c1hec11.LIZLLL.a, c1hec11.LJ.a);
                            C1HEC c1hec12 = this.p1;
                            PropertyValuesHolder propertyValuesHolderOfFloat10 = PropertyValuesHolder.ofFloat("top", c1hec12.LIZLLL.b, c1hec12.LJ.b);
                            C1HEC c1hec13 = this.p1;
                            PropertyValuesHolder propertyValuesHolderOfFloat11 = PropertyValuesHolder.ofFloat("width", c1hec13.LIZLLL.c, c1hec13.LJ.c);
                            C1HEC c1hec14 = this.p1;
                            PropertyValuesHolder propertyValuesHolderOfFloat12 = PropertyValuesHolder.ofFloat("height", c1hec14.LIZLLL.d, c1hec14.LJ.d);
                            C1HEC c1hec15 = this.p1;
                            valueAnimator.setValues(PropertyValuesHolder.ofFloat("scale", c1hec15.LIZ, c1hec15.LIZIZ), propertyValuesHolderOfFloat9, propertyValuesHolderOfFloat10, propertyValuesHolderOfFloat11, propertyValuesHolderOfFloat12);
                            valueAnimator.addUpdateListener(new AUListenerS233S0100000_51(this, 15));
                        }
                        TimonTransmit.android_animation_Animator_addListener(valueAnimator, new AnimatorListenerAdapter() { // from class: X.1HE6
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                C1HEL c1hel = this.a.u1;
                                if (c1hel != null) {
                                    ((C1HE4) c1hel).LIZ.k = true;
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                C2358511HDy c2358511HDy = this.a;
                                int i3 = c2358511HDy.U;
                                if (i3 == 201) {
                                    C1HE7 c1he75 = c2358511HDy.p1.LJ;
                                    c2358511HDy.H0 = (int) c1he75.a;
                                    c2358511HDy.L0 = (int) c1he75.b;
                                    c2358511HDy.V = (int) c1he75.c;
                                    c2358511HDy.W = (int) c1he75.d;
                                }
                                if (c2358511HDy.S == 1 && i3 == 202) {
                                    c2358511HDy.S = 0;
                                }
                                C1HEL c1hel = c2358511HDy.u1;
                                if (c1hel != null) {
                                    ((C1HE4) c1hel).LIZ(c2358511HDy.S, c2358511HDy.T, i3);
                                }
                            }
                        });
                        if (this.S == 1) {
                            valueAnimator.start();
                            return;
                        } else {
                            valueAnimator.reverse();
                            return;
                        }
                    }
                    return;
                }
                if (this.p1 != null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    valueAnimator2.setDuration(this.P0);
                    valueAnimator2.setInterpolator(new AccelerateDecelerateInterpolator());
                    C1HEC c1hec16 = this.p1;
                    C1HE7 c1he75 = c1hec16.LIZLLL;
                    if (c1he75.c != 0.0f && c1he75.d != 0.0f) {
                        C1HE7 c1he76 = c1hec16.LJ;
                        if (c1he76.c != 0.0f && c1he76.d != 0.0f) {
                            propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("scale", c1hec16.LIZ, c1hec16.LIZIZ);
                            C1HEC c1hec17 = this.p1;
                            propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("left", c1hec17.LIZLLL.a, c1hec17.LJ.a);
                            C1HEC c1hec18 = this.p1;
                            propertyValuesHolderOfFloat3 = PropertyValuesHolder.ofFloat("top", c1hec18.LIZLLL.b, c1hec18.LJ.b);
                            C1HEC c1hec19 = this.p1;
                            propertyValuesHolderOfFloat4 = PropertyValuesHolder.ofFloat("width", c1hec19.LIZLLL.c, c1hec19.LJ.c);
                            C1HEC c1hec20 = this.p1;
                            propertyValuesHolderOfFloat5 = PropertyValuesHolder.ofFloat("height", c1hec20.LIZLLL.d, c1hec20.LJ.d);
                        } else {
                            float f3 = c1hec16.LIZ;
                            propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("scale", f3, f3);
                            float f4 = this.p1.LIZLLL.a;
                            propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("left", f4, f4);
                            float f5 = this.p1.LIZLLL.b;
                            propertyValuesHolderOfFloat3 = PropertyValuesHolder.ofFloat("top", f5, f5);
                            float f6 = this.p1.LIZLLL.c;
                            propertyValuesHolderOfFloat4 = PropertyValuesHolder.ofFloat("width", f6, f6);
                            float f7 = this.p1.LIZLLL.d;
                            propertyValuesHolderOfFloat5 = PropertyValuesHolder.ofFloat("height", f7, f7);
                        }
                    } else {
                        float f8 = c1hec16.LIZIZ;
                        propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("scale", f8, f8);
                        float f9 = this.p1.LJ.a;
                        propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("left", f9, f9);
                        float f10 = this.p1.LJ.b;
                        propertyValuesHolderOfFloat3 = PropertyValuesHolder.ofFloat("top", f10, f10);
                        float f11 = this.p1.LJ.c;
                        propertyValuesHolderOfFloat4 = PropertyValuesHolder.ofFloat("width", f11, f11);
                        float f12 = this.p1.LJ.d;
                        propertyValuesHolderOfFloat5 = PropertyValuesHolder.ofFloat("height", f12, f12);
                    }
                    valueAnimator2.setValues(propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2, propertyValuesHolderOfFloat3, propertyValuesHolderOfFloat4, propertyValuesHolderOfFloat5);
                    valueAnimator2.addUpdateListener(new AUListenerS233S0100000_51(this, 16));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.1HE9
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            C1HEL c1hel = this.a.u1;
                            if (c1hel != null) {
                                ((C1HE4) c1hel).LIZ.k = true;
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            C2358511HDy c2358511HDy = this.a;
                            C1HEL c1hel = c2358511HDy.u1;
                            if (c1hel != null) {
                                ((C1HE4) c1hel).LIZ(c2358511HDy.S, c2358511HDy.T, c2358511HDy.U);
                            }
                            C2358511HDy c2358511HDy2 = this.a;
                            if (c2358511HDy2.S == 1) {
                                c2358511HDy2.S = 0;
                            }
                        }
                    });
                    if (this.S == 1) {
                        valueAnimator2.start();
                        return;
                    } else {
                        valueAnimator2.reverse();
                        return;
                    }
                }
                return;
            }
            return;
        }
        canvas.drawPaint(this.b1);
        try {
            super.onDraw(canvas);
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.gal.v.ima.tra40", "odra", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
    }

    public C2358511HDy(Context context, int i) {
        super(context);
        this.T = 100;
        this.U = 201;
        this.P0 = 300L;
        this.g1 = new Matrix();
        Paint paint = new Paint();
        this.b1 = paint;
        paint.setAlpha(0);
        if (this.R == null) {
            this.R = DraweeHolder.create(new GenericDraweeHierarchyBuilder(getResources()).build(), getContext());
        }
    }
}
