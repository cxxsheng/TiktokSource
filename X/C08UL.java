package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08UL, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08UL extends BaseMessageView {
    public TextView a;
    public TextView b;
    public ConstraintLayout c;
    public View d;

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3c07;
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
    public final void D1() {
        this.c = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root_view);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_content);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1lv_res_0x7f0ab39c);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1lx_res_0x7f0ab39f);
        TextView textView = this.a;
        if (textView != null) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08UL(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setStyle(int i) {
        if (i != 1 && i != 2) {
            return;
        }
        BaseMessageView.H1(C1621630sBy.LIZJ(240.0f), this.c);
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.mes.ErrorMessageView", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_message_ErrorMessageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
    public final void E1(final AbstractC1456330ntM message, int i) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!(message instanceof C1456520ntf)) {
            return;
        }
        setStyle(i);
        message.LJ(new AbstractC1456340ntN() { // from class: X.08UM
            @Override // X.AbstractC1456340ntN
            public final void LIZLLL() {
                TextView textView = this.LIZ.a;
                if (textView != null) {
                    textView.setText(((C1456520ntf) message).LJII);
                }
            }
        });
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(((C1456520ntf) message).LJII);
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setText(((C1456520ntf) message).LJ);
        }
        View view = this.d;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(message, 642));
        }
    }
}
