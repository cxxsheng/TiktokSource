package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DJV, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DJV extends C0DJU {
    public static final /* synthetic */ int f = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DJV(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C0DJU
    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C337190D3q.LIZ()) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0df2, this, true);
        } else {
            ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0df2, this, true);
        }
    }

    @Override // X.C0DJU, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.inf114", "com_bytedance_android_shopping_feed_widget_InFlowPriceViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredWidth;
        int measuredWidth2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        PriceView subPriceView;
        try {
            super.onMeasure(i, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.inf114", "omea", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        int screenWidth = (ScreenUtils.getScreenWidth(getContext()) - C357840Dtj.LIZIZ(12)) - C357840Dtj.LIZIZ(12);
        measureChild(getMainPriceView(), i, i2);
        measureChild(getSubPriceView(), i, i2);
        PriceView mainPriceView = getMainPriceView();
        if (mainPriceView != null) {
            measuredWidth = mainPriceView.getMeasuredWidth();
        } else {
            measuredWidth = 0;
        }
        PriceView subPriceView2 = getSubPriceView();
        if (subPriceView2 != null) {
            measuredWidth2 = subPriceView2.getMeasuredWidth();
        } else {
            measuredWidth2 = 0;
        }
        int i3 = measuredWidth + measuredWidth2;
        PriceView mainPriceView2 = getMainPriceView();
        ViewGroup.LayoutParams layoutParams4 = null;
        if (mainPriceView2 != null) {
            layoutParams = mainPriceView2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        boolean z = layoutParams instanceof ViewGroup.MarginLayoutParams;
        PriceView mainPriceView3 = getMainPriceView();
        if (mainPriceView3 != null) {
            layoutParams2 = mainPriceView3.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        boolean z2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams;
        PriceView subPriceView3 = getSubPriceView();
        if (subPriceView3 != null) {
            layoutParams3 = subPriceView3.getLayoutParams();
        } else {
            layoutParams3 = null;
        }
        boolean z3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams;
        PriceView subPriceView4 = getSubPriceView();
        if (subPriceView4 != null) {
            layoutParams4 = subPriceView4.getLayoutParams();
        }
        boolean z4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams;
        if (i3 > screenWidth && (subPriceView = getSubPriceView()) != null) {
            C0DU9.LJII(subPriceView, false);
        }
    }
}
