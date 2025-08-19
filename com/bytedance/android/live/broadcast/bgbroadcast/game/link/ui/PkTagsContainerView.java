package com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui;

import X.C0XNL;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.model.interact.BattleRivalTag;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class PkTagsContainerView extends LinearLayout {
    public Map<Integer, View> a;
    public int b;
    public int c;
    public boolean d;

    public final View LIZ() {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.zz5));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zz5);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(R.id.zz5), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void setOldTag(boolean z) {
        this.d = z;
    }

    public static int LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getWidth() == 0) {
            view.measure(0, 0);
            return view.getMeasuredWidth();
        }
        return view.getWidth();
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.lin.ui.pkt1", "com_bytedance_android_live_broadcast_bgbroadcast_game_link_ui_PkTagsContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PkTagsContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3840, this);
    }

    public final void LIZJ(BattleRivalTag battleRivalTag, int i, boolean z) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d383f, (ViewGroup) LIZ(), false);
        if (LiveImageUtils.LJIIIZ(battleRivalTag.getIconImage())) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kyk)).setVisibility(0);
            ImageUtil.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kyk), battleRivalTag.getIconImage(), 0);
            if (this.d) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kyk).getLayoutParams().width = C1621630sBy.LIZJ(8.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kyk).getLayoutParams().height = C1621630sBy.LIZJ(10.0f);
            }
        } else {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kyk)).setVisibility(8);
        }
        battleRivalTag.getContent();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yui).setVisibility(0);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yui)).setText(battleRivalTag.getContent());
        try {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yui)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(battleRivalTag.getFontColor()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.bg.gam.lin.ui.pkt1", "gtagvbtagd", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u6z).setBackgroundResource(R.drawable.__res_0x7f0865c8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u6z).setPadding(C1621630sBy.LIZJ(3.0f), 0, C1621630sBy.LIZJ(4.0f), 0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yui)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kyk)).setVisibility(8);
        } else if (LiveImageUtils.LJIIIZ(battleRivalTag.getBackgroundImage())) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u6z);
            final IImageModel backgroundImage = battleRivalTag.getBackgroundImage();
            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.PkTagsContainerView$loadBackground$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(backgroundImage);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    ((InterfaceC918970Zue) observableLJIIJ.compose(new C945080aal()).as(C1634230sWI.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 11), 3), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(11), 3));
                }
            });
            if (LiveImageUtils.LJIIIZ(battleRivalTag.getIconImage())) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u6z).setPadding(0, 0, C1621630sBy.LIZJ(4.0f), 0);
                if (this.d) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u6z).setPadding(C1621630sBy.LIZJ(4.0f), 0, C1621630sBy.LIZJ(4.0f), 0);
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u6z).setPadding(C1621630sBy.LIZJ(3.0f), 0, C1621630sBy.LIZJ(4.0f), 0);
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u6z).setPadding(0, 0, 0, 0);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yui)).setTextSize(i);
        if (LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) + C1621630sBy.LIZJ(4.0f) < this.b) {
            ((ViewGroup) LIZ()).addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            this.b -= LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) + C1621630sBy.LIZJ(4.0f);
        }
    }
}
