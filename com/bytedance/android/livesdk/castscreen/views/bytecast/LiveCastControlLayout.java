package com.bytedance.android.livesdk.castscreen.views.bytecast;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveCastControlLayout extends FrameLayout {
    public boolean a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveCastControlLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean getEnable() {
        return this.a;
    }

    public final boolean getFillParentMargin() {
        return this.c;
    }

    public final boolean getFillParentPadding() {
        return this.b;
    }

    public final int getLeftExtra() {
        return this.d;
    }

    public final int getRightExtra() {
        return this.e;
    }

    public final void setLeftExtra(int i) {
        this.d = i;
    }

    public final void setRightExtra(int i) {
        this.e = i;
    }

    public final void setEnable(boolean z) {
        if (this.a != z) {
            requestLayout();
        }
        this.a = z;
    }

    public final void setFillParentPadding(boolean z) {
        ViewGroup viewGroup;
        this.b = z;
        ViewParent parent = getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            viewGroup.setClipToPadding(false);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.cas1.vie3.byt1.LiveCastControlLayout", "com_bytedance_android_livesdk_castscreen_views_bytecast_LiveCastControlLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setFillParentMargin(boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        this.c = z;
        ViewParent parent = getParent();
        ViewParent parent2 = null;
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.setClipToPadding(false);
        }
        ViewParent parent3 = getParent();
        if (parent3 != null) {
            parent2 = parent3.getParent();
        }
        if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
            viewGroup2.setClipToPadding(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0072  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.view.ViewParent r1 = r6.getParent()
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto La4
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto La4
            boolean r0 = r6.a
            if (r0 == 0) goto La4
            int r2 = r1.getMeasuredWidth()
            r3 = 0
            if (r2 != 0) goto L2d
            android.view.View r0 = r1.getRootView()
            if (r0 == 0) goto L23
            int r2 = r0.getMeasuredWidth()
            if (r2 != 0) goto L2d
        L23:
            int r2 = com.bytedance.android.live.core.utils.ScreenUtils.getScreenWidth()
            if (r2 != 0) goto L2d
            super.onMeasure(r7, r8)
            return
        L2d:
            boolean r0 = r6.c
            if (r0 == 0) goto L72
            android.view.ViewGroup$LayoutParams r5 = r1.getLayoutParams()
            boolean r0 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L72
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            if (r5 == 0) goto L72
            int r3 = r5.leftMargin
            int r4 = r5.rightMargin
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onMeasure：leftMargin="
            r1.append(r0)
            int r0 = r5.leftMargin
            r1.append(r0)
            java.lang.String r0 = ",rightMargin="
            r1.append(r0)
            int r0 = r5.rightMargin
            r1.append(r0)
            java.lang.String r0 = ",width="
            r1.append(r0)
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        L64:
            int r1 = r6.d
            int r0 = r6.e
            int r1 = r1 + r0
            int r2 = r2 + r1
            if (r3 != 0) goto L74
            if (r4 != 0) goto L74
            super.onMeasure(r7, r8)
            return
        L72:
            r4 = 0
            goto L64
        L74:
            int r4 = r4 + r3
            int r2 = r2 + r4
            android.view.ViewGroup$LayoutParams r1 = r6.getLayoutParams()
            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L9a
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            if (r1 == 0) goto L9a
            int r0 = r6.d
            int r0 = r0 + r3
            int r0 = -r0
            r1.leftMargin = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onMeasure：adjustLeftMargin="
            r1.append(r0)
            int r0 = r6.d
            int r3 = r3 + r0
            r1.append(r3)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        L9a:
            r0 = 1073741824(0x40000000, float:2.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            super.onMeasure(r0, r8)
            return
        La4:
            super.onMeasure(r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.castscreen.views.bytecast.LiveCastControlLayout.onMeasure(int, int):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveCastControlLayout(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.b = true;
        this.c = true;
    }
}
