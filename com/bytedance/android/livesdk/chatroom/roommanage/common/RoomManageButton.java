package com.bytedance.android.livesdk.chatroom.roommanage.common;

import X.C05F3;
import X.C0XNL;
import X.C1882407It;
import X.C1882507Iu;
import X.InterfaceC1882607Iv;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RoomManageButton extends FrameLayout {
    public final TextView a;
    public C1882507Iu b;
    public int c;
    public InterfaceC1882607Iv d;

    public final InterfaceC1882607Iv getHandleListener() {
        return this.d;
    }

    public final void LIZ() {
        int i = this.c;
        if (i == 0) {
            this.a.setText(this.b.LIZ);
            setBackgroundResource(R.drawable.__res_0x7f086ead);
        } else {
            if (i != 1) {
                return;
            }
            this.a.setText(this.b.LIZIZ);
            setBackgroundResource(R.drawable.__res_0x7f086eae);
        }
    }

    public final void setHandleListener(InterfaceC1882607Iv interfaceC1882607Iv) {
        this.d = interfaceC1882607Iv;
    }

    public final void setConfig(C1882507Iu config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.b = config;
        LIZ();
    }

    public final void setStyle(C1882407It style) {
        Intrinsics.checkNotNullParameter(style, "style");
        int i = style.LIZ;
        if (i != 0) {
            this.a.setTextColor(i);
        }
        Drawable drawable = style.LIZIZ;
        if (drawable != null) {
            setBackground(drawable);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.roommanage.com.RoomManageButton", "com_bytedance_android_livesdk_chatroom_roommanage_common_RoomManageButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomManageButton(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new C1882507Iu("", "");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3e70, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_button);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, C05F3.LIZ(500L, new ALambdaS887S0100000_3(this, 418)));
    }
}
