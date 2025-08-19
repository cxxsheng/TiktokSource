package com.bytedance.android.live.broadcastgame.xplay.container;

import X.C0XNL;
import X.C1461840o2F;
import X.C1464420o6P;
import X.C1464610o6i;
import X.C667800Q1f;
import X.InterfaceC1162204Zt;
import X.InterfaceC1461990o2U;
import Y.AConsumerS116S0100000_29;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class InteractPlayView extends C667800Q1f {
    public final InterfaceC1461990o2U b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final View e;
    public final TextView f;
    public boolean g;

    public final ViewGroup getAnchorPreviewContainer() {
        return this.d;
    }

    public final boolean getBlockTouchEvents() {
        return this.g;
    }

    public final ViewGroup getXplayContainer() {
        return this.c;
    }

    public final void setBlockTouchEvents(boolean z) {
        this.g = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.g && ev.getAction() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("blocked touch event ");
            sb.append(ev);
            XplayLog.LIZ("InteractPlayView", StringBuilderCache.release(sb));
            return false;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // X.C667800Q1f, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.xpl.con.InteractPlayView", "com_bytedance_android_live_broadcastgame_xplay_container_InteractPlayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractPlayView(Context context, InterfaceC1461990o2U xplayToolbarService, C1464420o6P xplayLogService, C1461840o2F xplayInternalContext, C1464610o6i newEnv) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xplayToolbarService, "xplayToolbarService");
        Intrinsics.checkNotNullParameter(xplayLogService, "xplayLogService");
        Intrinsics.checkNotNullParameter(xplayInternalContext, "xplayInternalContext");
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        this.b = xplayToolbarService;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d3c76, this);
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.am8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._5b__res_0x7f0acb55);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kyf);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._29o_res_0x7f0abdac);
        this.f = textView;
        if (xplayInternalContext.Zk1().getValue() == XplayScene.RevenueLink) {
            if (frameLayout != null) {
                UtilityKotlinExtentionsKt.LJIJI(frameLayout);
            }
        } else if (frameLayout != null) {
            UtilityKotlinExtentionsKt.LJIL(frameLayout);
        }
        if (!newEnv.LIZLLL) {
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mq1);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1xw_res_0x7f0ab583);
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null) {
                iInteractService.changeExitCleanScreenStyle(imageView, textView2);
            }
        }
        if (newEnv.LJIIJJI && new SettingKey<Boolean>() { // from class: X.0UnV
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            ((InterfaceC1162204Zt) xplayInternalContext.i.LIZ(xplayInternalContext, C1461840o2F.j[7])).onValueChanged().subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 21), 1));
            return;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        }
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }
}
