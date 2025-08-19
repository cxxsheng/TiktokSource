package com.bytedance.android.livesdk.ktvimpl.realtimechorus;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class NumberScrollViewFlipper extends ViewFlipper {
    public String a;
    public final List<TextView> b;

    public final void setTextColor(String colorString) {
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        Iterator<TextView> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(colorString));
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.NumberScrollViewFlipper", "com_bytedance_android_livesdk_ktvimpl_realtimechorus_NumberScrollViewFlipper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NumberScrollViewFlipper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "0";
        this.b = new ArrayList();
        int i = 0;
        do {
            TextView textView = new TextView(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new FrameLayout.LayoutParams(-2, -2));
            textView.setGravity(17);
            LayoutParamExtensionsKt.LJIIIZ(textView, 17);
            textView.setTextSize(10.0f);
            textView.setTextAlignment(4);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
            addView(textView);
            this.b.add(textView);
            i++;
        } while (i < 2);
    }

    public final void LIZ(String number, final Function0 onAnimationEnd, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(number, "number");
        Intrinsics.checkNotNullParameter(onAnimationEnd, "onAnimationEnd");
        if (Intrinsics.areEqual(number, this.a)) {
            onAnimationEnd.invoke();
            return;
        }
        if (Intrinsics.areEqual(number, ProfileManager.VERSION)) {
            Iterator it = ((ArrayList) this.b).iterator();
            while (it.hasNext()) {
                ((TextView) it.next()).setText(ProfileManager.VERSION);
            }
        }
        List<TextView> list = this.b;
        if (getDisplayedChild() == 0) {
            i = 1;
        } else {
            i = 0;
        }
        TextView textView = (TextView) ((ArrayList) list).get(i);
        textView.setText(number);
        if (z) {
            setInAnimation(getContext(), R.anim.slide_in_bottom);
            setOutAnimation(getContext(), R.anim.slide_out_top);
            showNext();
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0JZn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    onAnimationEnd.invoke();
                }
            }, 600L);
        } else {
            setInAnimation(null);
            setOutAnimation(null);
            setDisplayedChild(((ArrayList) this.b).indexOf(textView));
            onAnimationEnd.invoke();
        }
        this.a = number;
    }
}
