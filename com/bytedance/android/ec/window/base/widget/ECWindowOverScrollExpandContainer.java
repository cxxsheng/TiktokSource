package com.bytedance.android.ec.window.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECWindowOverScrollExpandContainer extends NestedScrollView {
    public ECWindowOverScrollExpandContainer() {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e A[Catch: Exception -> 0x0026, TryCatch #1 {Exception -> 0x0026, blocks: (B:3:0x000c, B:12:0x0021, B:10:0x001a, B:11:0x001e), top: B:31:0x000c }] */
    @Override // androidx.core.widget.NestedScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r5 = "c.b.a.e.wi.ba.w.ECWindowOverScrollExpandContainer"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r6 = 0
            int r2 = r8.getAction()     // Catch: java.lang.Exception -> L26
            r1 = 1
            if (r2 == r1) goto L1e
            r0 = 2
            if (r2 == r0) goto L1a
            r0 = 3
            if (r2 == r0) goto L1e
            goto L21
        L1a:
            r7.requestDisallowInterceptTouchEvent(r1)     // Catch: java.lang.Exception -> L26
            goto L21
        L1e:
            r7.requestDisallowInterceptTouchEvent(r6)     // Catch: java.lang.Exception -> L26
        L21:
            boolean r6 = super.onTouchEvent(r8)     // Catch: java.lang.Exception -> L26
            goto L2c
        L26:
            r1 = move-exception
            java.lang.String r0 = "com_bytedance_android_ec_window_base_widget_ECWindowOverScrollExpandContainer__onTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L2c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            if (r0 == 0) goto L54
            boolean r2 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L4d
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L4d
            if (r0 == 0) goto L53
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L4d
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L4d
            if (r0 == 0) goto L53
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: java.lang.Exception -> L4d
            defpackage.v2.LIZJ(r2, r8, r7)     // Catch: java.lang.Exception -> L4d
            return r2
        L4d:
            r1 = move-exception
            java.lang.String r0 = "com_bytedance_android_ec_window_base_widget_ECWindowOverScrollExpandContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L53:
            return r2
        L54:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.window.base.widget.ECWindowOverScrollExpandContainer.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowOverScrollExpandContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final void measureChild(View child, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        child.measure(FrameLayout.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight(), layoutParams.width), FrameLayout.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), layoutParams.height));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final void measureChildWithMargins(View child, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(child, "child");
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        child.measure(FrameLayout.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), FrameLayout.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
    }
}
