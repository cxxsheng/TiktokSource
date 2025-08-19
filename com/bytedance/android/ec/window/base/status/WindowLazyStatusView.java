package com.bytedance.android.ec.window.base.status;

import X.AbstractC606460Njl;
import X.C0XNL;
import X.C606500Njp;
import X.C606510Njq;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowLazyStatusView extends FrameLayout {
    public final Map<AbstractC606460Njl, C606500Njp<? extends View>> a;
    public final Map<AbstractC606460Njl, C606510Njq> b;

    public final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ((LinkedHashMap) this.b).clear();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        FrameLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = super.generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.gravity = 17;
        return layoutParamsGenerateDefaultLayoutParams;
    }

    public final void setCreators(Map<? extends AbstractC606460Njl, ? extends C606500Njp<? extends View>> viewCreators) {
        Intrinsics.checkNotNullParameter(viewCreators, "viewCreators");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ((LinkedHashMap) this.b).clear();
        ((LinkedHashMap) this.a).clear();
        this.a.putAll(viewCreators);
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.sta12.WindowLazyStatusView", "com_bytedance_android_ec_window_base_status_WindowLazyStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(AbstractC606460Njl newStatus) {
        C606500Njp<View> c606500Njp;
        Function1<T, Unit> function1;
        C606500Njp<View> c606500Njp2;
        Function1<T, Unit> function12;
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        Object c606510Njq = ((LinkedHashMap) this.b).get(newStatus);
        if (c606510Njq == null) {
            C606500Njp c606500Njp3 = (C606500Njp) ((LinkedHashMap) this.a).get(newStatus);
            if (c606500Njp3 == null) {
                return;
            }
            View view = (View) c606500Njp3.LIZ.invoke();
            view.setTag(newStatus);
            addView(view);
            c606510Njq = new C606510Njq(view, c606500Njp3);
            this.b.put(newStatus, c606510Njq);
        }
        for (Map.Entry entry : ((LinkedHashMap) this.b).entrySet()) {
            entry.getKey();
            C606510Njq c606510Njq2 = (C606510Njq) entry.getValue();
            if (Intrinsics.areEqual(c606510Njq2, c606510Njq)) {
                c606510Njq2.LIZ.setVisibility(0);
                Integer num = c606510Njq2.LIZJ;
                int visibility = c606510Njq2.LIZ.getVisibility();
                if ((num == null || num.intValue() != visibility) && (c606500Njp = c606510Njq2.LIZIZ) != null && (function1 = c606500Njp.LIZIZ) != 0) {
                    function1.invoke(c606510Njq2.LIZ);
                }
                c606510Njq2.LIZJ = Integer.valueOf(c606510Njq2.LIZ.getVisibility());
            } else {
                c606510Njq2.LIZ.setVisibility(4);
                Integer num2 = c606510Njq2.LIZJ;
                int visibility2 = c606510Njq2.LIZ.getVisibility();
                if ((num2 == null || num2.intValue() != visibility2) && (c606500Njp2 = c606510Njq2.LIZIZ) != null && (function12 = c606500Njp2.LIZJ) != 0) {
                    function12.invoke(c606510Njq2.LIZ);
                }
                c606510Njq2.LIZJ = Integer.valueOf(c606510Njq2.LIZ.getVisibility());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowLazyStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
    }
}
