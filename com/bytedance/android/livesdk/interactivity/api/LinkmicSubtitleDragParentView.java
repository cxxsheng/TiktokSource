package com.bytedance.android.livesdk.interactivity.api;

import X.C0XNL;
import X.InterfaceC669880Q9f;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LinkmicSubtitleDragParentView extends DragParentView implements InterfaceC669880Q9f {
    public boolean q;
    public int r;
    public int s;

    public final int getDeleteAreaViewHeight() {
        return this.r;
    }

    public final int getForbiddenAreaViewHeight() {
        return this.s;
    }

    public final boolean getMDisableDelete() {
        return this.q;
    }

    public final void setDeleteAreaViewHeight(int i) {
        this.r = i;
    }

    @Override // X.InterfaceC669880Q9f
    public void setDisableDelete(boolean z) {
        this.q = z;
    }

    public final void setForbiddenAreaViewHeight(int i) {
        this.s = i;
    }

    public final void setMDisableDelete(boolean z) {
        this.q = z;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.DragParentView, X.C0Q9S
    public final void LIZ(View dragView) {
        Intrinsics.checkNotNullParameter(dragView, "dragView");
        addView(dragView, new FrameLayout.LayoutParams(-2, -2));
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.DragParentView, X.C0Q9S
    public final Pair LJIIIZ(DragContainer dragView) {
        Intrinsics.checkNotNullParameter(dragView, "dragView");
        return TuplesKt.to(Float.valueOf(dragView.getX() / getWidth()), Float.valueOf((dragView.getY() - this.r) / ((getHeight() - this.r) - this.s)));
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.DragParentView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.LinkmicSubtitleDragParentView", "com_bytedance_android_livesdk_interactivity_api_LinkmicSubtitleDragParentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkmicSubtitleDragParentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.DragParentView, X.C0Q9S
    public final void LIZLLL(int i, View forbiddenView) {
        Intrinsics.checkNotNullParameter(forbiddenView, "forbiddenView");
        super.LIZLLL(i, forbiddenView);
        this.s = i;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.DragParentView, X.C0Q9S
    public final void LJFF(int i, View deleteView) {
        Intrinsics.checkNotNullParameter(deleteView, "deleteView");
        super.LJFF(i, deleteView);
        this.r = i;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.DragParentView, X.C0Q9S
    public final boolean LJI(float f, float f2) {
        if (this.q) {
            if (f >= getTop() + this.r + getMDragAreaMarginTop() && f + f2 <= (getBottom() - this.s) - getMDragAreaMarginBottom()) {
                return true;
            }
            return false;
        }
        return super.LJI(f, f2);
    }
}
