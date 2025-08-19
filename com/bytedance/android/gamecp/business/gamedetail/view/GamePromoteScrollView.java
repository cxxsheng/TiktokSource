package com.bytedance.android.gamecp.business.gamedetail.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class GamePromoteScrollView extends NestedScrollView {
    public GamePromoteScrollView() {
        throw null;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zOnTouchEvent = false;
        try {
            if (ev.getAction() == 3) {
                boolean zOnTouchEvent2 = super.onTouchEvent(ev);
                Method declaredMethod = GamePromoteScrollView.class.getSuperclass().getDeclaredMethod("initOrResetVelocityTracker", new Class[0]);
                declaredMethod.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, this, new Object[0]);
                zOnTouchEvent = zOnTouchEvent2;
            } else {
                zOnTouchEvent = super.onTouchEvent(ev);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.gam127", "com_bytedance_android_gamecp_business_gamedetail_view_GamePromoteScrollView__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.gam2.v.gam127", "com_bytedance_android_gamecp_business_gamedetail_view_GamePromoteScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GamePromoteScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
