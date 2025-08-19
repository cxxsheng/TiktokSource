package com.bytedance.android.live.recharge.view;

import X.C0XNL;
import X.C1621630sBy;
import X.C20470314wc;
import X.C21158317kI;
import X.C791650Uum;
import X.InterfaceC21191117pa;
import Y.ACListenerS80S0100000_43;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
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

/* loaded from: classes39.dex */
public final class BalanceExchangeView extends FrameLayout {
    public static final /* synthetic */ int i = 0;
    public TextView a;
    public ImageView b;
    public ImageView c;
    public TextView d;
    public View e;
    public InterfaceC21191117pa f;
    public String g;
    public String h;

    public final ImageView getMBalanceExchangeHintIcon() {
        return this.b;
    }

    public final View getMBalanceExchangeLayout() {
        return this.e;
    }

    public final ImageView getMBalanceExchangeSelectIcon() {
        return this.c;
    }

    public final TextView getMBalanceExchangeText() {
        return this.a;
    }

    public final String getMChargeReason() {
        return this.h;
    }

    public final TextView getMCustomBalanceExchangeTip() {
        return this.d;
    }

    public final InterfaceC21191117pa getMOnSelectListener() {
        return this.f;
    }

    public final String getMRequestPage() {
        return this.g;
    }

    public final boolean getSelectStatus() {
        return C21158317kI.LIZ();
    }

    public final void setMBalanceExchangeHintIcon(ImageView imageView) {
        this.b = imageView;
    }

    public final void setMBalanceExchangeLayout(View view) {
        this.e = view;
    }

    public final void setMBalanceExchangeSelectIcon(ImageView imageView) {
        this.c = imageView;
    }

    public final void setMBalanceExchangeText(TextView textView) {
        this.a = textView;
    }

    public final void setMChargeReason(String str) {
        this.h = str;
    }

    public final void setMCustomBalanceExchangeTip(TextView textView) {
        this.d = textView;
    }

    public final void setMOnSelectListener(InterfaceC21191117pa interfaceC21191117pa) {
        this.f = interfaceC21191117pa;
    }

    public final void setMRequestPage(String str) {
        this.g = str;
    }

    public final void setOnSelectListener(InterfaceC21191117pa listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f = listener;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.v.BalanceExchangeView", "com_bytedance_android_live_recharge_view_BalanceExchangeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BalanceExchangeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = "";
        this.h = "";
        View viewInflate = FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d409e, this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bmh);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bmd);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bmg);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bme);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fhl);
        ImageView imageView = this.b;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS80S0100000_43(this, 99));
        }
        ImageView imageView2 = this.c;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS80S0100000_43(this, 100));
        }
    }

    public final void LIZ(int i2, String source) {
        int i3;
        View view;
        int i4;
        Intrinsics.checkNotNullParameter(source, "source");
        long j = i2;
        if (C20470314wc.LIZ()) {
            i3 = R.string.__res_0x7f11accd;
        } else {
            i3 = R.string.__res_0x7f11acca;
        }
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIIJ(i3, C791650Uum.LIZIZ(j)));
        }
        boolean zLIZ = C21158317kI.LIZ();
        ImageView imageView = this.c;
        if (imageView != null) {
            if (zLIZ) {
                i4 = R.drawable.__res_0x7f08709a;
            } else {
                i4 = R.drawable.__res_0x7f08709b;
            }
            imageView.setImageResource(i4);
        }
        if ("custom_recharge".equals(source) && (view = this.e) != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061e62));
        }
    }
}
