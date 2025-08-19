package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Ph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1389805Ph extends ConstraintLayout implements InterfaceC1476260oPV {
    public final Function0<Unit> a;
    public Map<Integer, View> b;
    public final View c;

    public final View getItemView() {
        return this.c;
    }

    public final Function0<Unit> getOnClick() {
        return this.a;
    }

    @Override // X.InterfaceC1476260oPV
    public final void LJIIZILJ(Function0<Unit> endAction) {
        Intrinsics.checkNotNullParameter(endAction, "endAction");
        C03ZW.LIZ(this.c, 250L, 0.0f, endAction);
    }

    @Override // X.InterfaceC1476260oPV
    public final void LJJIJIIJIL(Function0<Unit> endAction) {
        Intrinsics.checkNotNullParameter(endAction, "endAction");
        C03ZW.LJ(this.c, endAction);
    }

    @Override // X.InterfaceC1476260oPV
    public final void LJJJIL(Function0<Unit> onHide) {
        Intrinsics.checkNotNullParameter(onHide, "onHide");
        C03ZW.LIZJ(this.c, 250L, 0.0f, onHide);
    }

    @Override // X.InterfaceC1476260oPV
    public final void LJJJJZI(Function0<Unit> onHide) {
        Intrinsics.checkNotNullParameter(onHide, "onHide");
        C03ZW.LJFF(this.c, onHide);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.v.RewardItemView", "com_bytedance_android_live_broadcastgame_opengame_view_RewardItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1476260oPV
    public void setReward(C1389905Pi reward) {
        Intrinsics.checkNotNullParameter(reward, "reward");
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.b).get(Integer.valueOf(R.id.nhr));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nhr);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(R.id.nhr), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        }
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119903, reward.LJFF, Integer.valueOf(reward.LJ), LiveCoinConfigUtils.INSTANCE.getCurrencyDesc(), Integer.valueOf(reward.LIZLLL)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS16S0200000_2(reward, this, 71));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1389805Ph(Context context, Function0<Unit> onClick) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.a = onClick;
        this.b = new LinkedHashMap();
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d3ff2, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.c = viewInflate;
    }
}
