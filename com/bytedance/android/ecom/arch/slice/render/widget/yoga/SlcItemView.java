package com.bytedance.android.ecom.arch.slice.render.widget.yoga;

import X.AccessibilityManagerAccessibilityStateChangeListenerC1897200zMR;
import X.C0XNL;
import X.C1870860yfx;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.view.ViewCompat;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.accessibility.SlcA11yDelegate;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaNode;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

/* loaded from: classes32.dex */
public final class SlcItemView extends SlcYogaLayout {
    public final YogaNode e;
    public BaseSlcViewManager<?> f;
    public SlcA11yDelegate g;
    public boolean h;

    public final BaseSlcViewManager<?> getRootViewManager() {
        return this.f;
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        BaseSlcViewManager<?> baseSlcViewManager;
        if (SliceRender.INSTANCE.getEnableCustomA11yProcess$slice_render_release()) {
            if (!this.h && (baseSlcViewManager = this.f) != null) {
                SlcA11yDelegate slcA11yDelegate = this.g;
                if (slcA11yDelegate == null) {
                    this.h = true;
                    slcA11yDelegate = new SlcA11yDelegate(this, baseSlcViewManager);
                    this.g = slcA11yDelegate;
                    ViewCompat.setAccessibilityDelegate(this, slcA11yDelegate);
                    this.h = false;
                }
                Object provider = slcA11yDelegate.a.getProvider();
                if (!(provider instanceof AccessibilityNodeProvider)) {
                    provider = null;
                }
                AccessibilityNodeProvider accessibilityNodeProvider = (AccessibilityNodeProvider) provider;
                if (accessibilityNodeProvider != null) {
                    return accessibilityNodeProvider;
                }
                SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(61));
            }
            return null;
        }
        return super.getAccessibilityNodeProvider();
    }

    public final void setRootViewManager(BaseSlcViewManager<?> baseSlcViewManager) {
        if (this.f != null) {
            return;
        }
        this.f = baseSlcViewManager;
        this.e.addChildAt(baseSlcViewManager.f, 0);
        addView(baseSlcViewManager.getView(), 0);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.yoga.SlcItemView", "com_bytedance_android_ecom_arch_slice_render_widget_yoga_SlcItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        BaseSlcViewManager<?> baseSlcViewManager = this.f;
        if (SliceRender.INSTANCE.getEnableCustomA11yProcess$slice_render_release() && AccessibilityManagerAccessibilityStateChangeListenerC1897200zMR.LIZLLL.LIZJ(getContext()) && baseSlcViewManager != null) {
            boolean zDispatchHoverEvent = false;
            try {
                SlcA11yDelegate slcA11yDelegate = this.g;
                if (slcA11yDelegate == null) {
                    this.h = true;
                    slcA11yDelegate = new SlcA11yDelegate(this, baseSlcViewManager);
                    this.g = slcA11yDelegate;
                    ViewCompat.setAccessibilityDelegate(this, slcA11yDelegate);
                    this.h = false;
                }
                zDispatchHoverEvent = slcA11yDelegate.dispatchHoverEvent(motionEvent);
                return zDispatchHoverEvent;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.w.yoga.SlcItemView", "dispatchHoverEvent", "java/lang/Throwable", ProfileManager.VERSION);
                SlcDebug.ensureNotReachHere(th, null);
                return zDispatchHoverEvent;
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public SlcItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        YogaNode yogaNodeLJ = C1870860yfx.LJ(this, false);
        yogaNodeLJ.setFlexDirection(YogaFlexDirection.COLUMN);
        yogaNodeLJ.setAlignItems(YogaAlign.STRETCH);
        yogaNodeLJ.setMeasureFunction(null);
        this.e = yogaNodeLJ;
        this.a = yogaNodeLJ;
    }
}
