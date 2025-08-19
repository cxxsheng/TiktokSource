package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0PiE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656470PiE extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final InterfaceC656480PiF a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    private final FrameLayout getSwitchButtonContainer() {
        return (FrameLayout) this.e.getValue();
    }

    private final TextView getSwitchContent() {
        return (TextView) this.b.getValue();
    }

    private final ImageView getSwitchRule() {
        return (ImageView) this.c.getValue();
    }

    public final void LIZ() {
        LIZIZ(0, getSwitchRule());
    }

    public final Switch getSwitchButton() {
        return (Switch) this.d.getValue();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv5.di.com.set.KSongSwitchView", "com_bytedance_android_livesdk_ktvimpl_ktvcomponent_dialog_common_setting_KSongSwitchView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZIZ(int i, View view) {
        if (i != 0) {
            if (i != 4) {
                if (i == 8 && view != null) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            if (view == null) {
                return;
            }
            view.setVisibility(4);
            return;
        }
        if (view == null) {
            return;
        }
        view.setVisibility(0);
    }

    public final void LIZJ(boolean z, boolean z2) {
        FrameLayout switchButtonContainer;
        Switch switchButton = getSwitchButton();
        if (switchButton != null && switchButton.isChecked() == z) {
            return;
        }
        Switch switchButton2 = getSwitchButton();
        if (switchButton2 != null) {
            switchButton2.setChecked(z);
        }
        if (!z2 || LiveAccessibilityHelper.INSTANCE == null || (switchButtonContainer = getSwitchButtonContainer()) == null) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(switchButtonContainer, new RunnableC1638906Nc(switchButtonContainer), 100L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C656470PiE(InterfaceC656480PiF kSongSwitchView, Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(kSongSwitchView, "kSongSwitchView");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = kSongSwitchView;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 418));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 419));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 416));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 417));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d39e2, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, C1621630sBy.LIZJ(52.0f)));
        Switch switchButton = getSwitchButton();
        if (switchButton != null) {
            switchButton.setChecked(kSongSwitchView.LIZ());
        }
        FrameLayout switchButtonContainer = getSwitchButtonContainer();
        if (switchButtonContainer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(switchButtonContainer, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 524)));
        }
        ImageView switchRule = getSwitchRule();
        if (switchRule != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(switchRule, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 525)));
        }
        TextView switchContent = getSwitchContent();
        if (switchContent != null) {
            switchContent.setClickable(true);
        }
        FrameLayout switchButtonContainer2 = getSwitchButtonContainer();
        if (switchButtonContainer2 != null) {
            switchButtonContainer2.setClickable(true);
        }
        TextView switchContent2 = getSwitchContent();
        if (switchContent2 != null) {
            switchContent2.setText(kSongSwitchView.LIZJ());
        }
        TextView switchContent3 = getSwitchContent();
        TextView switchContent4 = getSwitchContent();
        LiveAccessibilityHelper.LIZ(switchContent3, String.valueOf(switchContent4 != null ? switchContent4.getText() : null));
    }
}
