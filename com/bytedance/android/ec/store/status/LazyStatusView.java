package com.bytedance.android.ec.store.status;

import X.C0NLP;
import X.C0NLQ;
import X.C0NMF;
import X.C0XNL;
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
public final class LazyStatusView extends FrameLayout {
    public final Map<C0NMF, C0NLQ<? extends View>> a;
    public final Map<C0NMF, C0NLP> b;

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        FrameLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = super.generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.gravity = 17;
        return layoutParamsGenerateDefaultLayoutParams;
    }

    public final void LIZ(Map<? extends C0NMF, ? extends C0NLQ<? extends View>> viewCreators) {
        Intrinsics.checkNotNullParameter(viewCreators, "viewCreators");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ((LinkedHashMap) this.b).clear();
        this.a.putAll(viewCreators);
    }

    public final void setCreators(Map<? extends C0NMF, ? extends C0NLQ<? extends View>> viewCreators) {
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.sta12.LazyStatusView", "com_bytedance_android_ec_store_status_LazyStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(C0NMF newStatus) {
        C0NLQ<View> c0nlq;
        Function1<T, Unit> function1;
        C0NLQ<View> c0nlq2;
        Function1<T, Unit> function12;
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        Object c0nlp = ((LinkedHashMap) this.b).get(newStatus);
        if (c0nlp == null) {
            C0NLQ c0nlq3 = (C0NLQ) ((LinkedHashMap) this.a).get(newStatus);
            if (c0nlq3 == null) {
                return;
            }
            View view = (View) c0nlq3.LIZ.invoke();
            view.setTag(newStatus);
            addView(view);
            c0nlp = new C0NLP(view, c0nlq3);
            this.b.put(newStatus, c0nlp);
        }
        for (Map.Entry entry : ((LinkedHashMap) this.b).entrySet()) {
            entry.getKey();
            C0NLP c0nlp2 = (C0NLP) entry.getValue();
            if (Intrinsics.areEqual(c0nlp2, c0nlp)) {
                c0nlp2.LIZ.setVisibility(0);
                Integer num = c0nlp2.LIZJ;
                int visibility = c0nlp2.LIZ.getVisibility();
                if ((num == null || num.intValue() != visibility) && (c0nlq = c0nlp2.LIZIZ) != null && (function1 = c0nlq.LIZIZ) != 0) {
                    function1.invoke(c0nlp2.LIZ);
                }
                c0nlp2.LIZJ = Integer.valueOf(c0nlp2.LIZ.getVisibility());
            } else {
                c0nlp2.LIZ.setVisibility(4);
                Integer num2 = c0nlp2.LIZJ;
                int visibility2 = c0nlp2.LIZ.getVisibility();
                if ((num2 == null || num2.intValue() != visibility2) && (c0nlq2 = c0nlp2.LIZIZ) != null && (function12 = c0nlq2.LIZJ) != 0) {
                    function12.invoke(c0nlp2.LIZ);
                }
                c0nlp2.LIZJ = Integer.valueOf(c0nlp2.LIZ.getVisibility());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
    }
}
