package com.bytedance.android.gamecp.business.gamedetail.view;

import X.C0XNL;
import X.C19723511zS;
import Y.ASListenerS27S0100000_39;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NestedChildRecyclerView extends RecyclerView {
    public final C19723511zS a;
    public int b;
    public NestedParentRecyclerView c;
    public boolean d;
    public boolean e;
    public boolean f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NestedChildRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final boolean LJIJJLI() {
        Integer numValueOf;
        LinearLayoutManager linearLayoutManager;
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        View viewFindViewByPosition = null;
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            numValueOf = Integer.valueOf(linearLayoutManager.findFirstVisibleItemPosition());
        } else {
            numValueOf = null;
        }
        RecyclerView.LayoutManager layoutManager2 = getLayoutManager();
        if (!(layoutManager2 instanceof LinearLayoutManager)) {
            layoutManager2 = null;
        }
        if (layoutManager2 != null) {
            viewFindViewByPosition = layoutManager2.findViewByPosition(0);
        }
        if (numValueOf != null && numValueOf.intValue() == 1 && viewFindViewByPosition != null && viewFindViewByPosition.getTop() == 0 && viewFindViewByPosition.getHeight() == 0) {
            return true;
        }
        return !canScrollVertically(-1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zDispatchTouchEvent = false;
        if (ev.getAction() == 0) {
            this.b = 0;
        }
        ev.getAction();
        if (this.e) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        try {
            zDispatchTouchEvent = super.dispatchTouchEvent(ev);
            return zDispatchTouchEvent;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.nes5", "dis2toe", "java/lang/Exception", ProfileManager.VERSION);
            return zDispatchTouchEvent;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.nes5", "com_bytedance_android_gamecp_business_gamedetail_view_NestedChildRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJ(int i, boolean z) {
        this.f = true;
        super.scrollToPosition(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void scrollBy(int i, int i2) {
        super.scrollBy(i, i2);
        this.d = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean fling(int i, int i2) {
        if (!isAttachedToWindow()) {
            return false;
        }
        boolean zFling = super.fling(i, i2);
        if (zFling) {
            this.d = true;
            this.b = i2;
            return zFling;
        }
        this.b = 0;
        this.d = false;
        return zFling;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedChildRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C19723511zS(context);
        setOverScrollMode(2);
        addOnScrollListener(new ASListenerS27S0100000_39(this, 9));
        setNestedScrollingEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040acd});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.e = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ NestedChildRecyclerView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
