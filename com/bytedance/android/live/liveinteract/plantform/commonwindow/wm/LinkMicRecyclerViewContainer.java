package com.bytedance.android.live.liveinteract.plantform.commonwindow.wm;

import X.C0XNL;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LinkMicRecyclerViewContainer extends ConstraintLayout {
    public Rect a;
    public final List<Function1<Rect, Unit>> b;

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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.com29.wm.LinkMicRecyclerViewContainer", "com_bytedance_android_live_liveinteract_plantform_commonwindow_wm_LinkMicRecyclerViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        int i = (int) f;
        D1(getLeft() + i, getTop() + ((int) getTranslationY()), getRight() + i, getBottom() + ((int) getTranslationY()));
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        int i = (int) f;
        D1(getLeft() + ((int) getTranslationX()), getTop() + i, getRight() + ((int) getTranslationX()), getBottom() + i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkMicRecyclerViewContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkMicRecyclerViewContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Rect(0, 0, 0, 0);
        this.b = new ArrayList();
    }

    public final void D1(int i, int i2, int i3, int i4) {
        Rect rect = this.a;
        Intrinsics.checkNotNullParameter(rect, "<this>");
        if (rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4) {
            return;
        }
        this.a = new Rect(i, i2, i3, i4);
        List<Function1<Rect, Unit>> list = this.b;
        if (list == null) {
            return;
        }
        Iterator<Function1<Rect, Unit>> it = list.iterator();
        while (it.hasNext()) {
            it.next().invoke(this.a);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        D1(getLeft() + ((int) getTranslationX()), getTop() + ((int) getTranslationY()), getRight() + ((int) getTranslationX()), getBottom() + ((int) getTranslationY()));
    }
}
