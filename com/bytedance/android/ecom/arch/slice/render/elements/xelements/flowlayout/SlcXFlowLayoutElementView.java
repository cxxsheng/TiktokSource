package com.bytedance.android.ecom.arch.slice.render.elements.xelements.flowlayout;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS532S0200000_7;

/* loaded from: classes53.dex */
public final class SlcXFlowLayoutElementView extends ViewGroup {
    public int a;
    public int b;
    public int c;
    public String d;
    public final ArrayList<Integer> e;

    public final void setAlignItems$slice_render_release(String str) {
        this.d = str;
        requestLayout();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        SlcViewExtensionsKt.LIZIZ(this, canvas, new ALambdaS532S0200000_7(this, canvas, 24));
    }

    public final void setColumnGapPx$slice_render_release(int i) {
        if (i > 0) {
            this.c = i;
        } else {
            this.c = 0;
        }
        requestLayout();
    }

    public final void setMaxLines$slice_render_release(int i) {
        if (i > 0) {
            this.a = i;
        } else {
            this.a = UserPublishActiveness.INVALID_VALUE;
        }
        requestLayout();
    }

    public final void setRowGapPx$slice_render_release(int i) {
        if (i > 0) {
            this.b = i;
        } else {
            this.b = 0;
        }
        requestLayout();
    }

    public SlcXFlowLayoutElementView(Context context) {
        super(context, null, 0);
        this.a = UserPublishActiveness.INVALID_VALUE;
        this.d = "flex-start";
        this.e = new ArrayList<>();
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
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.ele.xelements.flowlayout.SlcXFlowLayoutElementView", "com_bytedance_android_ecom_arch_slice_render_elements_xelements_flowlayout_SlcXFlowLayoutElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0129, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011b A[PHI: r8
      0x011b: PHI (r8v1 int) = (r8v0 int), (r8v4 int) binds: [B:55:0x0114, B:57:0x0118] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[LOOP:0: B:15:0x0069->B:79:?, LOOP_END, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r27, int r28) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.xelements.flowlayout.SlcXFlowLayoutElementView.onMeasure(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0099  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            r18 = this;
            r9 = r18
            int r11 = r9.b
            int r10 = r9.c
            java.lang.String r8 = r9.d
            java.util.ArrayList<java.lang.Integer> r0 = r9.e
            int r0 = r0.size()
            int r7 = r0 / 2
            int r6 = r9.getChildCount()
            int r17 = r9.getPaddingTop()
            r5 = 0
            r12 = 0
        L1a:
            if (r5 >= r7) goto Lb2
            int r2 = r5 * 2
            java.util.ArrayList<java.lang.Integer> r0 = r9.e
            java.lang.Object r0 = r0.get(r2)
            java.lang.Number r0 = (java.lang.Number) r0
            int r4 = r0.intValue()
            java.util.ArrayList<java.lang.Integer> r1 = r9.e
            int r0 = r2 + 1
            java.lang.Object r0 = r1.get(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r16 = r0.intValue()
            int r3 = r9.getPaddingLeft()
            r2 = 0
        L3d:
            if (r2 >= r4) goto Laa
            int r15 = r12 + 1
            android.view.View r12 = r9.getChildAt(r12)
            boolean r0 = r12 instanceof com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcItemView
            if (r0 == 0) goto L9d
            r13 = r12
            com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcItemView r13 = (com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcItemView) r13
            com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager r0 = r13.getRootViewManager()
            if (r0 == 0) goto L9b
            com.facebook.yoga.YogaNode r0 = r0.f
            if (r0 == 0) goto L9b
            com.facebook.yoga.YogaDisplay r1 = r0.getDisplay()
        L5a:
            com.facebook.yoga.YogaDisplay r0 = com.facebook.yoga.YogaDisplay.NONE
            if (r1 == r0) goto L88
            int r1 = r13.getMeasuredHeight()
            int r14 = r13.getMeasuredWidth()
            int r13 = r8.hashCode()
            r0 = -1364013995(0xffffffffaeb2cc55, float:-8.1307995E-11)
            if (r13 == r0) goto L8c
            r0 = 1742952711(0x67e35907, float:2.1472389E24)
            if (r13 != r0) goto L99
            java.lang.String r0 = "flex-end"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L99
            int r13 = r16 - r1
        L7e:
            int r13 = r13 + r17
            int r0 = r3 + r14
            int r1 = r1 + r13
            r12.layout(r3, r13, r0, r1)
            int r14 = r14 + r10
            int r3 = r3 + r14
        L88:
            int r2 = r2 + 1
            r12 = r15
            goto L3d
        L8c:
            java.lang.String r0 = "center"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L99
            int r0 = r16 - r1
            int r13 = r0 / 2
            goto L7e
        L99:
            r13 = 0
            goto L7e
        L9b:
            r1 = 0
            goto L5a
        L9d:
            r0 = 238(0xee, float:3.34E-43)
            kotlin.jvm.internal.AFLambdaS303S0000000_7 r1 = kotlin.jvm.internal.AFLambdaS303S0000000_7.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS303S0000000_7 r1 = (kotlin.jvm.internal.AFLambdaS303S0000000_7) r1
            r0 = 0
            com.bytedance.android.ecom.arch.slice.debug.SlcDebug.assertNotPossible(r0, r1)
            goto L88
        Laa:
            int r16 = r16 + r11
            int r17 = r17 + r16
            int r5 = r5 + 1
            goto L1a
        Lb2:
            if (r12 >= r6) goto Lbf
            android.view.View r1 = r9.getChildAt(r12)
            r0 = 0
            r1.layout(r0, r0, r0, r0)
            int r12 = r12 + 1
            goto Lb2
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.xelements.flowlayout.SlcXFlowLayoutElementView.onLayout(boolean, int, int, int, int):void");
    }
}
