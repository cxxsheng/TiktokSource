package com.bytedance.android.gamecp.business.gamedetail.component;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class GameCpViewWrapper {
    public View mTargetView;

    public final Integer getTrueHeight() {
        ViewGroup.LayoutParams layoutParams;
        View view = this.mTargetView;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            return Integer.valueOf(layoutParams.height);
        }
        return null;
    }

    public final Float getTrueWeight() {
        ViewGroup.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        View view = this.mTargetView;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (!(layoutParams instanceof LinearLayout.LayoutParams) || (layoutParams2 = (LinearLayout.LayoutParams) layoutParams) == null) {
            return null;
        }
        return Float.valueOf(layoutParams2.weight);
    }

    public final Integer getTrueWidth() {
        ViewGroup.LayoutParams layoutParams;
        View view = this.mTargetView;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            return Integer.valueOf(layoutParams.width);
        }
        return null;
    }

    public GameCpViewWrapper(View targetView) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.mTargetView = targetView;
    }

    public final void setTrueHeight(int i) {
        ViewGroup.LayoutParams layoutParams;
        View view = this.mTargetView;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = i;
        }
        View view2 = this.mTargetView;
        if (view2 != null) {
            view2.requestLayout();
        }
    }

    public final void setTrueWidth(int i) {
        ViewGroup.LayoutParams layoutParams;
        View view = this.mTargetView;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.width = i;
        }
        View view2 = this.mTargetView;
        if (view2 != null) {
            view2.requestLayout();
        }
    }

    public final void setTrueWeight(float f) {
        ViewGroup.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        try {
            View view = this.mTargetView;
            Unit unit = null;
            if (view != null) {
                layoutParams = view.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.weight = f;
            }
            View view2 = this.mTargetView;
            if (view2 != null) {
                view2.requestLayout();
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.gam90", "setru1wei", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
