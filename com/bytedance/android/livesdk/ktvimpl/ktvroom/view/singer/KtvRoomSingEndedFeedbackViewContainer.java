package com.bytedance.android.livesdk.ktvimpl.ktvroom.view.singer;

import X.AbstractC650230PVq;
import X.C0XNL;
import X.InterfaceC281100AtF;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvRoomSingEndedFeedbackViewContainer extends FrameLayout implements InterfaceC281100AtF {
    public final InterfaceC281100AtF a;

    @Override // X.InterfaceC281100AtF
    public final void LJLZ(boolean z) {
        InterfaceC281100AtF interfaceC281100AtF = this.a;
        if (interfaceC281100AtF != null) {
            interfaceC281100AtF.LJLZ(z);
        }
    }

    @Override // X.InterfaceC281100AtF
    public final void LLZLLIL(AbstractC650230PVq abstractC650230PVq) {
        InterfaceC281100AtF interfaceC281100AtF = this.a;
        if (interfaceC281100AtF != null) {
            interfaceC281100AtF.LLZLLIL(abstractC650230PVq);
        }
    }

    @Override // X.InterfaceC281100AtF
    public void setKtvRoomViewModel(KtvRoomViewModel ktvRoomViewModel) {
        InterfaceC281100AtF interfaceC281100AtF = this.a;
        if (interfaceC281100AtF != null) {
            interfaceC281100AtF.setKtvRoomViewModel(ktvRoomViewModel);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.singer.KtvRoomSingEndedFeedbackViewContainer", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_singer_KtvRoomSingEndedFeedbackViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvRoomSingEndedFeedbackViewContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3db8, this);
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n22);
        Intrinsics.checkNotNull(callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvimpl.ktvroom.view.singer.IKtvRoomSingEndedFeedbackView");
        this.a = (InterfaceC281100AtF) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
