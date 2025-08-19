package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SettingEntranceView extends ConstraintLayout {
    public final View a;
    public FrameLayout b;

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv5.di.com.SettingEntranceView", "com_bytedance_android_livesdk_ktvimpl_ktvcomponent_dialog_common_SettingEntranceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SettingEntranceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SettingEntranceView(android.content.Context r6, android.util.AttributeSet r7, int r8) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5.<init>(r6, r7, r8)
            r0 = 2131575137(0x7f0d4161, float:1.8776061E38)
            android.view.ViewGroup.inflate(r6, r0, r5)
            r0 = 2131401808(0x7f0a9c50, float:1.8424508E38)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            r0 = 2131401827(0x7f0a9c63, float:1.8424547E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            r5.a = r2
            X.0AdD r0 = X.C298690BgW.f
            r0.getClass()
            boolean r0 = X.C271160AdD.LJ()
            r4 = 8
            r3 = 0
            if (r0 == 0) goto L76
            X.0AYd r0 = X.C650330PWa.n
            r0.getClass()
            androidx.lifecycle.MutableLiveData r0 = X.C268680AYd.LIZIZ()
            if (r0 == 0) goto L76
            java.lang.Object r0 = r0.getValue()
            X.0Aau r0 = (X.C269730Aau) r0
            if (r0 == 0) goto L76
            boolean r1 = r0.LIZ
            r0 = 1
            if (r1 != r0) goto L76
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = X.C0C07.LJLIIL
            java.lang.Object r0 = r0.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L76
            if (r2 == 0) goto L56
            r2.setVisibility(r3)
        L56:
            kotlin.jvm.internal.ALambdaS478S0200000_5 r2 = new kotlin.jvm.internal.ALambdaS478S0200000_5
            r0 = 29
            r2.<init>(r6, r5, r0)
            r0 = 500(0x1f4, double:2.47E-321)
            X.04s1 r0 = X.C05F3.LIZ(r0, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r5, r0)
            boolean r0 = X.C270760AcZ.LJIIIIZZ()
            if (r0 != 0) goto L7c
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIIIZ()
            if (r0 != 0) goto L7c
            r5.setVisibility(r4)
            return
        L76:
            if (r2 == 0) goto L56
            r2.setVisibility(r4)
            goto L56
        L7c:
            r5.setVisibility(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.SettingEntranceView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
