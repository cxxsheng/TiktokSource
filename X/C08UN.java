package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08UN, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08UN extends BaseMessageView {
    public HSImageView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public ConstraintLayout f;

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3c0a;
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
    public final void D1() {
        this.f = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root_view);
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ln6);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_name);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_content);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._13__res_0x7f0ab683);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1li_res_0x7f0ab38f);
        TextView textView = this.b;
        if (textView != null) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setTypeface(Typeface.DEFAULT_BOLD);
        }
        TextView textView3 = this.d;
        if (textView3 != null) {
            textView3.setTypeface(Typeface.DEFAULT_BOLD);
        }
        TextView textView4 = this.e;
        if (textView4 != null) {
            textView4.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08UN(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.mes.LinkMessageView", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_message_LinkMessageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setStyle(int i) {
        if (i != 1 && i != 2) {
            if (i == 3) {
                if (FloatWindowSetting.LJFF()) {
                    ConstraintLayout constraintLayout = this.f;
                    if (constraintLayout != null) {
                        constraintLayout.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861fb));
                        return;
                    }
                    return;
                }
                ConstraintLayout constraintLayout2 = this.f;
                if (constraintLayout2 == null) {
                    return;
                }
                constraintLayout2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861fa));
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout3 = this.f;
        if (constraintLayout3 != null) {
            constraintLayout3.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861f4));
        }
        BaseMessageView.H1(C1621630sBy.LIZJ(240.0f), this.f);
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
    public final void E1(final AbstractC1456330ntM message, int i) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!(message instanceof C08UQ)) {
            return;
        }
        setStyle(i);
        ImageLoader.LJFF(this.a, ((C08UQ) message).LIZLLL.LIZIZ);
        message.LJ(new AbstractC1456340ntN() { // from class: X.08UO
            @Override // X.AbstractC1456340ntN
            public final void LIZLLL() {
                TextView textView = this.LIZ.d;
                if (textView != null) {
                    textView.setText(((C08UQ) message).LJFF);
                }
            }
        });
        TextView textView = this.b;
        if (textView != null) {
            String str = ((C08UQ) message).LIZLLL.LIZ;
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setText(((C08UQ) message).LJ);
        }
        TextView textView3 = this.d;
        if (textView3 != null) {
            textView3.setText(((C08UQ) message).LJFF);
        }
        TextView textView4 = this.e;
        if (textView4 != null) {
            textView4.setText(((C08UQ) message).LJII);
        }
        TextView textView5 = this.d;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS42S0100000_4(message, 644));
        }
        TextView textView6 = this.e;
        if (textView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS42S0100000_4(message, 645));
        }
    }
}
