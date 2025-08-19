package X;

import Y.ACListenerS40S0100000_2;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05KN, reason: invalid class name */
/* loaded from: classes23.dex */
public class C05KN extends FrameLayout {
    public final C1136690fZo a;
    public final InterfaceC1366705Gk b;

    public void LIZ() {
    }

    public View getCloseIcon() {
        return null;
    }

    public View getCommendContainer() {
        return null;
    }

    public View getCommendText() {
        return null;
    }

    public View getContainerView() {
        return null;
    }

    public View getGoldIcon() {
        return null;
    }

    public View getGoldText() {
        return null;
    }

    public View getGuideContainer() {
        return null;
    }

    public View getGuideText() {
        return null;
    }

    public View getLuckyBagView() {
        return null;
    }

    public InterfaceC1366705Gk getClickListener() {
        return this.b;
    }

    public C1136690fZo getModel() {
        return this.a;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dyl.v.cap1.AbsAssistantCaptionView", "com_ss_android_ugc_aweme_dylite_assistant_view_caption_AbsAssistantCaptionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C05KN(FragmentActivity context, C1140570fg4 captionClickListener, C1136690fZo assistantModel, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(captionClickListener, "captionClickListener");
        Intrinsics.checkNotNullParameter(assistantModel, "assistantModel");
        this.a = assistantModel;
        this.b = captionClickListener;
        LIZ();
        View containerView = getContainerView();
        if (containerView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(containerView, new ACListenerS40S0100000_2(this, 1939));
        }
        View closeIcon = getCloseIcon();
        if (closeIcon != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(closeIcon, new ACListenerS40S0100000_2(this, 1940));
        }
    }
}
