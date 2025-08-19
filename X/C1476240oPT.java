package X;

import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.opengame.view.PayFlowView$startHideCountdown$2;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0oPT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1476240oPT extends ConstraintLayout {
    public Map<Integer, View> a;
    public InterfaceC1466410o9c b;
    public View c;
    public View d;
    public Function1<? super Boolean, Unit> e;
    public final ConstraintLayout f;
    public int g;
    public PayFlowView$startHideCountdown$2 h;

    public final int getTextWidth() {
        return this.g;
    }

    public final ConstraintLayout getWholeItem() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        PayFlowView$startHideCountdown$2 payFlowView$startHideCountdown$2 = this.h;
        if (payFlowView$startHideCountdown$2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(this, payFlowView$startHideCountdown$2);
        }
    }

    public final void E1() {
        C267360ATb c267360ATbPoll;
        boolean z;
        InterfaceC1466410o9c interfaceC1466410o9c = this.b;
        if (interfaceC1466410o9c != null && (c267360ATbPoll = interfaceC1466410o9c.poll()) != null) {
            Function1<? super Boolean, Unit> function1 = this.e;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
            if (this.c.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                KeyEvent.Callback callback = this.c;
                Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.view.IFlowItemView");
                ((InterfaceC1476250oPU) callback).LJJJJZI(new ALambdaS861S0100000_30(this, 415));
                KeyEvent.Callback callback2 = this.d;
                Intrinsics.checkNotNull(callback2, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.view.IFlowItemView");
                ((InterfaceC1476250oPU) callback2).LJJJLIIL(c267360ATbPoll.LIZJ, new ALambdaS914S0100000_30(this, 669));
                KeyEvent.Callback callback3 = this.d;
                Intrinsics.checkNotNull(callback3, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.view.IFlowItemView");
                ((InterfaceC1476250oPU) callback3).LJJIJIIJIL(new ALambdaS861S0100000_30(this, 416));
                View view = this.c;
                this.c = this.d;
                this.d = view;
                return;
            }
            C03ZW.LIZ(D1(R.id.s6d), 250L, 0.0f, AFLambdaS328S0000000_30.get$arr$(234));
            C03ZW.LIZ(D1(R.id.s57), 250L, 0.0f, AFLambdaS328S0000000_30.get$arr$(234));
            KeyEvent.Callback callback4 = this.c;
            Intrinsics.checkNotNull(callback4, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.view.IFlowItemView");
            ((InterfaceC1476250oPU) callback4).LJJJLIIL(c267360ATbPoll.LIZJ, new ALambdaS914S0100000_30(this, 670));
            KeyEvent.Callback callback5 = this.c;
            Intrinsics.checkNotNull(callback5, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.view.IFlowItemView");
            ((InterfaceC1476250oPU) callback5).LJIIZILJ(new ALambdaS861S0100000_30(this, 417));
        }
    }

    public final void setTextWidth(int i) {
        this.g = i;
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.v.PayFlowView", "com_bytedance_android_live_broadcastgame_opengame_view_PayFlowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1476240oPT(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.c = new C1060203yX(context);
        this.d = new C1060203yX(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3ff1, this);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.f = (ConstraintLayout) viewInflate;
        View viewD1 = D1(R.id.s57);
        viewD1.setId(View.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(viewD1, "com.bytedance.android.live.broadcastgame.opengame.view.PayFlowView.<init>()");
        ImageUtil.LJ((ImageView) D1(R.id.s57), LiveCoinConfigUtils.INSTANCE.getCoinIconImage(), 0);
        ((ViewGroup) D1(R.id.s5w)).addView(this.c);
        ((ViewGroup) D1(R.id.s5w)).addView(this.d);
        D1(R.id.s6d).setVisibility(4);
        ((ImageView) D1(R.id.s57)).setVisibility(4);
        this.c.setVisibility(4);
        this.d.setVisibility(4);
    }
}
