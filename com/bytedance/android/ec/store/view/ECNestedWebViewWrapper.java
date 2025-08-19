package com.bytedance.android.ec.store.view;

import X.C0E3V;
import X.C0XNL;
import X.C363000E4x;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.home.view.TopSheetLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECNestedWebViewWrapper extends FrameLayout {
    public final C0E3V a;

    public final C0E3V getTopSheetLayoutHelper() {
        return this.a;
    }

    private final View getChildWebView() {
        if (ECAppInfoService.INSTANCE.isSaas()) {
            return getChildAt(0);
        }
        ViewGroup viewGroup = (ViewGroup) C363000E4x.LIZJ(0, this);
        if (viewGroup != null) {
            return viewGroup.getChildAt(0);
        }
        return null;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        View childWebView = getChildWebView();
        if (childWebView == null || !childWebView.canScrollVertically(i)) {
            return false;
        }
        return true;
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECNestedWebViewWrapper", "com_bytedance_android_ec_store_view_ECNestedWebViewWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        TopSheetLayout topSheetLayoutLIZ;
        C0E3V c0e3v = this.a;
        c0e3v.getClass();
        if (motionEvent != null && motionEvent.getAction() == 0 && (topSheetLayoutLIZ = C0E3V.LIZ(c0e3v.LIZ)) != null) {
            topSheetLayoutLIZ.setTargetChild(c0e3v.LIZ);
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECNestedWebViewWrapper", "com_bytedance_android_ec_store_view_ECNestedWebViewWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        View childWebView = getChildWebView();
        if (childWebView != null) {
            childWebView.scrollBy(i, i2);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        View childWebView = getChildWebView();
        if (childWebView != null) {
            childWebView.scrollTo(i, i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECNestedWebViewWrapper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C0E3V(this);
    }
}
