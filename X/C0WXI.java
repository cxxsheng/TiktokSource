package X;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0WXI, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WXI extends FrameLayout {
    public static float l;

    /* renamed from: m, reason: collision with root package name */
    public static float f2369m;
    public static float n;
    public C0WXK a;
    public View b;
    public ViewGroup c;
    public ImageView d;
    public boolean e;
    public boolean f;
    public Intent g;
    public String[] h;
    public float i;
    public static final float j = UnitUtils.dp2px(90.0d);
    public static final float k = UnitUtils.dp2px(50.0d);
    public static final int o = UnitUtils.dp2px(2.0d);

    public final String[] getCurrentBackUrlAllowList() {
        return this.h;
    }

    public final Intent getCurrentIntent() {
        return this.g;
    }

    public final C0WXK getDrawFinishListener() {
        return this.a;
    }

    public final boolean getMove() {
        return this.f;
    }

    public final float getVirtualBarHeight() {
        return this.i;
    }

    private final float getParentHeight() {
        View view;
        Object parent = getParent();
        if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
            return view.getHeight();
        }
        return 0.0f;
    }

    public final void setCurrentBackUrlAllowList(String[] strArr) {
        this.h = strArr;
    }

    public final void setCurrentIntent(Intent intent) {
        this.g = intent;
    }

    public final void setDrawFinishListener(C0WXK c0wxk) {
        this.a = c0wxk;
    }

    public final void setFromOppoStore(boolean z) {
        this.e = z;
    }

    public final void setMove(boolean z) {
        this.f = z;
    }

    public final void setVirtualBarHeight(float f) {
        this.i = f;
    }

    public final void setNeedBackArrow(boolean z) {
        ImageView imageView = this.d;
        if (imageView != null) {
            ViewExtensionsKt.LJIIJJI(imageView, z);
        }
    }

    public final void setPxToTop(float f) {
        setTranslationY(f);
        setVisibility(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        C0WXK c0wxk = this.a;
        if (c0wxk != null) {
            c0wxk.LIZIZ(this);
        }
    }

    public final void setAnchorBackgroundColor(int i) {
        GradientDrawable gradientDrawable;
        ViewGroup viewGroup = this.c;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentContentView");
            viewGroup = null;
        }
        Drawable background = viewGroup.getBackground();
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            gradientDrawable.setColor(i);
        }
    }

    public final void setPxToBottom(final float f) {
        if (getParentHeight() <= 0.0f) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0WXJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ(f);
                }
            });
        } else {
            LIZ(f);
        }
    }

    public final void LIZ(float f) {
        float parentHeight = getParentHeight();
        if (parentHeight <= 0.0f) {
            return;
        }
        float height = parentHeight - getHeight();
        setTranslationY(RangesKt___RangesKt.coerceAtLeast(j, RangesKt___RangesKt.coerceAtMost(height - f, height - k)));
        setVisibility(0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        boolean z = false;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!this.e) {
                        float rawY = event.getRawY() - n;
                        if (getY() + rawY < 0.0f) {
                            rawY = -getY();
                        } else {
                            float y = getY() + rawY + getHeight() + this.i;
                            Intrinsics.checkNotNull(getParent(), "null cannot be cast to non-null type android.view.ViewGroup");
                            if (y > ((View) r0).getHeight()) {
                                Intrinsics.checkNotNull(getParent(), "null cannot be cast to non-null type android.view.ViewGroup");
                                rawY = ((((View) r0).getHeight() - getHeight()) - getY()) - this.i;
                            }
                        }
                        setTranslationY(getTranslationY() + ((int) rawY));
                        n = event.getRawY();
                    }
                }
            } else {
                float fAbs = Math.abs(Math.abs(event.getRawX()) - Math.abs(l));
                float fAbs2 = Math.abs(Math.abs(event.getRawY()) - Math.abs(f2369m));
                if (((float) Math.sqrt((fAbs * fAbs) + (fAbs2 * fAbs2))) < o) {
                    callOnClick();
                }
                Intrinsics.checkNotNull(getParent(), "null cannot be cast to non-null type android.view.ViewGroup");
                float height = ((View) r0).getHeight() - this.i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, new int[2]);
                getY();
                getHeight();
                float f = j;
                if (f > getY()) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "y", getY(), f);
                    objectAnimatorOfFloat.setDuration(200L);
                    objectAnimatorOfFloat.start();
                } else {
                    float f2 = height - k;
                    if (f2 < getY() + getHeight()) {
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "y", getY(), f2 - getHeight());
                        objectAnimatorOfFloat2.setDuration(200L);
                        objectAnimatorOfFloat2.start();
                    }
                }
            }
            z = true;
        } else {
            l = event.getRawX();
            f2369m = event.getRawY();
            event.getRawX();
            n = event.getRawY();
            float rawX = event.getRawX();
            float rawY2 = event.getRawY();
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            int measuredWidth = getMeasuredWidth() + i;
            int measuredHeight = getMeasuredHeight() + i2;
            if (rawY2 >= i2 && rawY2 <= measuredHeight && rawX >= i && rawX <= measuredWidth) {
                ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.5f).setDuration(200L);
                z = true;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.DeeplinkBackView", "com_ss_android_ugc_aweme_base_ui_DeeplinkBackView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0WXI(android.content.Intent r25, android.content.Context r26, java.lang.String[] r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0WXI.<init>(android.content.Intent, android.content.Context, java.lang.String[]):void");
    }
}
