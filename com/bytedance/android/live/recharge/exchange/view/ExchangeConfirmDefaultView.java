package com.bytedance.android.live.recharge.exchange.view;

import X.C0W7M;
import X.C0XNL;
import X.C20470314wc;
import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ExchangeConfirmDefaultView extends FrameLayout {
    public ImageView a;
    public boolean b;
    public C0W7M c;

    public final C0W7M getMOnSelectClickListner() {
        return this.c;
    }

    public final boolean getMSelect() {
        return this.b;
    }

    public final ImageView getMSelectIcon() {
        return this.a;
    }

    public final void setMOnSelectClickListner(C0W7M c0w7m) {
        this.c = c0w7m;
    }

    public final void setMSelect(boolean z) {
        this.b = z;
    }

    public final void setMSelectIcon(ImageView imageView) {
        this.a = imageView;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.exc4.v.ExchangeConfirmDefaultView", "com_bytedance_android_live_recharge_exchange_view_ExchangeConfirmDefaultView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExchangeConfirmDefaultView(Context context, AttributeSet attributeSet) {
        TextView textView;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d3970, this), R.id.hz7);
        if (C20470314wc.LIZ() && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hz8)) != null) {
            textView.setText(R.string.__res_0x7f1190e4);
        }
        ImageView imageView = this.a;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS57S0100000_20(this, 211));
        }
    }
}
