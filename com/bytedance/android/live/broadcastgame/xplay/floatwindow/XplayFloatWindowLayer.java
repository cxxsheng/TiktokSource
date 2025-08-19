package com.bytedance.android.live.broadcastgame.xplay.floatwindow;

import X.C0XNL;
import X.C1460770o0W;
import X.C1461840o2F;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.xplay.floatwindow.XplayFloatWindowView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XplayFloatWindowLayer extends FrameLayout {
    public final XplayFloatWindowView a;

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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.xpl.fl.XplayFloatWindowLayer", "com_bytedance_android_live_broadcastgame_xplay_floatwindow_XplayFloatWindowLayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XplayFloatWindowLayer(Context context, C1460770o0W floatWindowContext, C1461840o2F internalContext) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(floatWindowContext, "floatWindowContext");
        Intrinsics.checkNotNullParameter(internalContext, "internalContext");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d43b9, this, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.xplay.floatwindow.XplayFloatWindowView");
        XplayFloatWindowView xplayFloatWindowView = (XplayFloatWindowView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.a = xplayFloatWindowView;
        xplayFloatWindowView.getClass();
        xplayFloatWindowView.c = floatWindowContext;
        xplayFloatWindowView.d = new XplayFloatWindowView.ViewHolder(xplayFloatWindowView, xplayFloatWindowView, floatWindowContext);
        internalContext.bl1().onValueChanged().startWith((Observable<Boolean>) internalContext.bl1().getValue()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 731), 317));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            this.a.j = true;
        }
        super.onLayout(z, i, i2, i3, i4);
    }
}
