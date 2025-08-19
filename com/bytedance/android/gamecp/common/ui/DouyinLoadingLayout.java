package com.bytedance.android.gamecp.common.ui;

import X.C0XNL;
import X.C826900WPd;
import android.content.Context;
import android.text.TextUtils;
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

/* loaded from: classes34.dex */
public class DouyinLoadingLayout extends FrameLayout {
    public DouyinBallLoadingAnimationView a;
    public TextView b;

    public void setLoadingText(int i) {
        setLoadingText(C826900WPd.LJIIJ(i));
    }

    public DouyinLoadingLayout(Context context) throws Throwable {
        super(context);
        LIZ(context);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        DouyinBallLoadingAnimationView douyinBallLoadingAnimationView = this.a;
        if (douyinBallLoadingAnimationView == null) {
            return;
        }
        douyinBallLoadingAnimationView.setVisibility(i);
    }

    public void setLoadingText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.b.setVisibility(8);
        } else {
            this.b.setVisibility(0);
            this.b.setText(str);
        }
    }

    public final void LIZ(Context context) throws Throwable {
        if (context == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1437, this, true);
        this.a = (DouyinBallLoadingAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ek7);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gb4);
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.ui.DouyinLoadingLayout", "com_bytedance_android_gamecp_common_ui_DouyinLoadingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DouyinLoadingLayout(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        LIZ(context);
    }
}
