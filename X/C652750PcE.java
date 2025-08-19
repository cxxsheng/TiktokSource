package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PcE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C652750PcE extends ConstraintLayout implements InterfaceC1429805bx {
    public final InterfaceC650530PWu a;
    public final TextView b;
    public final TextView c;
    public final LifecycleRegistry d;

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return this.d;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.setCurrentState(Lifecycle.State.STARTED);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.setCurrentState(Lifecycle.State.DESTROYED);
    }

    public final void E1() {
        InterfaceC650530PWu interfaceC650530PWu = this.a;
        if (interfaceC650530PWu != null && interfaceC650530PWu.LJJIII() && (Intrinsics.areEqual(this.a.LJIIZILJ(), Boolean.TRUE) || this.a.LJJIFFI())) {
            setVisibility(0);
        } else {
            setVisibility(8);
        }
    }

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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.tun.tuningbutton.v.OppoEchoEntranceView", "com_bytedance_android_live_ktv_common_tuningpanel_tuningbutton_view_OppoEchoEntranceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(Function0<Unit> goIntroPageCallback) {
        Intrinsics.checkNotNullParameter(goIntroPageCallback, "goIntroPageCallback");
        String string = getContext().getString(R.string.__res_0x7f119983);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new UnderlineSpan(), 0, string.length(), 0);
        this.c.setText(spannableString);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS40S0100000_2(goIntroPageCallback, 353));
        this.b.setText(getContext().getString(R.string.__res_0x7f119e31));
        E1();
        InterfaceC650530PWu interfaceC650530PWu = this.a;
        if (interfaceC650530PWu != null) {
            interfaceC650530PWu.LJJIZ(this, new AObjectS153S0100000_15(this, 23));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C652750PcE(InterfaceC650530PWu interfaceC650530PWu, Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = interfaceC650530PWu;
        this.d = new LifecycleRegistry(this);
        this.d.setCurrentState(Lifecycle.State.CREATED);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3da7, this), new ConstraintLayout.LayoutParams(-1, -2));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.htx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hth);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
