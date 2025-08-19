package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B1d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C285580B1d extends FrameLayout {
    public final InterfaceC650530PWu a;
    public final Lazy b;
    public final FrameLayout c;
    public final Switch d;

    public final InterfaceC651310PZu getTuningMusicControl() {
        return (InterfaceC651310PZu) this.b.getValue();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.tun.v.CellularEnhancementView", "com_bytedance_android_livesdk_ktvimpl_base_tuningpanel_view_CellularEnhancementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C285580B1d(InterfaceC650530PWu interfaceC650530PWu, Context context) throws Throwable {
        TextView textView;
        FrameLayout frameLayout;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        this.a = interfaceC650530PWu;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(236));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3d7e, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new FrameLayout.LayoutParams(-1, -2));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cj7);
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cj6);
        } else {
            textView = null;
            frameLayout = null;
        }
        this.c = frameLayout;
        Switch r1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null ? (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cj4) : null;
        this.d = r1;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119d8e));
        }
        if (r1 != null) {
            if (interfaceC650530PWu != null && interfaceC650530PWu.LJJIJL()) {
                z = true;
            }
            r1.setChecked(z);
        }
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 585)));
        }
    }
}
