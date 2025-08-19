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

/* renamed from: X.1HDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2358461HDt extends C1HWV {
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
    public C2358481HDv p1;
    public InterfaceC2358501HDx u1;

    public C2358461HDt() {
        throw null;
    }

    public long getDuration() {
        return this.P0;
    }

    public int getState() {
        return this.S;
    }

    public DraweeController getController() {
        return getDraweeHolder().getController();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        DraweeHolder<GenericDraweeHierarchy> draweeHolder = this.R;
        if (draweeHolder != null) {
            draweeHolder.onAttach();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        DraweeHolder<GenericDraweeHierarchy> draweeHolder = this.R;
        if (draweeHolder != null) {
            draweeHolder.onDetach();
        }
        ImageStopLossLanect.clearImage(this);
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        DraweeHolder<GenericDraweeHierarchy> draweeHolder = this.R;
        if (draweeHolder != null) {
            draweeHolder.onAttach();
        }
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        DraweeHolder<GenericDraweeHierarchy> draweeHolder = this.R;
        if (draweeHolder != null) {
            draweeHolder.onDetach();
        }
    }

    private DraweeHolder getDraweeHolder() {
        if (this.R == null) {
            this.R = DraweeHolder.create(new GenericDraweeHierarchyBuilder(getResources()).build(), getContext());
        }
        return this.R;
    }

    public void setDuration(long j) {
        this.P0 = j;
    }

    public void setOnTransferListener(InterfaceC2358501HDx interfaceC2358501HDx) {
        this.u1 = interfaceC2358501HDx;
    }

    public void setState(int i) {
        this.S = i;
    }

    public void setController(DraweeController draweeController) {
        getDraweeHolder().setController(draweeController);
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        if (drawable == getDraweeHolder().getHierarchy().getTopLevelDrawable()) {
            return true;
        }
        return false;
    }

    @Override // X.C1HWV, androidx.appcompat.widget.AppCompatImageView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!getDraweeHolder().onTouchEvent(motionEvent) && !super.onTouchEvent(motionEvent)) {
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gal.v.ima.tra40", "com_bytedance_android_gamecp_business_gallery_view_image_TransferImage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        C2358481HDv c2358481HDv;
        C2358481HDv c2358481HDv2;
        Matrix matrix;
        Drawable drawable;
        if (getDrawable() == null) {
            return;
        }
        if (this.S != 0) {
            if (this.V0 && (drawable = getDrawable()) != null && getWidth() != 0 && getHeight() != 0) {
                this.p1 = new C2358481HDv();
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
                C2358481HDv c2358481HDv3 = this.p1;
                C2358471HDu c2358471HDu = new C2358471HDu();
                c2358481HDv3.LIZLLL = c2358471HDu;
                c2358471HDu.a = this.H0;
                c2358471HDu.b = this.L0;
                c2358471HDu.c = this.V;
                c2358471HDu.d = this.W;
                c2358481HDv3.LJ = new C2358471HDu();
                float intrinsicWidth2 = drawable.getIntrinsicWidth() * this.p1.LIZIZ;
                float intrinsicHeight2 = drawable.getIntrinsicHeight();
                C2358481HDv c2358481HDv4 = this.p1;
                float f = intrinsicHeight2 * c2358481HDv4.LIZIZ;
                c2358481HDv4.LJ.a = (getWidth() - intrinsicWidth2) / 2.0f;
                this.p1.LJ.b = (getHeight() - f) / 2.0f;
                C2358481HDv c2358481HDv5 = this.p1;
                C2358471HDu c2358471HDu2 = c2358481HDv5.LJ;
                c2358471HDu2.c = intrinsicWidth2;
                c2358471HDu2.d = f;
                c2358481HDv5.LJFF = new C2358471HDu();
            }
            C2358481HDv c2358481HDv6 = this.p1;
            if (c2358481HDv6 == null) {
                super.onDraw(canvas);
                return;
            }
            if (this.V0) {
                int i = this.S;
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            c2358481HDv6.LIZJ = c2358481HDv6.LIZ;
                            try {
                                C2358471HDu c2358471HDu3 = c2358481HDv6.LJ;
                                if (c2358471HDu3 != null) {
                                    c2358481HDv6.LJFF = (C2358471HDu) c2358471HDu3.clone();
                                }
                            } catch (CloneNotSupportedException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gal.v.ima.tra20", "instcli1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    } else {
                        c2358481HDv6.LIZJ = c2358481HDv6.LIZIZ;
                        try {
                            C2358471HDu c2358471HDu4 = c2358481HDv6.LJ;
                            if (c2358471HDu4 != null) {
                                c2358481HDv6.LJFF = (C2358471HDu) c2358471HDu4.clone();
                            }
                        } catch (CloneNotSupportedException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.gal.v.ima.tra20", "instou", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                } else {
                    c2358481HDv6.LIZJ = c2358481HDv6.LIZ;
                    try {
                        C2358471HDu c2358471HDu5 = c2358481HDv6.LIZLLL;
                        if (c2358471HDu5 != null) {
                            c2358481HDv6.LJFF = (C2358471HDu) c2358471HDu5.clone();
                        }
                    } catch (CloneNotSupportedException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.g.bu.gal.v.ima.tra20", "instin", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                }
            }
            canvas.drawPaint(this.b1);
            int saveCount = canvas.getSaveCount();
            canvas.save();
            if (getDrawable() != null && (c2358481HDv2 = this.p1) != null && c2358481HDv2.LJFF != null && (matrix = this.g1) != null) {
                float f2 = c2358481HDv2.LIZJ;
                matrix.setScale(f2, f2);
                Matrix matrix2 = this.g1;
                float intrinsicWidth3 = (this.p1.LIZJ * r10.getIntrinsicWidth()) / 2.0f;
                C2358481HDv c2358481HDv7 = this.p1;
                matrix2.postTranslate(-(intrinsicWidth3 - (c2358481HDv7.LJFF.c / 2.0f)), -(((c2358481HDv7.LIZJ * r10.getIntrinsicHeight()) / 2.0f) - (this.p1.LJFF.d / 2.0f)));
            }
            C2358471HDu c2358471HDu6 = this.p1.LJFF;
            canvas.translate(c2358471HDu6.a, c2358471HDu6.b);
            C2358471HDu c2358471HDu7 = this.p1.LJFF;
            canvas.clipRect(0.0f, 0.0f, c2358471HDu7.c, c2358471HDu7.d);
            canvas.concat(this.g1);
            getDrawable().draw(canvas);
            canvas.restoreToCount(saveCount);
            if (this.V0 && this.S != 3) {
                this.V0 = false;
                int i2 = this.T;
                if (i2 != 100) {
                    if (i2 == 200 && (c2358481HDv = this.p1) != null && c2358481HDv.LIZLLL != null && c2358481HDv.LJ != null) {
                        ValueAnimator valueAnimator = new ValueAnimator();
                        valueAnimator.setDuration(this.P0);
                        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                        if (this.U == 201) {
                            C2358481HDv c2358481HDv8 = this.p1;
                            PropertyValuesHolder propertyValuesHolderOfFloat6 = PropertyValuesHolder.ofFloat("left", c2358481HDv8.LIZLLL.a, c2358481HDv8.LJ.a);
                            C2358481HDv c2358481HDv9 = this.p1;
                            PropertyValuesHolder propertyValuesHolderOfFloat7 = PropertyValuesHolder.ofFloat("top", c2358481HDv9.LIZLLL.b, c2358481HDv9.LJ.b);
                            C2358481HDv c2358481HDv10 = this.p1;
                            PropertyValuesHolder propertyValuesHolderOfFloat8 = PropertyValuesHolder.ofFloat("width", c2358481HDv10.LIZLLL.c, c2358481HDv10.LJ.c);
                            C2358481HDv c2358481HDv11 = this.p1;
                            valueAnimator.setValues(propertyValuesHolderOfFloat6, propertyValuesHolderOfFloat7, propertyValuesHolderOfFloat8, PropertyValuesHolder.ofFloat("height", c2358481HDv11.LIZLLL.d, c2358481HDv11.LJ.d));
                            valueAnimator.addUpdateListener(new AUListenerS233S0100000_51(this, 11));
                        } else {
                            C2358481HDv c2358481HDv12 = this.p1;
                            PropertyValuesHolder propertyValuesHolderOfFloat9 = PropertyValuesHolder.ofFloat("left", c2358481HDv12.LIZLLL.a, c2358481HDv12.LJ.a);
                            C2358481HDv c2358481HDv13 = this.p1;
                            PropertyValuesHolder propertyValuesHolderOfFloat10 = PropertyValuesHolder.ofFloat("top", c2358481HDv13.LIZLLL.b, c2358481HDv13.LJ.b);
                            C2358481HDv c2358481HDv14 = this.p1;
                            PropertyValuesHolder propertyValuesHolderOfFloat11 = PropertyValuesHolder.ofFloat("width", c2358481HDv14.LIZLLL.c, c2358481HDv14.LJ.c);
                            C2358481HDv c2358481HDv15 = this.p1;
                            PropertyValuesHolder propertyValuesHolderOfFloat12 = PropertyValuesHolder.ofFloat("height", c2358481HDv15.LIZLLL.d, c2358481HDv15.LJ.d);
                            C2358481HDv c2358481HDv16 = this.p1;
                            valueAnimator.setValues(PropertyValuesHolder.ofFloat("scale", c2358481HDv16.LIZ, c2358481HDv16.LIZIZ), propertyValuesHolderOfFloat9, propertyValuesHolderOfFloat10, propertyValuesHolderOfFloat11, propertyValuesHolderOfFloat12);
                            valueAnimator.addUpdateListener(new AUListenerS233S0100000_51(this, 12));
                        }
                        TimonTransmit.android_animation_Animator_addListener(valueAnimator, new AnimatorListenerAdapter() { // from class: X.1HDs
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                InterfaceC2358501HDx interfaceC2358501HDx = this.a.u1;
                                if (interfaceC2358501HDx != null) {
                                    ((C1HDX) interfaceC2358501HDx).LIZ.j = true;
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) throws Throwable {
                                C2358481HDv c2358481HDv17;
                                C2358471HDu c2358471HDu8;
                                C2358461HDt c2358461HDt = this.a;
                                int i3 = c2358461HDt.U;
                                if (i3 == 201 && (c2358481HDv17 = c2358461HDt.p1) != null && (c2358471HDu8 = c2358481HDv17.LJ) != null) {
                                    c2358461HDt.H0 = (int) c2358471HDu8.a;
                                    c2358461HDt.L0 = (int) c2358471HDu8.b;
                                    c2358461HDt.V = (int) c2358471HDu8.c;
                                    c2358461HDt.W = (int) c2358471HDu8.d;
                                }
                                if (c2358461HDt.S == 1 && i3 == 202) {
                                    c2358461HDt.S = 0;
                                }
                                InterfaceC2358501HDx interfaceC2358501HDx = c2358461HDt.u1;
                                if (interfaceC2358501HDx != null) {
                                    ((C1HDX) interfaceC2358501HDx).LIZ(c2358461HDt.S, c2358461HDt.T, i3);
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
                C2358481HDv c2358481HDv17 = this.p1;
                if (c2358481HDv17 != null && c2358481HDv17.LIZLLL != null && c2358481HDv17.LJ != null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    valueAnimator2.setDuration(this.P0);
                    valueAnimator2.setInterpolator(new AccelerateDecelerateInterpolator());
                    C2358481HDv c2358481HDv18 = this.p1;
                    C2358471HDu c2358471HDu8 = c2358481HDv18.LIZLLL;
                    if (c2358471HDu8.c != 0.0f && c2358471HDu8.d != 0.0f) {
                        C2358471HDu c2358471HDu9 = c2358481HDv18.LJ;
                        if (c2358471HDu9.c != 0.0f && c2358471HDu9.d != 0.0f) {
                            propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("scale", c2358481HDv18.LIZ, c2358481HDv18.LIZIZ);
                            C2358481HDv c2358481HDv19 = this.p1;
                            propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("left", c2358481HDv19.LIZLLL.a, c2358481HDv19.LJ.a);
                            C2358481HDv c2358481HDv20 = this.p1;
                            propertyValuesHolderOfFloat3 = PropertyValuesHolder.ofFloat("top", c2358481HDv20.LIZLLL.b, c2358481HDv20.LJ.b);
                            C2358481HDv c2358481HDv21 = this.p1;
                            propertyValuesHolderOfFloat4 = PropertyValuesHolder.ofFloat("width", c2358481HDv21.LIZLLL.c, c2358481HDv21.LJ.c);
                            C2358481HDv c2358481HDv22 = this.p1;
                            propertyValuesHolderOfFloat5 = PropertyValuesHolder.ofFloat("height", c2358481HDv22.LIZLLL.d, c2358481HDv22.LJ.d);
                        } else {
                            float f3 = c2358481HDv18.LIZ;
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
                        float f8 = c2358481HDv18.LIZIZ;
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
                    valueAnimator2.addUpdateListener(new AUListenerS233S0100000_51(this, 13));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.1HDf
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            InterfaceC2358501HDx interfaceC2358501HDx = this.a.u1;
                            if (interfaceC2358501HDx != null) {
                                ((C1HDX) interfaceC2358501HDx).LIZ.j = true;
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) throws Throwable {
                            C2358461HDt c2358461HDt = this.a;
                            InterfaceC2358501HDx interfaceC2358501HDx = c2358461HDt.u1;
                            if (interfaceC2358501HDx != null) {
                                ((C1HDX) interfaceC2358501HDx).LIZ(c2358461HDt.S, c2358461HDt.T, c2358461HDt.U);
                            }
                            C2358461HDt c2358461HDt2 = this.a;
                            if (c2358461HDt2.S == 1) {
                                c2358461HDt2.S = 0;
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
            CatcherTrace.reportThrowable(e4, "c.b.a.g.bu.gal.v.ima.tra40", "odra", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
    }

    public C2358461HDt(Context context, int i) {
        super(context);
        this.T = 100;
        this.U = 201;
        this.P0 = 300L;
        this.g1 = new Matrix();
        Paint paint = new Paint();
        this.b1 = paint;
        paint.setAlpha(0);
        this.R = getDraweeHolder();
    }
}
