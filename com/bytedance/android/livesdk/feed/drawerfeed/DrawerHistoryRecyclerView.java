package com.bytedance.android.livesdk.feed.drawerfeed;

import X.C0XNL;
import X.C292160BQl;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class DrawerHistoryRecyclerView extends RecyclerView {
    public int a;
    public int b;
    public boolean c;

    public DrawerHistoryRecyclerView() {
        throw null;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.f.dra5.dra28", "com_bytedance_android_livesdk_feed_drawerfeed_DrawerHistoryRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0) {
            if (action == 2) {
                int x = (int) ev.getX();
                int y = (int) ev.getY();
                int iAbs = Math.abs(x - this.a);
                int iAbs2 = Math.abs(y - this.b);
                RecyclerView.LayoutManager layoutManager = getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                    int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                    int itemCount = linearLayoutManager.getItemCount();
                    if (iAbs > iAbs2) {
                        if (iFindLastCompletelyVisibleItemPosition == itemCount - 1 && this.a > x && !this.c) {
                            getParent().requestDisallowInterceptTouchEvent(false);
                        } else if (iFindFirstCompletelyVisibleItemPosition == 0 && this.a < x && !this.c) {
                            getParent().requestDisallowInterceptTouchEvent(false);
                        } else {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            this.c = true;
                        }
                    } else {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    }
                }
            }
        } else {
            this.a = (int) ev.getX();
            this.b = (int) ev.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
            this.c = false;
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawerHistoryRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        try {
            super.onMeasure(i, i2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.f.dra5.dra28", "omea", "java/lang/Throwable", ProfileManager.VERSION);
            C292160BQl.LIZ("onMeasure", th);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        try {
            super.onLayout(z, i, i2, i3, i4);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.f.dra5.dra28", "olay", "java/lang/Throwable", ProfileManager.VERSION);
            C292160BQl.LIZ("onLayout", th);
        }
    }
}
