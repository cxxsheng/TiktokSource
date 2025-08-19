package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.widgets.yata.OrderListCenterLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS121S0110000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E1j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362080E1j extends FrameLayout implements C0E2W {
    public final C0D5H a;
    public final C1055303xk b;
    public boolean c;

    public RecyclerView getYataRecyclerView() {
        return this.a;
    }

    public final boolean LIZIZ() {
        if (!this.c && canScrollVertically(1)) {
            return true;
        }
        return false;
    }

    public final void LIZJ() {
        OrderCommonErrorMonitorKt.LIZJ(null, "OrderCommonYataView-scrollToBottom", new ALambdaS121S0110000_7(this, false, 2));
    }

    public final void LIZLLL() {
        OrderCommonErrorMonitorKt.LIZJ(null, "OrderCommonYataView-scrollToTop", new ALambdaS121S0110000_7(this, false, 3));
    }

    public final boolean LIZ() {
        if (!this.c && canScrollVertically(-1)) {
            return true;
        }
        return false;
    }

    public void setErrorRetryListener(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.b.setErrorRetryListener(action);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0D5H, android.view.View] */
    public C362080E1j(final Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        final AttributeSet attributeSet = null;
        final int i = 0;
        ?? r4 = new RecyclerView(context, attributeSet, i) { // from class: X.0D5H
            @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
            public final boolean onInterceptTouchEvent(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (Boolean.FALSE != null) {
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                            v2.LIZIZ(false, e, this);
                            return false;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.sh.ord1.com.wid.y.OrderCommonYataRecyclerView", "com_bytedance_android_shopping_orderlist_common_widgets_yata_OrderCommonYataRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return false;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                if (Boolean.FALSE != null) {
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                            v2.LIZJ(false, motionEvent, this);
                            return false;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.wid.y.OrderCommonYataRecyclerView", "com_bytedance_android_shopping_orderlist_common_widgets_yata_OrderCommonYataRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return false;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, attributeSet, i);
                Intrinsics.checkNotNullParameter(context, "context");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -2));
                setLayoutManager(new OrderListCenterLayoutManager(context));
                setClipChildren(ECSettingKeys.getEC_ORDER_CONFIG().getEnableContainerClipChildren());
            }
        };
        this.a = r4;
        C1055303xk c1055303xk = new C1055303xk(context, null, 0);
        this.b = c1055303xk;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        addView((View) r4, new FrameLayout.LayoutParams(-1, -2));
        addView(c1055303xk, new FrameLayout.LayoutParams(-1, -2));
        c1055303xk.setVisibility(8);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.wid.y.OrderCommonYataView", "com_bytedance_android_shopping_orderlist_common_widgets_yata_OrderCommonYataView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View, X.C0E2W
    public final void scrollBy(int i, int i2) {
        scrollBy(i, i2);
    }
}
