package com.bytedance.android.livesdk.gift.platform.business.normal.view.v2;

import X.C0XNL;
import X.C1621630sBy;
import X.C668810Q5c;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class TrayWaveControllerView extends FrameLayout {
    public static final int c = C1621630sBy.LIZJ(99.0f);
    public static final int d = C1621630sBy.LIZJ(79.0f);
    public static final int e = C1621630sBy.LIZJ(79.0f);
    public static final int f = C1621630sBy.LIZJ(63.0f);
    public static final int g = C1621630sBy.LIZJ(59.0f);
    public static final int h = C1621630sBy.LIZJ(47.0f);
    public List<AnimatorSet> a;
    public List<C668810Q5c> b;

    public final void LIZ() {
        List<C668810Q5c> list = this.b;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((C668810Q5c) it.next()).LIZIZ();
            }
        }
        List<AnimatorSet> list2 = this.a;
        if (list2 != null) {
            for (AnimatorSet animatorSet : list2) {
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    animatorSet.cancel();
                }
            }
        }
        List<C668810Q5c> list3 = this.b;
        if (list3 != null) {
            list3.clear();
        }
        List<AnimatorSet> list4 = this.a;
        if (list4 != null) {
            list4.clear();
        }
        this.b = null;
        this.a = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.gi.pla.bu.nor.v.v2.TrayWaveControllerView", "com_bytedance_android_livesdk_gift_platform_business_normal_view_v2_TrayWaveControllerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrayWaveControllerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
