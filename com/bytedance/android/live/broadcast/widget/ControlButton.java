package com.bytedance.android.live.broadcast.widget;

import X.C08TR;
import X.C0XNL;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes45.dex */
public class ControlButton extends LinearLayout {
    public View a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public ImageView h;
    public TextView i;
    public boolean j;
    public C08TR k;

    private int getLayoutId() {
        return R.layout.__res_0x7f0d423c;
    }

    public final void LIZ() {
        if (this.j) {
            this.h.setImageResource(this.c);
            if (this.e != -1) {
                this.i.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), this.e));
            }
            int i = this.g;
            if (i != -1) {
                this.i.setText(i);
                return;
            }
            return;
        }
        this.h.setImageResource(this.b);
        if (this.d != -1) {
            this.i.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), this.d));
        }
        int i2 = this.f;
        if (i2 == -1) {
            return;
        }
        this.i.setText(i2);
    }

    public void setOnViewClickListener(C08TR c08tr) {
        this.k = c08tr;
    }

    public void setChecked(boolean z) {
        this.j = z;
        LIZ();
    }

    public void setDescVisibility(int i) {
        this.i.setVisibility(i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.ControlButton", "com_bytedance_android_live_broadcast_widget_ControlButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ControlButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LinearLayout.inflate(getContext(), getLayoutId(), this);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e11);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_icon);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS42S0100000_4(this, 20));
    }
}
