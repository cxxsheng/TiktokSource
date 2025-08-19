package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DXc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C344850DXc extends RecyclerView {
    public int a;
    public int b;
    public int c;
    public int d;

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.con.co.NestScrollingRecyclerView", "com_ss_ugc_android_cachalot_common_container_core_NestScrollingRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setScrollingTouchSlop(int i) {
        super.setScrollingTouchSlop(i);
        boolean z = C168900e4.LIZ;
        if (!C168900e4.LIZ) {
            return;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.d = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            return;
        }
        this.d = viewConfiguration.getScaledTouchSlop();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent e) {
        boolean z;
        Intrinsics.checkNotNullParameter(e, "e");
        if (!C168900e4.LIZ) {
            super.onInterceptTouchEvent(e);
        }
        int actionMasked = e.getActionMasked();
        int actionIndex = e.getActionIndex();
        boolean zOnInterceptTouchEvent = false;
        if (actionMasked != 0) {
            if (actionMasked != 2) {
                if (actionMasked != 5) {
                    zOnInterceptTouchEvent = super.onInterceptTouchEvent(e);
                } else {
                    this.a = e.getPointerId(actionIndex);
                    this.b = (int) (e.getX(actionIndex) + 0.5f);
                    this.c = (int) (e.getY(actionIndex) + 0.5f);
                    zOnInterceptTouchEvent = super.onInterceptTouchEvent(e);
                }
            } else {
                int iFindPointerIndex = e.findPointerIndex(this.a);
                if (iFindPointerIndex >= 0) {
                    int x = (int) (e.getX(iFindPointerIndex) + 0.5f);
                    int y = (int) (e.getY(iFindPointerIndex) + 0.5f);
                    if (getScrollState() != 1) {
                        int i = x - this.b;
                        int i2 = y - this.c;
                        RecyclerView.LayoutManager layoutManager = getLayoutManager();
                        Intrinsics.checkNotNull(layoutManager);
                        boolean zCanScrollHorizontally = layoutManager.canScrollHorizontally();
                        RecyclerView.LayoutManager layoutManager2 = getLayoutManager();
                        Intrinsics.checkNotNull(layoutManager2);
                        boolean zCanScrollVertically = layoutManager2.canScrollVertically();
                        if (zCanScrollHorizontally && Math.abs(i) > this.d) {
                            if (Math.abs(i) >= Math.abs(i2) || zCanScrollVertically) {
                                z = true;
                            }
                        } else {
                            z = false;
                        }
                        if (((zCanScrollVertically && Math.abs(i2) > this.d && (Math.abs(i2) >= Math.abs(i) || zCanScrollHorizontally)) || z) && super.onInterceptTouchEvent(e)) {
                            zOnInterceptTouchEvent = true;
                        }
                    } else {
                        zOnInterceptTouchEvent = super.onInterceptTouchEvent(e);
                    }
                }
            }
        } else {
            this.a = e.getPointerId(0);
            this.b = (int) (e.getX() + 0.5f);
            this.c = (int) (e.getY() + 0.5f);
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(e);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, e, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.u.a.cac.com.con.co.NestScrollingRecyclerView", "com_ss_ugc_android_cachalot_common_container_core_NestScrollingRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C344850DXc(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        if (C168900e4.LIZ) {
            this.d = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        }
    }
}
