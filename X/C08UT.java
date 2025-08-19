package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08UT, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08UT extends BaseMessageView {
    public HSImageView a;
    public TextView b;
    public TextView c;
    public ConstraintLayout d;
    public View e;

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3c08;
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
    public final void D1() {
        this.d = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root_view);
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.log);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_content);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1lv_res_0x7f0ab39c);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1lx_res_0x7f0ab39f);
        TextView textView = this.b;
        if (textView != null) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08UT(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setStyle(int i) {
        if (i != 1 && i != 2) {
            if (i == 3) {
                if (FloatWindowSetting.LJFF()) {
                    ConstraintLayout constraintLayout = this.d;
                    if (constraintLayout != null) {
                        constraintLayout.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861fb));
                        return;
                    }
                    return;
                }
                ConstraintLayout constraintLayout2 = this.d;
                if (constraintLayout2 == null) {
                    return;
                }
                constraintLayout2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0861fa));
                return;
            }
            return;
        }
        BaseMessageView.H1(C1621630sBy.LIZJ(240.0f), this.d);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.mes.GamePromoteMessageView", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_message_GamePromoteMessageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView
    public final void E1(final AbstractC1456330ntM message, int i) {
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!(message instanceof C1456510nte)) {
            return;
        }
        setStyle(i);
        message.LJ(new AbstractC1456340ntN() { // from class: X.08UU
            @Override // X.AbstractC1456340ntN
            public final void LIZLLL() {
                int i2;
                TextView textView3 = this.LIZ.c;
                if (textView3 != null) {
                    textView3.setText(((C1456510nte) message).LJ);
                }
                TextView textView4 = this.LIZ.c;
                if (textView4 != null) {
                    if (((C1456510nte) message).LJFF) {
                        i2 = R.drawable.__res_0x7f0861f5;
                    } else {
                        i2 = R.drawable.__res_0x7f0861f6;
                    }
                    textView4.setBackground(C1621630sBy.LJIIJJI(i2));
                }
            }
        });
        C1456510nte c1456510nte = (C1456510nte) message;
        Integer tipType = c1456510nte.LIZLLL.getTipType();
        if (tipType != null && tipType.intValue() == 0 && (textView2 = this.b) != null) {
            textView2.setText(c1456510nte.LIZLLL.getPromoteText());
        }
        Integer tipType2 = c1456510nte.LIZLLL.getTipType();
        if (tipType2 != null && tipType2.intValue() == 1 && (textView = this.b) != null) {
            textView.setText(c1456510nte.LIZLLL.getIntroduceText());
        }
        if (c1456510nte.LIZLLL.getGameIcon().length() > 0) {
            ImageUtil.loadImageWithRadius(this.a, new ImageModel(c1456510nte.LIZLLL.getGameIcon(), CollectionsKt__CollectionsJVMKt.listOf(c1456510nte.LIZLLL.getGameIcon())), R.color.transparent, 4);
        }
        TextView textView3 = this.c;
        if (textView3 != null) {
            textView3.setText(c1456510nte.LJ);
        }
        View view = this.e;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(message, 643));
        }
    }
}
