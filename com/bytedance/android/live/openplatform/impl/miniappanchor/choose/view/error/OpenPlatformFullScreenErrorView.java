package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.view.error;

import X.AbstractC1472880oK3;
import X.C0XNL;
import X.C1468990oDm;
import X.InterfaceC1530005s7;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenPlatformFullScreenErrorView extends AbstractC1472880oK3 {
    public OpenPlatformFullScreenErrorView() {
        throw null;
    }

    @Override // X.AbstractC1472880oK3
    public int getLayoutId() {
        ScopeManager scopeManager = ScopeManager.LIZ;
        scopeManager.getClass();
        InterfaceC1530005s7 interfaceC1530005s7 = ScopeManager.LJ;
        scopeManager.getClass();
        if (C1468990oDm.LIZLLL((MiniAppChooseScope) ScopeManager.LIZJ(interfaceC1530005s7, MiniAppChooseScope.class))) {
            return R.layout.__res_0x7f0d3f66;
        }
        return R.layout.__res_0x7f0d3f67;
    }

    @Override // X.AbstractC1472880oK3, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.cho1.v.er.OpenPlatformFullScreenErrorView", "com_bytedance_android_live_openplatform_impl_miniappanchor_choose_view_error_OpenPlatformFullScreenErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenPlatformFullScreenErrorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
