package com.bytedance.android.format.live.rips.interaction.cleanscreen.message;

import X.C0XNL;
import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__IndentKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class FormatLiveMessageClipLayout extends ConstraintLayout {
    public static final /* synthetic */ int k = 0;
    public final String a;
    public int b;
    public int c;
    public ValueAnimator d;
    public RecyclerView e;
    public boolean f;
    public final int g;
    public final int h;
    public PanelState i;
    public final Paint j;

    public final int getCollapseHeight() {
        return this.h;
    }

    public final PanelState getCurrentState() {
        return this.i;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.e = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qtc);
    }

    public final void setAnimating(boolean z) {
        this.f = z;
    }

    public final void setCurrentState(PanelState panelState) {
        Intrinsics.checkNotNullParameter(panelState, "<set-?>");
        this.i = panelState;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.cleanscreen.mes.FormatLiveMessageClipLayout", "com_bytedance_android_format_live_rips_interaction_cleanscreen_message_FormatLiveMessageClipLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) throws NumberFormatException {
        int top;
        int height;
        int iComputeVerticalScrollRange;
        boolean z;
        int iComputeVerticalScrollRange2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        RecyclerView recyclerView = this.e;
        int height2 = -1;
        if (recyclerView != null) {
            top = recyclerView.getTop();
            height = recyclerView.getBottom();
        } else {
            top = -1;
            height = getHeight();
        }
        if (recyclerView != null) {
            height2 = recyclerView.getHeight();
        }
        int i = height - this.b;
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i - this.g, 0);
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n        === dispatchDraw ===\n        PanelState: ");
        sb.append(this.i);
        sb.append("\n        Layout height: ");
        sb.append(getHeight());
        sb.append("\n        RecyclerView top: ");
        sb.append(top);
        sb.append("\n        RecyclerView bottom: ");
        sb.append(height);
        sb.append("\n        RecyclerView height: ");
        sb.append(height2);
        sb.append("\n        ClipHeight: ");
        sb.append(this.b);
        sb.append("\n        Calculated clipTop: ");
        sb.append(i);
        sb.append("\n        Clip rect: [");
        sb.append(iCoerceAtLeast);
        sb.append(", ");
        sb.append(height);
        sb.append("]\n        Should draw gradient: ");
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            iComputeVerticalScrollRange = recyclerView2.computeVerticalScrollRange();
        } else {
            iComputeVerticalScrollRange = 0;
        }
        PanelState panelState = this.i;
        PanelState panelState2 = PanelState.COLLAPSED;
        if (panelState == panelState2 && iComputeVerticalScrollRange > this.h) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append("\n    ");
        ALogger.d(str, StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        if (this.i == panelState2) {
            canvas.clipRect(0, iCoerceAtLeast, getWidth(), height);
        }
        super.dispatchDraw(canvas);
        RecyclerView recyclerView3 = this.e;
        if (recyclerView3 != null) {
            iComputeVerticalScrollRange2 = recyclerView3.computeVerticalScrollRange();
        } else {
            iComputeVerticalScrollRange2 = 0;
        }
        if (this.i == panelState2 && iComputeVerticalScrollRange2 > this.h) {
            float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i - this.g, 0);
            float f = i;
            this.j.setShader(new LinearGradient(0.0f, fCoerceAtLeast, 0.0f, f, new int[]{0, 855638016, ViewCompat.MEASURED_STATE_MASK}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, fCoerceAtLeast, getWidth(), f, this.j);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveMessageClipLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "FormatLiveMessageClipLayout";
        this.g = (int) (24 * getResources().getDisplayMetrics().density);
        this.h = (int) context.getResources().getDimension(R.dimen.__res_0x7f0705a1);
        this.i = PanelState.COLLAPSED;
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.j = paint;
        setClipChildren(true);
        setClipToPadding(true);
    }

    public final void D1(int i, final Function0 function0, long j) {
        if (this.b == i) {
            return;
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f = true;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.b, i);
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS205S0100000_20(this, 3));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0Wlw
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ALogger.d(this.a.a, "animation start");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setAnimating(false);
                ALogger.d(this.a.a, "animation cancel");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setAnimating(false);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                ALogger.d(this.a.a, "animation end");
            }
        });
        valueAnimatorOfInt.start();
        this.d = valueAnimatorOfInt;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSizeChanged(int r5, int r6, int r7, int r8) {
        /*
            r4 = this;
            super.onSizeChanged(r5, r6, r7, r8)
            android.view.ViewParent r3 = r4.getParent()
            boolean r1 = r3 instanceof android.view.ViewGroup
            r0 = 0
            if (r1 == 0) goto L31
            android.view.View r3 = (android.view.View) r3
        Le:
            r2 = 0
            if (r3 == 0) goto L2f
            android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L2f
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            if (r1 == 0) goto L2f
            int r0 = r1.bottomMargin
        L1f:
            int r6 = r6 - r0
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r6, r2)
            r4.c = r1
            int r0 = r4.h
            int r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r1)
            r4.b = r0
            return
        L2f:
            r0 = 0
            goto L1f
        L31:
            r3 = r0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageClipLayout.onSizeChanged(int, int, int, int):void");
    }
}
