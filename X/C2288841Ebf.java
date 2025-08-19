package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGrid;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGridPlayManager;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ebf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2288841Ebf extends RecyclerView implements InterfaceC889180Ynh {
    public final WeakReference<LynxContext> a;
    public final WeakReference<LynxBaseUI> b;
    public final boolean c;

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return false;
    }

    @Override // X.InterfaceC889180Ynh
    public final InterfaceC873680Y9b LJIIJ() {
        LynxBaseUI lynxBaseUI;
        CommodityGrid commodityGrid;
        WeakReference<LynxBaseUI> weakReference = this.b;
        if (weakReference != null) {
            lynxBaseUI = weakReference.get();
        } else {
            lynxBaseUI = null;
        }
        if (!(lynxBaseUI instanceof CommodityGrid) || (commodityGrid = (CommodityGrid) lynxBaseUI) == null) {
            return null;
        }
        return commodityGrid.getCommodityGridPlayManager();
    }

    @Override // X.InterfaceC889180Ynh
    public final ScrollStateObserver n2() {
        LynxBaseUI lynxBaseUI;
        CommodityGrid commodityGrid;
        CommodityGridPlayManager commodityGridPlayManager;
        WeakReference<LynxBaseUI> weakReference = this.b;
        if (weakReference != null) {
            lynxBaseUI = weakReference.get();
        } else {
            lynxBaseUI = null;
        }
        if (!(lynxBaseUI instanceof CommodityGrid) || (commodityGrid = (CommodityGrid) lynxBaseUI) == null || (commodityGridPlayManager = commodityGrid.getCommodityGridPlayManager()) == null) {
            return null;
        }
        return (ScrollStateObserver) commodityGridPlayManager.g.getValue();
    }

    public final void detectNestedScroll(boolean z) {
        WeakReference<LynxContext> weakReference = this.a;
        if (weakReference != null && this.b != null) {
            LynxBaseUI lynxBaseUI = null;
            LynxContext lynxContext = weakReference.get();
            WeakReference<LynxBaseUI> weakReference2 = this.b;
            if (weakReference2 != null) {
                lynxBaseUI = weakReference2.get();
            }
            if (z && lynxContext != null && lynxBaseUI != null) {
                lynxContext.onGestureRecognized(lynxBaseUI);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.com216.MUIList$PrivateRecyclerView", "com_ss_android_ugc_aweme_xsearch_commoditygrid_MUIList$PrivateRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (this.c) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.com216.MUIList$PrivateRecyclerView", "com_ss_android_ugc_aweme_xsearch_commoditygrid_MUIList$PrivateRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2288841Ebf(Context context, LynxBaseUI ui) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.c = true;
        if (context instanceof LynxContext) {
            this.a = new WeakReference<>(context);
            this.b = new WeakReference<>(ui);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View child, Rect rect, boolean z) {
        WeakReference<LynxContext> weakReference;
        LynxContext lynxContext;
        WeakReference<LynxContext> weakReference2;
        LynxContext lynxContext2;
        UIBody uIBody;
        Intrinsics.checkNotNullParameter(child, "child");
        WeakReference<LynxContext> weakReference3 = this.a;
        if (weakReference3 != null && weakReference3.get() != null && (weakReference = this.a) != null && (lynxContext = weakReference.get()) != null && lynxContext.getUIBody() != null && (weakReference2 = this.a) != null && (lynxContext2 = weakReference2.get()) != null && (uIBody = lynxContext2.getUIBody()) != null && uIBody.enableNewAccessibility()) {
            return super.requestChildRectangleOnScreen(child, rect, false);
        }
        return super.requestChildRectangleOnScreen(child, rect, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        boolean zDispatchNestedPreScroll = super.dispatchNestedPreScroll(i, i2, iArr, iArr2);
        detectNestedScroll(zDispatchNestedPreScroll);
        return zDispatchNestedPreScroll;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        boolean zDispatchNestedPreScroll = super.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
        detectNestedScroll(zDispatchNestedPreScroll);
        return zDispatchNestedPreScroll;
    }
}
