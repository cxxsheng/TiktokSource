package com.bytedance.android.ec.core.widget;

import X.C0CQ4;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.ec.host.api.ui.IECStatusView;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECStatusView extends FrameLayout {
    public static final C0CQ4 Companion = new Object() { // from class: X.0CQ4
    };
    public IECStatusView statusView;

    public boolean com_bytedance_android_ec_core_widget_ECStatusView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ec_core_widget_ECStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final boolean isReset() {
        IECStatusView iECStatusView = this.statusView;
        if (iECStatusView != null) {
            return iECStatusView.isECReset();
        }
        return false;
    }

    public final void reset() {
        setVisibility(8);
        IECStatusView iECStatusView = this.statusView;
        if (iECStatusView != null) {
            iECStatusView.resetEC();
        }
    }

    public final void showEmpty() {
        setVisibility(0);
        IECStatusView iECStatusView = this.statusView;
        if (iECStatusView != null) {
            iECStatusView.showECEmpty();
        }
    }

    public final void showError() {
        setVisibility(0);
        IECStatusView iECStatusView = this.statusView;
        if (iECStatusView != null) {
            iECStatusView.showECError();
        }
    }

    public final void showLoading() {
        setVisibility(0);
        IECStatusView iECStatusView = this.statusView;
        if (iECStatusView != null) {
            iECStatusView.showECLoading();
        }
    }

    public final void setStatus(int i) {
        IECStatusView iECStatusView = this.statusView;
        if (iECStatusView != null) {
            iECStatusView.setECStatus(i);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECStatusView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECStatusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_android_ec_core_widget_ECStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ECStatusView eCStatusView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(eCStatusView.com_bytedance_android_ec_core_widget_ECStatusView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, eCStatusView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.ECStatusView", "com_bytedance_android_ec_core_widget_ECStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setEmptyViewAndErrorView(Context context, View view, View view2) {
        Intrinsics.checkNotNullParameter(context, "context");
        IECStatusView iECStatusView = this.statusView;
        if (iECStatusView != null) {
            iECStatusView.setEmptyViewAndErrorView(context, view, view2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ECStatusView(Context context, AttributeSet attributeSet, int i) {
        View view;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        IECStatusView statusView = ECHostUIService.INSTANCE.getStatusView(context);
        this.statusView = statusView;
        if ((statusView instanceof View) && (view = (View) statusView) != null) {
            addView(view, new FrameLayout.LayoutParams(-1, -1));
        } else {
            setVisibility(8);
        }
    }
}
